<!--suppress HtmlDeprecatedTag, XmlDeprecatedElement -->
<center><img alt="mod icon" src="https://raw.githubusercontent.com/NuttiesNuts/shield-surfing/refs/heads/master/.github/img/surfing.png" height=50% width="50%"/></center>

<center>
<i>Ever wanted to shield surf?</i>
</center>

---

This mod allows the user to perform shield surfing like seen in The Legend of Zelda: BOTW.
- Perform tricks & spins
- Different kinds of shields some with special abilities
- Surf with your buddies in style

Alongside surfing, you can harness the power of magic to enchant your shields with the **Frost Surfer** enchantment!

---

Blocks can be added to the respective surface tag in `data/shield_surfing/tags/block` respectively:
- `surf_snow.json`
- `surf_sand.json`
- `surf_grass.json`
- `surf_ice.json`

This mod is **very** customizable, pretty much every value can be tweaked in the configs:

**Client**:
`config/shield_surfing-client.toml`
**Server**:
`config/shield_surfing-synced.toml`

## Controls

To start surfing grab a shield, **equip it in the offhand** and press the Start Surfing key (default: `C`)

| Key          | Action                  |
|--------------|-------------------------|
| C            | Start surfing           |
| Forward      | Push off (at low speed) |
| Back         | Brake                   |
| Left / Right | Turn                    |
| Sneak        | Tuck (faster, turns less) |
| Jump         | Jump                    |

## Custom Surfing Items

Let's set up surfing for a custom shield `modid:example_shield`
> [!NOTE]
> This guide assumes you already have a custom shield item with respective models.

- Duplicate your model file and add `_surfing` at the end. `example_shield_surfing.json` must be in the same folder as the normal `example_shield.json` model
- Create a new client item JSON in `assets/modid/items` with the item name and `_surfing` at the end

`assets/modid/items/example_shield_surfing.json`
```JSON 
{
	"model": {
		"type": "minecraft:model",
		"model": "modid:item/example_shield_surfing"
	}
}
```
- Move, rotate or edit the surfing model completely (e.g. using BlockBench)
- Add your item to the `#c:shields` tag. If your item is not a shield, but you still want to make it surfable, then add it directly to the `#shield_surfing:surfable_items` tag

---

A huge special thanks to [LIUKRAST](https://modrinth.com/user/LIUKRAST) for making the **Carver: Skis** mod which this mod is based on! Amazing mod developer.

[![skibidi](https://raw.githubusercontent.com/ModFest/art/refs/heads/v2/badge/svg/sidequest/cozy.svg)](https://modfest.net/sidequest)
