# Instant Redstone — Minecraft Java 26.2 / Fabric

Removes the scheduled wait from vanilla redstone repeaters, comparators and redstone torches. It does not edit block states, repeater delay settings, inventories, coordinates, or the world save. Existing mechanisms do not need to be rebuilt.

## Safety and performance

- Only scheduled ticks belonging to redstone blocks, repeaters and comparators are moved to the current world tick.
- Minecraft's vanilla per-tick block-tick processing limit is unchanged; the mod does not add an unbounded same-tick loop.
- Huge circuits can still cause severe lag or long freezes while their queued updates are processed.
- No mod can guarantee that an overloaded world will never crash. Back up the world before testing.
- Button/pressure-plate hold times and observer pulse lengths are left unchanged.

Requires Minecraft 26.2, Fabric Loader 0.20.1+, and Java 25. No extra API mod is required.
