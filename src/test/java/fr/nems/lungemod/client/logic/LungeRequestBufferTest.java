package fr.nems.lungemod.client.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LungeRequestBufferTest {
    @Test
    void fires_when_cooldown_becomes_ready_within_three_ticks() {
        LungeRequestBuffer buffer = new LungeRequestBuffer(3);

        buffer.request();

        assertFalse(buffer.tick(false)); // Input tick.
        assertFalse(buffer.tick(false)); // First subsequent tick.
        assertFalse(buffer.tick(false)); // Second subsequent tick.
        assertTrue(buffer.tick(true));   // Third subsequent tick.
        assertFalse(buffer.tick(true));
    }

    @Test
    void preserves_each_queued_key_press_as_a_separate_request() {
        LungeRequestBuffer buffer = new LungeRequestBuffer(3);

        buffer.request();
        buffer.request();

        assertTrue(buffer.tick(true));
        assertTrue(buffer.tick(true));
        assertFalse(buffer.tick(true));
    }
}
