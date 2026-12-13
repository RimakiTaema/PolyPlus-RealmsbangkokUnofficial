# PolyPlus — RealmsBangkok Unofficial

An unofficial fork of [PolyPlus](https://github.com/Polyfrost/PolyPlus), customized with a RealmsBangkok-themed menu and a dedicated experience for the RealmsBangkok Minecraft server.

This fork modifies the PolyPlus menu experience, disables selected features that are not part of the dedicated RealmsBangkok experience, and adds server-specific menu integration where supported.

**UNOFFICIAL — PLEASE USE WITH CAUTION.**

## Project goals

- Apply RealmsBangkok branding and visual styling to the PolyPlus menu.
- Provide a direct connection option for the RealmsBangkok server.
- Show RealmsBangkok announcements when a compatible news source is available.
- Support server cosmetics through Wardrobe when a compatible RealmsBangkok cosmetics API is available.
- Disable selected original PolyPlus features that are not intended for this dedicated experience.
- Retain compatible PolyPlus and OneClient functionality.

## Server

- **Server:** RealmsBangkok
- **Address:** `play.realmsbangkok.com`

The dedicated RealmsBangkok connection option uses this server address. Server switching is not provided through the customized menu. Use the regular PolyPlus/OneClient setup if you want the unmodified general-purpose experience or need to access other servers.

## Compatibility

This repository is a **PolyPlus fork**, not a fork of the OneClient launcher or client.

PolyPlus is a companion mod for OneClient and adds OneClient's online features to Minecraft. This fork is designed to work best with the [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial). The two customized forks are intended to be used together.

- **Recommended environment:** RealmsBangkok custom OneClient fork + this RealmsBangkok PolyPlus fork.
- **Original mods:** Replace the original OneClient main menu mod and original PolyPlus mod with their corresponding RealmsBangkok forks. Do not install duplicate original and customized copies of either mod.
- **Standalone Minecraft:** Not guaranteed. PolyPlus depends on OneClient components and the dependencies listed below.

This fork is maintained separately from the upstream project. It is not an official Polyfrost build.

## Supported versions and dependencies

The upstream PolyPlus README lists support for:

- Minecraft 1.8.9 on Ornithe.
- Minecraft 1.21.1, 1.21.11, 26.1–26.3, and 26.4 on Fabric.

The actual versions supported by this fork depend on the branch and release you install. Check the release notes before choosing a game instance.

PolyPlus requires:

- [OneConfig](https://modrinth.com/mod/oneconfig).
- Compose Multiplatform mod.
- Fabric Language Kotlin.
- Fabric API for Fabric builds.

Use dependency versions compatible with your Minecraft version and loader.

## RealmsBangkok menu and features

### Menu branding and connection

- RealmsBangkok-themed menu branding and visual styling.
- A dedicated connection option for `play.realmsbangkok.com`.
- A focused menu experience for RealmsBangkok players.

### Selected features disabled

Some original PolyPlus/OneClient menu features are intentionally disabled or omitted in this customized experience. This includes the cosmetics marketplace and other selected features that are not part of the RealmsBangkok menu.

A disabled feature should not appear to be usable. Where a disabled control remains visible, it should use a gray disabled appearance and must not open or trigger an unavailable feature.

### Wardrobe and server cosmetics

Wardrobe is **conditionally available**, not permanently removed.

**When a compatible RealmsBangkok cosmetics API is available:**

- Wardrobe can be opened.
- The client can retrieve and display the server cosmetic information supported by that API.
- Cosmetics functionality can be enabled according to the API's capabilities.

**When the required cosmetics API is unavailable:**

- Wardrobe remains visible in a disabled gray state.
- It cannot be opened or interacted with.
- Hovering over it displays:

> Not available: API limitations prevent the client from retrieving server cosmetics.

The availability of Wardrobe depends on the existence and compatibility of the RealmsBangkok cosmetics API. The client must not pretend that server cosmetics are available when they cannot be retrieved.

### RealmsBangkok news

The news section is intended to show RealmsBangkok announcements and updates.

**When a compatible news API or data source is available:**

- The section can display RealmsBangkok news.

**When the news source is unavailable:**

- The section remains visible in a disabled gray state.
- It cannot be opened or interacted with.
- Hovering over it displays:

> Not available: RealmsBangkok news cannot currently be retrieved.

### General unavailable-feature behavior

For API-dependent features:

- Keep the feature visible in a disabled gray appearance when unavailable.
- Prevent opening, selection, and interaction while disabled.
- Show a tooltip that explains the reason for unavailability.
- Do not display fabricated, stale, or placeholder information as current server data.
- Restore normal interaction only when the required API or data source is available and functioning.

### Removed or omitted features

- The cosmetics marketplace is disabled in this customized experience.
- Other selected original PolyPlus features may also be disabled or omitted.
- Wardrobe is not permanently removed; it is conditional on the RealmsBangkok cosmetics API.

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

**Important:** These two RealmsBangkok forks are intended to work together: the custom OneClient fork provides the customized client menu, while this PolyPlus fork provides the companion features. Do not install the original OneClient main menu mod or original PolyPlus alongside their customized replacements.

## Launching

1. Open OneClient.
2. Select the dedicated RealmsBangkok game instance.
3. Confirm that the RealmsBangkok PolyPlus fork and its required dependencies are installed.
4. Launch Minecraft.
5. Wait for the customized RealmsBangkok menu to load.
6. Select the RealmsBangkok connection option to connect to `play.realmsbangkok.com`.

If you want the original, unmodified PolyPlus menu experience, use the upstream PolyPlus build instead of this customized fork.

## Development

This repository is an independent fork of PolyPlus. Its changes focus on the RealmsBangkok menu, server connection, feature availability, and optional server API integration.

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

The RealmsBangkok server is independently operated. This client modification is independently developed to provide a customized experience for connecting to that server. Its existence does not imply that the server officially develops, maintains, endorses, or supports this repository.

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
