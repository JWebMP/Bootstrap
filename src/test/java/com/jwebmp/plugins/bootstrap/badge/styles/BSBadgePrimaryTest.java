package com.jwebmp.plugins.bootstrap.badge.styles;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSBadgePrimaryTest {

    @Test
    public void testMe() {
        String html = new BSBadgePrimary<>().toString(0);
        assertTrue(html.startsWith("<span"), html);
        assertRootHasClass(html, "badge", "text-bg-primary");
        assertRootLacksClass(html, "text-bg-danger", "rounded-pill");
    }
}
