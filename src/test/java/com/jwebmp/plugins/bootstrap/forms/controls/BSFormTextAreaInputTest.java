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

package com.jwebmp.plugins.bootstrap.forms.controls;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class BSFormTextAreaInputTest {

    @Test
    public void testHtml() {
        String html = new BSFormTextAreaInput<>().toString(0);
        assertTrue(html.startsWith("<textarea"), html);
        assertTrue(html.endsWith("</textarea>"), html);
        assertRootHasClass(html, "form-control");
        assertContains(html, "rows=\"3\"");
        assertEquals(1, count(html, "<textarea"), html);
    }

    @Test
    public void testHasNoValidationClasses() {
        assertRootLacksClass(new BSFormTextAreaInput<>().toString(0), "is-invalid", "is-valid");
    }
}
