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
package com.jwebmp.plugins.bootstrap.columnlayout;

import com.jwebmp.plugins.bootstrap.containers.BSColumn;
import com.jwebmp.plugins.bootstrap.containers.BSContainer;
import com.jwebmp.plugins.bootstrap.containers.BSRow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static com.jwebmp.plugins.bootstrap.options.BSContainerOptions.*;

/**
 * @author GedMarc
 */
public class BSContainerTest {

    public BSContainerTest() {}

    @Test
    public void testNewInstance() {
        BSContainer<?> plain = BSContainer.newInstance(Container);
        Assertions.assertEquals("<div class=\"container\"></div>", plain.toString(0));

        BSContainer<?> fluid = BSContainer.newInstance(Container_Fluid);
        Assertions.assertEquals("<div class=\"container-fluid\"></div>", fluid.toString(0));
    }

    @Test
    public void testContainer() {
        BSContainer<?> b = new BSContainer<>();
        b.setID("id");
        Assertions.assertEquals("<div class=\"container-fluid\" id=\"id\"></div>", b.toString(true));
        b.setContainerType(Container);
        Assertions.assertEquals("<div class=\"container\" id=\"id\"></div>", b.toString(true));

        b.add(BSRow.newInstance().add(BSColumn.newInstance()));
        String html = b.toString(0);
        assertRootHasClass(html, "container");
        assertHasClass(html, "row", "col");
        Assertions.assertTrue(html.indexOf("container") < html.indexOf("row"));
        Assertions.assertTrue(html.indexOf("row") < html.indexOf("col"));
    }

    @Test
    public void testSetContainerTypeSwapsBackAndForthWithoutAccumulating() {
        BSContainer<?> b = new BSContainer<>();
        b.setContainerType(Container);
        assertRootHasClass(b.toString(0), "container");
        assertRootLacksClass(b.toString(0), "container-fluid");

        b.setContainerType(Container_Fluid);
        assertRootHasClass(b.toString(0), "container-fluid");
        assertRootLacksClass(b.toString(0), "container");
        Assertions.assertEquals(1, rootClasses(b.toString(0)).size(), "exactly one container class remains");
    }

    @Test
    public void testAddRowAppliesCustomClasses() {
        BSContainer<?> b = new BSContainer<>();
        var row = b.addRow("justify-content-center", "mt-2");
        assertRootHasClass(row.toString(0), "row", "justify-content-center", "mt-2");

        var plainRow = b.addRow();
        assertRootHasClass(plainRow.toString(0), "row");
        assertRootLacksClass(plainRow.toString(0), "justify-content-center");
    }
}
