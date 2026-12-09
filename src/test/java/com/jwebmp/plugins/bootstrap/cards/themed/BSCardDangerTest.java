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

package com.jwebmp.plugins.bootstrap.cards.themed;

import com.jwebmp.plugins.bootstrap.cards.BSCard;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class BSCardDangerTest {

    @Test
    public void testPrimary() {
        BSCard<?> card = new BSCardPrimary();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-primary", "text-white");
        assertRootLacksClass(html, "border-primary");
    }

    @Test
    public void testPrimaryOutline() {
        BSCard<?> card = new BSCardPrimaryOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-primary");
        assertRootLacksClass(html, "bg-primary", "text-white");
    }

    @Test
    public void testSecondary() {
        BSCard<?> card = new BSCardSecondary();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-secondary", "text-white");
        assertRootLacksClass(html, "border-secondary");
    }

    @Test
    public void testSecondaryOutline() {
        BSCard<?> card = new BSCardSecondaryOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-secondary");
        assertRootLacksClass(html, "bg-secondary", "text-white");
    }

    @Test
    public void testSuccess() {
        BSCard<?> card = new BSCardSuccess();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-success", "text-white");
        assertRootLacksClass(html, "border-success");
    }

    @Test
    public void testSuccessOutline() {
        BSCard<?> card = new BSCardSuccessOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-success");
        assertRootLacksClass(html, "bg-success", "text-white");
    }

    @Test
    public void testWarning() {
        BSCard<?> card = new BSCardWarning();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-warning", "text-white");
        assertRootLacksClass(html, "border-warning");
    }

    @Test
    public void testWarningOutline() {
        BSCard<?> card = new BSCardWarningOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-warning");
        assertRootLacksClass(html, "bg-warning", "text-white");
    }

    @Test
    public void testDanger() {
        BSCard<?> card = new BSCardDanger();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-danger", "text-white");
        assertRootLacksClass(html, "border-danger");
    }

    @Test
    public void testDangerOutline() {
        BSCard<?> card = new BSCardDangerOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-danger");
        assertRootLacksClass(html, "bg-danger", "text-white");
    }

    @Test
    public void testInfo() {
        BSCard<?> card = new BSCardInfo();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-info", "text-white");
        assertRootLacksClass(html, "border-info");
    }

    @Test
    public void testInfoOutline() {
        BSCard<?> card = new BSCardInfoOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-info");
        assertRootLacksClass(html, "bg-info", "text-white");
    }

    @Test
    public void testLight() {
        BSCard<?> card = new BSCardLight();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-light");
        assertRootLacksClass(html, "border-light");
    }

    @Test
    public void testLightOutline() {
        BSCard<?> card = new BSCardLightOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-light");
        assertRootLacksClass(html, "bg-light", "text-white");
    }

    @Test
    public void testDark() {
        BSCard<?> card = new BSCardDark();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "bg-dark", "text-white");
        assertRootLacksClass(html, "border-dark");
    }

    @Test
    public void testDarkOutline() {
        BSCard<?> card = new BSCardDarkOutline();
        String html = card.toString(0);
        assertRootHasClass(html, "card", "border-dark");
        assertRootLacksClass(html, "bg-dark", "text-white");
    }

    @Test
    public void testLightHasNoWhiteText() {
        assertRootLacksClass(new BSCardLight().toString(0), "text-white");
    }

    @Test
    public void testThemesDoNotLeakIntoEachOther() {
        String danger = new BSCardDanger().toString(0);
        assertRootLacksClass(danger, "bg-primary", "bg-success", "bg-warning");
        String primary = new BSCardPrimary().toString(0);
        assertRootLacksClass(primary, "bg-danger");
    }
}
