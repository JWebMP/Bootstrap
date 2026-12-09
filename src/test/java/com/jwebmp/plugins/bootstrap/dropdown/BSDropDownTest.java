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
