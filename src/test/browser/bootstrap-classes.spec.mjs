import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

/** Every class name that a selector of the loaded style sheets mentions, rule by rule including nested @media / @supports / @layer blocks. */
const collectKnownClasses = () => {
  const known = new Set();
  const walk = (rules) => {
    for (const rule of rules) {
      if (rule.selectorText) {
        for (const m of rule.selectorText.matchAll(/\.((?:\\.|[A-Za-z0-9_-])+)/g)) known.add(m[1].replace(/\\(.)/g, '$1'));
      }
      if (rule.cssRules) walk(rule.cssRules);
    }
  };
  for (const sheet of document.styleSheets) walk(sheet.cssRules);
  return known;
};

test('the page loads with Bootstrap 5, its Popper dependency and no errors', async () => {
  const f = await openFixture(dir, 'bootstrap-class-options');
  try {
    assertCleanLoad(f);
    const r = await f.page.evaluate(() => ({
      version: window.bootstrap?.Modal?.VERSION,
      popper: typeof window.Popper?.createPopper,
      dropdown: typeof bootstrap.Dropdown,
      sheets: document.styleSheets.length,
    }));
    assert.match(r.version, /^5\.3\./);
    assert.equal(r.popper, 'function', 'the umd popper script has to define Popper before bootstrap.js uses it');
    assert.equal(r.dropdown, 'function');
    assert.equal(r.sheets, 1);
  } finally { await f.close(); }
});

test('every css class constant the plugin offers is a class the Bootstrap 5.3 style sheet defines', async () => {
  const f = await openFixture(dir, 'bootstrap-class-options');
  try {
    assertCleanLoad(f);
    const r = await f.page.evaluate((collectSource) => {
      const known = new Function('return (' + collectSource + ')()')();
      const missing = [];
      const elements = document.querySelectorAll('[data-option]');
      elements.forEach((el) => {
        for (const c of el.classList) if (!known.has(c)) missing.push(el.getAttribute('data-option') + ' -> ' + c);
      });
      return { total: elements.length, known: known.size, missing };
    }, collectKnownClasses.toString());
    assert.ok(r.total > 500, 'the fixture must hold every class constant: ' + r.total);
    assert.ok(r.known > 1000, 'the style sheet must have been parsed: ' + r.known);
    // The constants below name Bootstrap 3 / 4 classes that Bootstrap 5.3.9 dropped and that have no one-to-one successor.
    // They are a known, reviewed ledger (bootstrap-legacy-classes.json): a NEW constant that names an unknown class, or a ledger
    // entry that became valid / was removed, fails this test. Run with UPDATE_LEDGER=1 to rewrite the ledger deliberately.
    const ledgerFile = path.join(dir, 'src', 'test', 'browser', 'bootstrap-legacy-classes.json');
    const actual = [...new Set(r.missing)].sort();
    if (process.env.UPDATE_LEDGER) fs.writeFileSync(ledgerFile, JSON.stringify(actual, null, 2) + String.fromCharCode(10));
    const ledger = JSON.parse(fs.readFileSync(ledgerFile, 'utf8')).sort();
    assert.deepEqual(actual, ledger, 'the set of class constants without a Bootstrap 5.3.9 class changed');
  } finally { await f.close(); }
});
