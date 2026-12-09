/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.plugins.bootstrap;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.Form;
import com.jwebmp.plugins.bootstrap.forms.*;
import com.jwebmp.plugins.bootstrap.forms.groups.sets.BSFormInputGroup;
import com.jwebmp.plugins.bootstrap.options.BSDefaultOptions;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class BootstrapClassesTest {

    public BootstrapClassesTest() {}

    @Test
    public void testClassAddition() {
        Div<?, ?, ?, ?, ?> d = new Div<>();
        d.addClass(BSDefaultOptions.Active);
        String html = d.toString(0);
        assertRootHasClass(html, "active");
        assertTrue(html.startsWith("<div"), html);
    }

    @Test
    public void testClassNotAppliedByDefault() {
        String html = new Div<>().toString(0);
        assertRootLacksClass(html, "active");
        assertFalse(html.contains("class="), html);
    }

    @Test
    public void testClassRemoval() {
        Div<?, ?, ?, ?, ?> d = new Div<>();
        d.addClass(BSDefaultOptions.Active);
        d.removeClass(BSDefaultOptions.Active);
        assertRootLacksClass(d.toString(0), "active");
    }

    @Test
    public void testFormWithNestedInputGroupRendersNestedForm() {
        BSForm<?> form = new BSForm<>("outer form", new FormDataServiceProvider());
        BSFormInputGroup<?, ?> group = new BSFormInputGroup<>();
        group.add(new Form<>().setID("inner form"));
        form.add(group);

        String html = form.toString(0);
        assertContains(html, "id=\"outer form\"", "<div class=\"input-group\">", "id=\"inner form\"");
        assertTrue(html.indexOf("outer form") < html.indexOf("inner form"), "outer form must wrap the inner form");
        assertEquals(2, count(html, "<form"), html);
    }
}
