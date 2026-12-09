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

package com.jwebmp.plugins.bootstrap.forms.groups;

import com.jwebmp.core.base.html.Italic;
import com.jwebmp.core.base.html.inputs.InputTextType;
import com.jwebmp.plugins.bootstrap.forms.groups.sets.BSFormInputGroup;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class BSFormGroupTest {

    @Test
    public void testEmptyGroup() {
        assertEquals("<div class=\"form-group\"></div>", new BSFormGroup<>().toString(0));
    }

    @Test
    public void testGetLabel() {
        BSFormGroup<?, ?> group = new BSFormGroup<>();
        group.addLabel("THis is the label");
        String html = group.toString(0);
        assertRootHasClass(html, "form-group");
        assertContains(html, "<label>THis is the label</label>");
        assertEquals(1, count(html, "<label"), html);
    }

    @Test
    public void testgetAppend() {
        BSFormInputGroup<?, InputTextType<?>> group = new BSFormInputGroup<>();
        group.setInput(new InputTextType<>());
        group.append(new Italic<>().addClass("fa fa-icon"));
        group.addLabel("THis is the label");
        String html = group.toString(0);

        assertContains(html, "<label>THis is the label</label>", "<div class=\"input-group\">", "<i class=\"fa fa-icon input-group-text\"></i>");
        assertTrue(html.indexOf("<input") < html.indexOf("<i class"), "appended addon follows the input: " + html);
    }

    @Test
    public void testGetPrepend() {
        BSFormInputGroup<?, InputTextType<?>> group = new BSFormInputGroup<>();
        group.setInput(new InputTextType<>());
        group.prepend(new Italic<>().addClass("fa fa-icon"));
        group.addLabel("THis is the label");
        String html = group.toString(0);

        assertContains(html, "<label>THis is the label</label>", "<i class=\"fa fa-icon input-group-text\"></i>");
        assertTrue(html.indexOf("<i class") < html.indexOf("<input"), "prepended addon precedes the input: " + html);
    }

    @Test
    public void testInputGroupWithoutAddonsHasOnlyTheInput() {
        BSFormInputGroup<?, InputTextType<?>> group = new BSFormInputGroup<>();
        group.setInput(new InputTextType<>());
        String html = group.toString(0);
        assertNotContains(html, "input-group-text", "<label");
        assertEquals(1, count(html, "<input"), html);
    }
}
