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
package com.jwebmp.plugins.bootstrap.badge;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSBadgeTest {

    public BSBadgeTest() {}

    @Test
    public void testBootstrapBadgePills() {
        BSBadge<?> badge = new BSBadge<>("13", false);
        String html = badge.toString(true);
        assertTrue(html.startsWith("<span"), html);
        assertContains(html, ">13</span>");
        assertRootHasClass(html, "badge");
        assertRootLacksClass(html, "rounded-pill", "text-bg-success");

        badge.setSuccess(true);
        assertRootHasClass(badge.toString(true), "badge", "text-bg-success");
    }

    @Test
    public void testPillAddsPillClass() {
        assertRootHasClass(new BSBadge<>("1", true).toString(true), "badge", "rounded-pill");
        assertRootHasClass(new BSBadge<>(true).toString(true), "badge", "rounded-pill");
    }

    @Test
    public void testStyleCanBeRemoved() {
        BSBadge<?> badge = new BSBadge<>("13", false);
        badge.setSuccess(true);
        assertRootHasClass(badge.toString(true), "text-bg-success");
        badge.setSuccess(false);
        assertRootLacksClass(badge.toString(true), "text-bg-success");
        assertRootHasClass(badge.toString(true), "badge");
    }

    @Test
    public void testOtherStyles() {
        assertRootHasClass(new BSBadge<>("x", false).setDanger(true).toString(true), "text-bg-danger");
        assertRootHasClass(new BSBadge<>("x", false).setInfo(true).toString(true), "text-bg-info");
        assertRootHasClass(new BSBadge<>("x", false).setWarning(true).toString(true), "text-bg-warning");
        assertRootHasClass(new BSBadge<>("x", false).setPrimary(true).toString(true), "text-bg-primary");
        assertRootHasClass(new BSBadge<>("x", false).setSecondary(true).toString(true), "text-bg-secondary");
        assertRootHasClass(new BSBadge<>("x", false).setDark(true).toString(true), "text-bg-dark");
        assertRootHasClass(new BSBadge<>("x", false).setLight(true).toString(true), "text-bg-light");
        assertRootLacksClass(new BSBadge<>("x", false).setDanger(false).toString(true), "text-bg-danger");
    }

    @Test
    public void testConstructorOptions() {
        BSBadge<?> badge = new BSBadge<>("x", true, BSBadgeOptions.Badge_Danger);
        assertRootHasClass(badge.toString(true), "badge", "rounded-pill", "text-bg-danger");
    }

    @Test
    public void testAsLinkTogglesTagAndHref() {
        BSBadge<?> badge = new BSBadge<>("x", false);
        badge.setAsLink(true);
        String link = badge.toString(true);
        assertTrue(link.startsWith("<a"), link);
        assertContains(link, "href=\"#\"");

        badge.setAsLink(false);
        String span = badge.toString(true);
        assertTrue(span.startsWith("<span"), span);
        assertNotContains(span, "href=");
    }
}
