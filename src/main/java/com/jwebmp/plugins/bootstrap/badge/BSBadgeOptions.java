package com.jwebmp.plugins.bootstrap.badge;

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.plugins.bootstrap.options.IBSComponentOptions;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 * @since 18 Jan 2017
 */
public enum BSBadgeOptions implements IBSComponentOptions {
    /**
     * Base badge class
     */
    Badge,
    /**
     * Default styling
     */
    Badge_Default,
    /**
     * Primary colour styling
     */
    Badge_Primary,
    /**
     * Secondary styling
     */
    Badge_Secondary,
    /**
     * Info styling
     */
    Badge_Info,
    /**
     * Warning styling
     */
    Badge_Warning,
    /**
     * Success styling
     */
    Badge_Success,
    /**
     * Danger styling
     */
    Badge_Danger,
    /**
     * Danger styling
     */
    Badge_Light,
    /**
     * Danger styling
     */
    Badge_Dark,
    /**
     * Pill styling (placed before colouring)
     */
    Badge_Pill;

    BSBadgeOptions() {
        // Nothing Needed
    }

    @Override
    public String toString() {
        return switch (this) {
            // Bootstrap 5 colours a badge with text-bg-*; the badge-<colour> classes of Bootstrap 4 no longer exist
            case Badge_Primary, Badge_Secondary, Badge_Info, Badge_Warning, Badge_Success, Badge_Danger, Badge_Light, Badge_Dark ->
                    "text-bg-" + name().substring("Badge_".length()).toLowerCase();
            case Badge_Pill -> "rounded-pill";
            default -> name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, CHAR_DASH);
        };
    }
}
