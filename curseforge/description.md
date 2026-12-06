# 3DGrowing

Farmland is never enough, and even clearing out an entire maximum-size map doesn't feel like it's enough to fill your warehouses. So let's build vertical farms by planting crops on top of other crops. It's simple: you can stack crops on top of existing crops on farmland.
Let's build a maximum-efficiency farm!

- **You can walk on top of crops.** The collision boxes of the crops follow their selection outlines and adapt to shape changes as they grow.
- **Grow an entire pillar of crops from a single piece of farmland.** Vanilla-compatible crops utilize the light and soil conditions at the base of the pillar.
- **Fertilize layer by layer.** Bone meal targets the crop you click on.
- **Breaking one layer causes the crops above it to drop down together.** Crops located below the severed layer remain in place.

## Compatibility

3DGrowing recognizes vanilla crop classes and blocks within the `minecraft:crops` tag on supported farmland. Using datapacks, you can adjust whether crops can be stacked using the `threedgrowing:stackable` and `threedgrowing:non_stackable` block tags. Mods with custom planting or growth logic may require additional compatibility support.

## Installation

Requires **Minecraft 1.21.1** and **NeoForge 21.1.265 (or a later version in the 21.1 series)**. Place the JAR file in your `mods` folder. For multiplayer, install it on both the server and each client. There are no additional mod dependencies.
