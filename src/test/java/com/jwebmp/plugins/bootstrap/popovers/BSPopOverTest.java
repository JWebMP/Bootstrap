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
