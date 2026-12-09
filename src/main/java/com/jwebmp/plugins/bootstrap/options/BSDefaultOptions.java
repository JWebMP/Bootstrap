package com.jwebmp.plugins.bootstrap.options;

import com.fasterxml.jackson.annotation.JsonValue;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 * @since 20 Apr 2016
 */
public enum BSDefaultOptions implements IBSComponentOptions {

    /**
     * Only do it when coming in (or hiding?)
     */
    Show,
    /**
     * Only do it when going out (or showing
     */
    Hide,

    /**
     * Place to the left
     */
    Left,
    /**
     * Place to the right
     */
    Right,
    /**
     * Indicates smaller text (set to 85% of the size of the parent): Smaller text
     */
    Small,
    /**
     * Makes a text stand out: Stand out text
     */
    Lead,
    /**
     * Highlights text: Highlighted text
     */
    Mark,

    /**
     * Indicates justified text
     */
    Text_Justify,
    /**
     * Indicates justified text
     */
    Text_Overflow,
    /**
     * Displays the text inside the &lt;abbr&gt; element in a slightly smaller font size
     */
    Initialise,
    /**
     * The .invisible class can be used to toggle only the visibility of an element, meaning its display is not modified and the element
     * can
     * still affect the flow of the document. Displays the item as
     */
    Invisible,

    /**
     * Removes the default list_style and left margin on list items (works on both &lt;ul&gt; and &lt;ol&gt;) This class only applies to
     * immediate children list items (to remove the default list_style
     * from any nested lists, apply this class to any nested lists as well)
     */
    List_Unstyled,
    /*
     * Places all list items on a single line
     */
    List_Inline,
    /**
     * Remove a list’s bullets and apply some light margin with a combination of two classes, .list-inline and .list-inline-item.
     */
    List_Inline_Item,

    /**
     * Lines up the terms and descriptions in the &lt;dl&gt; element side_by_side Starts off like default &lt;dl&gt;s, but when the browser
     * window expands, it will line up side_by_side
     */
    Dl_Horizontal,
    /**
     * Makes the button appear pressed
     */
    Active,
    /**
     * Makes the button disabled
     */
    Disabled,
    /**
     * Floats an element to the left
     */
    Pull_Left,
    /**
     * Floats an element to the right
     */
    Pull_Right,
    /**
     * Floats an element to the left
     */
    Float_Left,
    /**
     * Floats an element to the right
     */
    Float_Right,
    /**
     * Sets an element to display:block with margin_right:auto and margin_left:auto
     */
    Center_Block,

    /**
     * Forces an element to be hidden
     */
    Hidden,
    /**
     * If an item is collapsed
     */
    Collapsed,
    /**
     * Helps replace an element's text content with a background image
     */
    Text_Hide,
    /**
     * *
     * Indicates dropdown functionality (will reverse automatically in dropup menus)
     */
    Caret,

    /**
     * *
     * Provides simple pagination links (Previous/Next)
     */
    Pager,
    /**
     * Aligns the pager previous button to the left
     */
    Previous,
    /**
     * Aligns the pager next button to the right
     */
    Next,
    /**
     * *
     * Indicates a default grey label
     */
    Label$Label_Default,
    /**
     * Indicates a blue label of type "primary"
     */
    Label$Label_Primary,
    /**
     * Indicates a green label of type "success"
     */
    Label$Label_Success,
    /**
     * Indicates a light blue label of type "info"
     */
    Label$Label_Info,
    /**
     * Indicates a yellow label of type "warning"
     */
    Label$Label_Warning,
    /**
     * Indicates a red label of type "danger"
     */
    Label$Label_Danger,
    /**
     * Huge Text
     */
    Huge,
    /**
     * Instructs to fade in
     */
    Fade,
    ;

    @JsonValue
    @Override
    public String toString() {
        String derived = name().toLowerCase().replaceAll("\\$", STRING_SPACE).replace(CHAR_UNDERSCORE, CHAR_DASH);
        // the Bootstrap 3 and 4 float helpers are float-start and float-end in Bootstrap 5
        return switch (derived) {
            case "float-left", "pull-left" -> "float-start";
            case "float-right", "pull-right" -> "float-end";
            default -> derived;
        };
    }
}
