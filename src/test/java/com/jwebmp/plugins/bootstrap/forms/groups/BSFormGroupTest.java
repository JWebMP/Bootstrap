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
