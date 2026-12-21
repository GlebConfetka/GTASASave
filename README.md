# Instant Redstone — Minecraft Java 26.2 / Fabric

This mod removes the scheduled wait from vanilla redstone repeaters, comparators and redstone torches. It does not edit block states, repeater delay settings, inventories, coordinates, or the world save. Existing mechanisms do not need to be rebuilt.

## Safety and performance

- The mod only changes the due time of scheduled redstone block ticks.
- It does **not** raise Minecraft's vanilla per-tick block-tick processing limit or run an unbounded same-tick loop.
- Large circuits can still cause severe lag or long freezes while their queued updates are processed. This is expected for very large redstone builds.
- No mod can guarantee that a heavily overloaded world will never crash. Make a backup before testing.
- Buttons, pressure-plate hold times, observer pulse length, and non-redstone game ticks are intentionally left unchanged.

Requires Minecraft 26.2, Fabric Loader 0.20.1+, Fabric API 0.161.2+26.2, and Java 25.
