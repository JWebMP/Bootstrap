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
