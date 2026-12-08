<div align="center">

# Creed Music — Icon Pack Template

**Create and share custom icon packs for [Creed Music](PASTE_YOUR_CREED_MUSIC_URL_HERE) without writing a single line of code.**

**[Creed Music App](https://github.com/Switchlanez08/Creed-Music)** • **[Icon Reference](#icon-reference)** • **[Design Guidelines](#design-guidelines)** • **[License](#license)**


</div>

---

## How It Works

This repository is both a **starter template** and the reference **Modern Icon Pack** for **Creed Music**.

Because Creed Music discovers icon packs via the `com.creedmusic.ICON_PACK` intent filter and loads vector drawables directly from the installed APK (`android:hasCode="false"`), building a new theme only requires swapping XML icons.

---

## Quick Start

1. **Fork or Clone**
   Clone this repository and open it in **Android Studio**.
2. **Set a Unique Package Name**
   Open `app/build.gradle.kts` and change `applicationId` so your pack can be installed alongside other packs:
   ```kotlin
   applicationId = "com.yourname.creedmusic.iconpack.custom"
   ```
3. **Name Your Pack**
   Open `app/src/main/res/values/strings.xml` and change `app_name` (this name appears inside Creed Music's icon pack selector).
4. **Replace the Icons**
   Drop your custom XML vector drawables into `app/src/main/res/drawable/` using the exact filenames in the reference table below.
   > **Tip:** Right-click `res/drawable` → **New → Vector Asset** in Android Studio to convert `.svg` files straight into Android XML drawables.
5. **Build & Install**
   Go to **Build → Build Bundle(s) / APK(s) → Build APK(s)**, install the generated `.apk` on your device, and select it in **Creed Music**.

---

## Icon Reference

Creed Music matches icons by their exact resource names. Any icon you leave out will automatically fall back to Creed Music's built-in default.

<details open>
<summary><b>Navigation (5 icons)</b></summary>

| Resource Name | Usage |
| :--- | :--- |
| `ic_creed_nav_home` | Home tab |
| `ic_creed_nav_new` | New / Discover tab |
| `ic_creed_nav_radio` | Radio tab |
| `ic_creed_nav_library` | Library tab |
| `ic_creed_nav_search` | Search tab |

</details>

<details open>
<summary><b>Library Categories (6 icons)</b></summary>

| Resource Name | Usage |
| :--- | :--- |
| `ic_creed_lib_albums` | Albums |
| `ic_creed_lib_artists` | Artists |
| `ic_creed_lib_songs` | Songs / Tracks |
| `ic_creed_lib_playlists` | Playlists |
| `ic_creed_lib_music_videos` | Music Videos |
| `ic_creed_lib_downloaded` | Downloaded / Offline |

</details>

<details open>
<summary><b>Playback Controls (11 icons)</b></summary>

| Resource Name | Usage |
| :--- | :--- |
| `ic_creed_playback_play` | Play |
| `ic_creed_playback_pause` | Pause |
| `ic_creed_playback_next` | Next track |
| `ic_creed_playback_previous` | Previous track |
| `ic_creed_playback_shuffle` | Shuffle toggle |
| `ic_creed_playback_repeat` | Repeat mode |
| `ic_creed_playback_repeat_one` | Repeat single track |
| `ic_creed_playback_queue` | Queue (inactive) |
| `ic_creed_playback_queue_active` | Queue (active) |
| `ic_creed_playback_lyrics` | Lyrics (inactive) |
| `ic_creed_playback_lyrics_filled` | Lyrics (active) |

</details>

<details open>
<summary><b>Actions & Interface (9 icons)</b></summary>

| Resource Name | Usage |
| :--- | :--- |
| `ic_creed_action_shuffle` | Shuffle action button |
| `ic_creed_action_download` | Download item |
| `ic_creed_action_delete` | Delete / Remove item |
| `ic_creed_action_info` | Track / Album details |
| `ic_creed_action_more` | Overflow / More menu |
| `ic_creed_output_cast` | Cast / Audio output |
| `ic_creed_interface_overscan` | Fullscreen / Overscan toggle |
| `ic_creed_rating_star` | Favorite star (unfilled) |
| `ic_creed_rating_star_filled` | Favorite star (filled) |

</details>

<details open>
<summary><b>Audio Quality Badges (3 icons)</b></summary>

| Resource Name | Usage |
| :--- | :--- |
| `ic_creed_badge_lossless` | Lossless audio badge |
| `ic_creed_badge_hires_lossless` | Hi-Res Lossless audio badge |
| `ic_creed_badge_spatial` | Spatial Audio / Dolby Atmos badge |

</details>

---

## Design Guidelines

* **Format:** Android Vector Drawable (`.xml`)
* **Canvas Size:** `24dp × 24dp` (`android:viewportWidth="24"`, `android:viewportHeight="24"`) ensures crisp scaling across phones, tablets, and Android TV.
* **Color & Tinting:** Creed Music dynamically tints UI icons to match the active light/dark theme and album artwork palette. Use solid `#FF000000` or `#FFFFFFFF` paths unless designing multi-color audio badges.

---

## License

This template is open source—fork, modify, and distribute your own icon packs freely.
