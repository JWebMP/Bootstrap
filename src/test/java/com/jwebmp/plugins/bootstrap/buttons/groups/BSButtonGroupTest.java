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
