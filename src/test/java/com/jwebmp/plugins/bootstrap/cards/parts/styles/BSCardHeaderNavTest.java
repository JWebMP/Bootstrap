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

package com.jwebmp.plugins.bootstrap.cards.parts.styles;

import com.jwebmp.plugins.bootstrap.cards.parts.BSCardHeaderNav;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCardHeaderNavTest {

    @Test
    public void testMe() {
        BSCardHeaderNav<?> nav = new BSCardHeaderNav<>();
        nav.addItem("Text", true);
        String tabs = nav.toString(0);
        assertRootHasClass(tabs, "nav", "nav-tabs", "card-header-tabs");
        assertRootLacksClass(tabs, "nav-pills", "card-header-pills");
        assertContains(tabs, "<a class=\"nav-link active\" href=\"#\">Text</a>");

        nav.asPills();
        String pills = nav.toString(0);
        assertRootHasClass(pills, "nav", "nav-pills", "card-header-pills");
        assertRootLacksClass(pills, "nav-tabs", "card-header-tabs");

        nav.addItem("Another Item");
        String two = nav.toString(0);
        assertEquals(2, count(two, "<li class=\"nav-item\">"), two);
        assertContains(two, "<a class=\"nav-link\" href=\"#\">Another Item</a>");
        assertEquals(1, count(two, "nav-link active"), "only the first item is active");
    }

    @Test
    public void testEmptyNavHasNoItems() {
        String html = new BSCardHeaderNav<>().toString(0);
        assertRootHasClass(html, "nav");
        assertNotContains(html, "nav-item");
    }
}
