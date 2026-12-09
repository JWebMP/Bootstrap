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
package com.jwebmp.plugins.bootstrap.buttons.groups;

import com.jwebmp.plugins.bootstrap.buttons.groups.options.BSButtonGroupSizeOptions;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSButtonGroupTest {

    public BSButtonGroupTest() {}

    @Test
    public void testSetAriaLabel() {
        BSButtonGroup<?> group = new BSButtonGroup<>();
        group.setAriaLabel("Aria Aria ");
        String html = group.toString(true);
        assertContains(html, "aria-label=\"Aria Aria \"", "role=\"group\"");
        assertRootHasClass(html, "btn-group");
    }

    @Test
    public void testSetSize() {
        BSButtonGroup<?> group = new BSButtonGroup<>();
        group.setSize(BSButtonGroupSizeOptions.Btn_Group_Lg);
        assertRootHasClass(group.toString(true), "btn-group", "btn-group-lg");
    }

    @Test
    public void testStuff() {
        String html = new BSButtonGroup<>().toString(true);
        assertRootHasClass(html, "btn-group");
        assertRootLacksClass(html, "btn-group-lg", "btn-group-vertical");
        assertContains(html, "role=\"group\"");
        assertNotContains(html, "aria-label");
    }

    @Test
    public void testVertical() {
        String html = new BSButtonGroupVertical<>().toString(true);
        assertRootHasClass(html, "btn-group-vertical");
        assertRootLacksClass(html, "btn-group");
        assertContains(html, "role=\"group\"");
    }
}
