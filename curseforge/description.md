# 3DGrowing

Plant crops on top of other crops to build a vertical farm. Start with a crop on farmland, then use a seed or plantable crop item on the top of that crop to add another tier.

- **Walk on your crops.** Their collision follows the selection outline, including changes in shape as they grow.
- **Grow a whole column from one patch of farmland.** Vanilla-style crops use the light and soil conditions at the base of the column.
- **Fertilize one tier at a time.** Bone meal targets the crop you click.
- **Break a tier to bring down the crops above it.** Crops below the cut stay in place.

## Compatibility

3DGrowing recognizes vanilla crop classes and blocks in the `minecraft:crops` tag on supported farmland. Datapacks can adjust crop support with the `threedgrowing:stackable` and `threedgrowing:non_stackable` block tags. Mods with custom planting or growth logic may need additional compatibility.

## Installation

Requires **Minecraft 1.21.1** and **NeoForge 21.1.265 or newer in the 21.1 series**. Place the JAR in your `mods` folder. For multiplayer, install it on the server and each client. There are no additional mod dependencies.

## 日本語

耕地で育つ作物の上に、さらに作物を植えられます。選択枠と同じ形の当たり判定があり、作物の上に乗れます。骨粉は狙った段に効き、その段を壊すと上に連なる作物も落ちます。
