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
package com.jwebmp.plugins.bootstrap.dropdown;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.plugins.bootstrap.BSPlacements;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSDropDownTest {

    public BSDropDownTest() {}

    @Test
    public void testDefaultStructure() {
        String html = new BSDropDown<>().toString(0);
        assertRootHasClass(html, "d-inline-block");
        assertContains(html, "ngbDropdown", "ngbDropdownToggle", "ngbDropdownMenu", "<button class=\"btn\"");
        assertNotContains(html, "placement=", "container=\"body\"", "display=\"dynamic\"");
    }

    @Test
    public void testAddItemAppearsInMenu() {
        BSDropDown<?> dropDown = new BSDropDown<>();
        dropDown.addItem("Test Item");
        dropDown.addItem("Second Item");
        String html = dropDown.toString(0);
        assertContains(html, "<button ngbDropdownItem>Test Item</button>", "<button ngbDropdownItem>Second Item</button>");
        assertEquals(2, count(html, "ngbDropdownItem"), html);
        assertTrue(html.indexOf("ngbDropdownToggle") < html.indexOf("ngbDropdownMenu"), "toggle precedes menu");
    }

    @Test
    public void testAddComponentItem() {
        BSDropDown<?> dropDown = new BSDropDown<>();
        dropDown.addItem(new Div<>().setText("Custom"));
        assertContains(dropDown.toString(0), "<div>Custom</div>");
    }

    @Test
    public void testMenuIsLabelledByToggleButton() {
        BSDropDown<?> dropDown = new BSDropDown<>();
        String html = dropDown.toString(0);
        assertContains(html, "aria-labelledby=\"" + dropDown.getDropDownButton().getID() + "\"");
    }

    @Test
    public void testOptions() {
        BSDropDown<?> dropDown = new BSDropDown<>();
        dropDown.setPlacement(BSPlacements.bottom_start).setBodyContainer(true).setDynamic(true);
        String html = dropDown.toString(0);
        assertContains(html, "placement=\"bottom-start\"", "container=\"body\"", "display=\"dynamic\"");
    }

    @Test
    public void testAsLinkChangesToggleToAnchor() {
        BSDropDown<?> dropDown = new BSDropDown<>();
        dropDown.asLink();
        dropDown.setText("Menu");
        String html = dropDown.toString(0);
        assertContains(html, "<a class=\"btn\"", "role=\"button\"", "tabindex=\"0\"", ">Menu</a>");
        assertNotContains(html, "<button class=\"btn\"");
    }
}
