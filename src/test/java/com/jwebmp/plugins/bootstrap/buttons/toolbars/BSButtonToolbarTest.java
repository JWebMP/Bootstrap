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
