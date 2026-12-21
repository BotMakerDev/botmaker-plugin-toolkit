# Changelog

All notable changes to `botmaker-plugin-toolkit`.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this module uses
[semantic versioning](https://semver.org/). `release.sh` refuses to cut a version with no section here.

## [0.21.0] — 2026-12-21

### Added

- **`Asks`, a run's question drawn** (2026-12-18): `pane(question, answered)` is the body (a click on a choice, clicks
  in order numbering an ordered question with Clear to start over, a field for a plain value), `window(title)` the
  contract's `AskWindow` a run shows it in, which starts JavaFX in a run that has none. A value no line of text
  answers says to answer it by tool.

### Changed

- Built against botmaker-studio-api 0.24.0 (was 0.23.0).

## [0.20.0] — 2026-12-14

### Changed

- **Edit values previews a point where it is** (2026-12-14): `ScreenPicks.space()`, a default answering empty, says
  the parts a pick's numbers are in (a desktop's monitors); the tuple dialog draws them fitted and the point or
  rectangle on them. Before, the preview scaled to the value's own numbers, so `(10, 0)` sat at its far right.

- **A pill shows what the bot wrote by its expression** (2026-12-14, plan `2026-12-13-plugin-expressions.md` phase
  10): `Slots.raw` reads `ctx.expression(Object.class).label()`, since `ValueContext.source()` is gone; `ManagedHandle`
  and `Editors` write through `set(Object)`, which answers why not. `TestContexts.row(type, java)` answers a kept
  expression labelled with that Java when read as an `Object` or with no value seeded, as the host does.
- Built against botmaker-studio-api 0.23.0 (was 0.22.0).

### Added

- **`ManagedHandle.set(services, Expr)` and `expression(services)`** (2026-12-13, plan
  `2026-12-13-plugin-expressions.md` phase 8): a managed value built by calls is read and written as the bot writes
  it, the holder created on the first write.
- **`TestContexts.Recording` takes an `Expr`** (2026-12-13): `set(Expr)` records what it evaluates to, `expression`
  gives the seeded value as `Expr.of`, so an editor that writes by expression is tested as one that wrote a value.

### Fixed

- **A touchpad pinch zooms a `GraphCanvas`** (2026-12-02): about the fingers, as the wheel zooms about the cursor;
  the SDK's screen map ignored it before.

## [0.19.0] — 2026-11-30

### Added

- **A window comes back after a rebind** (2026-11-28): `Modals.window(services, owner, frame, body, reopenKey)`
  names what the window shows as it closes for a rebind (a dev Reload, a rebuilt jar), and the plugin's `reopen`
  holders get that key on the new copy. Every `Modals.window` and `Modals.form` is handed to the host
  (`Dialogs.keep`), so a rebind closes it before its classes go instead of leaving it to fail at its next click.
  Needs the contract with `Dialogs.keep`.

### Changed

- Built against botmaker-studio-api 0.22.0 (was 0.21.0).

## [0.18.0] — 2026-11-27

### Changed

- Built against botmaker-studio-api 0.21.0 (was 0.20.0).

## [0.17.2] — 2026-11-24

### Changed

- Built against botmaker-studio-api 0.20.0 (was 0.19.1).

## [0.17.1] — 2026-11-22

### Fixed

- A graph some of whose cards are pinned no longer draws the others far off in the layout's own space, their links
  running across the whole canvas: the cards no pin holds sit together just right of the pinned ones, tops level
  (`Placement.beside`, which `GraphCanvas` applies before pushing overlapping cards apart).

### Changed

- Built against botmaker-studio-api 0.19.1 (was 0.19.0).

## [0.17.0] — 2026-11-21

### Added

- `GraphLayout.Placement.apart(cards, held, pinned, gap)`: the placement with no card on another. Cards settle
  firmest first (just dropped, then pinned, then the rest), each one on a settled card moved to the nearest free
  place beside one. `GraphCanvas` applies it after its pins, so a card a layout puts where a pinned one sits, or a
  pinned card grown over its neighbour, is pushed off; a dropped card gives way last, and `setOnMoved` reports
  each pinned card it pushed at its new corner, so the plugin keeps it there.

### Changed

- Every file states its license and copyright by REUSE (`REUSE.toml`, `LICENSES/`), every Java source starts with
  its SPDX header, and the `reuse` workflow checks both on each push.
- Licensed under PolyForm Noncommercial 1.0.0, copyright LiQiyeDev: free for any noncommercial use, commercial use
  needs a license from LiQiyeDev. Releases up to v0.16.0 stay CC0 1.0.
- Built against botmaker-studio-api 0.19.0 (was 0.18.0).

## [0.16.0] — 2026-11-16

### Changed

- Built against botmaker-studio-api 0.18.0 (was 0.17.1).

## [0.15.1] — 2026-11-13

### Changed

- Built against botmaker-studio-api 0.17.1 (was 0.17.0).

## [0.15.0] — 2026-11-10

No consumer-visible changes since v0.14.0. The only commit is the release commit, and its diff touches only `pom.xml`, with 2 lines changed. I've left out all headings and bullets so that nothing unsupported goes into `## [Unreleased]`.

### Changed

- Built against botmaker-studio-api 0.17.0 (was 0.15.0).

## [0.14.0] — 2026-11-10

### Added

- `GraphCanvas.Frame` and `setFrames` (2026-11-09): titled boxes drawn behind groups of cards, following them as
  they are dragged; styled by `.graph-frame` and `.graph-frame-title`.

## [0.13.1] — 2026-11-01

No source changes since v0.13.0; re-released for updated upstream pins.

### Removed

- `TestContexts.Recording.withBounds` (2026-10-29): the contract's `ValueContext.bounds()` and `Bounds` are gone
  with `@Param`'s value rules.

## [0.13.0] — 2026-11-01

### Removed

- `TestContexts.Recording.withBounds` (2026-10-29): the contract's `ValueContext.bounds()` and `Bounds` are gone
  with `@Param`'s value rules.

## [0.12.0] — 2026-10-28

### Added

- **`testing.PluginTests`**: a plugin's own `mvn verify` makes the checks a host makes at load.
  `assertDeclared(MyPlugin.class)` reads `pom.xml` (`botmaker.plugin` names the class, `<name>` is set), checks the
  class is `public final`, a direct `DeclaredPlugin` with a public constructor taking no arguments, constructs it,
  and builds and asks every holder it names; every finding is listed in one `AssertionError`.
  `assertListsEveryField(MyTypes.class)` fails a `public static final` declaration its holder's method does not
  list, which a host would never see. Needs the contract's holder interfaces (0.13.0); no JUnit dependency.

## [0.11.0] — 2026-10-25

No source changes since v0.10.0; re-released for updated upstream pins.

### Changed

- **`ManagedHandle.of` takes a `ManagedMethod`, and `ManagedSet.of` a `ManagedOpenSet`** (breaking, with contract
  0.11.0's sealed `ManagedValue`). Handing either the wrong shape no longer compiles; it threw before. Type the
  plugin's field by what its steps return (`ManagedMethod<Flow> RUN = ManagedValue.method(…)…`).
  `ManagedSet.byGroup` answers empty for any set but `ofEnumGroups`.
- **`graph.GraphCanvas` is split into parts**, with its public API and behaviour unchanged. The 1343-line class
  now lays out and draws the cards, and package-private parts hold the rest: `Viewport` (zoom and pan),
  `Selection`, `CardGestures` (click, drag, box), `LinkLayer`, `DotGrid`, `Minimap` and `GraphSearch`.
- **`GraphCanvas.setFocusLinks` draws links in focus**: at rest the solid links are full and the dashed ones faint
  (15%), their labels hidden. The card under the pointer, or else the selected cards, light every link in and out of
  them, labels included, over the rest, which go faint. Off by default. A change of focus routes nothing again: it
  sets opacity, visibility and order only.
- **Links back can run back through the ranks** (`GraphLayout.Loops`):
  - `LayeredLayout.arrange(…, Loops.THROUGH)` gives each link back a lane slot in every rank between its ends and
    counts it when it orders each rank. Which links run back is decided by a walk that takes them in the order
    listed.
  - `Routes.Rules.with(Loops.THROUGH)` draws such a link out of its card's near side and back through a free gap in
    each rank, into the far side of the card it returns to. Its corners are square and rounded, and each turn in a
    channel is a step from the last.
  - A link within one rank, or onto its own card, hooks round beside it. A link from a named port still goes around.
  - `GraphCanvas.setRules` routes with them. `Loops.AROUND`, the old way, stays the default, so the flow editor is
    unchanged.
- **A layout can hand the canvas its links' paths** (`GraphLayout.Placement.paths`):
  - A plugin that lays out with a library of its own (the SDK's screen map, by ELK) gives each link's path, one
    for each edge that runs between the same two cards, in the order the edges are given.
  - The canvas draws a given path with its corners rounded, and routes the links that have none.
  - A card moved, by a drag or a pin, drops the paths of its links, and those are routed.
  - `Routes.of` takes the paths one for one with the links. The three-part `Placement` constructor stays.

### Removed

- **`graph.TreeLayout`** (breaking): the screen map, its one caller, is laid out by ELK in the SDK now.

### Fixed

- **`GraphCanvas` pans, zooms and drags smoothly**:
  - The dot grid is one region the size of the view, behind the scroller, its pattern moved with the content. It
    was the size of the graph, scaled with it, and painted again on every draw. Its dots stay one pixel at any
    zoom, and zoomed far out every other dot goes.
  - The canvas paints its own background; the content, the scroller and its viewport are clear. A PNG export is
    on that background, without the grid.
  - The view's size is set on a resize only: a binding laid the scroller out again on every scroll.
  - While a pan, the wheel's zoom or a search's zoom moves the view, cards and link labels are scaled as the
    pictures last drawn (`CacheHint.SPEED`), and drawn sharp again once it rests. Labels are drawn once and kept
    as a picture.
  - A drag's frame changes, in place, only the links whose route changed; it built every link's nodes again.
  - A link's wide click line is never painted (opacity 0, still clicked); its transparent stroke was drawn on
    every frame.

## [0.10.0] — 2026-10-23

### Changed

- **`ManagedHandle.of` takes a `ManagedMethod`, and `ManagedSet.of` a `ManagedOpenSet`** (breaking, with contract
  0.11.0's sealed `ManagedValue`). Handing either the wrong shape no longer compiles; it threw before. Type the
  plugin's field by what its steps return (`ManagedMethod<Flow> RUN = ManagedValue.method(…)…`).
  `ManagedSet.byGroup` answers empty for any set but `ofEnumGroups`.
- **`graph.GraphCanvas` is split into parts**, with its public API and behaviour unchanged. The 1343-line class
  now lays out and draws the cards, and package-private parts hold the rest: `Viewport` (zoom and pan),
  `Selection`, `CardGestures` (click, drag, box), `LinkLayer`, `DotGrid`, `Minimap` and `GraphSearch`.
- **`GraphCanvas.setFocusLinks` draws links in focus**: at rest the solid links are full and the dashed ones faint
  (15%), their labels hidden. The card under the pointer, or else the selected cards, light every link in and out of
  them, labels included, over the rest, which go faint. Off by default. A change of focus routes nothing again: it
  sets opacity, visibility and order only.
- **Links back can run back through the ranks** (`GraphLayout.Loops`):
  - `LayeredLayout.arrange(…, Loops.THROUGH)` gives each link back a lane slot in every rank between its ends and
    counts it when it orders each rank. Which links run back is decided by a walk that takes them in the order
    listed.
  - `Routes.Rules.with(Loops.THROUGH)` draws such a link out of its card's near side and back through a free gap in
    each rank, into the far side of the card it returns to. Its corners are square and rounded, and each turn in a
    channel is a step from the last.
  - A link within one rank, or onto its own card, hooks round beside it. A link from a named port still goes around.
  - `GraphCanvas.setRules` routes with them. `Loops.AROUND`, the old way, stays the default, so the flow editor is
    unchanged.
- **A layout can hand the canvas its links' paths** (`GraphLayout.Placement.paths`):
  - A plugin that lays out with a library of its own (the SDK's screen map, by ELK) gives each link's path, one
    for each edge that runs between the same two cards, in the order the edges are given.
  - The canvas draws a given path with its corners rounded, and routes the links that have none.
  - A card moved, by a drag or a pin, drops the paths of its links, and those are routed.
  - `Routes.of` takes the paths one for one with the links. The three-part `Placement` constructor stays.

### Removed

- **`graph.TreeLayout`** (breaking): the screen map, its one caller, is laid out by ELK in the SDK now.

### Fixed

- **`GraphCanvas` pans, zooms and drags smoothly**:
  - The dot grid is one region the size of the view, behind the scroller, its pattern moved with the content. It
    was the size of the graph, scaled with it, and painted again on every draw. Its dots stay one pixel at any
    zoom, and zoomed far out every other dot goes.
  - The canvas paints its own background; the content, the scroller and its viewport are clear. A PNG export is
    on that background, without the grid.
  - The view's size is set on a resize only: a binding laid the scroller out again on every scroll.
  - While a pan, the wheel's zoom or a search's zoom moves the view, cards and link labels are scaled as the
    pictures last drawn (`CacheHint.SPEED`), and drawn sharp again once it rests. Labels are drawn once and kept
    as a picture.
  - A drag's frame changes, in place, only the links whose route changed; it built every link's nodes again.
  - A link's wide click line is never painted (opacity 0, still clicked); its transparent stroke was drawn on
    every frame.

## [0.9.0] — 2026-10-18

### Added

- **`GraphCanvas` search lists its hits and zooms to one.**
  - `searchField(terms, row)` lists up to 12 hits under the field, each drawn by `row`. Each item is found by
    several terms, its name first. A name match lists above a match on another term, and the hit (`Hit`) says
    which term matched.
  - The arrows and Enter, or a click, pick a hit: its card is selected and zoomed to 1:1. Esc clears the field and
    fits the map again. Every hit is marked on the map, listed or not.
  - `zoomTo(id, scale)` centres a card at a scale, eased over a quarter second.
- **`GraphCanvas` cards move by hand.**
  - A left drag moves a card, or every selected card when it is one of them.
  - Ctrl or Shift+click adds a card to the selection or takes it out (`selection()`). A left drag on the empty canvas
    selects what its box touches. Esc, or a click on the empty canvas, clears it.
  - The canvas keeps the moved corners as pins over the layout and calls `setOnMoved`. A plugin that keeps them hands
    them back with `setPinned`. `GraphLayout.Placement.pinned` does the same outside JavaFX.
- **`GraphCanvas` view.**
  - The wheel zooms without Ctrl; Shift+wheel scrolls sideways.
  - A graph smaller than the view sits in its middle, so Fit no longer leaves it in the top-left corner.
  - A card's or a link's menu closes on a press anywhere else in the window.

- **`GraphCanvas` links and menus**: `setOnEdgeClicked` (a click on a link or its label), `setMenus` (a right-click
  menu per card and per link; a right-drag still pans), `zoomIn`/`zoomOut` about the middle, and
  `viewportProperty()`. Cards are cached as bitmaps, so panning a large graph no longer lags.

- **A graph canvas, `graph.GraphCanvas<N, E>`, for any plugin that draws a graph.** The plugin draws each card
  (`N -> Node`, measured by the canvas) and says how each edge runs (`Arrow`: from, port, to, solid or dashed, an
  optional label node). The canvas places the cards and routes the links clear of every card. It offers:
  - Ctrl+scroll zoom about the cursor, right- or middle-drag pan, and a dot grid;
  - a minimap that moves the view, and `fit()`;
  - selection (`selectedProperty`), double-click to open (`setOnOpen`), and hidable dashed links;
  - search: `find(Predicate)`, or `searchField(text)`, where Enter steps to the next match;
  - `savePng(file)`, the whole graph at 1:1. It writes the PNG itself: `javafx-swing` is not needed.

  A card new since the last `show` fades in. Colours come from `-bm-*` tokens through its own `graph.css`, in
  light and dark.
- **Layouts with no dependency** (`graph.GraphLayout`, `LayeredLayout`, `TreeLayout`, `Routes`), with no JavaFX:
  - `LayeredLayout` is the SDK flow editor's Sugiyama layout, made generic. It handles loops, keeps port order,
    and with `sweeps = 0` keeps the order you list.
  - `TreeLayout` is a tidy tree from one root. Parents are centred on their children, and subtrees collapse.
  - `Routes` draws links clear of cards: S-curves forward, rounded detours back.
  - Both layouts run right or down.

  ELK was weighed and declined: the SDK brings this module into every bot, and ELK would have brought EMF and
  Guava (8.4 MB) with it. This module still resolves nothing at `compile`.

### Release

- The SDK's screen map and flow editor build on the graph package, so the toolkit's release goes before the SDK's,
  which it already forces.

### Build

- **JavaFX 27** (2026-10-18), from 25.0.4, the contract's version; still `provided`.
- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim comes with it.

### Added

- **`ManagedSet` covers the whole open set, addressed by `Member`.** `members` answers `PluginValues.Member`s,
  and every constant is passed as one (`ITEMS.add(values, Member.of("FIRST"), item)`). New: the nested enums of a
  grouped set (`groups`, `addGroup`, `renameGroup`, `removeGroup`, `methods`, `createMethod`), `byGroup(Class,
  group)`, and a slot's constant — `picked(ctx)` reads which one the bot names, `pick(ctx, member)` writes it by
  reference.
- **`Editors.memberChoice(ctx, set, prompt)`**: a pill over an open set's constants that writes the pick by
  reference, never the first constant equal to it. A variant adds one entry writing a value of its own, such as
  `"(no flow)"`.
- **`TestContexts.call(Duration::ofMillis)` / `voidCall(Game::launchSteam)`** name a slot's call by reference,
  and `Recording.withMember(set, member)` seeds the constant a value names.

### Changed

- **`ManagedHandle.write` answers `Optional<String>`**, empty when written, and passes on the host's own refusal
  of the value (`ValueContext.write`) instead of reporting success.
- Built on contract 0.9.0, whose `PluginValues` takes a `ManagedValue` and a `Member`: a plugin using this toolkit
  needs a host on contract 0.9.0.
- **`Editors.memberChoice`** relabels its pill each time it opens, so a constant renamed in another window is
  shown by its new name; a none entry with no value to write is refused where it is declared.

### Removed

- `ManagedSet`'s `String`-member operations (a constant is a `Member`), and `TestContexts.method(Class, String,
  Class...)`: name the call by reference, `TestContexts.call(…)` / `voidCall(…)`, casting to the `Ref.Of…` an
  overloaded name means.

## [0.8.0] — 2026-10-12

### Build

- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim comes with it.

### Added

- **`ManagedSet` covers the whole open set, addressed by `Member`.** `members` answers `PluginValues.Member`s,
  and every constant is passed as one (`ITEMS.add(values, Member.of("FIRST"), item)`). New: the nested enums of a
  grouped set (`groups`, `addGroup`, `renameGroup`, `removeGroup`, `methods`, `createMethod`), `byGroup(Class,
  group)`, and a slot's constant — `picked(ctx)` reads which one the bot names, `pick(ctx, member)` writes it by
  reference.
- **`Editors.memberChoice(ctx, set, prompt)`**: a pill over an open set's constants that writes the pick by
  reference, never the first constant equal to it. A variant adds one entry writing a value of its own, such as
  `"(no flow)"`.
- **`TestContexts.call(Duration::ofMillis)` / `voidCall(Game::launchSteam)`** name a slot's call by reference,
  and `Recording.withMember(set, member)` seeds the constant a value names.

### Changed

- **`ManagedHandle.write` answers `Optional<String>`**, empty when written, and passes on the host's own refusal
  of the value (`ValueContext.write`) instead of reporting success.
- Built on contract 0.9.0, whose `PluginValues` takes a `ManagedValue` and a `Member`: a plugin using this toolkit
  needs a host on contract 0.9.0.
- **`Editors.memberChoice`** relabels its pill each time it opens, so a constant renamed in another window is
  shown by its new name; a none entry with no value to write is refused where it is declared.

### Removed

- `ManagedSet`'s `String`-member operations (a constant is a `Member`), and `TestContexts.method(Class, String,
  Class...)`: name the call by reference, `TestContexts.call(…)` / `voidCall(…)`, casting to the `Ref.Of…` an
  overloaded name means.

## [0.7.2] — 2026-10-12

No source changes since v0.7.1; re-released for updated upstream pins.

No source changes since v0.7.0; re-released for updated upstream pins.

### Added

- `ManagedSet.moveBefore(values, member, before)` declares one constant above another, so the other's
  initialiser may read it (`PluginValues.moveBefore`, contract 0.8.0).

### Changed

- `ManagedHandle.of` refuses a plugin's parameter (`ManagedValue.param`), as it refuses an open set: the
  Parameters window and the Runner edit a parameter's value.

No source changes since v0.6.1; re-released for updated upstream pins.

No source changes since v0.6.0; re-released for updated upstream pins.

### Fixed

- **0.5.0 republished.** The toolkit is 0.5.0's, unchanged, on contract 0.6.1. Tag `v0.5.0` pinned contract
  `v0.6.0`, which JitPack never built, so JitPack could not resolve it and serves nothing for 0.5.0. Depend on
  0.5.1, never 0.5.0.

## [0.7.1] — 2026-10-12

No source changes since v0.7.0; re-released for updated upstream pins.

### Added

- `ManagedSet.moveBefore(values, member, before)` declares one constant above another, so the other's
  initialiser may read it (`PluginValues.moveBefore`, contract 0.8.0).

### Changed

- `ManagedHandle.of` refuses a plugin's parameter (`ManagedValue.param`), as it refuses an open set: the
  Parameters window and the Runner edit a parameter's value.

No source changes since v0.6.1; re-released for updated upstream pins.

No source changes since v0.6.0; re-released for updated upstream pins.

### Fixed

- **0.5.0 republished.** The toolkit is 0.5.0's, unchanged, on contract 0.6.1. Tag `v0.5.0` pinned contract
  `v0.6.0`, which JitPack never built, so JitPack could not resolve it and serves nothing for 0.5.0. Depend on
  0.5.1, never 0.5.0.

## [0.7.0] — 2026-10-12

### Added

- `ManagedSet.moveBefore(values, member, before)` declares one constant above another, so the other's
  initialiser may read it (`PluginValues.moveBefore`, contract 0.8.0).

### Changed

- `ManagedHandle.of` refuses a plugin's parameter (`ManagedValue.param`), as it refuses an open set: the
  Parameters window and the Runner edit a parameter's value.

No source changes since v0.6.1; re-released for updated upstream pins.

No source changes since v0.6.0; re-released for updated upstream pins.

### Fixed

- **0.5.0 republished.** The toolkit is 0.5.0's, unchanged, on contract 0.6.1. Tag `v0.5.0` pinned contract
  `v0.6.0`, which JitPack never built, so JitPack could not resolve it and serves nothing for 0.5.0. Depend on
  0.5.1, never 0.5.0.

## [0.6.1] — 2026-10-10

No source changes since v0.6.0; re-released for updated upstream pins.

### Fixed

- **0.5.0 republished.** The toolkit is 0.5.0's, unchanged, on contract 0.6.1. Tag `v0.5.0` pinned contract
  `v0.6.0`, which JitPack never built, so JitPack could not resolve it and serves nothing for 0.5.0. Depend on
  0.5.1, never 0.5.0.

## [0.6.0] — 2026-10-10

### Fixed

- **0.5.0 republished.** The toolkit is 0.5.0's, unchanged, on contract 0.6.1. Tag `v0.5.0` pinned contract
  `v0.6.0`, which JitPack never built, so JitPack could not resolve it and serves nothing for 0.5.0. Depend on
  0.5.1, never 0.5.0.

## [0.5.0] — 2026-10-10

### Changed

- `ManagedHandle.write`'s refusal names the value by its constant (`"flow layout"` for `…$Id.FLOW_LAYOUT`),
  now that every managed id is a typed one.

### Fixed

- v0.4.0 cannot be resolved: its pom pins the contract as `0.5.0`, which JitPack builds separately from tag
  `v0.5.0`, and that build failed. This release pins the contract by its tag name. No source changes since
  v0.4.0; its notes follow.

## [0.4.0] — 2026-10-06

### Changed

- The pom carries a real version and names the contract's version, so a tag's pom says what it was built
  against; `.deps.env` is gone and JitPack runs a plain `mvn install` (umbrella
  `docs/refactor/43-real-versions.md`).

## [0.3.2] — 2026-10-06

### Changed

- Published as `com.github.BotMakerDev:botmaker-plugin-toolkit` (was `com.github.LiQiyeDev`). Tags already
  built under the old groupId still resolve under it.

## [0.3.1] — 2026-10-05

No source changes since v0.3.0; re-released for updated upstream pins.

### Added

- **`Async.load(name, work, onDone[, onFailure])` and `Async.run(name, work, then)`**: slow work on a daemon
  thread, its answer back on the JavaFX thread; a throw reaches `onFailure` as one sentence instead of leaving
  a window on "Loading…". `Modals.gallery` now shows that sentence when its scan fails.
- **`Modals.window(services, [owner,] frame, body)`**: a plugin's whole window — a manager, a canvas, a
  checklist — themed and owned, returned unshown so the caller picks `show()` or `showAndWait()`.
  `Modals.Frame` says its title, opening size, minimum size and modality; it reopens at the size it last
  closed at in the session.
- **`Styles.pick(node, chosen, among…)`**: one class of a set at a time, for a status line that turns from
  `WARNING_TEXT` to `OK_TEXT` — adding without removing leaves both, and the stylesheet decides.
- **`ManagedSet<E>`**: one `@Managed` open set changed from a plugin's window — `members`, `read`, `add`,
  `uses`, `rename`, `repoint`, `remove` — addressed by the plugin's own `ManagedValue<E>`, so no set id is
  spelled and `add` takes an `E`. It links only contract members v0.3.1 already has.

No source changes since v0.2.0; re-released for updated upstream pins.

### Added

- **`Modals.form` and `Modals.gallery` take a `StudioServices`** as well as a `ValueContext`, for a window
  with no value behind it (a checklist row that sets something of its own). Themed and owned the same way.

### Removed

- **Members no plugin called** (audit, 2026-09-28): `Editors.bounded`, `Editors.choice` (use `choiceSlot`),
  `Fields.duration`, `Modals.numbers` (replaced by the tuple dialog), `Modals.chooser` (use `gallery`),
  `Modals.Gallery.pictures`, both `Pills.menu` overloads (use `bare` + `onOpen`), `Region.right`/`bottom`/
  `isEmpty`, and `ScreenPicks.color` (an implementation drops its override).
- **No longer public**: `Fields.integer`, `Fields.bounded`, `Modals.tuple`, `Modals.program`, `Thumbnail.of`,
  `ZoomPan.MIN_ZOOM`/`MAX_ZOOM` — each is part of a widget here and had no caller outside it.

- **`Types`, `AbstractStudioPlugin` and `AbstractPluginType`.** Declaring a plugin and its types is the
  contract's now, by steps and method references: `StudioPlugin.id(…)` on `DeclaredPlugin` instead of the
  `build…` hooks, `PluginType.value(…)`/`ComponentType.part(…)` instead of `Types.editable`/`enumType`/`call`/
  `record` and the `method`/`constructor`/`constant` string lookups, `Drawn` instead of `Types.Drawn`.

### Added

- **`Fields.stepped(field, step)`**: ▲/▼ beside a text field, the arrow keys and the wheel over it, Shift
  held reported — what a step means is the caller's. The tuple dialog uses it, and its ▲/▼ now honour Shift.
- **`Slots.sourceOr(ctx, prompt)`**: the expression as written, or `prompt` for an empty slot — the second
  half of every pill label.

- **`Types`**: a type declared as one expression instead of one class. `Types.editable(type, fresh, editor)`
  (with `.preview`, `.freshCall`, `.writtenAs(call)`), `Types.enumType(type, editor)` (fresh = the first
  constant), `Types.record(Class)` (a record's canonical constructor: parts, components and build all derived,
  so `build(components(v))` equals `v` by construction) and `Types.call(type, factory, components, build)`
  (parts derived from the factory, a varargs tail as its element type; `.constants(Field...)`). The lookups
  `method`, `constructor`, `constant` and `parts`, and the part readers `whole`, `count`, `number`, `text`,
  `flag`, `part`, `each`, are public here — every plugin had its own copy. An editor is passed as
  `() -> MyEditors::point` (`Types.Drawn`): the outer lambda links no JavaFX, so a headless host can still
  build the type list.
- **`Modals.owner(services)`**: the window a plugin's own window belongs to, or `null` — the SDK spelled
  `services.dialogs().ownerWindow().orElse(null)` seventeen times.
- **`AbstractStudioPlugin.buildComponentTypes()` and `buildManagedValues()`**, memoised like the other hooks.

- **`ManagedHandle<T>`**: one `@Managed` value, read and written from a plugin's window with no id spelled
  and no cast — `open`, `openOrCreate` (asks the host for the holder first), `read` (a `T`), `readable`,
  `write` (creates when missing; answers the sentence to show, or null). Every step is total.

- **`ScreenPicks.choices()`** — where a pick can be made, each a picker bound to it; a tuple pill lists them
  in its own menu (*Edit values…*, a separator, then the surfaces) instead of a "Pick on screen…" entry that
  opened a second menu. Empty by default.
- **`Modals.tuple`** — the reworked *Edit values…* dialog: a ▲/▼ stepper per number (arrows and the wheel,
  Shift for 10), a to-scale drawing (a point on a grid, a size box, a rectangle in its frame), a rectangle's
  right and bottom, and pasting `x, y` or `x, y, w, h` into any field fills them all. `Editors.Pick.heading()`.
- **`Styles.SWITCH`** — an on/off toggle whose state shows in its colour (the host draws off red, on green).
- **`TestContexts.Recording.withBounds`** — what `ValueContext.bounds()` answers; the stub does not clamp, so
  a test catches an editor that ignores the range.

### Changed

- **`Styles` implements the contract's `StyleClasses`** and declares no name of its own; every constant is
  still reachable as `Styles.X`.
- **`AbstractPluginType`'s part readers delegate to `Types`.**

- **`AbstractPluginType` does not implement `EditableType`** (contract 0.3.0), and its example says so: a
  subclass that draws its type adds `implements EditableType<T>`.

## [0.3.0] — 2026-10-05

### Added

- **`Async.load(name, work, onDone[, onFailure])` and `Async.run(name, work, then)`**: slow work on a daemon
  thread, its answer back on the JavaFX thread; a throw reaches `onFailure` as one sentence instead of leaving
  a window on "Loading…". `Modals.gallery` now shows that sentence when its scan fails.
- **`Modals.window(services, [owner,] frame, body)`**: a plugin's whole window — a manager, a canvas, a
  checklist — themed and owned, returned unshown so the caller picks `show()` or `showAndWait()`.
  `Modals.Frame` says its title, opening size, minimum size and modality; it reopens at the size it last
  closed at in the session.
- **`Styles.pick(node, chosen, among…)`**: one class of a set at a time, for a status line that turns from
  `WARNING_TEXT` to `OK_TEXT` — adding without removing leaves both, and the stylesheet decides.
- **`ManagedSet<E>`**: one `@Managed` open set changed from a plugin's window — `members`, `read`, `add`,
  `uses`, `rename`, `repoint`, `remove` — addressed by the plugin's own `ManagedValue<E>`, so no set id is
  spelled and `add` takes an `E`. It links only contract members v0.3.1 already has.

No source changes since v0.2.0; re-released for updated upstream pins.

### Added

- **`Modals.form` and `Modals.gallery` take a `StudioServices`** as well as a `ValueContext`, for a window
  with no value behind it (a checklist row that sets something of its own). Themed and owned the same way.

### Removed

- **Members no plugin called** (audit, 2026-09-28): `Editors.bounded`, `Editors.choice` (use `choiceSlot`),
  `Fields.duration`, `Modals.numbers` (replaced by the tuple dialog), `Modals.chooser` (use `gallery`),
  `Modals.Gallery.pictures`, both `Pills.menu` overloads (use `bare` + `onOpen`), `Region.right`/`bottom`/
  `isEmpty`, and `ScreenPicks.color` (an implementation drops its override).
- **No longer public**: `Fields.integer`, `Fields.bounded`, `Modals.tuple`, `Modals.program`, `Thumbnail.of`,
  `ZoomPan.MIN_ZOOM`/`MAX_ZOOM` — each is part of a widget here and had no caller outside it.

- **`Types`, `AbstractStudioPlugin` and `AbstractPluginType`.** Declaring a plugin and its types is the
  contract's now, by steps and method references: `StudioPlugin.id(…)` on `DeclaredPlugin` instead of the
  `build…` hooks, `PluginType.value(…)`/`ComponentType.part(…)` instead of `Types.editable`/`enumType`/`call`/
  `record` and the `method`/`constructor`/`constant` string lookups, `Drawn` instead of `Types.Drawn`.

### Added

- **`Fields.stepped(field, step)`**: ▲/▼ beside a text field, the arrow keys and the wheel over it, Shift
  held reported — what a step means is the caller's. The tuple dialog uses it, and its ▲/▼ now honour Shift.
- **`Slots.sourceOr(ctx, prompt)`**: the expression as written, or `prompt` for an empty slot — the second
  half of every pill label.

- **`Types`**: a type declared as one expression instead of one class. `Types.editable(type, fresh, editor)`
  (with `.preview`, `.freshCall`, `.writtenAs(call)`), `Types.enumType(type, editor)` (fresh = the first
  constant), `Types.record(Class)` (a record's canonical constructor: parts, components and build all derived,
  so `build(components(v))` equals `v` by construction) and `Types.call(type, factory, components, build)`
  (parts derived from the factory, a varargs tail as its element type; `.constants(Field...)`). The lookups
  `method`, `constructor`, `constant` and `parts`, and the part readers `whole`, `count`, `number`, `text`,
  `flag`, `part`, `each`, are public here — every plugin had its own copy. An editor is passed as
  `() -> MyEditors::point` (`Types.Drawn`): the outer lambda links no JavaFX, so a headless host can still
  build the type list.
- **`Modals.owner(services)`**: the window a plugin's own window belongs to, or `null` — the SDK spelled
  `services.dialogs().ownerWindow().orElse(null)` seventeen times.
- **`AbstractStudioPlugin.buildComponentTypes()` and `buildManagedValues()`**, memoised like the other hooks.

- **`ManagedHandle<T>`**: one `@Managed` value, read and written from a plugin's window with no id spelled
  and no cast — `open`, `openOrCreate` (asks the host for the holder first), `read` (a `T`), `readable`,
  `write` (creates when missing; answers the sentence to show, or null). Every step is total.

- **`ScreenPicks.choices()`** — where a pick can be made, each a picker bound to it; a tuple pill lists them
  in its own menu (*Edit values…*, a separator, then the surfaces) instead of a "Pick on screen…" entry that
  opened a second menu. Empty by default.
- **`Modals.tuple`** — the reworked *Edit values…* dialog: a ▲/▼ stepper per number (arrows and the wheel,
  Shift for 10), a to-scale drawing (a point on a grid, a size box, a rectangle in its frame), a rectangle's
  right and bottom, and pasting `x, y` or `x, y, w, h` into any field fills them all. `Editors.Pick.heading()`.
- **`Styles.SWITCH`** — an on/off toggle whose state shows in its colour (the host draws off red, on green).
- **`TestContexts.Recording.withBounds`** — what `ValueContext.bounds()` answers; the stub does not clamp, so
  a test catches an editor that ignores the range.

### Changed

- **`Styles` implements the contract's `StyleClasses`** and declares no name of its own; every constant is
  still reachable as `Styles.X`.
- **`AbstractPluginType`'s part readers delegate to `Types`.**

- **`AbstractPluginType` does not implement `EditableType`** (contract 0.3.0), and its example says so: a
  subclass that draws its type adds `implements EditableType<T>`.

## [0.2.1] — 2026-10-01

No source changes since v0.2.0; re-released for updated upstream pins.

### Added

- **`Modals.form` and `Modals.gallery` take a `StudioServices`** as well as a `ValueContext`, for a window
  with no value behind it (a checklist row that sets something of its own). Themed and owned the same way.

### Removed

- **Members no plugin called** (audit, 2026-09-28): `Editors.bounded`, `Editors.choice` (use `choiceSlot`),
  `Fields.duration`, `Modals.numbers` (replaced by the tuple dialog), `Modals.chooser` (use `gallery`),
  `Modals.Gallery.pictures`, both `Pills.menu` overloads (use `bare` + `onOpen`), `Region.right`/`bottom`/
  `isEmpty`, and `ScreenPicks.color` (an implementation drops its override).
- **No longer public**: `Fields.integer`, `Fields.bounded`, `Modals.tuple`, `Modals.program`, `Thumbnail.of`,
  `ZoomPan.MIN_ZOOM`/`MAX_ZOOM` — each is part of a widget here and had no caller outside it.

- **`Types`, `AbstractStudioPlugin` and `AbstractPluginType`.** Declaring a plugin and its types is the
  contract's now, by steps and method references: `StudioPlugin.id(…)` on `DeclaredPlugin` instead of the
  `build…` hooks, `PluginType.value(…)`/`ComponentType.part(…)` instead of `Types.editable`/`enumType`/`call`/
  `record` and the `method`/`constructor`/`constant` string lookups, `Drawn` instead of `Types.Drawn`.

### Added

- **`Fields.stepped(field, step)`**: ▲/▼ beside a text field, the arrow keys and the wheel over it, Shift
  held reported — what a step means is the caller's. The tuple dialog uses it, and its ▲/▼ now honour Shift.
- **`Slots.sourceOr(ctx, prompt)`**: the expression as written, or `prompt` for an empty slot — the second
  half of every pill label.

- **`Types`**: a type declared as one expression instead of one class. `Types.editable(type, fresh, editor)`
  (with `.preview`, `.freshCall`, `.writtenAs(call)`), `Types.enumType(type, editor)` (fresh = the first
  constant), `Types.record(Class)` (a record's canonical constructor: parts, components and build all derived,
  so `build(components(v))` equals `v` by construction) and `Types.call(type, factory, components, build)`
  (parts derived from the factory, a varargs tail as its element type; `.constants(Field...)`). The lookups
  `method`, `constructor`, `constant` and `parts`, and the part readers `whole`, `count`, `number`, `text`,
  `flag`, `part`, `each`, are public here — every plugin had its own copy. An editor is passed as
  `() -> MyEditors::point` (`Types.Drawn`): the outer lambda links no JavaFX, so a headless host can still
  build the type list.
- **`Modals.owner(services)`**: the window a plugin's own window belongs to, or `null` — the SDK spelled
  `services.dialogs().ownerWindow().orElse(null)` seventeen times.
- **`AbstractStudioPlugin.buildComponentTypes()` and `buildManagedValues()`**, memoised like the other hooks.

- **`ManagedHandle<T>`**: one `@Managed` value, read and written from a plugin's window with no id spelled
  and no cast — `open`, `openOrCreate` (asks the host for the holder first), `read` (a `T`), `readable`,
  `write` (creates when missing; answers the sentence to show, or null). Every step is total.

- **`ScreenPicks.choices()`** — where a pick can be made, each a picker bound to it; a tuple pill lists them
  in its own menu (*Edit values…*, a separator, then the surfaces) instead of a "Pick on screen…" entry that
  opened a second menu. Empty by default.
- **`Modals.tuple`** — the reworked *Edit values…* dialog: a ▲/▼ stepper per number (arrows and the wheel,
  Shift for 10), a to-scale drawing (a point on a grid, a size box, a rectangle in its frame), a rectangle's
  right and bottom, and pasting `x, y` or `x, y, w, h` into any field fills them all. `Editors.Pick.heading()`.
- **`Styles.SWITCH`** — an on/off toggle whose state shows in its colour (the host draws off red, on green).
- **`TestContexts.Recording.withBounds`** — what `ValueContext.bounds()` answers; the stub does not clamp, so
  a test catches an editor that ignores the range.

### Changed

- **`Styles` implements the contract's `StyleClasses`** and declares no name of its own; every constant is
  still reachable as `Styles.X`.
- **`AbstractPluginType`'s part readers delegate to `Types`.**

- **`AbstractPluginType` does not implement `EditableType`** (contract 0.3.0), and its example says so: a
  subclass that draws its type adds `implements EditableType<T>`.

## [0.2.0] — 2026-09-29

### Added

- **`Modals.form` and `Modals.gallery` take a `StudioServices`** as well as a `ValueContext`, for a window
  with no value behind it (a checklist row that sets something of its own). Themed and owned the same way.

### Removed

- **Members no plugin called** (audit, 2026-09-28): `Editors.bounded`, `Editors.choice` (use `choiceSlot`),
  `Fields.duration`, `Modals.numbers` (replaced by the tuple dialog), `Modals.chooser` (use `gallery`),
  `Modals.Gallery.pictures`, both `Pills.menu` overloads (use `bare` + `onOpen`), `Region.right`/`bottom`/
  `isEmpty`, and `ScreenPicks.color` (an implementation drops its override).
- **No longer public**: `Fields.integer`, `Fields.bounded`, `Modals.tuple`, `Modals.program`, `Thumbnail.of`,
  `ZoomPan.MIN_ZOOM`/`MAX_ZOOM` — each is part of a widget here and had no caller outside it.

- **`Types`, `AbstractStudioPlugin` and `AbstractPluginType`.** Declaring a plugin and its types is the
  contract's now, by steps and method references: `StudioPlugin.id(…)` on `DeclaredPlugin` instead of the
  `build…` hooks, `PluginType.value(…)`/`ComponentType.part(…)` instead of `Types.editable`/`enumType`/`call`/
  `record` and the `method`/`constructor`/`constant` string lookups, `Drawn` instead of `Types.Drawn`.

### Added

- **`Fields.stepped(field, step)`**: ▲/▼ beside a text field, the arrow keys and the wheel over it, Shift
  held reported — what a step means is the caller's. The tuple dialog uses it, and its ▲/▼ now honour Shift.
- **`Slots.sourceOr(ctx, prompt)`**: the expression as written, or `prompt` for an empty slot — the second
  half of every pill label.

- **`Types`**: a type declared as one expression instead of one class. `Types.editable(type, fresh, editor)`
  (with `.preview`, `.freshCall`, `.writtenAs(call)`), `Types.enumType(type, editor)` (fresh = the first
  constant), `Types.record(Class)` (a record's canonical constructor: parts, components and build all derived,
  so `build(components(v))` equals `v` by construction) and `Types.call(type, factory, components, build)`
  (parts derived from the factory, a varargs tail as its element type; `.constants(Field...)`). The lookups
  `method`, `constructor`, `constant` and `parts`, and the part readers `whole`, `count`, `number`, `text`,
  `flag`, `part`, `each`, are public here — every plugin had its own copy. An editor is passed as
  `() -> MyEditors::point` (`Types.Drawn`): the outer lambda links no JavaFX, so a headless host can still
  build the type list.
- **`Modals.owner(services)`**: the window a plugin's own window belongs to, or `null` — the SDK spelled
  `services.dialogs().ownerWindow().orElse(null)` seventeen times.
- **`AbstractStudioPlugin.buildComponentTypes()` and `buildManagedValues()`**, memoised like the other hooks.

- **`ManagedHandle<T>`**: one `@Managed` value, read and written from a plugin's window with no id spelled
  and no cast — `open`, `openOrCreate` (asks the host for the holder first), `read` (a `T`), `readable`,
  `write` (creates when missing; answers the sentence to show, or null). Every step is total.

- **`ScreenPicks.choices()`** — where a pick can be made, each a picker bound to it; a tuple pill lists them
  in its own menu (*Edit values…*, a separator, then the surfaces) instead of a "Pick on screen…" entry that
  opened a second menu. Empty by default.
- **`Modals.tuple`** — the reworked *Edit values…* dialog: a ▲/▼ stepper per number (arrows and the wheel,
  Shift for 10), a to-scale drawing (a point on a grid, a size box, a rectangle in its frame), a rectangle's
  right and bottom, and pasting `x, y` or `x, y, w, h` into any field fills them all. `Editors.Pick.heading()`.
- **`Styles.SWITCH`** — an on/off toggle whose state shows in its colour (the host draws off red, on green).
- **`TestContexts.Recording.withBounds`** — what `ValueContext.bounds()` answers; the stub does not clamp, so
  a test catches an editor that ignores the range.

### Changed

- **`Styles` implements the contract's `StyleClasses`** and declares no name of its own; every constant is
  still reachable as `Styles.X`.
- **`AbstractPluginType`'s part readers delegate to `Types`.**

- **`AbstractPluginType` does not implement `EditableType`** (contract 0.3.0), and its example says so: a
  subclass that draws its type adds `implements EditableType<T>`.

## [0.1.9] — 2026-09-27

### Added

- **`TestContexts.Recording.withArgument(index, value)`**: a test slot's neighbours, answered through
  `SlotContext.argumentValue`.

## [0.1.8] — 2026-09-26

No source changes since v0.1.7; re-released for updated upstream pins.

### Changed

- **`TestContexts` takes classes and methods, not names** (contract 0.3.0). `row(Class, source)`,
  `typedSlot(Class, source)`, `withType(Class)`, and `slot(Executable, argIndex, source)`, which types the
  slot as that parameter (the component type in a varargs tail); `method(owner, name, parameters…)` finds
  the `Executable`. A `null` type or call is one the host could not resolve — the case a type- or
  call-keyed editor must decline.

### Removed

- **JavaPoet — this module now resolves nothing.** It was the only dependency a plugin ever pulled in
  through the toolkit, taken in 2026-08-28 because `Source` had to emit Java. A value crosses as a value
  now and the host spells it, so what was left of `Source` used JavaPoet for a `CodeBlock` with no caller
  and a `ClassName.get(Class)` that is `Class.getCanonicalName()`. Both of this module's dependencies are
  `provided`, which is a version conflict a plugin author can no longer have.
- **`Codecs`** — `of`, `ofEnum`, `or` and `seeded`, with the `ValueCodec` they built. The last three had
  **zero callers anywhere in the repository**, and the four string methods stopped being read when storage
  stopped being text.
- **`CallSites`** — 116 lines of `Predicate<ValueContext>` construction with no JavaFX in it. It is
  `SlotEditor.forCall` and `SlotEditor.forType` on the contract now: *which slot an editor claims* is
  contract vocabulary, the same argument that put `SlotEditor.of` there.
- **Nine of `Slots`' eleven methods** — `arguments`, `ints`, `literal`, `isNumber`, `holdsNumbers`,
  `stringLiteral`, `quote`, `writeConstructor`, `write`, `writeText`. They parsed the Java the contract used
  to hand over, and between them they were a second copy of the host's depth-zero split, two of the
  project's three numeric-literal strippers, and a weaker string unescaper. `raw` and `isEmpty` survive for
  the one thing a typed value cannot answer: showing an expression the grammar could not decode.
- **`Source`, whole** — it wrote Java for a plugin: literals, type names, calls. Its last callers were the
  SDK's macro recorder, which the host replaced, and `TestContexts.setSource`, which the contract no longer
  has.
- **`Editors.gallery`** — a picture chooser that wrote the picked cell's value as Java text. Nothing called
  it; the SDK's editors use `Modals.gallery` and hand the host a value.
- **`TestContexts`' text half** — `written()`, `imports()`, `withEnclosingSource`, `enclosingReplacement()`,
  with the contract members they stood in for (`setSource`, `enclosingCall`, `replaceEnclosingCall`).
  `withRun` takes `SlotRun.Element`s or values, and `runReplacement()` is the list of values handed back.
- **`Values`' whole `List<String>` half** — `at`, `intAt`, `doubleAt`, `ints`, `of`, `isBlank`. It read a
  wire form the contract deleted on 2026-09-20, and its javadoc pointed at a method that went with it.
- **`Editors.pickWith` and the `static ScreenPicks` behind it.** One field shared by every plugin in the
  process, last writer winning silently. `tuplePill` takes the picker as an argument now.
- **`AbstractStudioPlugin.buildParameters()` and the `parameters(String)` it memoised.** The contract
  surface they overrode is deleted: nothing ever declared a parameter group, so the host read back a
  pre-2026-09-17 project's JSON and nothing else. A parameter is a `@Param` field in the bot's own Java, and
  a plugin that wants a row of its own puts one in the file it ships. This class now memoises three
  contributions rather than four.

### Added

- **`AbstractPluginType<T>`** — holds the type's own `Class` and reads components back as `whole(parts, 0)`,
  `text(parts, 1)` and so on, each degrading rather than throwing. Optional, like everything here. It
  deliberately does **not** implement `ComponentType`: a type may be picked without being taken apart, and
  taken apart without ever being picked.

### Changed

- **Every editor reads a value instead of parsing source.** `Editors` goes through
  `ValueContext.value(Class)` and `set(Object)`, so the pairs that existed only to span two encodings —
  `text`/`textSlot`, `choice`/`choiceSlot`, `numbers`/`tuplePill` — collapse into one method each.
- **`Editors.flag` no longer asks the host to import a class called `true`.** It wrote
  `Slots.write(ctx, "true", "true")`, and the second argument landed in the varargs tail that means
  *imports needed* — a leftover from the `storedForm` parameter deleted on 2026-09-20. `set(Object)` has no
  tail for it to fall into.
- **`Editors.tuplePill(ctx, ComponentType, TupleSpec, ScreenPicks)`.** The arity used to be stated three
  times with nothing checking them — a `Class<?>` on the spec, a `labels.length`, and whichever
  `writeConstructor` call each pick arm made — so a `labels` array one short wrote a `Rect` with three
  arguments. It is `componentTypes().size()` now, and labels are naming only.
- **`AbstractStudioPlugin.buildTypes()`** replaces `buildValueTypes()`, and `catalog()` loses the
  `pinnedVersion` argument this class was already memoising away.
- **`Editors.gallery` writes through `setSource`.** A gallery item's value is an expression that *names*
  something the bot declares — `Pictures.ORE` — so it was going through `set(Object)` and would have been
  written back as a quoted string, inlining the reference the whole managed picture set is built on.
- **`Editors.tupleLabel` asks for the value before it checks the source.** It tested `Slots.isEmpty(ctx)`
  first, so a context holding a decoded value but no source text answered the placeholder — which reads to
  a user as *nothing chosen* over a value they had just picked. A value is the authoritative answer
  wherever there is one; source is what is left when there is not.
- **`TestContexts.Recording` records the value, not a spelling.** `withValue(Object)` seeds what
  `value(Class)` answers and `value()` reads back what an editor wrote; the stub owns no grammar and does
  not pretend to. It also answers a primitive's `qualifiedName()` correctly, which the old "has it got a
  dot in it" test read as unresolved — so a widget asking `TypeRef.is(int.class)` never matched an `int`.
- **Recompiled against the contract's new packages.** `SlotEditor`, `SlotContext`, `SlotRun`,
  `ValueContext` and `TypeRef` are `com.botmaker.plugin.api.slot` now, the parameter types are
  `…api.parameters`, the toolbar types are `…api.toolbar` and the source types are `…api.source`. Imports
  only — no toolkit type, method or behaviour changed. The table in `botmaker-studio-api`'s changelog is the
  one to repoint an import from.

## [0.1.7] — 2026-09-23

### Removed

- **JavaPoet — this module now resolves nothing.** It was the only dependency a plugin ever pulled in
  through the toolkit, taken in 2026-08-28 because `Source` had to emit Java. A value crosses as a value
  now and the host spells it, so what was left of `Source` used JavaPoet for a `CodeBlock` with no caller
  and a `ClassName.get(Class)` that is `Class.getCanonicalName()`. Both of this module's dependencies are
  `provided`, which is a version conflict a plugin author can no longer have.
- **`Codecs`** — `of`, `ofEnum`, `or` and `seeded`, with the `ValueCodec` they built. The last three had
  **zero callers anywhere in the repository**, and the four string methods stopped being read when storage
  stopped being text.
- **`CallSites`** — 116 lines of `Predicate<ValueContext>` construction with no JavaFX in it. It is
  `SlotEditor.forCall` and `SlotEditor.forType` on the contract now: *which slot an editor claims* is
  contract vocabulary, the same argument that put `SlotEditor.of` there.
- **Nine of `Slots`' eleven methods** — `arguments`, `ints`, `literal`, `isNumber`, `holdsNumbers`,
  `stringLiteral`, `quote`, `writeConstructor`, `write`, `writeText`. They parsed the Java the contract used
  to hand over, and between them they were a second copy of the host's depth-zero split, two of the
  project's three numeric-literal strippers, and a weaker string unescaper. `raw` and `isEmpty` survive for
  the one thing a typed value cannot answer: showing an expression the grammar could not decode.
- **`Source`, whole** — it wrote Java for a plugin: literals, type names, calls. Its last callers were the
  SDK's macro recorder, which the host replaced, and `TestContexts.setSource`, which the contract no longer
  has.
- **`Editors.gallery`** — a picture chooser that wrote the picked cell's value as Java text. Nothing called
  it; the SDK's editors use `Modals.gallery` and hand the host a value.
- **`TestContexts`' text half** — `written()`, `imports()`, `withEnclosingSource`, `enclosingReplacement()`,
  with the contract members they stood in for (`setSource`, `enclosingCall`, `replaceEnclosingCall`).
  `withRun` takes `SlotRun.Element`s or values, and `runReplacement()` is the list of values handed back.
- **`Values`' whole `List<String>` half** — `at`, `intAt`, `doubleAt`, `ints`, `of`, `isBlank`. It read a
  wire form the contract deleted on 2026-09-20, and its javadoc pointed at a method that went with it.
- **`Editors.pickWith` and the `static ScreenPicks` behind it.** One field shared by every plugin in the
  process, last writer winning silently. `tuplePill` takes the picker as an argument now.
- **`AbstractStudioPlugin.buildParameters()` and the `parameters(String)` it memoised.** The contract
  surface they overrode is deleted: nothing ever declared a parameter group, so the host read back a
  pre-2026-09-17 project's JSON and nothing else. A parameter is a `@Param` field in the bot's own Java, and
  a plugin that wants a row of its own puts one in the file it ships. This class now memoises three
  contributions rather than four.

### Added

- **`AbstractPluginType<T>`** — holds the type's own `Class` and reads components back as `whole(parts, 0)`,
  `text(parts, 1)` and so on, each degrading rather than throwing. Optional, like everything here. It
  deliberately does **not** implement `ComponentType`: a type may be picked without being taken apart, and
  taken apart without ever being picked.

### Changed

- **Every editor reads a value instead of parsing source.** `Editors` goes through
  `ValueContext.value(Class)` and `set(Object)`, so the pairs that existed only to span two encodings —
  `text`/`textSlot`, `choice`/`choiceSlot`, `numbers`/`tuplePill` — collapse into one method each.
- **`Editors.flag` no longer asks the host to import a class called `true`.** It wrote
  `Slots.write(ctx, "true", "true")`, and the second argument landed in the varargs tail that means
  *imports needed* — a leftover from the `storedForm` parameter deleted on 2026-09-20. `set(Object)` has no
  tail for it to fall into.
- **`Editors.tuplePill(ctx, ComponentType, TupleSpec, ScreenPicks)`.** The arity used to be stated three
  times with nothing checking them — a `Class<?>` on the spec, a `labels.length`, and whichever
  `writeConstructor` call each pick arm made — so a `labels` array one short wrote a `Rect` with three
  arguments. It is `componentTypes().size()` now, and labels are naming only.
- **`AbstractStudioPlugin.buildTypes()`** replaces `buildValueTypes()`, and `catalog()` loses the
  `pinnedVersion` argument this class was already memoising away.
- **`Editors.gallery` writes through `setSource`.** A gallery item's value is an expression that *names*
  something the bot declares — `Pictures.ORE` — so it was going through `set(Object)` and would have been
  written back as a quoted string, inlining the reference the whole managed picture set is built on.
- **`Editors.tupleLabel` asks for the value before it checks the source.** It tested `Slots.isEmpty(ctx)`
  first, so a context holding a decoded value but no source text answered the placeholder — which reads to
  a user as *nothing chosen* over a value they had just picked. A value is the authoritative answer
  wherever there is one; source is what is left when there is not.
- **`TestContexts.Recording` records the value, not a spelling.** `withValue(Object)` seeds what
  `value(Class)` answers and `value()` reads back what an editor wrote; the stub owns no grammar and does
  not pretend to. It also answers a primitive's `qualifiedName()` correctly, which the old "has it got a
  dot in it" test read as unresolved — so a widget asking `TypeRef.is(int.class)` never matched an `int`.
- **Recompiled against the contract's new packages.** `SlotEditor`, `SlotContext`, `SlotRun`,
  `ValueContext` and `TypeRef` are `com.botmaker.plugin.api.slot` now, the parameter types are
  `…api.parameters`, the toolbar types are `…api.toolbar` and the source types are `…api.source`. Imports
  only — no toolkit type, method or behaviour changed. The table in `botmaker-studio-api`'s changelog is the
  one to repoint an import from.

## [0.1.6] — 2026-09-21

### Changed

- **Recompiled against the contract's new packages.** `SlotEditor`, `SlotContext`, `SlotRun`,
  `ValueContext` and `TypeRef` are `com.botmaker.plugin.api.slot` now, the parameter types are
  `…api.parameters`, the toolbar types are `…api.toolbar` and the source types are `…api.source`. Imports
  only — no toolkit type, method or behaviour changed. The table in `botmaker-studio-api`'s changelog is the
  one to repoint an import from.

## [0.1.5] — 2026-09-21

### Changed

- **A value is Java source everywhere, so `Slots` no longer branches.** `raw`, `ints`, `holdsNumbers`,
  `writeConstructor`, `write` and `writeText` each had two halves — the slot's Java expression, and a
  Parameters row's stored strings — and asked `ValueContext.asSlot()` to choose. A row holds the same
  expression a slot does now, so there is one answer and no question. **`Slots.write` loses its
  `storedForm` argument**: it was the second spelling (`Diablo IV` beside
  `CaptureSource.window("Diablo IV")`), and there is one spelling.
- **`Editors.text` and `Editors.choice` write Java.** Both wrote the characters themselves into a row and
  had a `*Slot` twin that wrote a literal; each pair is now one member. `Editors.bounded` and
  `Editors.gallery` follow, and a `Thumbnail`'s `value` is the expression written into the bot's source.
- **`TestContexts.row(String, String...)` is `row(String, String)`** — one Java expression, not a row of
  stored items — and `Recording.written()` answers that expression. `Recording.replacement()` is gone with
  the distinction it named, and `withRun` is read back through `siblingRun()`.

### Removed

- **`Editors.numbers` and `Editors.region`.** Both were the row-only half of `Editors.tuplePill`, which
  draws the same pill over the same numbers and is what every caller already used.

No source changes since v0.1.3; re-released for updated upstream pins.

No source changes since v0.1.2; re-released for updated upstream pins.

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.
- **`Source.stringValue(String)` and `Source.characterValue(String)`** — the escaping read backwards. A
  plugin's `ValueCodec.valueOfLiteral` has to undo exactly what its `literal` wrote, and an inverse kept in a
  different file from the thing it inverts drifts silently in the direction that hurts: the value is written
  correctly and then read as nothing, so the editor shows a cell it refuses to edit. Strict, so a
  concatenation or a spelling this class never emits answers empty and the host shows the source as it
  stands.

### Changed

- **`Codecs.of` takes four functions, not three**, the fourth being `valueOfLiteral` — the contract's reader,
  which has no default any more. There is deliberately no three-argument form: the one that existed defaulted
  the reader to *I do not recognise this*, which is how eight of the seventeen shipped value types came to be
  write-only. **`Codecs.ofEnum` supplies the inverse itself**, since the spelling is its own; it checks the
  constant name against what `parse` answers rather than trusting it, because these parsers are total and
  fall back, and reading `Direction.UP` as `NORTH` would replace a value the user wrote with one they did
  not. `or` and `seeded` forward the new method.

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.1.4] — 2026-09-19

No source changes since v0.1.3; re-released for updated upstream pins.

No source changes since v0.1.2; re-released for updated upstream pins.

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.

### Changed

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.1.3] — 2026-09-19

No source changes since v0.1.2; re-released for updated upstream pins.

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.

### Changed

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.1.2] — 2026-09-18

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.

### Changed

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.1.1] — 2026-09-17

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.

### Changed

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.1.0] — 2026-09-16

### Added

- **`Region`**, moved here from `com.botmaker.plugin.api.Region` unchanged. `ScreenPicks` is the only thing
  that produces one and `Editors` the only thing that consumes one, so it is this module's type. Update the
  import; nothing else changes.

### Changed

- **This module is a widget kit and its one dependency is still JavaPoet.** For part of 2026-09-09 it was
  not: `com.botmaker.plugin.toolkit.config` — `Settings`, `ProjectValues`, `ValueGrammar`, how a running bot
  reads its own parameters — lived here with `jackson-databind` beside it, on the argument that a plugin
  declares this module at `compile` scope and it is therefore the one artifact that travels all the way onto
  a bot's classpath. Both moved to **`botmaker-plugin-basics`** the same evening, and nothing of that package
  ever appeared in a release.

  The reason is worth recording rather than quietly dropping. A widget kit **owns no value types**, so it
  could hold that mechanism only under a standing promise never to use it — *ship no grammar here, or the
  toolkit becomes a vocabulary* — and it made a plugin that wanted to read one parameter resolve a widget kit
  and a JSON parser to do it. `botmaker-plugin-basics` is a plugin, owns the nine JDK value types, ships
  `BasicsGrammar` for them like any plugin ships one for its own, and reaches a bot through the SDK's
  ordinary `compile`-scope dependency on it. Nothing about how a bot reads a parameter changed; the package
  a plugin imports it from did, before anybody could have imported it.

## [0.0.5] — 2026-09-05

### Fixed

- **`0.0.4` failed on JitPack too, on a third plugin.** The compiler pin it added was correct; this pom also
  pinned `flatten-maven-plugin` at **1.6.0**, which declares a Maven 3.6.3 prerequisite, and JitPack's
  builder runs **Apache Maven 3.6.1**. Maven refuses to execute such a plugin at all —
  `The plugin org.codehaus.mojo:flatten-maven-plugin:1.6.0 requires Maven version 3.6.3` — before anything
  is published. Pinned to **1.4.1**, which is what `botmaker-session` and `botmaker-sdk` have carried since
  2026-08-22, with the comment that explains it; this module was written later and copied the version
  instead of the reason.
- **The umbrella's `release.sh` now refuses this class of tag before it is pushed.** `check_jitpack_plugins`
  reads every pinned plugin's own pom for its `<prerequisites><maven>` and stops the release if any exceeds
  JitPack's 3.6.1. It reads the prerequisite rather than keeping a list, so it covers the plugin nobody has
  hit yet — and it found one immediately, `maven-shade-plugin` 3.5.3 in `botmaker-cli`.

  Use `0.0.5`; `0.0.4` was never published.

## [0.0.4] — 2026-09-04

### Fixed

- **The pin `0.0.3` added was itself unbuildable on JitPack.** `maven-compiler-plugin` raised its own Maven
  prerequisite to 3.6.3 in 3.12.0, and JitPack's Maven is older — so 3.13.0 failed with
  `requires Maven version 3.6.3`. Pinned to **3.11.0**, which is what `botmaker-shared` has always used.
  Use `0.0.4`; `0.0.3` was never published.

## [0.0.3] — 2026-09-04

### Fixed

- **This module is resolvable from JitPack again**, and so is the contract it compiles against. Neither pom
  pinned `maven-compiler-plugin`, and JitPack's Maven defaults it to 3.1 — which predates
  `maven.compiler.release` and builds with `source 5` (`Source option 5 is no longer supported`). From
  2026-09-02 to 2026-09-04 `botmaker-studio-api` did not build there, so this module could not resolve it
  and `v0.0.2` was never published either. Both are pinned to 3.13.0 now.

### Removed

- **`Source.call(Class, String, Expr...)`**, which composed `Type.method(a, b)` with the type fully
  qualified. It had **no caller in its whole life**: the one place that wanted it declined it, because the
  text it produces is read by a person before being pasted into a file where the type is already imported.
  `Source.requireMethod` — the half that *was* used, to check a method name against its class — is unchanged
  and still public, so composing a call by hand is exactly as safe as it was.

  A compile-checked method reference (`call(Mouse::click)`) was considered as the replacement and is not
  possible: a method reference binds to a functional interface whose shape matches the method, so arbitrary
  arity needs one interface per parameter count, and it still could not name a specific overload. `Source`'s
  own javadoc records this so it is not re-proposed.

## [0.0.2] — 2026-09-02

### Changed

- **Compiled for Java 25 (LTS), against JavaFX 25.0.4**, matching the contract. A plugin using these widgets
  needs a JDK 25 or newer to build and a 25 runtime to load.

## [0.0.1] — 2026-09-02

First release. `0.x` because the contract it compiles against is still `0.x`; this module is nothing but
implementation and is expected to move fast, which is the whole reason it is not part of the contract.

### Declare it at `compile` scope — the host does not supply a copy

**A plugin brings its own toolkit.** `botmaker-studio` deliberately does **not** depend on this module, so
there is no host copy to fall back on, and `botmaker-cli`'s `pom-scopes` check **refuses** a plugin that
declares the toolkit `provided`. A plugin either declares it at `compile` scope — which is what
`botmaker-plugin-archetype` generates — or uses no widget of ours at all, which the same check passes as
*"contract provided, no toolkit"* and which needs nothing from anybody.

That is what makes the child-first arm of `PluginLoader` mean something: **two plugins may hold two toolkit
versions**, each resolving its own. A host copy would not take that away — the loader is child-first here —
but it would silently serve the one plugin that brought none, binding it to *the host's* version rather than
the one it compiled against, and turning an honest failure to load into a `NoSuchMethodError` deferred to
whichever method moved. (Studio carried exactly such a copy for five days while it still bundled a plugin of
its own; it does not any more.)

### Added

- **`Editors.choiceSlot(ctx, options, prompt)`** — a dropdown over a set that moves, over a value that may be
  a slot. It is `choice` written through `Slots`, so the value is a Java string literal in a bot's source and
  the characters themselves in a Parameters row; the options are a `Supplier` read when the list opens, so a
  name added elsewhere a moment ago is offered without redrawing the block; and the box is editable, because
  a value naming something that does not exist yet is a real state and an editor that could not say it would
  make writing the code before the thing it names impossible.
- **The module** — the eighth BotMaker repository, and the second one a plugin compiles against. It holds
  what `botmaker-studio-api` deliberately cannot: implementation. The contract is interfaces and records and
  must be allowed to version slowly, because a plugin's compiled classes cannot be rewritten; a widget kit is
  nothing but implementation and will move every time an editor does. Keeping them apart is what lets a
  plugin take a new toolkit without taking a new contract.
- **`Slots`** — reads and writes a value that is a Java expression in a bot's source and a row of stored
  strings in the Parameters window, so one editor serves both. Lifted out of the SDK, where it had been by
  accident of who wrote the first editor.
- **`CallSites`** — predicates for an editor chosen by the *call* around a value rather than by its type,
  which is the only way to tell a Steam app id from a window title when both are `String`. Four shapes:
  `firstArgumentOf`, `argumentOf`, `firstArgumentWhere`, `trailingArgumentOf`. Every one declines a
  Parameters row, because a row has no call behind it.
- **`Codecs`** — `ValueCodec`s from three lambdas, with `or` to make a partial parser total and `seeded` for
  a type whose starting value is a choice rather than a fallback.
- **`Source`** — Java source, spelled correctly: a string literal, a char literal, a number as a person
  would have typed it, a constructor, a static call and a qualified type name. A plugin emits Java whether
  it means to or not — a `ValueCodec`'s third function returns the literal a bot compiles, and every slot
  write is an expression — and this project had already written **three** hand-rolled escapers, each of
  which escaped the backslash and the quote and stopped, so a pasted tab produced a slot that would not
  compile. `Slots.quote` is now this, under its old name.
  - **The first dependency this module resolves onto a plugin's classpath**: `com.palantir.javapoet:javapoet`
    (the maintained fork; the original has had no release since 2021), one 106 KB jar with none of its own.
    Taken deliberately against the standing rule that a dependency here becomes every plugin's — the choice
    was never "a dependency or nothing", it was "one implementation or one hand-rolled escaper per plugin".
  - **No JavaPoet type appears in a signature**, so the library is replaceable without breaking a plugin.
  - **`Source.string` is the one member JavaPoet does not implement, and a test pins why**: `$S` splits a
    string containing a newline into a concatenation *across source lines*, which is right for a generated
    file and wrong for a slot — the host writes the result into the middle of an existing line, and one slot
    holds one expression.
- **`AbstractStudioPlugin`** — a `StudioPlugin` that builds each of its four contributions once, on first
  use, so nothing expensive runs in the constructor `ServiceLoader` calls while a project is opening.
- **`testing.TestContexts`** — a recording `SlotContext`/`ValueContext` for unit-testing an editor and its
  predicate with no host, no project and no JavaFX thread.
- **`Editors`** — eleven whole editors, each built from a `ValueContext` and needing nothing else:
  `region` (drag a rectangle on screen), `numbers` (a labelled tuple), `tuplePill` (the same tuple as a
  constructor in a bot's source, with a screen picker), `bounded` (a slider and read-out), `text`,
  `textSlot` (the same, writing Java when the value is a slot), `program` (browse for an executable, or type
  a command), `choice`, `gallery` (a grid of pictures), `boundedPill` (a number with a range, edited in a
  dialog and committed on OK) and `flag`. Extracted from the host's own thirteen pickers rather than
  designed, which is why there are eleven: these are the shapes that recurred.
- **`Editors.tuplePill` + `TupleSpec` + `Pick`** — one editor where the SDK had three. A `TupleSpec` says
  which class the slot constructs, what its numbers are called, how a person reads them back, and whether
  they can come off the screen (`REGION` drags, `POINT` clicks under a magnifier, `MEASURE` drags and throws
  the origin away). The formatter stays with whoever owns the type: *a small tuple of pixels* is a shape,
  *a `Rect` is an origin plus a size* is not. `Editors.tupleLabel` is public alongside it because the label
  is the one half assertable with no JavaFX toolkit, and the half worth asserting — it is read back out of
  what the last pick wrote.
- **`Slots.holdsNumbers`** — whether a value is coordinates at all, rather than a variable or a call that
  happens to read as zeroes. Without it a slot holding `bounds` labels itself `0, 0  0×0`, which claims a
  value the user never set.
- **`Pills`** — the summary-plus-menu control nine of those thirteen are. Its menu is rebuilt on opening,
  because an editor's choices depend on state that moves.
- **`Fields`** — a text field committing on Enter **and** on focus loss (either alone loses edits), a
  spinner clamped to its range, a slider with a read-out for the numbers whose scale nobody knows, and
  `duration`: a length of time as one box per unit. The control that replaced was one amount plus a unit
  dropdown, which could only ever say a multiple of a single unit — four and a half minutes had to be entered
  as 270 seconds. It hands back a millisecond total and draws **no preview label**, because spelling a total
  back out is the wire format owner's job and a preview that disagreed with what was stored would be worse
  than none.
- **`Pills.button`** — a pill with no menu, for a value with genuinely one thing to do to it. A menu of one
  entry makes the user click twice to reach the only destination there was.
- **`Modals`** — themed through `Theme` and owned through `Dialogs.owner()`. A plugin must not build its own
  `Stage`: with no theme it is unstyled JavaFX in the middle of a themed application, and with no owner it
  falls behind the editor. Cancelling calls nothing. Five entry points: `form` (any body, with OK/Cancel —
  the general case, so an editor whose modal is a slider or a grid with a search box has somewhere to go),
  `numbers`, `chooser`, `gallery` and `program`.
- **`Modals.gallery`** — a searchable grid whose contents are **listed off the JavaFX thread**, with an
  optional row for typing an answer the grid does not contain. All three are traps a library browser hits
  exactly once each: scanning on the FX thread freezes the editor mid-draw for a time proportional to how
  much the user owns; a grid is a bad way to choose among two hundred things; and the right answer is often
  not installed on the machine the bot is being written on.
- **`Modals.program`** — the native "choose a program" dialog **run off the calling thread**, falling back to
  JavaFX's own chooser where there is no native one. A native dialog blocks its thread until answered, so
  opening one on the FX thread freezes the application behind a window the user cannot see is theirs — and it
  happens to work on the platform with no native tool, which is the worst way for that bug to be distributed.
- **`Values`** — reading the `List<String>` a value arrives as. Every method degrades and never throws,
  because an editor that throws while building leaves a row of the Parameters window empty.
- **`Styles`** — the host's style-class names as constants. The smallest class here and the one a plugin
  cannot do without: the stylesheet is inside the host's jar, so there is no other way to learn the strings.
- **`Thumbnail`** — one cell of a picture chooser; a missing image is an ordinary state and renders as the
  label alone.
- **`ScreenPicks`** — the host's screen overlay (`selectRegion`, `pickPoint`, `sampleColor`) reduced to the
  shape an editor actually calls it in: hand back a value or leave the slot alone. Cancelling is the common
  case, so it is the default rather than something every caller writes a branch for.
- **`ZoomPan`** — pan-and-zoom over a `Node`, for the two modals that show a picture bigger than their own
  window. Scroll to zoom about the pointer, drag to pan, and a fit-to-window reset — small, but wrong in a
  different way in each of the three places it had been written.

### Deliberately absent

- **Any third-party UI dependency.** ControlsFX's `PropertySheet` is a whole-form abstraction and these are
  bespoke single-value nodes; it would sit unused while every plugin resolved it. To be revisited only with
  a concrete need.
- **A form or validation layer.** A seventh widget is worth adding the day a second editor wants it.
