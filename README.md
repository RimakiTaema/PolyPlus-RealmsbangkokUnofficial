# RealmsBangkok PolyPlus Companion (Unofficial)

An unofficial [PolyPlus](https://github.com/Polyfrost/PolyPlus) fork intended to run alongside the [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial).

In the paired setup, the custom OneClient fork owns the title screen and the fixed RealmsBangkok server connection. This PolyPlus fork supplies companion features and deliberately leaves title-screen replacement to OneClient. It does not currently implement a RealmsBangkok cosmetics API or news source.

**UNOFFICIAL — PLEASE USE WITH CAUTION.**

## Project goals

- Coexist with the RealmsBangkok OneClient menu without replacing or duplicating it.
- Retain PolyPlus companion functionality that does not conflict with the dedicated menu.
- Keep Wardrobe conditional and disabled until a compatible, working RealmsBangkok cosmetics API is integrated.
- Do not show Polyfrost blog posts as RealmsBangkok news or invent server announcements or cosmetics.

## Server

- **Server:** RealmsBangkok
- **Address:** `play.realmsbangkok.com`

The dedicated connection button is provided by the RealmsBangkok OneClient fork and is fixed to this address. PolyPlus does not add another server button or server selector.

## Compatibility

This repository is a **PolyPlus fork**, not a fork of the OneClient launcher or client.

PolyPlus is a companion mod for OneClient and adds OneClient's online features to Minecraft. This fork is designed to work best with the [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial). The two customized forks are intended to be used together.

- **Recommended environment:** RealmsBangkok custom OneClient fork + this RealmsBangkok PolyPlus fork.
- **Original mods:** Replace the original OneClient main menu mod and original PolyPlus mod with their corresponding RealmsBangkok forks. Do not install duplicate original and customized copies of either mod.
- **Standalone Minecraft:** Not guaranteed. PolyPlus depends on OneClient components and the dependencies listed below.
- When `realmsbangkokclient` is present, PolyPlus disables its own title-screen replacement and uses the RealmsBangkok Client's menu.

This fork is maintained separately from the upstream project. It is not an official Polyfrost build.

## Supported versions and dependencies

The recommended combined installation currently targets Minecraft 26.3 on Fabric, Java 25. Check both forks' release artifacts before using another game version.

For Minecraft 26.3, install one compatible copy of each required library:

- [Fabric Loader](https://fabricmc.net/) 0.19.5 or newer.
- Java 25 or newer.
- [OneConfig (Fork)](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial) latest.
- PolyCompose 3.1.5 or newer.
- [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin) 1.14.4 or newer.
- Fabric API 0.166.2+26.3, matching Minecraft 26.3.

These dependencies are shared with OneClient; do not install duplicate jars or remove required libraries.

## Paired behavior

### Menu and server connection

- The RealmsBangkok OneClient fork supplies branding and the single connection option for `play.realmsbangkok.com`.
- PolyPlus does not replace that title screen or add a competing menu.

### Wardrobe, cosmetics, and news

The required RealmsBangkok cosmetics API and RealmsBangkok news source are not currently implemented.

- Wardrobe remains in the companion mod and is shown disabled in PolyPlus pause controls. It cannot be opened, and its unavailable tooltip explains the API limitation.
- The PolyPlus cosmetics page shows an unavailable state in the paired setup rather than fetching or presenting unrelated Polyfrost cosmetics.
- The OneClient Cosmetics and News controls remain gray and disabled with explanatory tooltips.
- PolyPlus does not show Polyfrost blog posts as RealmsBangkok announcements.
- These features can only be enabled after their compatible RealmsBangkok API/data source is implemented and verified.

## Installation

1. Install the [OneClient launcher](https://github.com/Polyfrost/OneLauncher) and create a dedicated Minecraft instance for RealmsBangkok.
2. Check the release notes for both custom forks and confirm that their Minecraft version and loader requirements match.
3. Close Minecraft and the launcher before changing files.
4. Open the selected instance's `mods` folder and back it up.
5. Remove the original OneClient main menu mod and original PolyPlus mod, if present. Keep required libraries and dependencies.
6. Add the [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial) and this RealmsBangkok PolyPlus fork to the same `mods` folder.
7. Keep or install the required dependencies listed above, using versions compatible with the selected Minecraft version and loader.
8. Check that only one build of each mod is installed; do not keep the original and customized copies side by side.
9. Launch the dedicated instance through the launcher.

**Important:** These two RealmsBangkok forks are intended to work together: the custom OneClient fork provides the customized client menu and fixed server button, while this PolyPlus fork provides companion features. Do not install the original OneClient main menu mod or original PolyPlus alongside their customized replacements.

## Launching

1. Open OneClient.
2. Select the dedicated RealmsBangkok game instance.
3. Confirm that the RealmsBangkok PolyPlus fork and its required dependencies are installed.
4. Launch Minecraft.
5. Wait for the customized RealmsBangkok menu to load.
6. Select the RealmsBangkok connection option to connect to `play.realmsbangkok.com`.

If you want the general-purpose PolyPlus menu experience, use the upstream PolyPlus build with the upstream OneClient mod in a separate instance.

## Development

This repository is an independent fork of PolyPlus. Its paired integration defers the title screen to the RealmsBangkok OneClient fork and disables unsupported RealmsBangkok cosmetics/news functionality while preserving Wardrobe for a future compatible API.

**Upstream repository:** [Polyfrost/PolyPlus](https://github.com/Polyfrost/PolyPlus)

This fork may differ from upstream in functionality, supported versions, dependencies, and behavior. Consult the release notes and repository issues for fork-specific information.

## AI usage disclosure

**AI usage: 100%**

AI assistance was used throughout the development process, including code generation, implementation, modifications, debugging, troubleshooting, and documentation.

The project owner defines requirements, directs development, reviews changes, and manages the project. AI-generated contributions are not represented as exclusively human-written work.

## Credits and attribution

- [PolyPlus](https://github.com/Polyfrost/PolyPlus) — Upstream project and original companion-mod functionality.
- [Polyfrost](https://polyfrost.org/) — Original project ecosystem.
- [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial) — Recommended customized client environment for this fork.
- [OneClient](https://github.com/Polyfrost/OneClient) — Upstream project on which the custom client is based.
- [OneConfig](https://modrinth.com/mod/oneconfig) — Configuration framework.
- [Fabric](https://fabricmc.net/) — Mod loader.

This is an independent fork and is not an official Polyfrost or OneClient release. Original names, trademarks, and third-party components remain the property of their respective owners.

## Disclaimer

This project is an unofficial, independently maintained fork of PolyPlus. It is not an official Polyfrost release and is not affiliated with, sponsored by, endorsed by, or supported by Polyfrost.

The RealmsBangkok server is independently operated. This companion modification is independently developed for use with the custom client when connecting to that server. Its existence does not imply that the server officially develops, maintains, endorses, or supports this repository.

PolyPlus, OneClient, and their original components remain the property of their respective owners.

**UNOFFICIAL — USE WITH CAUTION.**

Install and use this modification at your own discretion.

## Server enforcement and ban policy

- RealmsBangkok server administrators and owners control server rules, moderation, and account enforcement.
- Using this modification does not exempt any player, including the client developer or maintainer, from server rules.
- The server owner or administration team may kick, restrict, suspend, or ban players under its server policies.
- Server bans and punishments are server-side decisions, not actions issued by this client modification.

**The developer and maintainer of this fork are not responsible for server-issued bans, punishments, account restrictions, or moderation decisions, including decisions affecting the developer or maintainer.**

For ban appeals, contact the RealmsBangkok server administration team. The client developer cannot guarantee or provide an unban.

## Support

- For issues specific to this fork, open an issue in this repository.
- For upstream PolyPlus issues, visit [Polyfrost/PolyPlus](https://github.com/Polyfrost/PolyPlus).
- For issues with the customized client, visit [OneClient-RealmsbangkokUnofficial](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial).
- For upstream OneClient issues, visit [Polyfrost/OneClient](https://github.com/Polyfrost/OneClient).
- For Polyfrost service availability, check [Polyfrost Status](https://status.polyfrost.org/).
- For RealmsBangkok server issues or ban appeals, contact the RealmsBangkok server administration team.
