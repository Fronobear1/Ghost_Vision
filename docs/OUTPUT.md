# Ghost Vision - Mod Documentation

## Overview
Ghost Vision is a client-side Fabric mod for Minecraft 1.21.11 that allows users to detect invisible players by rendering them as translucent "ghosts". This balances stealth gameplay by removing the unfair advantage of complete invisibility while maintaining a visual distinction.

## 📂 Project Structure

### Java Source (`src/main/java/com/fronobear/ghost_vision/`)
*   **`GhostVision.java`**: Main mod initializer. Logs startup.
*   **`client/GhostVisionClient.java`**: Client-side initializer. Registers keybindings (default 'G') and handles input events to toggle the mod.
*   **`config/GhostVisionConfig.java`**: Simple JSON-based configuration system. Handles saving/loading of settings like `enabled` and `opacity`.
*   **`mixin/MixinLivingEntityRenderer.java`**: The core logic. Mixes into the entity renderer to force invisible players to be rendered with a custom alpha value (translucency).

### Resources (`src/main/resources/`)
*   **`fabric.mod.json`**: Mod metadata, dependencies, and entrypoints.
*   **`ghost_vision.mixins.json`**: Mixin configuration.
*   **`assets/ghost_vision/lang/en_us.json`**: English localization files.

## ⚙️ How It Works

### 1. Configuration
The mod uses a simple JSON config file located at `config/ghost_vision.json`.
*   `enabled`: Toggles the effect.
*   `opacity`: Sets the transparency level (default 0.3).

### 2. Keybinding
A keybinding is registered to `GLFW_KEY_G` (Category: Ghost Vision).
*   Pressing the key toggles the `enabled` state in the config.
*   A chat message confirms the new state to the user.

### 3. Rendering Logic (`MixinLivingEntityRenderer`)
The mod hooks into `LivingEntityRenderer#render`.
*   **Redirect `isInvisibleTo`**: When the game checks if an entity is invisible to the player, the mixin intercepts this check. If the entity is an invisible player and Ghost Vision is enabled, it returns `false` (effectively saying "This player is visible to us").
*   **Modify Alpha**: It modifies the alpha transparency value used for rendering "visible-but-invisible" entities (like teammates or spectators) to the user-defined `opacity`.

## 📦 Registration
*   **Keybinds**: Registered in `GhostVisionClient` using `KeyBindingHelper`.
*   **Events**: `ClientTickEvents.END_CLIENT_TICK` is used to poll for key presses.
*   **Mixins**: Defined in `ghost_vision.mixins.json` and applied by Fabric Loader at runtime.

## 🛠 Build & Dependencies
*   **Minecraft**: 1.21.11
*   **Fabric Loader**: >=0.17.0
*   **Java**: 21
