package com.jwebmp.plugins.bootstrap.options;

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * A list of all the column width settings from bootstrap
 *
 * @author GedMarc
 * @version 1.0
 * @since Oct 10, 2016
 */
public enum BSOffsetOptions implements IBSComponentOptions {
    Offset_0,
    Offset_1,
    Offset_2,
    Offset_3,
    Offset_4,
    Offset_5,
    Offset_6,
    Offset_7,
    Offset_8,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_1,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_2,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_3,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_4,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_5,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_6,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_7,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_8,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_9,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_10,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_11,
    /**
     * From size XS the size should be 1
     */
    Offset_Xs_12,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_1,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_2,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_3,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_4,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_5,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_6,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_7,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_8,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_9,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_10,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_11,
    /**
     * From size SM (small) the size should be 1
     */
    Offset_Sm_12,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_1,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_2,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_3,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_4,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_5,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_6,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_7,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_8,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_9,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_10,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_11,
    /**
     * From size MD (medium) the size should be 1
     */
    Offset_Md_12,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_1,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_2,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_3,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_4,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_5,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_6,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_7,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_8,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_9,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_10,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_11,
    /**
     * For large LG only the size should be 1
     */
    Offset_Lg_12,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_1,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_2,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_3,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_4,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_5,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_6,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_7,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_8,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_9,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_10,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_11,
    /**
     * For large LG only the size should be 1
     */
    Offset_Xl_12;

    BSOffsetOptions() {}

    @Override
    public String toString() {
        // Bootstrap 5 has no xs breakpoint infix: offset-3 applies from the smallest screen up
        return name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, CHAR_DASH).replace("-xs-", "-");
    }
}
