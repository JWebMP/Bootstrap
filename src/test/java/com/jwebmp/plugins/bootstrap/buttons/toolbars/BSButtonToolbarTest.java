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
package com.jwebmp.plugins.bootstrap.buttons.toolbars;

import com.jwebmp.plugins.bootstrap.buttons.groups.BSButtonGroup;
import com.jwebmp.plugins.bootstrap.buttons.styles.BSButtonSuccess;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSButtonToolbarTest {

    public BSButtonToolbarTest() {}

    @Test
    public void testToolbar() {
        BSButtonToolbar<?> bbt = new BSButtonToolbar<>();
        bbt.setID("toolbar");
        assertEquals("<div class=\"btn-toolbar\" id=\"toolbar\" role=\"toolbar\"></div>", bbt.toString(true));

        @SuppressWarnings("rawtypes")
        BSButtonGroup group = new BSButtonGroup<>();
        group.setID("group");
        bbt.add(group);
        String html = bbt.toString(true);
        assertRootHasClass(html, "btn-toolbar");
        assertContains(html, "id=\"group\"", "role=\"group\"");
        assertTrue(html.indexOf("id=\"toolbar\"") < html.indexOf("id=\"group\""), html);

        BSButtonSuccess<?> bbs = new BSButtonSuccess<>();
        bbs.setID("button");
        @SuppressWarnings("unchecked")
        var added = group.add(bbs);
        html = bbt.toString(true);
        assertContains(html, "id=\"button\"");
        assertEquals(1, count(html, "btn-success"), html);
    }

    @Test
    public void testSuccessButtonIsNotAddedUntilAttached() {
        BSButtonToolbar<?> bbt = new BSButtonToolbar<>();
        BSButtonSuccess<?> bbs = new BSButtonSuccess<>();
        bbs.setID("detached");
        assertNotContains(bbt.toString(true), "detached", "btn-success");
    }
}
