# Changelog

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), versions follow
[Semantic Versioning](https://semver.org/).
Entries are written in English.

## [Unreleased]

Planned:

- Screenshot tests (Roborazzi) for all components, light/dark, large font
- Use Material 3 Expressive APIs (e.g. `HorizontalFloatingToolbar`) behind the package's own components
  as soon as they are available in the Material 3 version in use
- Publishing via JitPack (`maven-publish`)
- GitHub Actions or Gitea Actions: build + tests on every push
- More components: toasts in the package's own style

## [0.64.0] – 2026-12-30

### Added

- `DialogTextField`: the text field of the dialogs on its own, with text before and after that can't be edited, e.g. a
  file's extension.
- `DialogSwitch`, `DialogTools` and `DialogChips`: a switch between a few options, keys that open something inside a
  dialog, and chips that add or change something with one tap.
- `ContentDialog(isWarning)`: a warning sign before the note.

## [0.63.0] – 2026-12-30

### Added

- `DialogFacts`, `DialogCode` and `DialogOptions`: facts as lines, a fingerprint, and a choice of answers with what each
  leads to, for the content of dialogs.
- `ConfirmDialog(caption, facts)`, `ContentDialog(caption, note, wide)` and `TextInputDialog(caption, facts)`.
- `ProgressDialog`: how far a file on its way got, in the frame dialogs had before.

### Changed

- Dialogs are a card at the bottom of the screen, split in two: at the start what it is about, at the end the facts,
  the form or the choice, below both two large keys. Long titles, narrow windows, large fonts and `wide` content put
  the title above instead. The Myzel style keeps its dialogs.
- `TextInputDialog` wraps a long text instead of scrolling it sideways.

## [0.62.0] – 2026-12-20

### Added

- `TabChipRow` with `TabChipRowState`: tabs as chips in a line that scrolls sideways. A band marks the selected chip
  and slides over to the next one while the chips themselves stay as they are; the line scrolls the marked chip into
  view. `TabChip`s inside it leave their fill to the band and change text and outline over smoothly. The state can
  live longer than the line, so the band still slides when one page after another shows it.
- `AppScaffold(titlePosition)`: where the title's page lies among its neighbours, e.g. its tab. When it changes, the
  new title slides in from that side; while it stays the same, a new title blends in; null (the default) keeps the
  instant change. A subtitle that changes alone changes in place.

### Changed

- `AppScaffold`: with a `headerBottom` row, the header stays opaque behind the title and nearly opaque and blurred
  behind the row, so labels like tabs stay readable while the content scrolls right beneath them.

### Fixed

- `AppScaffold`: a tap on the header, e.g. on the title or between its chips, no longer reaches the content scrolled
  beneath it.

## [0.61.0] – 2026-12-19

### Added

- `NavigationPill(swipeToSelect = true)`: swiping across the pill's entries selects the next entry in the direction
  of the finger, one further every 40 dp, with the same tick as a tap. For apps where swiping across the content
  means something else (e.g. tabs). Only in the NeedAnApp style; off by default.

## [0.60.0] – 2026-12-06

### Added

- `ThemeSettingsStore.worldGroups`: an app decides which groups of colour worlds it offers (default: all).
  `lightWorlds()`/`darkWorlds()`, and with them the choice in Appearance and the introduction, show only these. A
  saved world, or one restored from a backup, outside of them becomes the world from `defaults`, otherwise the first
  one offered.
- `ThemeSettingsStore.styles`: the same for the styles (NeedAnApp, Myzel). A style that is not offered becomes the style
  from `defaults`. Apps without these settings see everything as before.

## [0.59.0] – 2026-12-06

### Added

- Six calm colour worlds, each light and dark: Steel blue, Terracotta, Sage, Lavender, Concrete and Petrol. They have
  only one muted accent, lightly tinted surfaces, soft contrasts and grey instead of black in the dark. Delete
  stays red.
- `WorldGroup`: the picker shows the colour worlds in groups with a heading: first “Calm” (the new ones), then
  “Earlier”. `LightWorld.group`/`DarkWorld.group` give the group, `lightWorlds()`/`darkWorlds()` return
  the worlds in this order.
- `SurfaceColors.symbolChroma` and `DesignColors.symbolColor(color)`/`quietSymbols`: colours that stand for a kind
  (file types, folders, categories) are muted by a calm world to one chroma at an even lightness.
  In light mode they carry white text, in dark mode dark text. The other worlds leave the colours as they are. The sample
  shows it on the icons of the filter chips.

## [0.58.0] – 2026-11-13

### Added

- `TextFieldRow` and `TextFieldTile`: `revealed` and `onRevealedChange`, so the caller knows and decides whether a
  password (`isSecret`) is currently shown – for instance to ask for it a second time for verification only while it is
  hidden. If they are not given, the field remembers the state itself as before.

## [0.57.1] – 2026-11-04

### Fixed

- `FastScrollbar(LazyListState, …)`: `label` is the last parameter again, usable as a trailing lambda and in fourth
  position as before 0.57.0. Instead, `reverseLayout` has its own overload (`reverseLayout` before `label`, without
  a default value); calls with named arguments such as `reverseLayout = true, label = …` remain valid.

## [0.57.0] – 2026-11-04

### Added

- `Modifier.scrollbar(LazyListState, …, reverseLayout)` and `FastScrollbar(LazyListState, …, reverseLayout)` for lists
  with `reverseLayout = true`, such as a chat with the newest message at the bottom: bar, handle, dragging and the bubble
  then follow the screen instead of the order of the entries; the bubble names the topmost visible entry. If it is not
  given, everything stays as before.

## [0.56.1] – 2026-11-01

### Fixed

- `NavigationPillWithMenu` and `NavigationPill(trailingMenu = …)`: the open menu closes as soon as a page of the
  pill is selected, by tapping an entry or by swiping (new `selectedIndex`), in all styles. Previously it
  stayed open over the new page.

## [0.56.0] – 2026-10-31

### Added

- `NavigationPill(leadingBar = PillBar(…))`: the left button turns the pill itself into a bar of actions –
  each an icon above a short label, groups separated by fine lines, a cross at the front to turn it back, and above it
  an optional caption (`caption`, e.g. “New in ‘Download’”). An action, the cross, Back, another page
  or hiding the pill turn it back. All buttons are equally wide, as wide as the longest label
  needs and the screen allows.
- `PillAction(shortLabel)`: short label below the icon in the bar; TalkBack still reads
  `contentDescription`.

## [0.55.0] – 2026-10-31

### Changed

- New dialogs in the NeedAnApp style (`ConfirmDialog`, `ContentDialog`, `InfoDialog`, `TextInputDialog`): at the top a
  coloured band with icon and title – `errorContainer` for `isDestructive`, otherwise the signal colour, calm
  (`secondaryContainer`) for `InfoDialog` –, at the bottom a continuous button bar divided by fine lines, the main button
  filled in the colour of the band. Labels are measured and never shortened: if they do not fit side by side, the icons
  are dropped first, then the buttons are stacked. The Myzel style stays unchanged.

### Added

- `ConfirmDialog(icon)`, `ContentDialog(confirmIcon, extraIcon)`, `InfoDialog(icon)`, `TextInputDialog(icon)` for the
  icons in the band and on the buttons.
- `BusyDialog`: dialog without buttons while something is running, e.g. while a vault is opening.

## [0.54.0] – 2026-10-31

### Added

- `FloatingSurface(progressColor, onProgressColor)`: the progress fill can have a colour other than the signal colour,
  e.g. `errorContainer` when deleting.

## [0.53.1] – 2026-10-30

### Added

- `signalSwitchColors()`, `signalSliderColors()` and `signalCheckboxColors()`: switches, sliders and checkboxes in the
  signal colour. `deviceSwitchColors()` is now the same as `signalSwitchColors()`.

### Fixed

- In the NeedAnApp style the switches of `SwitchTile`, of `SwitchRow` and in the floating menu were still in the text
  tone `primary` instead of the signal colour (e.g. #AF3400 instead of #FF4F00); now the track is in `signal`, the thumb
  in `onSignal`. The sliders of `SliderRow` take the signal colour in both styles.

## [0.53.0] – 2026-10-30

### Added

- `SignalButton`, `signalButtonColors()`, `SignalCircularProgressIndicator` and `SignalLinearProgressIndicator`:
  Material's filled button and progress indicators in the signal colour (`DesignColors.signal` with `onSignal`) instead
  of the text tone `primary`. Apps use them instead of `Button`, `CircularProgressIndicator` and `LinearProgressIndicator`.

### Changed

- The buttons of the introduction and of the colour picker, `LoadingBar` and the busy indicators of the sheets take the signal colour.

## [0.52.0] – 2026-10-30

### Added

- `Color.readableOn(backgrounds)` shifts a colour lighter or darker by as little tone as needed until it reaches 4.5:1
  on all backgrounds (`TEXT_CONTRAST`, for icons `ICON_CONTRAST`); a readable colour stays unchanged.
  `Color.fadedOn(alpha, backgrounds)` makes text only as transparent as it can be while staying readable.
- `DesignColors.signal` and `onSignal`: the accent colour as chosen, for surfaces and lights. Keys
  (`KeyStyle.SIGNAL`), LEDs, `CountBadge`, the pill's buttons and progress, switches, selected tiles,
  check marks and the steps of the introduction take it instead of `colorScheme.primary`.
- `ContrastTest` (JVM): builds the colours of both styles in all colour worlds, light and dark, with all accents, all
  palettes and the ends of the sliders (tint, glow, card brightness, dark brightness, pure black) like
  `NeedanappTheme` does, and checks every pair of text or icon and surface that the components draw.

### Changed

- `colorScheme.primary` is now the tone of the accent colour that reads as text and icon on all surfaces. A
  bright signal (e.g. Myzel orange on Aluminium, signal orange and Neon Pink in the light worlds) becomes deeper there;
  as a surface it stays bright via `signal`. Likewise `secondary`.

### Fixed

- The lit text of the displays (`displayLit`, e.g. the heading of a menu) was barely readable in the light Hi-Vis world,
  with Latte and with dark accents (down to 1:1). It now takes the world's signal colour (the yellow of
  Hi-Vis, the lime of Ultraviolet, the copper, the sky blue of Olive), otherwise the accent colour as bright as
  needed. The dim text of the displays (`displayDim`) is now readable in Latte as well.
- Light worlds Signal and Neon Pink: `surfaceContainerHighest` and `surfaceDim` were almost black because of the black
  lines, and dark text on them was unreadable (tiles, labels, pressed buttons). They now take a light grey.
- Error red on Aluminium, hint texts on cards, secondary text of selected entries, the Dimmed world, text on the
  green in the Myzel style (`onTertiary`), white text on the red of the dark worlds Copper and Olive, text on the
  accent colour with some presets in the Myzel style and text on cards with the brightness sliders set high had
  too little contrast; everything now reaches 4.5:1.

## [0.51.1] – 2026-10-30

### Fixed

- NeedAnApp style with a colour world whose pill is dark (e.g. yellow): the pill's menu with `myzelMenu`, the
  pill's own entries and the menus from `FloatingMenuEntry`, `FloatingMenuSwitch` and `FloatingMenuLabel` had
  dark text on the dark pill. They now take `onPill` and `onPillVariant` like the other components on
  `FloatingSurface`.

## [0.51.0] – 2026-10-30

### Added

- `SteadyDeleteInput { … }`: text fields inside it delete at an even, slow pace – a held delete key removes one
  character after another, at most about ten per second, even where the keyboard would otherwise speed up or delete
  whole words. For this, the keyboard is told that the field is a plain input (`TYPE_NULL`) and sends
  single key presses; suggestions and swipe typing are not available there.

### Changed

- `TextInputDialog` (both styles) uses the state-based text field (`TextFieldState`) and `SteadyDeleteInput`:
  when the cursor handle is dragged past the edge, the field keeps scrolling (previously it got stuck at the visible
  end), and the delete key deletes at an even, slow pace.

## [0.50.0] – 2026-10-28

### Added

- Introduction (onboarding) with live preview:
  - `OnboardingScreen`: at the top a scaled-down, non-interactive preview of the app (real components, applies every
    choice immediately), below it the step with progress, title, optional hint (“Optional”), content and buttons;
    “Skip” at the top right.
  - `OnboardingButton` (filled or outlined, optionally with an icon), `OnboardingPoint` (icon + sentence),
    `OnboardingStatusRow` (done = filled with a check mark, open = outline only).
  - `OnboardingAppearance`: style, light/dark/system and colour world as compact tiles; saves immediately.
- Texts `nd_onboarding_*` (de/en).
- Sample app: “Introduction” in the “Feedback” group.

### Changed

- `ColorWorldPicker` can be compact: six tiles per row without names (TalkBack reads them out).

## [0.49.0] – 2026-10-28

### Changed

- Myzel style: the “Standard” accent there is Myzel orange (`NeedanappDefaults.MyzelAccent`, #FF5A1F) instead of the
  app's colour, as long as the colour world does not bring its own accent. Applies to the colours, the preview of the
  colour worlds and the hint below “Standard”.

### Added

- `ThemeSettings.styleAccent(appAccent)`: the style's standard accent, for apps that need it themselves (e.g. for the
  app icon).

## [0.48.0] – 2026-10-28

### Added

- Scrollbars: `Modifier.scrollbar(state, contentPadding)` for `LazyListState`, `LazyGridState` and `ScrollState`
  shows a thin bar at the edge while the list scrolls and hides it one second afterwards; display only.
  `Modifier.verticalScrollWithBar()` scrolls a column and shows the bar with it.
- `FastScrollbar(state, modifier, contentPadding, label)` for long lists and grids: when scrolling, a handle appears
  that can be dragged; a bubble next to it shows what `label` returns for the topmost item (e.g.
  initial letter, month, size). Lists shorter than two screens only get the thin bar.
- `ScrollbarDefaults.barColor()` and `handleColor()`.

### Changed

- `AppearanceSettings`, the dialogs, `FloatingItemCard` and `SelectionCard` show the thin bar when scrolling.

## [0.47.0] – 2026-10-27

### Added

- Two styles, `ThemeSettings.design` (`DesignStyle`): **NeedAnApp**, the existing card look and default of all
  apps, and **Myzel**, the look of a device from the `geraet` branch (aluminium and graphite, keys with an edge,
  displays with dot-matrix text, pill and menus in graphite, Geist). The public components switch by themselves; the
  Myzel versions live internally in `de.needanapp.design.myzel`. Query with `LocalDesignStyle`,
  `isNeedanappDesign`, `isMyzelDesign`; `String.labelCase()` writes labels the way the style sets them.
- Myzel style: its own colour worlds `myzelLightWorld` and `myzelDarkWorld` (default Aluminium, new, and Graphite),
  which are drawn with the fixed colours of a device; all other colour worlds also colour the surfaces here, while pill,
  menus and displays stay dark. Signal colours orange, yellow and green as the first presets (`accentPresets`), fixed
  corners (22 dp) and font.
- `AppearanceSettings(styles = …)`: with at least two styles, the “Style” row at the top of the Mode section. In the
  Myzel style card corners and custom font are left out; for Aluminium and Graphite a hint explains that the palette
  style has no effect there.
- `ThemeSettingsStore.defaults`: an app's defaults before anything is saved, e.g. the Myzel style. Style and
  Myzel colour worlds are also included in the backup.
- Device parts for both styles: `DeviceDisplay`, `Led`, `DotProgress`, `MonoLabel`, `DeviceKey`, `RoundKey`,
  `KeyStyle`, `keyColors`, `Modifier.keyEdge`, `deviceSwitchColors`, `StatusTone.displayColor()`; a floating
  menu with `FloatingKnob`, `FloatingMenuEntry`, `FloatingMenuSwitch`, `FloatingMenuLabel`, `CountBadge`,
  `Modifier.pressedIn`, `PillBarHeight`. For this, `DesignColors` has display, LED, key and tile colours, in the
  NeedAnApp style derived from the scheme (dark display with text in the accent colour).
- `NavigationPillWithMenu(myzelMenu = true)`: in the NeedAnApp style the pill with logo, divider and the menu with
  display, values (`PillAction.value`) and switches.
- `CardStatus(progress, detail)` for the display, `TagPill(led = …)`, `PillButton(style = …)`.
- Fonts Geist, Geist Mono and Doto (SIL OFL 1.1, licences in `fonts/`), `DesignFonts`, `DesignType`.
- Sample app: choice of style under Appearance.

### Changed

- `NavigationPillWithMenu` is no longer deprecated.
- `Color.mixedWith` is public.
- `SheetAction(tint)` defaults to `Color.Unspecified` and becomes `onSurfaceVariant` as before, in the Myzel style the
  text colour.

For apps without a choice of style (needafile and the others) nothing changes in appearance; they grow by the size of
the fonts (around 800 KB).

## [0.46.0] – 2026-10-25

### Added

- `TabChip(onClickLabel = …)`: names the normal press for TalkBack, e.g. when pressing the tab already shown
  opens its card instead of just switching to it.

## [0.45.3] – 2026-10-21

### Fixed

- `CardActionGroups`: a button with `isActive` (e.g. a mode that is switched on) is now marked under “More”
  as in the row of buttons above it and announces “selected” to TalkBack; previously `isActive` was not shown there.

## [0.45.2] – 2026-10-19

### Changed

- `ActionPill`: an action without small buttons next to it floats alone as a button in the accent colour, as tall as
  the pill and in its shape, without the bar around it. The bar only framed the one button and looked like a dark border
  in some colour worlds. A hint without an action keeps the bar so that its text stays readable over the
  content.

## [0.45.1] – 2026-10-18

### Fixed

- `SelectionCard`: the circle with the number of selected entries was invisible in colour worlds with a yellow accent
  colour (accent on the yellow selection colour). It now takes the colours of the check mark (`DesignColors.mark` and
  `onMark`), which stand out on selected entries.

## [0.45.0] – 2026-10-18

### Added

- `TabChip`: tab as a chip (looks like `FilterChip`) with optional icon and long press (`onLongClick`,
  `onLongClickLabel` for TalkBack), e.g. to show the full path of a tab.
- `TileGroup`: tiles like a grouped list without an outer card; the tiles take on the card colour.
- `TileCard(action = TileCardAction(…))` or `TileGroup(action = …)`: text button with icon to the right of the title,
  e.g. “Add”.
- `ActionTile(fill = …)`: fill level as a thin bar below the texts (e.g. storage). `ActionTile(compact = true)`:
  small tile (smaller font, less padding, icon without circle), three side by side on a phone.
- `rememberCompactTileLines`: distributes compact tiles across rows so that no word breaks in the middle
  (rows with long names take fewer tiles, e.g. 2 + 3).
- `PillDefaults.shape` (12 dp) and `PillDefaults.buttonShape` (8 dp) for custom floating bars.
- `LoadingState`: calm loading indicator for empty lists (icon in a spinning ring, text below, e.g.
  “Opening NAS…”); only appears after a moment so that quick loads do not flash up.

### Changed

- Pill (`NavigationPill` with `leading`/`trailing`/`trailingMenu`): a single bar with 12 dp corners instead of a
  round pill with round buttons next to it. The left and right buttons sit in the bar, separated by thin
  lines; active entry and buttons with 8 dp corners, the menu that opens with 12 dp. Applies to all apps
  using the package.

## [0.44.1] – 2026-10-18

### Changed

- `SurfaceProgress`: the surface now fills in the full accent colour (`primary`). Wherever the fill reaches,
  everything on it appears in the colours for content on the accent colour: text in `onPrimary`, buttons recoloured by
  their brightness so that they remain buttons. At the edge the text changes colour in the middle of a word.
  Without motion, an unknown duration keeps the readable tint. Sample app: “Cancel” button in the demo.

## [0.44.0] – 2026-10-18

### Added

- `FloatingSurface(progress = …)` with `SurfaceProgress.Fraction(value)` or `SurfaceProgress.Unknown`: the whole
  floating surface is the progress bar (e.g. of a copy) and fills from its start in a tone of the
  accent colour. The tone is as strong as the text on the pill allows (contrast at least 4.5:1).
  Unknown duration: a band runs through; without motion the surface is tinted throughout.
  Sample app: “Progress” with a slider.

## [0.43.0] – 2026-10-17

### Added

- `DetailTile(onClick, actionIcon, actionLabel)`: a fact tile can be a button, e.g. a place that opens a
  map. On the right an icon in a circle (as with `ActionTile`) shows what a tap does; the value is then not
  selectable. Sample app: place in the viewer.

## [0.42.0] – 2026-10-17

needafile's style is now the package's style.

### Added

- Facts as tiles: `Detail`, `DetailTile`, `TileCardScope.detailLines` (two short ones share a row),
  `StatusTile`; `CardSpacing` for cards below one another.
- `ItemCard`: list entry as a card with icon, subtitle, selection and expandable actions (`CardMenu`).
- `SubScreen`: sub-page with a back arrow, optionally with a floating card at the bottom.
- `ChipRow`: chips scrolling sideways, optionally starting at an entry further to the right.
- `FloatingItemCardDefaults.SpaceBelowContent`: space below the content so that the floating card covers nothing.

### Changed

- Shape `small` (chips, among others) is rounded at 12 dp instead of 8 dp.
- `ContentDialog` leaves 4 dp of space at the bottom so that the shadow of a card in the dialog is not cut off.
- `CardTileGroups` takes text and card colour as defaults (previously required).
- Sample app shows tiles, chips, list cards and the viewer with a floating card.

### Deprecated

- `SectionCard`, `StatusBand`, `LabeledRow`, `PillButton`, `ActionBar`, `ActionBarButton`, `ActionBarSlot`,
  `DetailRow`, `SheetAction`, `ToolbarPill`, `SelectionPill`, `NavigationPillWithToolbar`, `NavigationPillWithMenu`.
  They keep working; each message names the replacement.

## [0.41.0] – 2026-10-17

### Added

- `PillScrollBehavior.onScroll(delta)`: reports scrolling of content outside Compose (e.g. WebView, PDF view)
  so that the pill or floating card moves out of the way while reading on and comes back when scrolling back.

## [0.40.1] – 2026-10-17

### Changed

- `FloatingItemCard` also slides in when it appears together with its screen or with the request
  it shows (previously only when shown later).

## [0.40.0] – 2026-10-17

### Added

- `CardTileGroups`: tiles in the expanded part of a card, in boxes like the `CardActionGroups` – each
  `label` starts a box with a title, the rows inside are laid out as in a `TileCard` (e.g. info about a picture).
- `FloatingItemCard(details = …)`: instead of the groups, expands its own content below the actions, such as
  `CardTileGroups`; Back collapses it.

### Changed

- `MarqueeText` pauses for 3 instead of 2 seconds before each run so that the start of the text
  can be read in peace.

## [0.39.0] – 2026-10-17

### Added

- `FloatingItemCard`: the actions of a single entry as a floating card at the bottom instead of the pill, e.g. in the
  image viewer – name (scrolling) and a line of details, below them `CardActionRow`; “More” expands the
  `CardActionGroups` below, Back collapses them. Same colours as an opened card in a list.

## [0.38.1] – 2026-10-15

### Fixed

- `ActionTile` (`centered`) and `ChoiceTile` (`stacked` with icon): tiles side by side align icon and
  title at the top instead of centring them – with descriptions of different lengths, icons and
  titles otherwise sat at different heights

## [0.38.0] – 2026-10-15

### Added

- `TextFieldTile`: input field as a tile of a `TileCard`, e.g. the password below the switch that asks for it.

### Changed

- `ChoiceTile`: the `summary` of stacked tiles wraps onto a second line instead of getting smaller. In
  row form the icon with `iconInCircle` now sits in the circle, as with `ActionTile`.

### Fixed

- `ChoiceTile` in row form with `iconInCircle`: the icon of the selected tile was invisible (accent on accent).

## [0.37.1] – 2026-10-15

### Fixed

- `TileCard` and `TileGrid` are now `inline` (like `Column`). If the content reads a state directly (not only inside a
  tile), e.g. whether a row appears, the whole card is rebuilt. Previously nothing changed in that case.

## [0.37.0] – 2026-10-15

### Added

- `ActionTile`:
  - `trailing` puts something at the end of an `inline` tile, e.g. a custom button;
  - `iconInCircle = false` shows the icon without a circle;
  - `centered` and `inline` together give a button-like tile, icon and title centred in one row (e.g. “Open” and “Edit” side by side).
- `ChoiceTile(summary = …)`: a second, smaller line below the label, e.g. “Port 22”.
- `SwipeActionRow(shape = …)`: for rows of a different shape, e.g. tiles in a `TileCard`.

## [0.36.0] – 2026-10-15

### Changed

- `ToggleTile` is compact like the system's quick settings: icon (in a circle) at the front, next to it the short title
  and below it “On”/“Off”, at least 64 dp tall; the on/off badge at the top right is gone. A `summary` appears as a
  further line below.

### Added

- `ToggleTile(description = …)`: read out instead of the short title, e.g. the full sentence the title stands for.

## [0.35.0] – 2026-10-15

### Added

- Tiles for settings pages and option sheets:
  - `TileCard`: card with rows of equally wide tiles (a row as tall as its tallest tile) and small
    subheadings; card corners outside, small radii and 3 dp spacing inside, as with the grouped lists.
  - `ChoiceTile`: choice with icon before or (`stacked`) above the label, with `iconInCircle` in a large
    circle. Narrow labels get smaller instead of being cut off; the selected tile has the accent colour, its
    circle turns dark.
  - `ToggleTile`: switch as a tile with an on/off badge, in the accent colour when switched on.
  - `SwitchTile`: switch row as a tile (icon, title, subtitle, switch at the end).
  - `ActionTile`: icon in a circle, title, short content; `centered` as a large destination tile, `inline` as a row, red for `destructive`,
    `iconContent` for custom circle content (e.g. an app icon).
  - `StepperTile`: value with buttons for smaller/larger.
  - `TileGrid`: tiles without a card, each rounded like a card, with section headings in the accent colour;
    `ToggleTile(iconInCircle = true)` puts the icon in a circle for this.
  - `TileDefaults`: colours of the tiles.
- Sample app: “Tiles” section.

## [0.34.0] – 2026-10-15

### Added

- Expandable action card from needafile: `CardAction`, `CardActionGroup`, `CardMenu`, `CardActionRow` (actions
  side by side, destructive ones always on red, active ones marked, long labels get smaller instead of wrapping)
  and `CardActionGroups` (the groups under “More” in their own boxes, four buttons per row). The boxes stay readable in
  every colour world: where the card text would sink into them, they become deeper and take the
  text colour of the background; group titles in the accent colour only with a contrast of ≥ 4.5.
- `SelectionCard`: floating selection card as an alternative to `SelectionPill` – count in the badge, summary
  above a scrolling name, “Select all”, below it the card's actions, “More” expands the groups, Back
  collapses them; slides away together with what was shown last and makes way for the keyboard.
- `SelectionMark`: the round check mark in the colour `DesignColors.mark` in place of the icon of selected entries.
- `DesignColors.onSelectionVariant`: secondary text (size, date) on selected entries.
- `contrastRatio(a, b)` (WCAG) and `Color.readsLight()` in `de.needanapp.design.theme`.
- `PillDefaults.tonalButtonColors()` / `tonalIconButtonColors()`: main buttons on a `FloatingSurface` in
  primaryContainer, which stands out from the pill in every colour world.
- Sample app: card with actions, bar in place of the pill, bar type “Selection: floating card”.

## [0.33.1] – 2026-10-15

### Changed

- Licence: GNU GPL 3.0 (version 3 only) instead of Apache 2.0, copyright holder myzel.dev. Compatible with the GPL apps
  that use the package (Myzel, needamail); the copyright holder may continue to use it freely in their own apps. Versions
  up to 0.33.0 remain under Apache 2.0.

## [0.33.0] – 2026-10-15

### Changed

- New vivid colour worlds with their own accent colour, each light and dark: **Signal** (black, white, signal orange),
  **Ultraviolet** (violet, neon lime), **Hi-Vis** (graphite, neon yellow), **Copper** (petrol, copper),
  **Neon Pink** (graphite, neon pink) and **Olive** (olive, sky blue).

### Removed

- The colour worlds Ocean, Aubergine, Mustard and Fire. Anyone who had chosen one of them gets the default again
  (Cloud or Nord Night).

### Added

- `WorldAccent` can bring its own colours for selected entries (`selection`, secondaryContainer), the check mark (`mark`)
  and destructive actions (`danger`, errorContainer); `SurfaceColors` can bring its own pill (`pill`/`onPill`)
  and a stronger card line (`lineWidth`).
- `DesignColors.pill`, `onPill`, `onPillVariant`, `pillMinOpacity`, `mark`, `onMark`, `cardBorderWidth`.
  `FloatingSurface` uses the pill colour and sets `LocalContentColor`; a pill that stands out strongly from the screen
  stays at least 88 % opaque over the blur.

## [0.32.0] – 2026-10-11

### Added

- `SelectionPill`: the pill while entries are selected, in place of the navigation. At the front a check mark with the
  count on primaryContainer, behind it actions for the selection (e.g. Share, Copy, Delete, “More”). TalkBack reads
  “3 selected” (`nd_selected_count`, custom text possible); if the pill gets too narrow, the count makes way for the actions.
- Sample app: bar variant “Selection”.

### Fixed

- `RefreshBox` keeps its content when `enabled` changes. Previously it was rebuilt, and a gesture in progress
  inside it was cancelled (e.g. dragging to select, when the selection turns off refreshing).

## [0.31.0] – 2026-10-11

### Added

- Four vivid colour worlds, each light and dark: Ocean (petrol with coral), Aubergine (plum with pink), Mustard
  (mustard yellow with fir green) and Fire (signal yellow with red, dark: red with yellow). They bring their own matching accent colour (`SurfaceColors.accent`, `WorldAccent`), which
  takes the place of the app colour, containers included, when the accent colour is “Standard”; presets, custom colour and Material You
  still take precedence. Contrasts checked against WCAG (text ≥ 7:1, secondary text and accent on cards ≥ 4.5:1).
- `ThemeSettings.worldAccent(isDark)`; for this, `resolveAccent` has the optional parameter `isDark`.
- The colour world tiles show the accent colour the world would have; the “Standard” row names the world whose
  colour currently applies.

## [0.30.0] – 2026-10-11

### Changed

- The default colour worlds are now Cloud (light) and Nord Night (dark) instead of “Tinted”; “Tinted” remains selectable.
  Saved settings from before this version switch a saved “Tinted” to the new default once
  (`look` = 4); whatever is chosen after that stays.

## [0.29.1] – 2026-10-11

### Changed

- Accent colour “Standard”: the row now says how to change the colour. A tap on it or on its colour swatch opens the
  colour picker with the app's colour; “Use color” switches to “Custom color”, closing keeps the default.

## [0.29.0] – 2026-10-11

### Added

- Appearance → Mode: “Light color world” and “Dark color world” (`ThemeSettings.lightWorld`/`darkWorld`, `LightWorld`,
  `DarkWorld`, `SurfaceColors`). A colour world defines the base, cards, raised parts (pill, bars), lines and text
  instead of the tint from the accent colour; selected entries become soft tones of the accent colour. Light: Tinted
  (as before, default), Cloud, Paper, Nord Snow, Latte. Dark: Tinted (default), Graphite, Nord Night, Midnight,
  Dimmed. The picker shows small previews; a tap changes the colours immediately, the colour world of the currently
  visible mode is at the top. Accent, palette, tint, brightness sliders and pure black still apply. It is
  saved and exported with the backup.

## [0.28.0] – 2026-10-11

### Changed

- A plain background is now the default (`ThemeSettings.backgroundGlow = false`); the gradient can be switched on.
  Saved settings from before this version switch a saved “on” to “off” once (`look` = 3);
  whatever is chosen after that stays.

## [0.27.0] – 2026-10-09

### Added

- Appearance → Surfaces: “Card brightness” slider (`ThemeSettings.cardBrightness`, −1 to 1, default 0). Shifts
  the tones of the containers that make up cards, groups and bars (dark: up to 14 tones lighter and 8 darker; light:
  up to 16 lighter, i.e. almost white, and 6 darker); background and gradient stay as they are. Together with the
  gradient switched off: a plain background, cards in their own brightness. In dark mode the
  accent containers follow halfway so that selected items stay visible. It is saved and exported with the backup.
  `NeedanappDefaults.MAX_CARD_BRIGHTNESS`

### Changed

- “Only one section open” is now the default (`ThemeSettings.exclusiveSections = true`). Saved settings
  from before in which it was off are switched over once (key `look` = 2, also in the backup); whatever is chosen
  after that stays.

The same options, including the switch from 0.26.0, are available for Myzel on the 0.21.x branch (v0.21.2), which keeps
the look of 0.21.

## [0.26.0] – 2026-10-08

### Added

- Appearance → Surfaces: “Background gradient” switch (`ThemeSettings.backgroundGlow`, default on). When off,
  the background stays plain, without the glow of the accent colour at the top; cards stay tinted. In dark mode
  with pure black it is off anyway. It is saved and exported with the backup.

## [0.25.0] – 2026-10-06

### Added

- `LoadingBar`: narrow, continuously running bar across the full width that shows that something is loading. Fades
  in and out smoothly and stays for at least 700 ms so that a quick load does not just flash up.
- `StatusBand` and `SectionCard` with `loading`: the bar then runs in the band's text colour along its bottom edge,
  for instance while the data behind the status is being queried.

### Changed

- `RefreshBox`: the spinner when pulling down has the accent colours (`primaryContainer`); previously it had the colour
  of the cards below and was hard to see.

## [0.24.1] – 2026-10-04

### Changed

- `SwipeActionRow`: the red button now slides in from the end of the row and squeezes the row narrower,
  instead of being shown on top of the stationary row. The row keeps its height; its content is cut off
  if necessary while it is squeezed.

## [0.24.0] – 2026-10-04

### Added

- `SwipeActionRow`: a row that slides aside when swiped and reveals a red button behind it (e.g.
  “Remove”); only a tap on it triggers the action. Intended for entries that should not be removable by an
  accidental second tap on a button in the row. A tap on the open row
  closes it again; TalkBack offers the action as a separate action of the row. Right-to-left languages swipe
  mirrored.
- Sample app: “Swipe to remove” row

## [0.23.0] – 2026-10-04

### Added

- `NavigationPill(trailingMenu = PillMenu(…))`: to the right of the pill, a round menu button that opens a menu
  upwards with labelled entries (e.g. folder options and settings). It sits there as long as
  `trailingAction` is empty; a context such as a selection can therefore temporarily occupy the spot with its own
  button. An entry, a page of the pill, a tap beside it or Back close the menu again, as does
  hiding the pill. The last entry is closest to the button.
- `PillMenu`: icon, label and entries of such a menu
- Sample app: “Menu button next to the navigation” bar

### Changed

- `NavigationPillWithMenu` internally uses the same scrim and the same menu; look and behaviour stay the same.

## [0.22.0] – 2026-10-03

### Added

- `MarqueeText`: a line of text that is never cut off. If it does not fit, it scrolls through, waits at the start
  and repeats; as long as it does not fit, it fades out smoothly at the end. Without motion (animations off or
  effects reduced) it wraps; with `wrapWithoutMotion = false` it can be scrolled by hand.
- Rows of the grouped list (`ListRow`, `SwitchRow`, `SegmentedRow`, `SliderRow`, `ContentRow`,
  `GroupRowSurface`) lie flat on the card inside a `SectionCard`, aligned with the title. With
  `fullWidthContent` they respond to touch up to the edge of the card.
- `SectionCardPadding`, the inset of a card, for custom content in cards with `fullWidthContent`
- `LabeledRow(alignFirstLines = true)`: the label sits on the first line of a wrapping value
- Sample app: card with rows and scrolling text

### Changed

- `AppScaffold`: title and subtitle scroll through instead of being shortened with “…”

## [0.21.1] – 2026-10-03

### Fixed

- “System” mode after a change at runtime: anyone who switched from “Dark” or “Light” to “System” kept
  the old mode until a restart, and the app then followed no change of the system. AppCompat keeps the
  activity in the night mode it was created with; the theme therefore now reads the system mode from the system
  itself and listens to its changes. `isDarkTheme()` also uses the system mode.

## [0.21.0] – 2026-10-03

### Added

- `ThemeSettingsStore.cachedSettings`: the most recently read settings as the initial value, so that the first frame
  shows the app instead of waiting for the read, even when an activity is recreated
- `ThemeSettingsStore.preload()`: reads the settings in the background as early as `Application.onCreate`

## [0.20.0] – 2026-10-03

### Added

- Card look as the fixed appearance of all apps: surfaces and borders tinted towards the main colour (dark 12 % and
  18 %, then pulled towards black; light only the containers 18 % and the fine border 28 %), behind them a gradient
  with a glow of the main colour at the top.
- `DesignColors` and `LocalDesignColors` (gradient, card surface and border, hint text, green for a good
  state, bars), `Modifier.designBackground`, `DesignColors.backgroundBrush`
- Cards: `Modifier.designCard` (surface, border, shadow), `SectionCard` with `StatusBand`, `CardStatus` and
  `StatusTone`, `LabeledRow`, `TagPill`, `PillButton`, `ActionBar` with `ActionBarButton` and `ActionBarSlot`
- Sample app: card with band, row, pills and main button on the components page

### Changed

- The default palette is Fidelity instead of Tonal Spot, default card corners 14 instead of 20 dp.
  Saved values at the old defaults are switched over once (key `look`, also in the
  backup).
- `AppScaffold` draws the gradient as the background; the header fades out from its topmost colour.

## [0.19.0] – 2026-10-03

### Added

- `NavigationPillWithMenu`: the navigation pill centred at the bottom, with a small round menu button to its right. It
  opens a menu with further destinations (`PillAction`) upwards, in the shape and with the blur of the pill. A
  light scrim lies behind it; a tap beside it or Back closes it, and the button then shows a cross. The counters
  of the menu entries appear together as a badge on the button. The pill only shows labels if, despite the button,
  they have room in the centre.
- Text `nd_menu_close` (“Close menu”) for the menu button
- Sample app: options entry “Bottom bar” switches between side buttons, toolbar pill and menu

### Changed

- The pills are smaller: 52 dp tall instead of 56 dp, entries 42 dp, less padding. All dimensions are
  constants in `NavigationPill.kt`.
- `BottomPillSpacer()` is accordingly 96 dp instead of 104 dp tall

## [0.18.0] – 2026-10-03

### Added

- `NavigationPillWithToolbar`: the navigation pill with a toolbar pill right next to it, for destinations outside the
  navigation such as settings (first for Myzel). The active entry only shows its label if the longest label
  has room next to the toolbar pill, so that it does not come and go between pages; otherwise it is marked only by
  the primaryContainer surface.
- `PillItem.badgeCount`: counter on the icon of a pill entry (e.g. available updates)
- Sample app: “Toolbar pill next to the navigation” switch in the options sheet, counter on the “About” entry

## [0.17.0] – 2026-10-02

### Changed

- Collapsible sections always start collapsed; only the most recently opened section of a screen stays open
  on the next visit (even after a restart). `SectionState` now holds the open sections only for the
  duration of a visit; for each screen the most recently opened one is saved (`ThemeSettingsStore.openSections`,
  `rememberOpenSection`). When “Only one section open” is switched on, only the most recently opened one stays open.
- `AppearanceSettings`: default language list English before German (`languages = listOf("en", "de")`)
- README, sample app and comments without references to other apps

### Removed

- `rememberSectionState(collapsedByDefault)` (all sections start collapsed) as well as
  `ThemeSettingsStore.collapsedSections`, `expandedSections`, `setSectionCollapsed`, `setSectionsCollapsed`,
  `expandOnlySection` and `updateSections`. The old keys `collapsed_sections`/`expanded_sections` are deleted on the
  next save.

## [0.16.0] – 2026-10-02

### Added

- `ThemeSettingsStore.exportBackup()` and `importBackup(json)`: the appearance as JSON for the apps' backups –
  all `ThemeSettings`, an imported font (Base64, up to 20 MB) and the app language. Collapsed sections
  are device-specific and stay out. The import replaces the appearance and checks value ranges and the font file;
  missing or unknown values get their defaults. How the backup is stored and protected
  is up to the app.
- Sample app: “Copy appearance”/“Paste appearance” via the clipboard in the options sheet.

## [0.15.0] – 2026-10-01

### Removed

- Background transparency including background blur (since 0.10.0/0.11.0): `ThemeSettings.backgroundTransparency`,
  `ThemeSettings.backgroundBlur`, `DesignEffects.backgroundOpacity`, `NeedanappDefaults.MAX_BACKGROUND_TRANSPARENCY` and
  `Activity.prepareWindowForTransparency()`. The translucent activity and the system blur behind the window caused
  problems (launchers hide their icons, the blur looked stronger or weaker depending on the system's caching).
  The app background is opaque again; saved values are deleted on the next write.

## [0.14.0] – 2026-10-01

### Added

- `SettingsGroup(block = …)`: consecutive groups form a block; they join each other with the small
  row spacing, and only the start and end of the block are strongly rounded. `RowPosition.of(isTop, isBottom)`,
  `joinsAbove` and `joinsBelow` help with the calculation
- Appearance: all sections form one block

### Changed

- Header of collapsible sections: a row like the others (card `surfaceContainer`, icon, title, arrow at the end)
  instead of a coloured accordion card with circles; when expanded, the rows hang directly below it instead of the
  header turning into a heading

## [0.13.0] – 2026-10-01

### Added

- `rememberSectionState(ids, collapsedByDefault)`: sections that start collapsed (e.g. “Advanced”); once opened,
  the DataStore remembers them in a separate set (`expanded_sections`)
- `ThemeSettingsStore.updateSections(collapse, expand, collapsedByDefault)`: collapses and expands sections in one step;
  `setSectionCollapsed`, `setSectionsCollapsed` and `expandOnlySection` go through it

## [0.12.0] – 2026-10-01

### Added

- Appearance → Mode: “Brightness in dark mode” (0–100 %): raises background, surfaces and cards of the dark theme
  (up to about tone 16 for the background and 28–36 for cards), the accent containers follow so that selected items
  stay visible. 0 % matches the previous look; not with pure black. `ThemeSettings.darkBrightness`
- Collapsible sections as an accordion: collapsed, a round card (`secondaryContainer`) with an icon in a light circle
  and an arrow; expanded, a heading in the accent colour; the change is animated. `SettingsGroup(icon = …)`; groups
  that do not collapse show the icon next to the title
- Appearance → Behavior: “Only one section open” (exclusive accordions). `ThemeSettings.exclusiveSections`,
  `SectionState.isExclusive`, `ThemeSettingsStore.expandOnlySection()`
- `rememberSectionState(ids)`: the sections of a screen, so that exclusive expanding also collapses sections of a
  lazy list that are not displayed yet

### Changed

- The Appearance sections have icons; “Expand all” is dropped with exclusive sections

## [0.11.0] – 2026-10-01

### Changed

- “Background transparency” now shows the whole home screen including icons behind the app (or the app it was
  opened from) instead of just the wallpaper: the activity becomes translucent via `Activity.setTranslucent(true)`
  as long as the transparency is above 0. Some launchers hide their icons as soon as an app is in the foreground
- The blur behind it uses `FLAG_BLUR_BEHIND` (`blurBehindRadius`), because the window background blur only works for
  themes declared as translucent in the manifest
- `ThemeSettings.wallpaperBlur` is now called `backgroundBlur` (“Blur background”); the saved value is
  carried over

## [0.10.0] – 2026-10-01

### Added

- Appearance → Surfaces: “Background transparency” (0–80 %): the device wallpaper shows through the app
  (`FLAG_SHOW_WALLPAPER`, background of `AppScaffold` made transparent accordingly; sheets, dialogs and custom
  backgrounds such as black behind pictures stay opaque). `ThemeSettings.backgroundTransparency`,
  `DesignEffects.backgroundOpacity`
- “Blur wallpaper” (frosted glass via the system's window blur); `ThemeSettings.wallpaperBlur`. Off with
  “Reduce effects”, greyed out with a hint when the system currently does not allow blur (e.g. battery saver)
- `Activity.prepareWindowForTransparency()`: call in `onCreate` before `setContent` so that the window is transparent
  from the first frame. Otherwise, after a cold start, the first frame can remain behind the system blur
  (offset “ghost list”)

### Removed

- Gradient background: `ThemeSettings.gradientBackground`, `DesignEffects.gradientBackground` and the setting;
  the saved value is deleted on the next save

### Changed

- `NeedanappTheme` applies the window settings on every `ON_RESUME`, because some activities (e.g. older View activities)
  set their window background themselves there
- Header without blur stays opaque so that the title is readable over the wallpaper as well
- “Reduce effects” describes itself without gradients

## [0.9.0] – 2026-10-01

### Added

- Appearance → Effects: “Pill transparency” (0–80 %, default 45 % as before), how much of the blurred
  content shows through the navigation/toolbar pill and its side buttons; `ThemeSettings.pillTransparency`,
  `DesignEffects.pillOpacity`. Only works with blur; without blur the pill stays opaque (readability). High values
  are harder to read over bright pictures, which the text of the setting points out

### Fixed

- `AppScaffold`: the background is now part of the blur source. Previously the pill and side buttons filled empty
  areas behind them with their own colour, so they looked practically opaque over lists; a
  gradient background is now blurred as well
- `FloatingSurface`: the fallback colour under the blur is the app background instead of the pill colour; the opacity
  comes from the setting instead of a fixed 55 %

## [0.8.1] – 2026-09-30

### Changed

- `AppearanceSettings`: if the app specifies at most one language (`languages`), the “Language” section is left out,
  since there would be nothing to choose there (e.g. for an app in German only)

## [0.8.0] – 2026-09-30

### Added

- `ToolbarPill`: floating pill with actions only (e.g. Edit, Share, Delete for a picture), same
  look, side buttons and showing/hiding as `NavigationPill`, but without an “active” entry
- `PillAction.enabled`: buttons can be greyed out
- `AppScaffold`: `headerVisible` (header slides away for a full-screen view) and `backgroundColor` (custom
  background, e.g. black behind pictures)
- Sample app: “Full screen view” with toolbar pill; a tap hides header and pill

## [0.7.1] – 2026-09-30

### Changed

- `EmptyState`: title and explanation centred (longer texts, e.g. for permissions, otherwise sit left-aligned
  under the centred icon)

## [0.7.0] – 2026-09-30

### Added

- `AppScaffold`: `searchActions` (buttons or a display next to the search field, e.g. number of matches, previous/next
  match) and `onSearchSubmit` (search key of the keyboard)

## [0.6.1] – 2026-09-30

### Changed

- `ContentDialog`: with a third button, the buttons are stacked (right-aligned) instead of wrapping awkwardly

## [0.6.0] – 2026-09-30

### Added

- `ContentDialog`: dialog with custom content (small form, detail list), scrolls with long content; Confirm
  does not close automatically (inputs can be checked first), optional third button on the left (e.g. “Skip”)
- `DetailRow`: detail as a small label above the value, optionally in a monospace font (fingerprints, checksums)
  and copyable
- `SecretTextField`: single password field (e.g. in a dialog) with Show/Hide
- Sample app: “Show a dialog” with all three components

## [0.5.0] – 2026-09-30

### Added

- `InfoDialog`: notice with only “OK”, long text scrolls inside the dialog (e.g. licence texts)

## [0.4.0] – 2026-09-30

### Added

- `TextFieldRow`: text field as a row of a grouped list for forms, with error text and – for passwords –
  hidden content with Show/Hide
- Texts `nd_show_secret`, `nd_hide_secret` (en/de)

## [0.3.0] – 2026-09-30

### Added

- `ActionPill`: the pill for flows without navigation (e.g. when another app picks a file) – a
  main action in the style of the active entry or just a hint, small buttons left/right as with
  `NavigationPill`

## [0.2.0] – 2026-09-30

### Added

- `ConfirmDialog` (optionally destructive) and `TextInputDialog` (with validation and preselection) in the package's style
- `RefreshBox`: pull-to-refresh whose indicator appears below the header
- `AppScaffold`: subtitle and an additional row below the title (`headerBottom`, e.g. path bar);
  the header measures its own height, the content is inset accordingly
- `isDarkTheme()` and `buildColorScheme()` public, so that apps can also pass the colours on to other theme
  systems
- Texts `nd_ok`, `nd_cancel` (en/de)

### Changed

- `SegmentedRow`: title is optional

## [0.1.0] – 2026-09-30

First version.

### Added

- Theme for Compose (`NeedanappTheme`) and Views (`Theme.Needanapp`, `NeedanappViewTheme`) from the same
  settings
- Appearance settings stored in DataStore: mode, pure black, accent source (Standard,
  Material You, custom colour with colour picker and saved colours, 9 presets), 9 palette styles,
  surface tint, gradient background, progressive blur, “Reduce effects”, UI scale, card corners,
  custom font, language
- Ready-made `AppearanceSettings` screen with collapsible sections and “Collapse all”
- `AppScaffold`: edge-to-edge, content scrolls under the header, progressive blur, search as a field in the header
- `NavigationPill`: floating pill with animated active entry, small buttons left/right with counter,
  background blur, hides when scrolling down and when the keyboard is open
- Grouped lists in the Expressive style: `SettingsGroup`, `ListRow`, `SwitchRow`, `SliderRow`, `SegmentedRow`,
  `ContentRow`
- `OptionsSheet` and `SheetAction` (bottom sheets instead of dialogs), `EmptyState`, `ColorPicker`
- All texts in English and German
- Sample app `sample`
