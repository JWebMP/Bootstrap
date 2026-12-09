package com.jwebmp.plugins.bootstrap.carousel;

import com.jwebmp.plugins.bootstrap.carousel.parts.BSCarouselSlide;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCarouselOptionsTest {

    @Test
    void slidesRenderInOrderInsideNgbCarousel() {
        String html = new BSCarouselTest().toString(0);
        assertTrue(html.startsWith("<ngb-carousel"), html);
        assertEquals(2, count(html, "<ng-template ngbSlide>"), html);
        assertTrue(html.indexOf("Slide 1") < html.indexOf("Slide 2"));
    }

    @Test
    void noOptionAttributesByDefault() {
        String html = new BSCarouselTest().toString(0);
        assertNotContains(html, "[interval]", "[pauseOnHover]", "[pauseOnFocus]", "[showNavigationArrows]", "[showNavigationIndicators]");
    }

    @Test
    void optionsAreRenderedOnlyWhenSet() {
        BSCarouselTest carousel = new BSCarouselTest();
        carousel.setInterval(2500).setPauseOnHover(false).setPauseOnFocus(true).setShowNavigationArrows(false).setShowNavigationIndicators(true);
        String html = carousel.toString(0);
        assertContains(html, "[interval]=\"2500\"", "[pauseOnHover]=\"false\"", "[pauseOnFocus]=\"true\"", "[showNavigationArrows]=\"false\"", "[showNavigationIndicators]=\"true\"");
    }

    @Test
    void unsetOptionsAreNeverRenderedAsNull() {
        BSCarouselTest carousel = new BSCarouselTest();
        carousel.setPauseOnHover(true).setShowNavigationArrows(true);
        String html = carousel.toString(0);
        assertContains(html, "[pauseOnHover]=\"true\"", "[showNavigationArrows]=\"true\"");
        assertNotContains(html, "null", "[pauseOnFocus]", "[showNavigationIndicators]");
    }

    @Test
    void indicatorsAloneAreRendered() {
        BSCarouselTest carousel = new BSCarouselTest();
        carousel.setShowNavigationIndicators(false);
        assertContains(carousel.toString(0), "[showNavigationIndicators]=\"false\"");
    }

    @Test
    void slideListCanBeInspected() {
        BSCarouselTest carousel = new BSCarouselTest();
        assertTrue(carousel.getCarouselSlides().isEmpty());
        carousel.addSlide(new BSCarouselSlide<>().add("Extra"));
        assertEquals(1, carousel.getCarouselSlides().size());
    }
}
