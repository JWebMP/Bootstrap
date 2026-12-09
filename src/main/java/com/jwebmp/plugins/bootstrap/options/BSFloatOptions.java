package com.jwebmp.plugins.bootstrap.options;

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * Responsive floats
 * <p>
 * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS float
 * property. !important is included to avoid specificity
 * issues. These use the same viewport width breakpoints as the grid system.
 * <p>
 * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
 *
 * @author GedMarc
 * @version 1.0
 * @since 31 Dec 2016
 */
public enum BSFloatOptions implements IBSComponentOptions {
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xs_Left,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_sm_Left,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_md_Left,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_lg_Left,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xl_Left,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xs_Right,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_sm_Right,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_md_Right,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_lg_Right,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xl_Right,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xs_None,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_sm_None,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_md_None,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_lg_None,
    /**
     * Responsive floats
     * <p>
     * These utility classes float an element to the left or right, or disable floating, based on the current viewport size using the CSS
     * float property. !important is included to avoid specificity
     * issues. These use the same viewport width breakpoints as the grid system.
     * <p>
     * Two similar non-responsive Sass mixins (float-left and float-right) are also available.
     */
    Float_xl_None,
    ;

    @Override
    public String toString() {
        // Bootstrap 5 has no xs breakpoint infix and names the sides start and end
        return name().toLowerCase()
                .replace(StaticStrings.CHAR_UNDERSCORE, CHAR_DASH)
                .replace("-xs-", "-")
                .replace("-left", "-start")
                .replace("-right", "-end");
    }
}
