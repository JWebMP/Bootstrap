package com.jwebmp.plugins.bootstrap;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Small helpers for asserting on rendered HTML without depending on generated ids or whole-page strings.
 */
public final class Html {

    private static final Pattern FIRST_TAG = Pattern.compile("^\\s*<[^>]*>", Pattern.DOTALL);
    private static final Pattern CLASS_ATTR = Pattern.compile("\\sclass=\"([^\"]*)\"");

    private Html() {}

    /**
     * @return the class tokens on the first (root) element of the rendered html
     */
    public static Set<String> rootClasses(String html) {
        Matcher tag = FIRST_TAG.matcher(html);
        if (!tag.find()) {
            return new LinkedHashSet<>();
        }
        Matcher cls = CLASS_ATTR.matcher(tag.group());
        if (!cls.find()) {
            return new LinkedHashSet<>();
        }
        return new LinkedHashSet<>(Arrays.asList(cls.group(1).trim().split("\\s+")));
    }

    /**
     * @return every class token found anywhere in the rendered html
     */
    public static Set<String> allClasses(String html) {
        Set<String> out = new LinkedHashSet<>();
        Matcher cls = CLASS_ATTR.matcher(html);
        while (cls.find()) {
            out.addAll(Arrays.asList(cls.group(1).trim().split("\\s+")));
        }
        return out;
    }

    public static void assertRootHasClass(String html, String... classes) {
        Set<String> actual = rootClasses(html);
        for (String c : classes) {
            assertTrue(actual.contains(c), "expected root class '" + c + "' in " + actual + " of:\n" + html);
        }
    }

    public static void assertRootLacksClass(String html, String... classes) {
        Set<String> actual = rootClasses(html);
        for (String c : classes) {
            assertFalse(actual.contains(c), "unexpected root class '" + c + "' in " + actual + " of:\n" + html);
        }
    }

    public static void assertHasClass(String html, String... classes) {
        Set<String> actual = allClasses(html);
        for (String c : classes) {
            assertTrue(actual.contains(c), "expected class '" + c + "' in " + actual + " of:\n" + html);
        }
    }

    public static void assertLacksClass(String html, String... classes) {
        Set<String> actual = allClasses(html);
        for (String c : classes) {
            assertFalse(actual.contains(c), "unexpected class '" + c + "' in " + actual + " of:\n" + html);
        }
    }

    public static void assertContains(String html, String... fragments) {
        for (String f : fragments) {
            assertTrue(html.contains(f), "expected fragment [" + f + "] in:\n" + html);
        }
    }

    public static void assertNotContains(String html, String... fragments) {
        for (String f : fragments) {
            assertFalse(html.contains(f), "unexpected fragment [" + f + "] in:\n" + html);
        }
    }

    public static int count(String html, String fragment) {
        int n = 0;
        int idx = 0;
        while ((idx = html.indexOf(fragment, idx)) >= 0) {
            n++;
            idx += fragment.length();
        }
        return n;
    }
}
