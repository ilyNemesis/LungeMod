package fr.nems.lungemod.client.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HotbarSelectorTest {
    @Test
    void selects_the_highest_lunge_level_even_when_it_is_already_selected() {
        int[] lungeLevels = {0, 1, 3, 0, 2, 0, 0, 0, 0};

        int selected = HotbarSelector.selectSpear(lungeLevels);

        assertEquals(2, selected);
    }
}
