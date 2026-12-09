package com.jwebmp.plugins.bootstrap;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.Button;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.Link;
import com.jwebmp.core.base.html.List;
import com.jwebmp.core.base.html.ListItem;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.plugins.bootstrap.buttons.BSButton;
import com.jwebmp.plugins.bootstrap.collapse.BSCollapse;
import com.jwebmp.plugins.bootstrap.collapse.features.BSCollapseHideFeature;
import com.jwebmp.plugins.bootstrap.collapse.features.BSCollapseShowFeature;
import com.jwebmp.plugins.bootstrap.collapse.features.BSCollapseToggleFeature;
import com.jwebmp.plugins.bootstrap.toasts.BSToast;
import com.jwebmp.plugins.bootstrap.toasts.BSToastBody;
import com.jwebmp.plugins.bootstrap.toasts.BSToastHeader;
import com.jwebmp.plugins.bootstrap.toasts.features.BSToastHideFeature;
import com.jwebmp.plugins.bootstrap.toasts.features.BSToastShowFeature;
import com.jwebmp.plugins.bootstrap.toggle.BSDropDownToggle;
import com.jwebmp.plugins.bootstrap.toggle.BSDropDownToggleTitleButton;
import com.jwebmp.plugins.bootstrap.options.IBSComponentOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Writes the pages the headless-browser specs in {@code src/test/browser} drive in Chrome (run them with
 * {@code node ../../testlib/browser/run.mjs .} after this test).
 */
class BootstrapBrowserFixtureTest {

    /** Every enum in the plugin that supplies a css class name, found from the compiled classes of this module. */
    @SuppressWarnings("unchecked")
    static java.util.List<Class<? extends Enum<?>>> classEnums() throws IOException, URISyntaxException {
        Path root = Path.of(BootstrapPageConfigurator.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        java.util.List<Class<? extends Enum<?>>> found = new ArrayList<>();
        try (Stream<Path> files = Files.walk(root)) {
            for (Path file : (Iterable<Path>) files.filter(f -> f.toString().endsWith(".class")).sorted(Comparator.comparing(Path::toString))::iterator) {
                String name = root.relativize(file).toString().replace(java.io.File.separatorChar, '.').replace('/', '.');
                name = name.substring(0, name.length() - ".class".length());
                if (!name.startsWith("com.jwebmp.plugins.bootstrap.") || name.contains("$")) {
                    continue;
                }
                try {
                    Class<?> type = Class.forName(name, false, BootstrapPageConfigurator.class.getClassLoader());
                    if (type.isEnum() && IBSComponentOptions.class.isAssignableFrom(type)) {
                        found.add((Class<? extends Enum<?>>) type);
                    }
                } catch (ClassNotFoundException | LinkageError ignored) {
                    // not loadable on its own: not a css option enum
                }
            }
        }
        return found;
    }

    @Test
    @DisplayName("One element per css class option constant, built with addClass")
    void classOptions() throws Exception {
        Page<?> page = new Page<>();
        int count = 0;
        for (Class<? extends Enum<?>> type : classEnums()) {
            for (Enum<?> constant : type.getEnumConstants()) {
                DivSimple<?> element = new DivSimple<>();
                element.addAttribute("data-option", type.getSimpleName() + "." + constant.name());
                element.addClass((IBSComponentOptions) constant);
                page.getBody().add(element);
                count++;
            }
        }
        assertTrue(count > 500, "the option enums look truncated: " + count);
        BrowserPages.write("bootstrap-class-options", page);
    }

    @Test
    @DisplayName("Collapse controllers wired with BSCollapse.link: a link, a button and any component")
    void collapse() {
        Page<?> page = new Page<>();
        Link<?> link = new Link<>("#", "", "Link controller");
        link.setID("link-ctl");
        DivSimple<?> linkTarget = new DivSimple<>();
        linkTarget.setID("link-target");
        linkTarget.setText("link content");
        BSCollapse.link(link, linkTarget, true);

        Button<?, ?, ?, ?, ?> button = new Button<>("Button controller");
        button.setID("button-ctl");
        DivSimple<?> buttonTarget = new DivSimple<>();
        buttonTarget.setID("button-target");
        buttonTarget.setText("button content");
        BSCollapse.link(button, buttonTarget, true);

        DivSimple<?> any = new DivSimple<>();
        any.setID("any-ctl");
        any.setText("Any controller");
        DivSimple<?> anyTarget = new DivSimple<>();
        anyTarget.setID("any-target");
        anyTarget.setText("any content");
        BSCollapse.link((IComponentHierarchyBase<?, ?>) any, anyTarget, false);

        page.getBody().add(link).add(linkTarget).add(button).add(buttonTarget).add(any).add(anyTarget);
        BrowserPages.write("bootstrap-collapse", page);
    }

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    @DisplayName("Legacy data-api drop down toggle and a toggle button")
    void toggles() {
        Page<?> page = new Page<>();
        List menu = new List();
        menu.setID("dd-menu");
        menu.add(new ListItem<>("Edit"));
        menu.add(new ListItem<>("Copy"));
        BSDropDownToggle toggle = new BSDropDownToggle(new BSDropDownToggleTitleButton("Actions"), menu);
        toggle.setID("dd");
        ((IComponentHierarchyBase) toggle.getTitle()).asBase().setID("dd-button");
        toggle.add(menu);
        BSButton<?> pressed = new BSButton<>("Pressable");
        pressed.setID("toggle-btn");
        pressed.setToggle(true);
        BSButton<?> plain = new BSButton<>("Plain");
        plain.setID("plain-btn");
        BSButton<?> untoggled = new BSButton<>("Untoggled");
        untoggled.setID("untoggled-btn");
        untoggled.setToggle(true);
        untoggled.setToggle(false);
        page.getBody().add(toggle).add(pressed).add(plain).add(untoggled);
        BrowserPages.write("bootstrap-toggles", page);
    }

    @Test
    @DisplayName("jQuery driven Features: collapse show / hide / toggle and toast show / hide, with the auto hide options")
    @SuppressWarnings({"rawtypes", "unchecked"})
    void features() {
        Page<?> page = new Page<>();
        String[][] collapses = {{"fc-show", "hidden"}, {"fc-hide", "shown"}, {"fc-toggle-open", "hidden"}, {"fc-toggle-close", "shown"}, {"fc-untouched", "hidden"}};
        for (String[] c : collapses) {
            DivSimple<?> d = new DivSimple<>();
            d.setID(c[0]);
            d.setText(c[0]);
            d.addClass("collapse");
            if (c[1].equals("shown")) {
                d.addClass("show");
            }
            switch (c[0]) {
                case "fc-show" -> d.addFeature(new BSCollapseShowFeature(d));
                case "fc-hide" -> d.addFeature(new BSCollapseHideFeature(d));
                case "fc-toggle-open", "fc-toggle-close" -> d.addFeature(new BSCollapseToggleFeature(d));
                default -> {
                }
            }
            page.getBody().add(d);
        }
        // sticky: autohide off, must stay; auto: autohide on with a short delay, must hide itself; idle: never shown; closing: shown at start, hidden by feature
        String[] toasts = {"t-sticky", "t-auto", "t-idle", "t-closing"};
        for (String id : toasts) {
            BSToast<?> toast = new BSToast<>();
            toast.setID(id);
            toast.setToastHeader(new BSToastHeader<>().setText("Header " + id));
            toast.setToastBody(new BSToastBody<>().setText("Body " + id));
            switch (id) {
                case "t-sticky" -> {
                    toast.setAutoHide(false);
                    toast.addFeature(new BSToastShowFeature(toast));
                }
                case "t-auto" -> {
                    toast.setAutoHide(true).setShowDelay(400);
                    toast.addFeature(new BSToastShowFeature(toast));
                }
                case "t-closing" -> {
                    toast.setAutoHide(false);
                    toast.addClass("show");
                    toast.addFeature(new BSToastHideFeature(toast));
                }
                default -> {
                }
            }
            page.getBody().add(toast);
        }
        BrowserPages.write("bootstrap-features", page);
    }

}
