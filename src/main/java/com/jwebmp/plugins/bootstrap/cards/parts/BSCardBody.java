package com.jwebmp.plugins.bootstrap.cards.parts;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.HeaderTypes;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.plugins.bootstrap.buttons.BSButtonOptions;
import com.jwebmp.plugins.bootstrap.buttons.BSButtonSizeOptions;
import com.jwebmp.plugins.bootstrap.cards.BSCardChildren;
import com.jwebmp.plugins.bootstrap.cards.BSCardOptions;
import com.jwebmp.plugins.bootstrap.cards.parts.interfaces.IBSCardBody;
import com.jwebmp.plugins.bootstrap.options.*;
import com.jwebmp.plugins.bootstrap.options.interfaces.IBSLayout;

import jakarta.validation.constraints.NotNull;

/**
 * @param <J>
 *
 * @author GedMarc
 * @version 1.0
 * @since 01 Jan 2017
 */
public class BSCardBody<J extends BSCardBody<J>>
        extends Div<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements BSCardChildren, IBSCardBody<J> {

    public BSCardBody() {
        addClass(BSCardOptions.Card_Body);
    }

    /**
     * Returns the neater options
     *
     * @return
     */
    public IBSCardBody<?> asMe() {
        return this;
    }

    /**
     * Adds the given title to the card body
     *
     * @param type
     * @param title
     *
     * @return
     */
    @Override
    public BSCardTitle<?> addTitle(HeaderTypes type, String title) {
        BSCardTitle<?> cardTitle = new BSCardTitle<>();
        cardTitle.setText(title);
        cardTitle.setTag(type.toString());
        add(cardTitle);
        return cardTitle;
    }

    /**
     * Adds a subtitle to the card body with h3 as the type
     *
     * @param title
     *
     * @return
     */
    @Override
    public BSCardSubtitle<?> addSubtitle(String title) {
        return addSubtitle(HeaderTypes.H3, title);
    }

    /**
     * Adds a subtitle to the card body with the given header type
     *
     * @param type
     * @param title
     *
     * @return
     */
    @Override
    public BSCardSubtitle<?> addSubtitle(HeaderTypes type, String title) {
        BSCardSubtitle<?> subtitle = new BSCardSubtitle<>(type, title);
        add(subtitle);
        return subtitle;
    }

    /**
     * Adds the given text as raw text to the bs card
     *
     * @param text
     *
     * @return
     */
    @Override
    @NotNull
    public BSCardText<?> addText(String text) {
        BSCardText<?> cardText = new BSCardText<>();
        cardText.setText(text);
        add(cardText);
        return cardText;
    }

    /**
     * Adds a button link to the card body
     *
     * @param text
     *
     * @return
     */
    @Override
    @NotNull
    public BSCardLink<?> addButtonLink(String text) {
        BSCardLink<?> cardLink = new BSCardLink<>();
        cardLink.setText(text);
        add(cardLink);
        return cardLink;
    }

    /**
     * Adds a button link to the card body with the given options
     *
     * @param text
     * @param buttonOptions
     * @param size
     *
     * @return
     */
    @Override
    @NotNull
    public BSCardLink<?> addButtonLink(String text, BSButtonOptions buttonOptions, BSButtonSizeOptions size) {
        BSCardLink<?> cardLink = new BSCardLink<>();
        cardLink.setText(text);
        cardLink.addClass(buttonOptions);
        cardLink.addClass(size);
        add(cardLink);
        return cardLink;
    }

    /**
     * Adds the block quote with the given text and a nullable footer
     *
     * @param text
     * @param footer
     *
     * @return
     */
    @Override
    @NotNull
    public BSCardBlockQuote<?> addBlockQuote(String text, BSCardBlockQuoteFooter<?> footer) {
        BSCardBlockQuote<?> quote = new BSCardBlockQuote<>();
        quote.add(text);
        if (footer != null) {
            quote.add(footer);
        }
        add(quote);
        return quote;
    }

    /**
     * Adds the block quote with the givne text (or component.toString(0)) and a nullable footer
     *
     * @param text
     * @param footer
     *
     * @return
     */
    @Override
    @NotNull
    public BSCardBlockQuote<?> addBlockQuote(String text, String footer) {
        BSCardBlockQuote<?> quote = new BSCardBlockQuote<>();
        quote.add(text);
        if (footer != null) {
            quote.addFooter(footer);
        }
        add(quote);
        return quote;
    }

    /**
     * Removes the padding from the card body to align to the card
     *
     * @return This object
     */
    @SuppressWarnings("unchecked")
    @NotNull
    @Override
    public J removePadding() {
        addStyle("padding:0px");
        return (J) this;
    }

    /**
     * Sets the style with the given colours
     *
     * @param backgroundOptions
     * 		background colour
     *
     * @return
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J addBackground(BSBackgroundOptions backgroundOptions) {
        addClass(backgroundOptions);
        return (J) this;
    }

    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J addForeground(BSColoursOptions coloursOptions) {
        addClass(coloursOptions);
        return (J) this;
    }

    /**
     * Sets the margins (without checking for previous applied)
     *
     * @param margin
     *
     * @return
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J addMargin(BSMarginOptions margin) {
        addClass(margin);
        return (J) this;
    }

    /**
     * Applies the padding to the card
     *
     * @param padding
     *
     * @return
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J addPadding(BSPaddingOptions padding) {
        addClass(padding);
        return (J) this;
    }

    /**
     * Sets the border to the correct structure
     *
     * @param border
     *
     * @return
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J addBorder(BSBorderOptions border) {
        addClass(border);
        return (J) this;
    }

    /**
     * Returns the Bootstrap layout options
     *
     * @return
     */
    @Override
    public IBSLayout<J> asLayout() {
        return this;
    }
}
