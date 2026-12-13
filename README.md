# RealmsBangkok PolyPlus (Unofficial)

An unofficial [PolyPlus](https://github.com/Polyfrost/PolyPlus) fork for a RealmsBangkok-focused Minecraft client. Install this PolyPlus fork and its required libraries; the RealmsBangkok OneClient fork is **not required**.

Without OneClient, PolyPlus supplies its own title screen. The RealmsBangkok cosmetics API and a compatible RealmsBangkok news source are not implemented, so those entries remain visible but disabled with explanatory tooltips.

**UNOFFICIAL — PLEASE USE WITH CAUTION.**

## Project goals

- Run as a standalone PolyPlus fork; OneClient is optional.
- Retain PolyPlus functionality that does not depend on unavailable RealmsBangkok APIs.
- Keep Wardrobe and News visible but disabled until compatible RealmsBangkok APIs/data sources are implemented.
- Keep Marketplace disabled in this instance; use the original client for marketplace access.
- Do not show Polyfrost blog posts as RealmsBangkok news or invent server announcements or cosmetics.

## Server

- **Server:** RealmsBangkok
- **Address:** `play.realmsbangkok.com`

Use the RealmsBangkok banner in PolyPlus's Play panel to join `play.realmsbangkok.com` directly.

## Compatibility

This repository is a **PolyPlus fork**, not a fork of the OneClient launcher or client.

This fork can run without OneClient. If OneClient is also installed, PolyPlus yields title-screen ownership to it; this is optional and not needed for the RealmsBangkok PolyPlus features.

- **Required mod:** This RealmsBangkok PolyPlus fork.
- **Optional mod:** OneClient. Do not install the original PolyPlus alongside this fork.
- **Required libraries:** Install the compatible dependencies listed below; they are still required even when OneClient is absent.

This fork is maintained separately from the upstream project. It is not an official Polyfrost build.

## Supported versions and dependencies

The current target is Minecraft 26.3 on Fabric with Java 25. Check the release artifact before using another game version.

For Minecraft 26.3, install one compatible copy of each required library:

- [Fabric Loader](https://fabricmc.net/) 0.19.5 or newer.
- Java 25 or newer.
- [OneConfig](https://modrinth.com/mod/oneconfig) 1.11.2 or newer.
- PolyCompose 3.1.5 or newer.
- [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin) 1.14.4 or newer.
- Fabric API 0.166.2+26.3, matching Minecraft 26.3.

Install one compatible copy of each required library. Do not remove required libraries when choosing not to install OneClient.

## Feature behavior

### Menu and server

- PolyPlus supplies its own title screen when installed without OneClient.
- The Play panel shows a RealmsBangkok banner and a button that joins `play.realmsbangkok.com`.
- Singleplayer world selection is not part of this dedicated launcher experience.
- If OneClient is installed, PolyPlus yields title-screen ownership to it.

### Wardrobe, cosmetics, and news

The required RealmsBangkok cosmetics API and RealmsBangkok news source are not currently implemented.

- Wardrobe remains in the mod but its main-menu and pause-screen entries are disabled and show the API limitation.
- The News tab remains visible but disabled with an explanatory tooltip.
- PolyPlus does not fetch or present unrelated Polyfrost cosmetics or blog posts as RealmsBangkok content.
- These features can only be enabled after their compatible RealmsBangkok API/data source is implemented and verified.

### Marketplace

Marketplace is not available in this instance. Its navigation tab is disabled with a tooltip directing users to the original client, and Marketplace links elsewhere in PolyPlus are not offered.

## Installation

1. Create a Fabric instance matching the supported Minecraft, Java, and loader versions.
2. Check the release notes for the PolyPlus fork and confirm its requirements match.
3. Close Minecraft and the launcher before changing files.
4. Open the selected instance's `mods` folder and back it up.
5. Remove the original PolyPlus mod, if present. Keep required libraries and dependencies.
6. Add this RealmsBangkok PolyPlus fork and the required dependencies listed above to the same `mods` folder.
7. Check that only one PolyPlus build is installed; do not keep the original and customized copies side by side.
8. Launch Minecraft. OneClient is not required.

**Important:** Do not install the original PolyPlus mod alongside this customized replacement. Do not remove required dependencies.

## Launching

1. Launch the Fabric instance with this PolyPlus fork and its required dependencies.
2. Open Multiplayer and connect to `play.realmsbangkok.com`.

## Development

This repository is an independent PolyPlus fork. It runs without OneClient and keeps unsupported RealmsBangkok Wardrobe and News features visible but disabled until compatible APIs/data sources are available.

**Upstream repository:** [Polyfrost/PolyPlus](https://github.com/Polyfrost/PolyPlus)

This fork may differ from upstream in functionality, supported versions, dependencies, and behavior. Consult the release notes and repository issues for fork-specific information.

## AI usage disclosure

**AI usage: 100%**

AI assistance was used throughout the development process, including code generation, implementation, modifications, debugging, troubleshooting, and documentation.

The project owner defines requirements, directs development, reviews changes, and manages the project. AI-generated contributions are not represented as exclusively human-written work.

## Credits and attribution

- [PolyPlus](https://github.com/Polyfrost/PolyPlus) — Upstream project and original companion-mod functionality.
- [Polyfrost](https://polyfrost.org/) — Original project ecosystem.
- [RealmsBangkok custom OneClient fork](https://github.com/RimakiTaema/OneClient-RealmsbangkokUnofficial) — Optional; not required to run this PolyPlus fork.
- [OneClient](https://github.com/Polyfrost/OneClient) — Upstream project on which the custom client is based.
- [OneConfig](https://modrinth.com/mod/oneconfig) — Configuration framework.
- [Fabric](https://fabricmc.net/) — Mod loader.

This is an independent fork and is not an official Polyfrost or OneClient release. Original names, trademarks, and third-party components remain the property of their respective owners.

## Disclaimer

This project is an unofficial, independently maintained fork of PolyPlus. It is not an official Polyfrost release and is not affiliated with, sponsored by, endorsed by, or supported by Polyfrost.

The RealmsBangkok server is independently operated. This modification is independently developed for use when connecting to that server. Its existence does not imply that the server officially develops, maintains, endorses, or supports this repository.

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
