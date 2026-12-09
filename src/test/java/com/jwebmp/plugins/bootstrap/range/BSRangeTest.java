package com.jwebmp.plugins.bootstrap.range;

import com.jwebmp.core.base.html.attributes.InputRangeAttributes;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSRangeTest {

    @Test
    void testBSRange() {
        BSRange<?> range = new BSRange<>();
        range.addAttribute(InputRangeAttributes.Max, "5");
        range.addAttribute(InputRangeAttributes.Min, "0");
        range.addAttribute(InputRangeAttributes.Step, "0.1");
        String html = range.toString(0);

        assertTrue(html.startsWith("<input"), html);
        assertRootHasClass(html, "custom-range");
        assertContains(html, "max=\"5\"", "min=\"0\"", "step=\"0.1\"", "type=\"range\"");
    }

    @Test
    void testDefaultRangeHasNoBounds() {
        String html = new BSRange<>().toString(0);
        assertRootHasClass(html, "custom-range");
        assertContains(html, "type=\"range\"");
        assertNotContains(html, "max=", "min=", "step=");
    }
}
