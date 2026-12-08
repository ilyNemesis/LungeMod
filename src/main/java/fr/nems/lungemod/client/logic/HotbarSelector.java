package fr.nems.lungemod.client.logic;

public final class HotbarSelector {
    private static final int HOTBAR_SIZE = 9;

    private HotbarSelector() {
    }

    public static int selectSpear(int[] lungeLevels) {
        if (lungeLevels.length != HOTBAR_SIZE) {
            throw new IllegalArgumentException("lungeLevels must contain exactly nine entries");
        }

        int selectedSlot = -1;
        int highestLevel = 0;
        for (int slot = 0; slot < HOTBAR_SIZE; slot++) {
            if (lungeLevels[slot] > highestLevel) {
                highestLevel = lungeLevels[slot];
                selectedSlot = slot;
            }
        }
        return selectedSlot;
    }
}
