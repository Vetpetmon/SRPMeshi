# Scape and Meshi
Dungeon Meshi, but for SRP. Sorry, Loneguy, we're making meals out of the parasites, it's canon and you cannot stop us.

Made by official SRP developers & artists.

> There's so many cursed foodstuff possibilities with SRP... It only makes sense that there's a separate mod that updates rapidly compared to the main mod.
> That way, we don't have to wait for SRP to update to see our stuff in action.
> Thus, I propose making energy drinks out of Yelloweye acid.   -モドローム, 2025

## Developers
- Main dev: Modoromu (モドローム) of SRP
- Placeholder artist: Modoromu (モドローム) of SRP
- Main artist: Bilebirda of SRP

## Bug Reporting

For reporting errors, please don't use Discord. Use GitHub Issues instead, and post logs and crashlogs through [mclo.gs](https://mclo.gs/).

## Contributing

Please read the [License](https://github.com/Vetpetmon/SRPMeshi/blob/main/LICENSE.txt) before contributing. Fork this repository, make your edits, explain your changes, and create a PR to [Vetpetmon/SRPMeshi](https://github.com/Vetpetmon/SRPMeshi). Only Modoromu may edit the License. Git will automatically handle technical credits.

*Modoromu will add credits to the [License](https://github.com/Vetpetmon/SRPMeshi/blob/main/LICENSE.txt) promptly after the merge. If you wish to not be credited, please inform the main dev (Modoromu) in the description of your PR. You will be anonymized upon request.*

**If you do not follow the instructions to fork and send a PR to the root repository, your contributions will not be accepted due to inability to grant technical credits. Internal (SRP team) contributions are excluded from this requirement & are permitted to contribute directly.**

## Mod Integrations & Interactions
<table class="tg"><thead>
  <tr>
    <th class="tg-0pky">Mod</th>
    <th class="tg-0pky">Feature</th>
    <th class="tg-0pky">Status</th>
  </tr></thead>
<tbody>
  <tr>
    <td class="tg-0pky" rowspan="2">Terrafirmacraft/Terrafirmagreg</td>
    <td class="tg-0pky">Nutrition stats</td>
    <td class="tg-0pky">Done, in balancing stage</td>
  </tr>
  <tr>
    <td class="tg-0pky">Firepit/Charcoal Forge recipes</td>
    <td class="tg-0pky">Done</td>
  </tr>
  <tr>
    <td class="tg-0pky" rowspan="3">Scape and Run: Parasites</td>
    <td class="tg-0pky">Loot drops (native)</td>
    <td class="tg-0pky">As of 1.10.x</td>
  </tr>
  <tr>
    <td class="tg-0pky">Loot drops (1.9 support)</td>
    <td class="tg-0pky">Out of scope</td>
  </tr>
  <tr>
    <td class="tg-0pky">TFC nutrient data</td>
    <td class="tg-0pky">As of 1.10.x</td>
  </tr>
  <tr>
    <td class="tg-0pky" rowspan="2">Scape and Run: Parasites Extra</td>
    <td class="tg-0pky">Food Items</td>
    <td class="tg-0pky">Planned</td>
  </tr>
  <tr>
    <td class="tg-0pky">Loot drops (native)</td>
    <td class="tg-0pky">Planned</td>
  </tr>
  <tr>
    <td class="tg-0pky" rowspan="2">Deep Sea Danger</td>
    <td class="tg-0pky">Food Items</td>
    <td class="tg-0pky">Planned</td>
  </tr>
  <tr>
    <td class="tg-0pky">Loot drops (native)</td>
    <td class="tg-0pky">Planned</td>
  </tr>
  <tr>
    <td class="tg-0lax">Scape and Run Holiday</td>
    <td class="tg-0lax">Food Items</td>
    <td class="tg-0lax">Planned</td>
  </tr>
  <tr>
    <td class="tg-0lax">How Do I Prove It?</td>
    <td class="tg-0lax">No</td>
    <td class="tg-0lax">Never</td>
  </tr>
  <tr>
    <td class="tg-0pky" rowspan="2">Farmer's Delight</td>
    <td class="tg-0pky">Recipes</td>
    <td class="tg-0pky">In Progress</td>
  </tr>
</tbody></table>

## Building (For Developers)

SRP Meshi does not come bundled with IDE run tasks, they will have to be added yourself.

In your IDE, run `setupDecompWorkspace`, wait until the provided Gradle Wrapper finishes the task before proceeding.

- To build the jar, run `build` through a Gradle task.
- To test the jar, run `runClient` and ensure server compatibility by running `runServer`.
- **Never** declare a version as complete without running `runServer` prior to release.

Notice for mod compatibility testing: Due to the nature of some mods, they cannot be tested in a debug (decomp, deobfuscated) environment; they will crash outright. Instead, use Curseforge or Prism instances to test the compatibility or integration modules.



# Changelog:


## 2.3.2
- Added Spanish locales (b-919)

## 2.3.1 
- Updated zh_cn.lang (PLuMa nocTis)

## 2.3 - Thank you for 100K downloads!
At Bilebirda's request...
- "Grilled Hijacked Growth" → "Broiled Hijacked Parts"
- Broiled Hijacked Parts moved from main module to FDL module
- Grilled Hijacked Growth moved from FDL module to main module

FDL module:
- Added hunting drop rewards for:
  - Dispatchers
  - Beckons
  - Dispatcher Tendrils
  - Biomass (From any source, including Beckons and Summoners)
- Buffed Assimilated Squid hunting drop rates
- Buffed Primitive Devourer hunting drop rates
- Added Biomass from Biomass... What?
  - Not edible by itself.
  - Biomass can be used in an alternative recipe for Summoner Jelly, in place of slimeballs.
  - It can be cut for 1 slimeball at a cutting board
  - Can also be obtained by cutting the Biomass Block itself for 4 Biomass
  - Chance to obtain from cutting Beckon/Dispatcher loot
- Bulk-cooking for Summoner Jelly

Backend: 
- Now compiled against S&R:P 1.10.7
- Now compiled against FDL 1.1.3-fix1

## 2.2
Bilebirda _cooks_ with these textures!

- Updated Beckon Tofu texture
- New items:
  - Assimilated Pumpkin Slice (FDL-exclusive)
  - Assimilated Pumpkin Stew (FDL-exclusive)
  - Beckon Stew (FDL-exclusive)
  - Buglin Stew (FDL-exclusive)
  - Broiled Hijacked Growth (FDL-exclusive)
  - Grilled Hijacked Growth
  - Fried Fishlin
  - Rupter Gland
- FDL module now has recipes for base-Meshi items:
  - Rupter Ramen
  - Rotdog
  - Ground Tendons
  - Summoner Jelly
  - Beckon Tofu
- FDL module now uses Beckon Tofu as an alternative to Vilebeef in recipes
  - These recipes also grant additional EXP to the chef
  - Good once assimilateds and ferals become rarer

## 2.1
- Added ru_ru_lang (MrKoteo)
- Buffed Membrane Bread and Devourer Sushi
- Fixed Devourer Calamari and Vilebeef not being wolf foods (idk why you'd give them anything from SRP:M in the first place but thats just me)

## 2.0
- Added Farmer's Delight integration (Hunting w/ knife only for now)

## 1.8

- Added Beckon Tofu


## 1.7
A large amount of balancing changes based on user feedback and Parafirmagreg SMP observations

- Many non-protein food values were bumped up (Terrafirmacraft integration)
- Raw meats rot faster (Terrafirmacraft integration)
- Living armor set now craftable
- Effect duration can now be multiplied via config option
- Added Firepit (Heat) recipes for items (Terrafirmacraft integration)

## 1.6
I regret to inform you that beckons are vegetarian-friendly.

- Added Raw Buglin (ID: raw_buglin) (Requires SRP config modifications)
- New textures by Bilebirda
- Roasted Buglin is now made by smelting Raw Buglin
- Added configs
- Configs are accessible in-game
- Effects can now be toggled, see independent toggles below
- Positive effects can be toggled
- Negative effects can be toggled
- AlwaysEdible can be toggled
- Terrafirmacraft integration
- Terrafirmacraft integration can be disabled in favor of CraftTweaker scripting

## 1.5
- Added Devourer Calamari (ID: srpmeshi:devourercala)
- Added Devourer Sushi

Don't worry if the new food items are currently unobtainable, official integration is on the way.
For pack makers, you can add Raw Vilebeef (ID: vilebeefr) and Devourer Calamari to the loot tables.


## 1.4
- Added Rotdog
- Added Vilebeef (ID: vilebeefr)
- Added Vilesteak 

## 1.3
- Fixed recipe for the Core Kebab
- Added Beckon Chicharrón
- Added zh_cn.lang (PLuMa nocTis)

## 1.2
- Made cooked & raw ground tendons wolf food
- Added membrane bread
- Added tendon sandwich & membrane bread alt
- Added summoner jelly sandwich & membrane bread alt
- Added core kebab
