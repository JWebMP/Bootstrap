/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.plugins.bootstrap.close;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class BSCloseIconTest {

    public BSCloseIconTest() {}

    @Test
    public void test() {
        BSCloseIcon icon = new BSCloseIcon<>();
        icon.setID("icon");
        icon.getCloseIcon().setID("closeIcon");
        System.out.println(icon.toString(true));
        Assertions.assertEquals(
                "<button aria-label=\"Close\" class=\"btn-close\" id=\"icon\" type=\"button\">\n"
                        + "	<span aria-hidden=\"true\" "
                        + "id=\"closeIcon\">&times;</span>\n"
                        + "</button>",
                icon.toString(true));
    }

    @Test
    public void testSetAriaLabel() {
        BSCloseIcon icon = new BSCloseIcon<>();
        icon.setID("icon");
        icon.getCloseIcon().setID("closeIcon");
        icon.setAriaLabel("aria label");
        System.out.println(icon.toString(true));
        Assertions.assertEquals(
                "<button aria-label=\"aria label\" class=\"btn-close\" id=\"icon\" type=\"button\">\n"
                        + "	<span aria-hidden=\"true\" "
                        + "id=\"closeIcon\">&times;</span>\n"
                        + "</button>",
                icon.toString(true));
    }

    @Test
    public void testGetCloseIcon() {
        BSCloseIcon icon = new BSCloseIcon<>();
        icon.setID("icon");
        icon.getCloseIcon().setID("closeIcon");
        icon.setAriaLabel("aria label");
        System.out.println(icon.toString(true));
        Assertions.assertEquals(
                "<button aria-label=\"aria label\" class=\"btn-close\" id=\"icon\" type=\"button\">\n"
                        + "	<span aria-hidden=\"true\" "
                        + "id=\"closeIcon\">&times;</span>\n"
                        + "</button>",
                icon.toString(true));
    }

    @Test
    public void testGetCloseIconText() {
        BSCloseIcon icon = new BSCloseIcon<>();
        icon.setID("icon");
        icon.getCloseIcon().setID("closeIcon");
        icon.setAriaLabel("aria label");
        icon.setCloseIconText("newText");
        System.out.println(icon.toString(true));
        Assertions.assertEquals(
                "<button aria-label=\"aria label\" class=\"btn-close\" id=\"icon\" type=\"button\">\n"
                        + "	<span aria-hidden=\"true\" "
                        + "id=\"closeIcon\">newText</span>\n"
                        + "</button>",
                icon.toString(true));
    }

    @Test
    public void testJSON() {
        BSCloseIcon icon = new BSCloseIcon<>();
        icon.setID("icon");
        icon.getCloseIcon().setID("closeIcon");
        icon.setAriaLabel("aria label");
        icon.setCloseIconText("newText");
        System.out.println(icon.toString());
        Assertions.assertEquals(
                "<button aria-label=\"aria label\" class=\"btn-close\" id=\"icon\" type=\"button\">\n"
                        + "	<span aria-hidden=\"true\" "
                        + "id=\"closeIcon\">newText</span>\n"
                        + "</button>",
                icon.toString(true));
    }
}
