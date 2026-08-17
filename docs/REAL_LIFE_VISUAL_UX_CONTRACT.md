# ESY Real-Life English — Global Visual UX Contract 🎨📐

## 1. The Core Product Principle
> **NEVER SHRINK TO FIT.**
> **PRESERVE VISUAL STANDARD.**
> **WHEN CONTENT GROWS, SCROLL.**
> **VISUALIZE BEFORE ADDING MORE TEXT.**

Every Real-Life English section (Sections 01–15 and all future extensions) MUST follow this contract to deliver a tactile, visual-first, high-contrast, and pedagogically clear language learning experience.

---

## 2. Mandatory Rules

### A. Typography Scale (Strict Thresholds)
- **Never reduce text size** simply to make content fit inside a single screen.
- **Metadata**: `>= 12.sp`
- **Body / Supporting Text**: `>= 15.sp`
- **Learning Labels / Roles**: `>= 16.sp`
- **Important English Learning Text**: `>= 18.sp` (`FontWeight.Bold`)
- **Primary Target Sentence**: `18.sp` – `22.sp` (`FontWeight.ExtraBold`)
- **High-Contrast Text Guarantee**: Primary and secondary learning text must maintain **100% opacity** (`alpha = 1.0f`). Never use low opacity (e.g. `alpha = 0.35f` or `0.4f`) on words to signify disabled or used states. Use borders, surfaces, badges, checkmarks, or positions instead.

### B. Overflow Decision Hierarchy
When designing or updating learning components, follow this strict decision hierarchy:

1. **Content fits comfortably** → Render naturally inside standard layout.
2. **Multiple peer learning objects exceed horizontal space** → Use `HorizontalLearningRail` (e.g. Word Bank, Sentence Anatomy, Tone Options, Alternate Variations).
3. **Sequential educational content exceeds vertical viewport** → Use `VerticalLearningSurface` with vertical scrolling.
4. **Supporting explanation / grammar notes become lengthy** → Use `ExpandableLearningDetail` (progressive disclosure).
5. **Content remains too large even after scrolling** → Split into distinct sequential learning steps or interactive exercises.

**NEVER solve overflow by:**
- Shrinking fonts
- Compressing cards into tiny nested containers
- Forcing multi-turn dialogues or multi-token exercises into cramped static rows

### C. Card & Component Sizing
- **Minimum Visual Card Width**: `180.dp`
- **Standard Card Width**: `240.dp`
- **Expanded Card Width**: `300.dp`
- **Minimum Interactive Touch Target**: `48.dp`
- **Standard Internal Padding**: `14.dp` – `18.dp`
- **Standard Card Corner Radius**: `16.dp` – `20.dp`
- **Horizontal Rail Item Spacing**: `12.dp` with `28.dp` end-peek padding to ensure next card discoverability.
- **No Unnecessary Nested Cards**: Avoid placing many tiny cards inside a large card merely to keep everything visible on one screen.

### D. Visual Hierarchy & Visual Anchors
Every major learning block must feature at least one strong visual anchor:
- Contextual Icon / Emoji (👤 Subject, ⚡ Verb, 🎯 Object, 📍 Location, 💬 Request)
- Semantic Badge
- Visual Progress Block / Tracker
- Connected Construction Rail with `+` connectors
- Interactive Highlight State (linking tapped tokens directly to target sentences)

**Preferred Learning Flow**:
```
VISUAL / EXAMPLE (Dominant Target)
       ↓
USER ACTION / INTERACTION (Word Bank / Tactile Rail)
       ↓
EVALUATION / FEEDBACK (Immediate & Constructive)
       ↓
SHORT EXPLANATION (Concise Native Support)
       ↓
EXPANDABLE DETAILS (Progressive Disclosure)
```

### E. Multilingual & Directional Safety
- All English learning targets and model sentences MUST remain **LTR** (`LayoutDirection.Ltr`).
- Native explanations and prompts in Arabic (`ar`) MUST render **RTL** (`LayoutDirection.Rtl`) safely with `CompositionLocalProvider(LocalLayoutDirection provides ...)`.
- Full localization support across 7 standard languages: Bengali (`bn`), Hindi (`hi`), Spanish (`es`), Arabic (`ar`), French (`fr`), German (`de`), English (`en`).

### F. Performance & Smooth Rendering
- Avoid unnecessary recomposition and off-screen rendering.
- Use `LazyRow` and `LazyColumn` for dynamic collections.
- Use stable keys for dynamic learning rails.
- Avoid heavy nested view hierarchies.
- Prefer vector icons, shapes, and theme-based styling over large uncompressed bitmaps.

### G. Accessibility Standard
- All interactive elements must maintain `>= 48.dp` touch targets.
- Provide descriptive semantic labels for screen readers.
- Never rely on color alone to communicate state; provide check icons, borders, or state text.

---

## 3. Reusable Architecture Primitives

All sections must consume the shared primitives located in `core/designsystem` and `features/reallife/presentation/theme`:

| Primitive | Package | Purpose |
| :--- | :--- | :--- |
| `RealLifeVisualTokens` | `features.reallife.presentation.theme` | Central typography, spacing, card width, and color tokens |
| `RealLifeVisualUxAudit` | `features.reallife.presentation.theme` | Automated audit engine and migration resolvers |
| `HorizontalLearningRail` | `core.designsystem.component.layout` | Reusable horizontal scrolling rail with end peek |
| `VerticalLearningSurface` | `core.designsystem.component.layout` | Reusable vertical scrollable surface |
| `LearningVisualCard` | `core.designsystem.component.card` | Tactile, large visual learning cards |
| `ExpandableLearningDetail` | `core.designsystem.component.card` | Progressive disclosure for long notes |
| `VisualSectionHeader` | `core.designsystem.component.bar` | Hero header with contextual icon and badge |
| `ESYCard` | `core.designsystem.component.card` | Floating elevation surface |
| `ESYBadge` | `core.designsystem.component.chip` | Status and role tags |
