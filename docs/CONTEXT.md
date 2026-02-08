

## 🔧 Mod Info

- **Mod Name:** `Ghost_Vision`
- **Mod ID:** `com.ghostvision`
- **Author:** `FronoBear`
- **Package Name:** `com.FronoBear.Ghost_vision`
- **Minecraft Version:** `1.21.11`
- **Fabric Loader Version:** `>=0.17.0`
- **Yarn Mappings:** `1.21.11+build.4`
- **Fabric API Version:** `0.141.3+1.21.11`
- **Java Version (JDK):** `21`
- **Mod Type:** `client`, 
- **loom_version-** `1.15-SNAPSHOT`,

---

## 🧠 Mod Functionality

> **👁️ Ghost Vision – Anti-Invisibility Mod

Ghost Vision is a defensive Minecraft mod designed to neutralize invisibility abuse in multiplayer gameplay.
It allows players using the mod to see invisible players in a translucent, ghost-like form, ensuring fair play and preventing stealth spying or unfair tracking.

This mod does not remove invisibility effects—it simply makes invisible players partially visible to Ghost Vision users only.

🎯 Purpose

Invisibility is often exploited for:

Spying on bases

Following players unnoticed

PvP ambush abuse

Intel gathering on servers

Ghost Vision exists to protect mod users by restoring awareness without breaking vanilla mechanics.

👻 Core Functionality
🔍 Translucent Player Rendering

Invisible players are rendered as:

Semi-transparent models

Soft ghost-like silhouettes

No full visibility — just enough to detect presence

Maintains stealth balance while preventing abuse

🛡️ Mod-User Protection

Only players with Ghost Vision installed can see translucent invis players

Non-mod users see normal invisibility

No server-wide rule enforcement required (client-side safe)

⚙️ Effect Detection

Detects invisibility from:

Vanilla invisibility potions

Beacon effects

Command-applied invisibility

Modded invisibility effects (where compatible)

🎮 Gameplay Balance

Invisible players are not outlined

No wall-hacks or ESP

Visibility is reduced:

Slight blur

Low opacity

Requires line-of-sight (no X-ray behavior)

This keeps PvP and survival fair and skill-based.

⚙️ Configuration Options

Enable / disable Ghost Vision

Adjust opacity level (default ~20–30%)

Toggle distance visibility

Optional keybind toggle

Performance-friendly rendering mode

🔒 Multiplayer Safety

Client-side rendering only

No packets modified

No player data logged

Anti-cheat friendly (visual only)

Server admins can allow or restrict it easily.

🧠 Design Philosophy

“Invisibility should hide intent, not grant immunity.”

Ghost Vision does not expose players fully — it simply removes unfair advantage while keeping stealth viable.

📦 Ideal For

Survival SMPs

PvP servers

Private servers with friends

Anti-griefing setups**

---

## 📦 Output Instructions

The AI must:

- ✅ List all **Java source files**  
  - Show full relative paths (e.g., `src/main/java/com/...`)  
  - Give a one-line description of each file's purpose

- ✅ Write **full, working Java code** for every file  
  - No placeholders, stubs, or missing logic  
  - Fully import-ready and compilable

- ✅ Provide a valid, working `fabric.mod.json`

- ✅ Register all components correctly:
  - Items, blocks, screens, overlays, particles, keybinds, etc.  
  - Client or server init logic as appropriate

- ✅ Include all required **import statements** and **annotations**

---

## 🎨 Assets (If Applicable)

If assets are needed, AI must:

- 📂 **List all required assets**, including:
  - Textures (`.png`)
  - Lang files (`lang/en_us.json`)
  - Models and blockstates (`.json`)
  - Sounds or GUI elements

- 📄 **Provide full content** and **exact paths** for each file:
  - Example: `src/main/.../exampleMixin.java`
  - Example: `src/main/resources/assets/[modid]/textures/item/example_item.png`
  - Example: `src/main/resources/assets/[modid]/lang/en_us.json`

---

## 📘 Documentation Output

Also generate a brief documentation file and save it as:

> 📁 `docs/OUTPUT.md`

This file must:

- ✅ Explain what the mod does  
- ✅ Summarize all the components (classes, assets, events)  
- ✅ Describe where everything is registered and how it works  
- ✅ Be written for the user to understand how the mod is structured  
- ✅ Use Markdown formatting (headings, bullets, code blocks)

---

## ⚙️ Optional Features

If applicable, include:

- Mixin setup  
- Config file support (Cloth Config or JSON)  
- Command registration  
- Client/server networking  
- Runtime environment checks  
- Shader or render layer support

---

## ❌ Rules

- ❌ Do not skip any code  
- ❌ Do not use vague notes like “implement this later”  
- ❌ Do not generate placeholder files or comments  
- ✅ Output must be **complete and build-ready** from the start