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

package com.jwebmp.plugins.bootstrap.collapse.features;

import com.jwebmp.core.base.html.Div;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BSCollapseToggleFeatureTest {

    @Test
    void assignFunctionsToComponent() {
        Div<?, ?, ?, ?, ?> target = new Div<>();
        target.setID("collapseMe");
        String js = new BSCollapseToggleFeature(target).renderJavascript().toString();
        assertEquals("$(\"#collapseMe\").collapse('toggle');", js.trim());
    }

    @Test
    void featureTargetsOnlyItsOwnComponent() {
        Div<?, ?, ?, ?, ?> first = new Div<>();
        first.setID("first");
        Div<?, ?, ?, ?, ?> second = new Div<>();
        second.setID("second");

        String js = new BSCollapseToggleFeature(first).renderJavascript().toString();
        assertTrue(js.contains("#first"), js);
        assertFalse(js.contains("#second"), js);
        assertTrue(js.contains(".collapse('toggle')"), js);
    }
}
