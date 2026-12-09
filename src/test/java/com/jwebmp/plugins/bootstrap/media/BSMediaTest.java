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
package com.jwebmp.plugins.bootstrap.media;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class BSMediaTest {

    public BSMediaTest() {}

    @Test
    public void testNothing() {
        BSMedia media = new BSMedia<>();
        media.setID("media");
        System.out.println(media.toString(true));
        Assertions.assertEquals("<div class=\"media\" id=\"media\"></div>", media.toString(true));
    }

    @Test
    public void testGetMediaLink() {
        BSMedia media = new BSMedia<>();
        media.setID("media");
        media.getMediaLink().setID("link");
        System.out.println(media.toString(true));
        Assertions.assertEquals(
                "<div class=\"media\" id=\"media\">\n" + "	<a class=\"media-left\" href=\"#\" id=\"link\"></a>\n"
                        + "</div>",
                media.toString(true));
    }

    @Test
    public void testGetMediaBody() {
        BSMedia media = new BSMedia<>();
        media.setID("media");
        media.getMediaBody().setID("body");
        System.out.println(media.toString(true));
        Assertions.assertEquals(
                "<div class=\"media\" id=\"media\">\n" + "	<div class=\"media-body\" id=\"body\"></div>\n" + "</div>",
                media.toString(true));
    }

    @Test
    public void testGetMediaHeader() {
        BSMedia media = new BSMedia<>();
        media.setID("media");
        media.getMediaHeader().setID("header");

        media.getMediaBody().setID("body");

        System.out.println(media.toString(true));
        Assertions.assertEquals(
                "<div class=\"media\" id=\"media\">\n" + "	<div class=\"media-body\" id=\"body\">\n"
                        + "		<H4 class=\"media-heading "
                        + "mt-1\" "
                        + "id=\"header\"></H4>\n"
                        + "	"
                        + "</div>\n"
                        + "</div>",
                media.toString(true));
    }

    @Test
    public void testGetMediaComponent() {
        BSMedia media = new BSMedia<>();
        media.setID("media");
        media.getMediaComponent().setID("object");
        media.getMediaLink().setID("link");

        System.out.println(media.toString(true));
        Assertions.assertEquals(
                "<div class=\"media\" id=\"media\">\n" + "	<a class=\"media-left\" href=\"#\" id=\"link\">\n"
                        + "		<div "
                        + "class=\"media-object\" id=\"object\"></div>\n"
                        + "	</a>\n"
                        + "</div>",
                media.toString(true));
    }
}
