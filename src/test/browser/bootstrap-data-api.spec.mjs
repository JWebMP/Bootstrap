import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

const settled = (page, selector, shown) => page.waitForFunction(([sel, want]) => {
  const el = document.querySelector(sel);
  return el && el.classList.contains('show') === want && !el.classList.contains('collapsing');
}, [selector, shown], { timeout: 4000 });

// --- collapse (BSCollapse.link)

test('collapse: a link, a button and any component each toggle their target with the Bootstrap 5 data api, keyboard included, and report aria-expanded', async () => {
  const f = await openFixture(dir, 'bootstrap-collapse');
  try {
    assertCleanLoad(f);
    await f.page.evaluate(() => {
      window.__ev = [];
      for (const id of ['link-target', 'button-target', 'any-target']) {
        const el = document.getElementById(id);
        for (const type of ['show', 'shown', 'hide', 'hidden']) el.addEventListener(type + '.bs.collapse', () => window.__ev.push(id + ':' + type));
      }
    });
    // link controller: starts collapsed
    assert.equal(await f.page.locator('#link-target').evaluate((e) => e.classList.contains('show')), false);
    await f.page.click('#link-ctl');
    await settled(f.page, '#link-target', true);
    assert.equal(await f.page.getAttribute('#link-ctl', 'aria-expanded'), 'true', 'the controller must reflect the expanded state');
    await f.page.click('#link-ctl');
    await settled(f.page, '#link-target', false);
    assert.equal(await f.page.getAttribute('#link-ctl', 'aria-expanded'), 'false');
    // button controller, with the keyboard: Enter on a focused button clicks it
    await f.page.focus('#button-ctl');
    await f.page.keyboard.press('Enter');
    await settled(f.page, '#button-target', true);
    assert.equal(await f.page.getAttribute('#button-ctl', 'aria-expanded'), 'true');
    // any component as the controller, initially expanded (hideOnStart=false)
    assert.equal(await f.page.locator('#any-target').evaluate((e) => e.classList.contains('show')), true);
    await f.page.click('#any-ctl');
    await settled(f.page, '#any-target', false);
    assert.deepEqual(await f.page.evaluate(() => window.__ev), [
      'link-target:show', 'link-target:shown', 'link-target:hide', 'link-target:hidden',
      'button-target:show', 'button-target:shown',
      'any-target:hide', 'any-target:hidden',
    ], 'the Bootstrap collapse events must fire in order for each target');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('collapse: the aria wiring the Java side renders points at the right elements', async () => {
  const f = await openFixture(dir, 'bootstrap-collapse');
  try {
    assertCleanLoad(f);
    const r = await f.page.evaluate(() => ['link', 'button', 'any'].map((k) => {
      const ctl = document.getElementById(k + '-ctl');
      const target = document.getElementById(k + '-target');
      return { controls: ctl.getAttribute('aria-controls') === target.id, expanded: ctl.getAttribute('aria-expanded') === String(target.classList.contains('show')) };
    }));
    assert.deepEqual(r, [{ controls: true, expanded: true }, { controls: true, expanded: true }, { controls: true, expanded: true }]);
  } finally { await f.close(); }
});

test('collapse: without bootstrap.js the controllers do nothing (regression guard)', async () => {
  const f = await openFixture(dir, 'bootstrap-collapse', {
    extraRoutes: { '/node_modules/bootstrap/dist/js/bootstrap.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    await f.page.click('#link-ctl');
    await f.page.waitForTimeout(300);
    assert.equal(await f.page.locator('#link-target').evaluate((e) => e.classList.contains('show')), false);
  } finally { await f.close(); }
});

// --- drop down toggle and button toggle

test('legacy drop down toggle: opens its menu on click, closes on Escape and on an outside click, and the toggle button is not nested in another button', async () => {
  const f = await openFixture(dir, 'bootstrap-toggles');
  try {
    assertCleanLoad(f);
    // valid structure: a button may not contain another button, which the HTML parser would otherwise tear apart
    assert.equal(await f.page.evaluate(() => document.querySelectorAll('button button').length), 0);
    assert.equal(await f.page.locator('#dd-button').count(), 1);
    assert.equal(await f.page.locator('#dd-menu').evaluate((e) => e.classList.contains('show')), false);
    await f.page.click('#dd-button');
    await f.page.waitForFunction(() => document.getElementById('dd-menu').classList.contains('show'), undefined, { timeout: 4000 });
    assert.equal(await f.page.getAttribute('#dd-button', 'aria-expanded'), 'true');
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('dd-menu').classList.contains('show'), undefined, { timeout: 4000 });
    assert.equal(await f.page.getAttribute('#dd-button', 'aria-expanded'), 'false');
    await f.page.click('#dd-button');
    await f.page.waitForFunction(() => document.getElementById('dd-menu').classList.contains('show'));
    await f.page.mouse.click(2, 2);
    await f.page.waitForFunction(() => !document.getElementById('dd-menu').classList.contains('show'));
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('toggle button: setToggle(true) makes a click flip its active state and aria-pressed; setToggle(false) removes the behaviour', async () => {
  const f = await openFixture(dir, 'bootstrap-toggles');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#toggle-btn').evaluate((e) => e.classList.contains('active')), false);
    await f.page.click('#toggle-btn');
    assert.equal(await f.page.locator('#toggle-btn').evaluate((e) => e.classList.contains('active')), true);
    assert.equal(await f.page.getAttribute('#toggle-btn', 'aria-pressed'), 'true');
    await f.page.click('#toggle-btn');
    assert.equal(await f.page.locator('#toggle-btn').evaluate((e) => e.classList.contains('active')), false);
    // default and switched-off paths: a button that never was a toggle, and one whose toggle was removed again, keep their state
    for (const id of ['plain-btn', 'untoggled-btn']) {
      await f.page.click('#' + id);
      assert.equal(await f.page.locator('#' + id).evaluate((e) => e.classList.contains('active')), false, id + ' must not toggle');
      assert.equal(await f.page.getAttribute('#' + id, 'aria-pressed'), null);
    }
  } finally { await f.close(); }
});

// --- jQuery driven Features (the plugin renders $("#id").collapse('show') and friends)

const isShown = (page, id) => page.evaluate((i) => document.getElementById(i).classList.contains('show'), id);

test('collapse features: show, hide and toggle act on their component, the untouched one stays as rendered', async () => {
  const f = await openFixture(dir, 'bootstrap-features');
  try {
    assertCleanLoad(f);
    // the jquery interface of bootstrap only exists when jQuery was loaded before bootstrap.js
    assert.equal(await f.page.evaluate(() => typeof jQuery.fn.collapse + '/' + typeof jQuery.fn.toast), 'function/function');
    await f.page.waitForFunction(() => document.getElementById('fc-show').classList.contains('show') && document.getElementById('fc-toggle-open').classList.contains('show'), undefined, { timeout: 4000 });
    await f.page.waitForFunction(() => !document.getElementById('fc-hide').classList.contains('show') && !document.getElementById('fc-toggle-close').classList.contains('show'), undefined, { timeout: 4000 });
    assert.equal(await isShown(f.page, 'fc-untouched'), false);
    assert.equal(await f.page.locator('#fc-show').isVisible(), true);
    assert.equal(await f.page.locator('#fc-hide').isVisible(), false);
    assert.equal(await f.page.locator('#fc-untouched').isVisible(), false);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('toast features: show honours data-bs-autohide / data-bs-delay, an unshown toast stays hidden, hide closes a shown one', async () => {
  const f = await openFixture(dir, 'bootstrap-features');
  try {
    assertCleanLoad(f);
    await f.page.waitForFunction(() => document.getElementById('t-sticky').classList.contains('show'), undefined, { timeout: 4000 });
    assert.equal(await f.page.locator('#t-sticky').isVisible(), true);
    // the auto hiding toast was shown at load and goes away on its own after its 400ms delay
    await f.page.waitForFunction(() => !document.getElementById('t-auto').classList.contains('show') && document.getElementById('t-auto').classList.contains('hide'), undefined, { timeout: 4000 });
    assert.equal(await f.page.locator('#t-auto').isVisible(), false);
    // the sticky one is still there well after that delay
    assert.equal(await isShown(f.page, 't-sticky'), true);
    assert.equal(await f.page.locator('#t-idle').isVisible(), false);
    assert.equal(await isShown(f.page, 't-idle'), false);
    // t-closing started with .show and its hide feature closed it
    await f.page.waitForFunction(() => !document.getElementById('t-closing').classList.contains('show'), undefined, { timeout: 4000 });
    assert.equal(await f.page.locator('#t-closing').isVisible(), false);
    // events: a toast shown again reports shown.bs.toast, and its dispose tears the instance down
    const events = await f.page.evaluate(async () => {
      const seen = [];
      const el = document.getElementById('t-idle');
      $(el).on('shown.bs.toast hidden.bs.toast', (e) => seen.push(e.type));
      $(el).toast({ autohide: false }).toast('show');
      await new Promise((r) => setTimeout(r, 300));
      $(el).toast('hide');
      await new Promise((r) => setTimeout(r, 500));
      $(el).toast('dispose');
      return { seen, instance: bootstrap.Toast.getInstance(el) };
    });
    assert.deepEqual(events.seen, ['shown', 'hidden']);
    assert.equal(events.instance, null);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('the toast initialiser targets the toast by its own id (regression: it used the id generated before setID)', async () => {
  const f = await openFixture(dir, 'bootstrap-features');
  try {
    assertCleanLoad(f);
    // every toast of the fixture got a bootstrap instance from the rendered initialiser, which is only possible when it hit the real element
    await f.page.waitForFunction(() => ['t-sticky', 't-auto', 't-idle', 't-closing'].every((i) => bootstrap.Toast.getInstance(document.getElementById(i))), undefined, { timeout: 4000 });
  } finally { await f.close(); }
});
