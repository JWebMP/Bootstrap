package com.jwebmp.plugins.bootstrap.timepicker;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

@NgComponent("timepickertest")
public class BSTimePickerTest extends BSTimePicker<BSTimePickerTest> {
    @Override
    protected void init() {
        //	bind("time");
        super.init();
    }

    @Test
    public void testPicker() {
        BSTimePicker<?> picker = new BSTimePicker<>();
        picker.setMeridian(true);
        picker.setSpinners(true);
        String html = picker.toString(0);

        assertTrue(html.startsWith("<ngb-timepicker"), html);
        assertContains(html, "[meridian]=\"true\"", "spinners=\"true\"");
        assertNotContains(html, "[seconds]", "[hourStep]", "[minuteStep]", "[readonlyInputs]");
    }

    @Test
    public void testPlainPickerHasNoOptions() {
        assertEquals("<ngb-timepicker></ngb-timepicker>", new BSTimePicker<>().toString(0));
    }

    @Test
    public void testStepsSecondsAndReadonly() {
        BSTimePicker<?> picker = new BSTimePicker<>();
        picker.setHourStep(2).setMinuteStep(15).setSecondStep(10).setSeconds(true).setReadonlyInputs(true).setMeridian(false);
        String html = picker.toString(0);
        assertContains(html, "[hourStep]=\"2\"", "[minuteStep]=\"15\"", "secondStep=\"10\"", "[seconds]=\"true\"", "[readonlyInputs]=\"true\"", "[meridian]=\"false\"");
    }
}
