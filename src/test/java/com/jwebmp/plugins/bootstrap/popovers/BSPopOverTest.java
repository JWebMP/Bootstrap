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
package com.jwebmp.plugins.bootstrap.popovers;

import com.jwebmp.core.Page;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSPopOverTest {

    public BSPopOverTest() {}

    @Test
    public void testSomeMethod() {
        BSPopOver<?> popOver = new BSPopOver<>();
        String html = popOver.toString(true);
        assertEquals("<div [animation]=\"false\"></div>", html);
        assertNotNull(popOver.renderJavascript());

        Page<?> p = new Page<>();
        p.getBody().add(popOver);
        String page = p.toString(true);
        assertContains(page, "[animation]=\"false\"");
        assertEquals(1, count(page, "[animation]"), page);
    }

    @Test
    public void testAnimationToggle() {
        BSPopOver<?> popOver = new BSPopOver<>();
        popOver.setAnimation(true);
        assertTrue(popOver.isAnimation());
        assertContains(popOver.toString(true), "[animation]=\"true\"");
    }

    @Test
    public void testTitleAndContentAreAbsentUntilSet() {
        BSPopOver<?> popOver = new BSPopOver<>();
        assertNull(popOver.getPopOverTitle());
        assertNull(popOver.getPopOverContent());

        BSPopOverTitle<?> title = new BSPopOverTitle<>();
        BSPopOverContent<?> content = new BSPopOverContent<>();
        assertSame(popOver, popOver.setPopOverTitle(title));
        popOver.setPopOverContent(content);
        assertSame(title, popOver.getPopOverTitle());
        assertSame(content, popOver.getPopOverContent());
    }
}
