/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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
