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
