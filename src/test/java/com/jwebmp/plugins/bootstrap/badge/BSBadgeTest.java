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
        assertRootLacksClass(html, "badge-pill", "badge-success");

        badge.setSuccess(true);
        assertRootHasClass(badge.toString(true), "badge", "badge-success");
    }

    @Test
    public void testPillAddsPillClass() {
        assertRootHasClass(new BSBadge<>("1", true).toString(true), "badge", "badge-pill");
        assertRootHasClass(new BSBadge<>(true).toString(true), "badge", "badge-pill");
    }

    @Test
    public void testStyleCanBeRemoved() {
        BSBadge<?> badge = new BSBadge<>("13", false);
        badge.setSuccess(true);
        assertRootHasClass(badge.toString(true), "badge-success");
        badge.setSuccess(false);
        assertRootLacksClass(badge.toString(true), "badge-success");
        assertRootHasClass(badge.toString(true), "badge");
    }

    @Test
    public void testOtherStyles() {
        assertRootHasClass(new BSBadge<>("x", false).setDanger(true).toString(true), "badge-danger");
        assertRootHasClass(new BSBadge<>("x", false).setInfo(true).toString(true), "badge-info");
        assertRootHasClass(new BSBadge<>("x", false).setWarning(true).toString(true), "badge-warning");
        assertRootHasClass(new BSBadge<>("x", false).setPrimary(true).toString(true), "badge-primary");
        assertRootHasClass(new BSBadge<>("x", false).setSecondary(true).toString(true), "badge-secondary");
        assertRootHasClass(new BSBadge<>("x", false).setDark(true).toString(true), "badge-dark");
        assertRootHasClass(new BSBadge<>("x", false).setLight(true).toString(true), "badge-light");
        assertRootLacksClass(new BSBadge<>("x", false).setDanger(false).toString(true), "badge-danger");
    }

    @Test
    public void testConstructorOptions() {
        BSBadge<?> badge = new BSBadge<>("x", true, BSBadgeOptions.Badge_Danger);
        assertRootHasClass(badge.toString(true), "badge", "badge-pill", "badge-danger");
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
