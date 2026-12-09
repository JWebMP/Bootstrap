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

package com.jwebmp.plugins.bootstrap.cards.parts;

import com.jwebmp.plugins.bootstrap.cards.prebuilt.DefaultCardTest;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class BSCardImageOverlayTest {

    @Test
    public void testImageOverlay() {
        DefaultCardTest.DefaultCardImpl impl = new DefaultCardTest.DefaultCardImpl();
        impl.setCardImage("image");
        impl.setCardImageOverlay(new BSCardImageOverlay<>("Here"));
        String html = impl.toString(0);

        assertRootHasClass(html, "card");
        assertContains(html, "<img class=\"card-img-top\" src=\"image\"/>", "<div class=\"card-img-overlay\">", "<span>Here</span>");
        assertTrue(html.indexOf("card-img-top") < html.indexOf("card-img-overlay"), "overlay follows the image");
    }

    @Test
    public void testNoOverlayWhenNotSet() {
        DefaultCardTest.DefaultCardImpl impl = new DefaultCardTest.DefaultCardImpl();
        impl.setCardImage("image");
        String html = impl.toString(0);
        assertContains(html, "card-img-top");
        assertNotContains(html, "card-img-overlay");
    }
}
