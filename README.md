# LungeMod

Client-only Fabric mod for Minecraft 1.21.11.

## Current behavior

- Default key: **Left Control** (rebindable in Minecraft Controls → LungeMod).
- One press requests one Lunge.
- The request remains buffered for 3 ticks if the attack cooldown is not ready yet.
- The currently selected hotbar slot is used as the attribute carrier.
- The mod selects the highest-level Lunge spear found in the hotbar, attacks through Minecraft's vanilla `startAttack` path, then restores the carrier slot in the same client tick.
- Spears outside the hotbar are intentionally ignored.
- No action is performed while a screen is open or the player is using an item.

If the selected slot already contains the only eligible Lunge spear, no attribute swap can be performed.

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
5. Confirm that one Lunge occurs and the original slot remains selected.
6. Press slightly before full recharge and confirm that the buffered Lunge occurs within 3 ticks.
7. Verify that opening a screen or using food prevents activation.

Automated hotbar switching may be prohibited by multiplayer server rules or anti-cheat systems.
