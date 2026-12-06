package fr.nems.lungemod.client.logic;

import java.util.ArrayDeque;
import java.util.Deque;

public final class LungeRequestBuffer {
    private final int lifetimeTicks;
    private final Deque<Integer> pendingRequests = new ArrayDeque<>();

    public LungeRequestBuffer(int lifetimeTicks) {
        if (lifetimeTicks < 1) {
            throw new IllegalArgumentException("lifetimeTicks must be positive");
        }
        this.lifetimeTicks = lifetimeTicks;
    }

    public void request() {
        pendingRequests.addLast(lifetimeTicks + 1);
    }

    public boolean tick(boolean ready) {
        boolean shouldFire = ready && !pendingRequests.isEmpty();
        if (shouldFire) {
            pendingRequests.removeFirst();
        }

        int requestsToAge = pendingRequests.size();
        for (int index = 0; index < requestsToAge; index++) {
            int remainingTicks = pendingRequests.removeFirst() - 1;
            if (remainingTicks > 0) {
                pendingRequests.addLast(remainingTicks);
            }
        }

        return shouldFire;
    }
}
