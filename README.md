# LungeMod

Client-only Fabric mod for Minecraft 1.21.11.

## Current behavior

- Default key: **Left Control** (rebindable in Minecraft Controls → LungeMod).
- One press requests one Lunge.
- The request remains buffered for 3 ticks if the attack cooldown is not ready yet.
- The mod selects the highest-level Lunge spear found in the hotbar, moves to its slot, synchronizes that slot, then attacks through Minecraft's vanilla `startAttack` path.
- The spear slot remains selected after the attack; the previous slot is not restored.
- Spears outside the hotbar are intentionally ignored.
- No action is performed while a screen is open or the player is using an item.

If the selected slot already contains the best eligible Lunge spear, the mod attacks without changing slots.

## Build

```bash
./gradlew.bat test build
```

The remapped mod JAR is generated in `build/libs/`.

## Manual test checklist

1. Put a Lunge-enchanted spear in the hotbar.
2. Select another hotbar item.
3. Wait for the attack indicator to recharge.
4. Press Left Control once.
5. Confirm that the spear slot becomes selected, one Lunge occurs, and the spear remains selected.
6. Press slightly before full recharge and confirm that the buffered Lunge occurs within 3 ticks.
7. Verify that opening a screen or using food prevents activation.

Automated hotbar switching may be prohibited by multiplayer server rules or anti-cheat systems.
