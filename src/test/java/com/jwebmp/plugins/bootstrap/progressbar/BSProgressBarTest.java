/*
 * The MIT License
 *
 * Copyright 2017 GedMarc.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.jwebmp.plugins.bootstrap.progressbar;

import com.jwebmp.plugins.bootstrap.BSColourTypes;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSProgressBarTest {

    public BSProgressBarTest() {}

    @Test
    public void testDefaultRendersNgbProgressbar() {
        String html = new BSProgressBar<>().toString(0);
        assertTrue(html.startsWith("<ngb-progressbar"), html);
        assertContains(html, "[striped]=\"false\"");
        assertNotContains(html, "[value]", "[max]", "type=", "[animated]");
    }

    @Test
    public void testValueMaxTypeAndShowValue() {
        BSProgressBar<?> bar = new BSProgressBar<>();
        bar.setPercentage(40).setMax(200).setType(BSColourTypes.Success).setShowValue(true);
        String html = bar.toString(0);
        assertContains(html, "[value]=\"40.0\"", "[max]=\"200\"", "type=\"success\"", "[showValue]=\"true\"");
        assertEquals(40.0, bar.getPercent());
    }

    @Test
    public void testStripedConstructorAndSetter() {
        assertContains(new BSProgressBar<>(true).toString(0), "[striped]=\"true\"");
        assertContains(new BSProgressBar<>(false).toString(0), "[striped]=\"false\"");

        BSProgressBar<?> bar = new BSProgressBar<>();
        bar.setStriped(true);
        assertTrue(bar.isStriped());
        assertContains(bar.toString(0), "[striped]=\"true\"");
    }

    @Test
    public void testAnimatedOnlyRenderedWhenSet() {
        assertNotContains(new BSProgressBar<>().toString(0), "[animated]");

        BSProgressBar<?> bar = new BSProgressBar<>();
        bar.setAnimated(true);
        assertContains(bar.toString(0), "[animated]=\"true\"");
    }

    @Test
    public void testTextTypeAndHeight() {
        BSProgressBar<?> bar = new BSProgressBar<>();
        bar.setTextType(BSColourTypes.Danger);
        assertContains(bar.toString(0), "textType=\"danger\"");
        assertNotContains(new BSProgressBar<>().toString(0), "textType");
    }
}
