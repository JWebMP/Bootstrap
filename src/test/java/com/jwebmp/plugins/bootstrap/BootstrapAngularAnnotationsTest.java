package com.jwebmp.plugins.bootstrap;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.plugins.bootstrap.accordion.BSAccordion;
import com.jwebmp.plugins.bootstrap.alerts.BSAlert;
import com.jwebmp.plugins.bootstrap.alerts.BSAlerts;
import com.jwebmp.plugins.bootstrap.carousel.BSCarousel;
import com.jwebmp.plugins.bootstrap.datepicker.BSDatePicker;
import com.jwebmp.plugins.bootstrap.dropdown.BSDropDown;
import com.jwebmp.plugins.bootstrap.navs.BSNavs;
import com.jwebmp.plugins.bootstrap.popovers.BSPopOver;
import com.jwebmp.plugins.bootstrap.progressbar.BSProgressBar;
import com.jwebmp.plugins.bootstrap.timepicker.BSTimePicker;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies the Angular imports emitted for the ng-bootstrap backed components.
 */
class BootstrapAngularAnnotationsTest {

    private static Set<String> referencedSymbols(Class<?> type) {
        return Arrays.stream(type.getAnnotationsByType(NgImportReference.class))
                .flatMap(r -> Arrays.stream(r.value().split(",")))
                .map(String::trim)
                .collect(Collectors.toSet());
    }

    private static Set<String> importedModules(Class<?> type) {
        return Arrays.stream(type.getAnnotationsByType(NgImportModule.class))
                .map(NgImportModule::value)
                .collect(Collectors.toSet());
    }

    @Test
    void ngBootstrapComponentsImportFromNgBootstrap() {
        for (Class<?> type : new Class<?>[] {
            BSAccordion.class, BSAlert.class, BSAlerts.class, BSCarousel.class, BSDatePicker.class, BSDropDown.class,
            BSNavs.class, BSPopOver.class, BSProgressBar.class, BSTimePicker.class
        }) {
            NgImportReference[] refs = type.getAnnotationsByType(NgImportReference.class);
            assertTrue(refs.length > 0, type + " must declare an import reference");
            assertTrue(
                    Arrays.stream(refs).anyMatch(r -> "@ng-bootstrap/ng-bootstrap".equals(r.reference())),
                    type + " must import from @ng-bootstrap/ng-bootstrap");
        }
    }

    @Test
    void everyImportedModuleIsAlsoImportedAsASymbol() {
        for (Class<?> type : new Class<?>[] {
            BSAccordion.class, BSAlert.class, BSAlerts.class, BSCarousel.class, BSDatePicker.class, BSDropDown.class,
            BSNavs.class, BSPopOver.class, BSProgressBar.class, BSTimePicker.class
        }) {
            Set<String> symbols = referencedSymbols(type);
            for (String module : importedModules(type)) {
                assertTrue(
                        symbols.contains(module),
                        type.getSimpleName() + " imports module " + module + " but only references " + symbols);
            }
        }
    }

    @Test
    void specificComponentsDeclareTheirNgbModule() {
        assertEquals(Set.of("NgbProgressbar"), importedModules(BSProgressBar.class));
        assertEquals(Set.of("NgbTimepicker"), importedModules(BSTimePicker.class));
        assertEquals(Set.of("NgbPopover"), importedModules(BSPopOver.class));
        assertEquals(Set.of("NgbNav"), importedModules(BSNavs.class));
        assertEquals(Set.of("NgbAlert"), importedModules(BSAlert.class));
        assertTrue(importedModules(BSDropDown.class).containsAll(Set.of("NgbDropdown", "NgbDropdownToggle")));
        assertTrue(importedModules(BSCarousel.class).containsAll(Set.of("NgbCarousel", "NgbSlide")));
    }

    @Test
    void unrelatedClassDeclaresNoImports() {
        assertEquals(0, BootstrapPageConfigurator.class.getAnnotationsByType(NgImportReference.class).length);
        assertEquals(0, BootstrapPageConfigurator.class.getAnnotationsByType(NgImportModule.class).length);
    }
}
