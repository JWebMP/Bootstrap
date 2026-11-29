package com.jwebmp.plugins.bootstrap.navbar.enumerations;

import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 */
public enum BSNavBarAttributes implements AttributeDefinitions {
    Role,
    Visibility;

    private boolean isKeyword;

    BSNavBarAttributes() {}

    @Override
    public boolean isKeyword() {
        return isKeyword;
    }

    /**
     * Returns the attribute name replacing all underscores with dashes and all dollar signs to empty
     *
     * @return
     */
    @Override
    public String toString() {
        return name().toLowerCase()
                .replace(StaticStrings.CHAR_UNDERSCORE, CHAR_DASH)
                .replace(CHAR_DOLLAR, CHAR_SPACE);
    }
}
