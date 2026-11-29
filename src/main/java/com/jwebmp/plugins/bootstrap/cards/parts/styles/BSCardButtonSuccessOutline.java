package com.jwebmp.plugins.bootstrap.cards.parts.styles;

import com.jwebmp.plugins.bootstrap.buttons.BSButtonOptions;
import com.jwebmp.plugins.bootstrap.cards.parts.BSCardButton;

/**
 * Constructs a new card button (a link behaving as a button)
 *
 * @author GedMarc
 * @since 3 March 2018
 */
public class BSCardButtonSuccessOutline<J extends BSCardButtonSuccessOutline<J>> extends BSCardButton<J> {
    /**
     * @author GedMarc
     * @since 16 Feb 2017
     */
    public BSCardButtonSuccessOutline() {
        this(null);
    }

    /**
     * a new card button
     *
     * @param text
     */
    public BSCardButtonSuccessOutline(String text) {
        super(text);
        addClass(BSButtonOptions.Btn_Outline_Success);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
