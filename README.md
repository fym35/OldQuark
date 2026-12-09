# Old Quark

Port of most Quark 1.16.5 features that were removed in later versions to 1.21.1

Mostly intended for porting existing 1.16.5 worlds to 1.21.1 (see Porting world section)

# Changes

Marble and Slate generate normally in the Overworld as they used to

Biotite generates in the End as an ore, it is no longer a renewable on the main island

Blossom Trees exist, but they no longer generate in the Overworld, their Saplings can be crafted instead

Brimstone newly generates as patches in the Nether, not as an Overworld cave biome

Glowshroom biomes no longer generate, but glowshrooms and glowcelium can be crafted

## Does not include

- Quilted Wool
- Stained Planks

Intentionally not included, <a href="https://modrinth.com/mod/quark-quilts-n-stains"> use this mod instead </a>

- Weather detector 
- Dyed Item Frames
- Turf

Other mods that do the same thing (and do it better) exist, i recommend these <br>
<a href="https://www.curseforge.com/minecraft/mc-mods/weather-detector"> Weather Detector </a> <br>
<a href="https://modrinth.com/mod/fast-item-frames"> Fast Item Frames </a> <br>
<a href="https://modrinth.com/mod/O31gq87z"> Turf </a> (use my <a href="https://github.com/fym35/Turf-1.21.1">1.21.1 port</a>)

- Deepslate

No need, it was a backport in 1.16.5 and the same exact blocks with the exact same textures are now in Vanilla

- Candles

A vanilla feature from 1.18.2-on, no need to include it

- Glowshroom biome
- Elder prismarine biome

As described above

- Lush biome
- Overgrown biome
- Underground clay
- Spider nest biome
- Sandstone biome
- Spider nest biome
- Cave roots
- Speleothems

Otherwise, everything else from 1.16.5 is included

# Porting world with RemapIDs

There is a RemapIDs mapping available that maps Old Quark and a bunch of other mods with Quark-adjacent features that are not included in Old Quark, (which includes:
 - Old Quark
 - Quark QS
 - Weather Detector
 - Turf
 - Vertical Slabs Compat ) <br>
 
to Quark's namespace, it also maps Minecraft features that were previously backported by Quark, but are now in Vanilla (e.g.: Deepslate) <br>
It also remaps some Quark features whose IDs were changed between the versions

This is in the project's Releases

That effectively ports the entire world as long as RemapIDs is loaded with the mapping

<details>
<summary>How to use the premade mapping (Port your world)</summary>

 1. Install the following mods
     - Quark
     - Old Quark
     - Quark QS
     - Weather Detector
     - Owl's Simple Speleothems
     - Fast Item Frames
     - Vertical Slabs Compat
     - Turf
     - RemapIDs
 2. Download old_quark_mappings.json from Old Quark's Releases
 3. Put old_quark_mappings.json into [YOUR .minecraft FOLDER]/config/remapids/remaps/
 4. Done
</details>

# Licensing

Everything in the repo itself inherits Quark's CC BY-NC-SA 3.0 license, as per the LICENSE file

The RemapIDs mapping released in releases in Public Domain as <a href="https://creativecommons.org/publicdomain/zero/1.0/deed.en"> defined by Creative Commons CC0 </a>

# Credits

<a href="https://github.com/VazkiiMods/Quark"> Quark </a>, obviously

# Note

This project originally started development for 1.20.1, but has changed course to 1.21.1 throughout development <br>
Unfortunately, this means only 1.21.1 ended up being supported in the final released version and remains that way
