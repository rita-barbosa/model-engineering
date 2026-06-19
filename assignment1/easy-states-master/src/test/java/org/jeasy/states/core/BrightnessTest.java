package org.jeasy.states.core;

import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.samples.lightswitch.Brightness;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.assertThat;

public class BrightnessTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void handleEventShouldPrintEventDetailsAndBrightness() {
        // Given
        Brightness brightnessHandler = new Brightness("HIGH");
        AbstractEvent event = new TestEvent("SwitchOn");

        // When
        brightnessHandler.handleEvent(event);

        // Then
        String output = outContent.toString();

        assertThat(output)
                .contains("Notified about event 'SwitchOn' triggered at")
                .contains("Light brightness set to: HIGH");
    }

    // --- Helper test event ---
    private static class TestEvent extends AbstractEvent {
        private final String name;

        TestEvent(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }
    }
}
