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
