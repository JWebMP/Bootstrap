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
package com.jwebmp.plugins.bootstrap.buttons;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSButtonTest {

    public BSButtonTest() {}

    @Test
    public void testDefaultRendersBtnButton() {
        assertEquals("<button class=\"btn\" type=\"button\"></button>", new BSButton<>().toString(true));
    }

    @Test
    public void testPreConfigure() {
        BSButton<?> button = new BSButton<>();
        button.setTag("a");
        String html = button.toString(true);
        assertTrue(html.startsWith("<a "), html);
        assertRootHasClass(html, "btn");
        assertContains(html, "role=\"button\"");
        assertRootLacksClass(html, "disabled");
        assertNotContains(html, "aria-disabled");

        button = new BSButton<>();
        button.setTag("a");
        button.setDisabled(true);
        html = button.toString(true);
        assertRootHasClass(html, "btn", "disabled");
        assertContains(html, "aria-disabled=\"true\"", " disabled ");
    }

    @Test
    public void testSetSize() {
        BSButton<?> button = new BSButton<>();
        button.setSize(BSButtonSizeOptions.Btn_Lg).setDangerOutline(true);
        String html = button.toString(true);
        assertRootHasClass(html, "btn-lg", "btn-outline-danger");
        assertRootLacksClass(html, "btn-sm", "btn-danger");
    }

    @Test
    public void testSetPressed() {
        BSButton<?> button = new BSButton<>();
        button.setPressed(true);
        String html = button.toString(true);
        assertContains(html, "aria-pressed=\"true\"");
        assertRootHasClass(html, "active");

        button.setPressed(false);
        html = button.toString(true);
        assertContains(html, "aria-pressed=\"false\"");
        assertRootLacksClass(html, "active");
    }

    @Test
    public void testSetDisabled() {
        BSButton<?> button = new BSButton<>();
        button.setDisabled(true);
        String html = button.toString(true);
        assertRootHasClass(html, "btn", "disabled");
        assertContains(html, "aria-disabled=\"true\"");

        button.setDisabled(false);
        html = button.toString(true);
        assertRootHasClass(html, "btn");
        assertRootLacksClass(html, "disabled");
        assertContains(html, "aria-disabled=\"false\"");
    }

    @Test
    public void testSetPrimary() {
        BSButton<?> button = new BSButton<>();
        button.setPrimary(true);
        assertRootHasClass(button.toString(true), "btn", "btn-primary");

        button.setPrimary(false);
        assertRootLacksClass(button.toString(true), "btn-primary");
        assertRootHasClass(button.toString(true), "btn");
    }

    @Test
    public void testSetSecondary() {
        BSButton<?> button = new BSButton<>();
        button.setSecondary(true);
        assertRootHasClass(button.toString(true), "btn", "btn-secondary");
        assertRootLacksClass(button.toString(true), "btn-primary");

        button.setSecondary(false);
        assertRootLacksClass(button.toString(true), "btn-secondary");
    }
}
