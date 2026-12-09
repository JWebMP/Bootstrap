package com.jwebmp.plugins.bootstrap.modal;

import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 */
public enum BSModalAttributes implements AttributeDefinitions {
    Data_Backdrop,
    Data_Keyboard,
    Data_Focus,
    Data_Show,
    Visibility,
    Role,
    TabIndex;

    private boolean isKeyword;

    BSModalAttributes() {}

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
                .replace("$", "")
                .replace("data-", "data-bs-");
    }
}
