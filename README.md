# needanapp-design

Design package from needanapp.de for Android apps: theme, appearance settings and building blocks in the
Material 3 Expressive style.
Kotlin, Jetpack Compose, Material 3, **minSdk 31 (Android 12)**.

Licence: [GPL-3.0](LICENSE) (version 3 only), © 2026 myzel.dev; Apache 2.0 up to 0.33.0. Everything here is original code;
third-party libraries are used only under GPL-compatible licences (see below).

## Contents

| Area | What |
|---|---|
| `theme` | `NeedanappTheme` (Compose), `DesignStyle` (the NeedAnApp and Myzel styles, see below), `DesignFonts` + `DesignType` (Geist, Geist Mono and the dot-matrix font Doto), `NeedanappViewTheme` + `Theme.Needanapp` (XML for Views), `ThemeSettings`, `ThemeSettingsStore` (DataStore), `DesignColors` (colours of the card look), `contrastRatio`, `readsLight`, `readableOn` and `fadedOn` (contrast), motion curves |
| `settings` | `AppearanceSettings`: ready-made “Appearance” screen with all theme settings |
| `components` | `AppScaffold` (header with blur, search, title that slides with its tab), `SubScreen` (sub-page with back arrow), `NavigationPill` (a single bar with 12 dp corners, buttons on the left/right inside it; `trailingMenu` as a menu button that opens upwards), `SelectionCard` (floating selection card with the actions of a card), `FloatingItemCard` (floating card for an item, e.g. in the image viewer; spacing below it `FloatingItemCardDefaults.SpaceBelowContent`), `ItemCard` (list item as a card that expands its actions), `PillDefaults` (button colours and corners on the pill), `FloatingSurface` (floating surface, with `SurfaceProgress` as a full-surface progress bar), grouped lists (`SettingsGroup`, `ListRow`, `SwitchRow`, `SliderRow`, `SegmentedRow`, `ContentRow`), `OptionsSheet`, `EmptyState`, `LoadingState`, `ColorPicker`, `ChipRow` (chips scrolling sideways), `TabChip` (tab with long press), `TabChipRow` (tabs as chips, a band slides to the chosen one); facts as tiles (`Detail`, `DetailTile` – also tappable, e.g. a location –, `detailLines`, `StatusTile`, `CardSpacing`); expandable action card (`CardActionRow`, `CardActionGroups`, `CardTileGroups`, `SelectionMark`); tiles (`TileCard` and `TileGroup`, also with `TileCardAction` next to the title, `TileGrid`, `ChoiceTile`, `ToggleTile`, `SwitchTile`, `ActionTile` – also with fill level and compact, distributed with `rememberCompactTileLines` –, `StepperTile`, `TextFieldTile`); `LoadingBar`, Material button and progress in the signal colour (`SignalButton`, `signalButtonColors`, `SignalCircularProgressIndicator`, `SignalLinearProgressIndicator`; colours for switches, sliders and checkboxes `signalSwitchColors`, `signalSliderColors`, `signalCheckboxColors`), `TagPill` (also with LED), `Modifier.designCard`; parts of a device (`DeviceDisplay` – display with dot-matrix font, detail and row of dots –, `Led`, `DotProgress`, `MonoLabel`, `DeviceKey` and `RoundKey` with `KeyStyle`, `keyColors`, `Modifier.keyEdge`, `deviceSwitchColors`); a floating menu (`FloatingKnob`, `FloatingMenuEntry` – also with a value –, `FloatingMenuSwitch`, `FloatingMenuLabel`, `CountBadge`, `Modifier.pressedIn`). Deprecated since 0.42.0 (still working): `SectionCard`, `StatusBand`, `LabeledRow`, `PillButton`, `ActionBar`, `DetailRow`, `SheetAction`, `ToolbarPill`, `SelectionPill`, `NavigationPillWithToolbar` |
| `myzel` | internal: the same building blocks in the Myzel style; the public ones switch to them on their own |
| `sample` | sample app for trying out all building blocks and settings |

### Styles

The package knows two styles (`ThemeSettings.design`, in the theme as `LocalDesignStyle`, queryable with `isNeedanappDesign`
and `isMyzelDesign`):

- **NeedAnApp** (default for all apps): the card look of needafile, described below.
- **Myzel**: the look of a device – aluminium (light) and graphite (dark), keys with an edge, black displays
  with dot-matrix font, pill and menus in graphite, set in Geist. Corners (22 dp) and font are fixed. Aluminium and Graphite
  take the signal colour as it is (palette style has no effect); any other colour world tints the surfaces in the Myzel
  style too, while the pill, menus and displays stay dark. The style has its own colour worlds (`myzelLightWorld`,
  `myzelDarkWorld`, default Aluminium/Graphite) and its own signal colours (Orange, Yellow, Green) as the first presets.

The same building blocks draw both styles; an app does not have to change anything for this. The device parts and the floating
menu are also available in the NeedAnApp style, ready for use: there, displays are dark fields with text in the accent colour, and keys are fields of the
card. As long as an app does not use them, it looks as before. `NavigationPillWithMenu(myzelMenu = true)` shows, in the
NeedAnApp style, the pill with logo, divider and the menu with display and values.

An app chooses its style via `ThemeSettingsStore.defaults` (see Integration) and offers the choice with
`AppearanceSettings(styles = listOf(DesignStyle.MYZEL, DesignStyle.NEEDANAPP))`; without `styles` there is no choice.

### Appearance settings

- NeedAnApp or Myzel style, only for apps that offer both; in the Myzel style without card corners and custom font
- Mode System / Light / Dark, pure black (AMOLED), brightness in dark mode (lighter surfaces and cards)
- Colour world per mode: fixed base, card and text colours (light: Cloud (default), Paper, Nord Snow, Latte; dark:
  Graphite, Nord Night (default), Midnight, Dimmed) or Tinted (from the accent colour); plus worlds with their own
  accent colour for “Standard”, light and dark: Signal, Ultraviolet, Hi-Vis, Copper, Neon Pink, Olive and the calm
  worlds Steel blue, Terracotta, Sage, Lavender, Concrete, Petrol. The worlds come in the groups “Calm” and
  “Earlier”; an app picks the groups and styles it offers (`ThemeSettingsStore.worldGroups`, `styles`)
- Accent source: Standard (#3D63D8), Material You, custom colour (colour picker, hex, saved colours),
  presets (Sapphire, Emerald, Amber, Violet, Coral, Petrol, Lime, Rosé, Slate)
- Palette style: Tonal Spot, Neutral, Vibrant, Expressive, Rainbow, Fruit Salad, Monochrome, Fidelity (default), Content
- Surface tint (0–2), background gradient on/off (default since 0.28.0: off), card brightness (−100 to +100 %, background stays)
- Progressive blur, pill transparency (0–80 %), “Reduce effects” (turns off blur, shadows and
  transitions; the system setting “Remove animations” is respected as well)
- UI scale (85–115 %), card corners (0–32 dp, default 14), custom font (.ttf/.otf)
- “Only one section open”: collapsible sections as exclusive accordions (default since 0.27.0)
- Language (system or manual, via Android's per-app languages), only for apps with more than one language

### Card look

Since 0.20 every app has the same look, without a switch: surfaces and borders are tinted slightly towards the main colour,
and in the dark additionally pulled a little towards black, so that nothing looks glaring. The background is
a single colour; a gradient with a glow of the main colour at the top can be switched on (with pure black it stays black, with
surface tint 0 there is no glow). Content sits on cards with a fine border and a soft shadow (none with
“Reduce effects”). All colour options keep working; the look follows accent colour, palette, light/dark and
tint.

- `NeedanappTheme` provides the additional colours as `LocalDesignColors`: gradient, card surface
  and border, hint text, green for a good state, bars at the bottom.
- Everything stays readable, whatever accent, colour world and brightness slider make of it: `buildColorScheme` and the
  `DesignColors` shift every text and “on” colour that would stay below 4.5:1 on its surface lighter or darker by as little
  tone as necessary (`readableOn`); whatever already reads well stays as it is. Muted text (hints,
  secondary text) becomes only as transparent as it can while staying readable (`fadedOn`). `ContrastTest` checks this for both
  styles, all colour worlds, light and dark, all accents and the ends of the sliders.
- The accent colour has two tones: `colorScheme.primary` is its tone for text and icons on the page, so a bright
  signal orange becomes a deeper orange there. `LocalDesignColors.current.signal` (with `onSignal`) is the
  accent colour as chosen, for everything it fills or lights up: keys, LEDs, counters, the buttons
  of the pill, switches and progress. Your own surfaces in the accent colour take `signal`, text takes `primary`.
  Material fills `Button`, the progress indicators, switches, sliders and checkboxes with `primary`; for these, apps use
  `SignalButton` (or `colors = signalButtonColors()`), `SignalCircularProgressIndicator`,
  `SignalLinearProgressIndicator` and give `Switch`, `Slider` and `Checkbox` `colors = signalSwitchColors()`,
  `signalSliderColors()` and `signalCheckboxColors()`. `FilledTonalButton`, `TextButton`, `OutlinedButton` and
  `RadioButton` (ring and dot only) stay as Material colours them.
- `AppScaffold` draws the gradient itself (`backgroundColor` replaces it); your own screens use
  `Modifier.designBackground(LocalDesignColors.current)`. A bar at the top that should blend in seamlessly
  draws `colors.backgroundBrush(windowHeight)`.
- needafile's style is the reference: facts sit as tiles in a `TileCard` (`DetailTile`, several with
  `detailLines`, two short ones share a row), a state as a `StatusTile` above them. Actions in a sheet are
  `ActionTile`s in a `TileCard` (two side by side, a single one flat), an item in a list is an
  `ItemCard` that expands its actions on long press or via “More”. Sub-pages such as viewers show their
  item in a floating `FloatingItemCard` instead of a bar with ⋮. Chips have 12 dp rounded corners (shape `small`).
  Dialogs (`ContentDialog`) leave room at the bottom for the shadow of a card.
- Saved values that are still on the old defaults (Tonal Spot, 20 dp) are switched to the new ones once by the
  `ThemeSettingsStore`; whatever is chosen after that is kept.

The settings are stored in the app's DataStore `needanapp_theme`. Collapsible sections always start
collapsed; only the most recently opened section of a screen stays open on the next visit, and for that it is
also stored there. Collapsible sections (`SettingsGroup` with `id`, `sectionState` and `icon`) have
a row like the others as their header, with an arrow at the end; when expanded, their rows hang below it. Consecutive groups
with `block = RowPosition.FIRST/MIDDLE/LAST` form one block without large gaps.

## Integration

As a **Gradle composite build**: the package sits in a folder next to the app.

```bash
git clone https://github.com/needanapp-de/needanapp-design.git
```

Every published version has a tag (from `v0.56.0` on); an app that needs a specific version fetches it with
`git clone --branch v<Version> …`.

```kotlin
// the app's settings.gradle.kts
includeBuild("../needanapp-design")
```

```kotlin
// app/build.gradle.kts
dependencies {
    implementation("de.needanapp:design")
}
```

### Compose

```kotlin
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val store = ThemeSettingsStore(this)
        setContent {
            // wait for the saved settings instead of briefly showing the defaults
            val settings by store.settings.collectAsStateWithLifecycle(initialValue = store.cachedSettings)
            settings?.let { NeedanappTheme(it) { App(it) } }
        }
    }
}

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // only for an app with its own defaults, e.g. the Myzel style; before the first read
        ThemeSettingsStore.defaults = ThemeSettings(design = DesignStyle.MYZEL)
        // reads the settings right at startup, so the first frame already shows the app
        ThemeSettingsStore(this).preload()
    }
}

@Composable
fun App(settings: ThemeSettings) {
    val search = rememberSearchState()
    AppScaffold(
        title = stringResource(R.string.title),
        search = search,
        bottomBar = { hazeState ->
            NavigationPill(items, selected, onSelect = { … }, hazeState = hazeState,
                modifier = Modifier.align(Alignment.BottomCenter))
        },
    ) { padding ->
        // content scrolls under the header and the pill: use padding as contentPadding
    }
}
```

The appearance screen is a single call:
`AppearanceSettings(settings, contentPadding = …)`.

The sample app (`sample/…/MainActivity.kt`) shows all building blocks working together.

### Views (transition period)

Screens that have not been migrated yet get the same colours:

```xml
<style name="AppTheme" parent="Theme.Needanapp" />
```

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    NeedanappViewTheme.apply(this) // before super.onCreate
    super.onCreate(savedInstanceState)
}
```

## Languages

Only **English** (`values/`, default) and **German** (`values-de/`) are maintained. All texts live in
string resources with the prefix `nd_`. Apps ship only these two languages via `androidResources.localeFilters += listOf("en", "de")`.
For language selection they should set `generateLocaleConfig = true`
(see `sample/build.gradle.kts`).

## Dependencies

| Library | Licence | Purpose |
|---|---|---|
| AndroidX, Compose, Material 3, Material Components | Apache 2.0 | Foundation |
| [MaterialKolor](https://github.com/jordond/MaterialKolor) | MIT | Colour schemes from accent colour and palette style |
| [Haze](https://github.com/chrisbanes/haze) | Apache 2.0 | Background blur for header and pill |
| Fonts [Geist, Geist Mono](https://github.com/vercel/geist-font), [Doto](https://github.com/oliverlalan/Doto) | SIL OFL 1.1 ([fonts/](fonts)) | Myzel style: text, keys, displays |

## Building

Requirements: JDK 17 or newer and the Android SDK (path in `local.properties` as `sdk.dir` or in
`ANDROID_HOME`).

```bash
./gradlew :sample:assembleDebug
```

Versioning follows Semantic Versioning (`DESIGN_VERSION` in `gradle.properties`), changes in
[CHANGELOG.md](CHANGELOG.md).
