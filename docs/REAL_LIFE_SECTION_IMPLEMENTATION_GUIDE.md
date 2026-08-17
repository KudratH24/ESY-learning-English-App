# Developer Implementation Guide — Real-Life English Sections (16+) 🚀📘

## Overview
This guide defines the mandatory architectural and visual requirements for implementing new learning sections (Sections 16+) or upgrading existing sections in the **ESY Real-Life English** module.

Every section must adhere to the **Global Visual UX Foundation** and the **Never Shrink to Fit** contract.

---

## 1. The Core Product Principles

```
1. NEVER SHRINK TO FIT.
2. PRESERVE VISUAL STANDARD.
3. WHEN CONTENT GROWS, SCROLL.
4. VISUALIZE BEFORE ADDING MORE TEXT.
```

When new learning content or longer sentences are introduced, **never** reduce font sizes, compress card widths, or squeeze elements into tiny nested containers. Instead, use horizontal scrolling, vertical scrolling surfaces, or progressive disclosure.

---

## 2. Reusable Primitives & Package Locations

All sections must reuse standard primitives from `core.designsystem` and `features.reallife.presentation.theme`:

| Primitive Component | Location | Usage |
| :--- | :--- | :--- |
| `RealLifeVisualTokens` | `features.reallife.presentation.theme` | Central design tokens for typography, card widths, spacing, touch targets, and contrast colors |
| `RealLifeVisualUxAudit` | `features.reallife.presentation.theme` | Automated audit engine and migration resolvers |
| `HorizontalLearningRail` | `core.designsystem.component.layout` | For 3+ peer horizontal learning cards, token rails, or word banks |
| `VerticalLearningSurface` | `core.designsystem.component.layout` | For vertically scrollable exercises and reviews |
| `LearningVisualCard` | `core.designsystem.component.card` | For interactive, tactile visual learning objects with distinct active/selected states |
| `ExpandableLearningDetail` | `core.designsystem.component.card` | For secondary explanations, grammar notes, cultural tips, and pattern memory bridges |
| `VisualSectionHeader` | `core.designsystem.component.bar` | Standard section hero banner with contextual emoji and badge |
| `ESYCard` | `core.designsystem.component.card` | Elevated surface card for primary prompts |
| `ESYBadge` | `core.designsystem.component.chip` | Role badges, category chips, and status tags |
| `ESYText` | `core.designsystem.component.text` | Standard high-contrast typography wrapper |

---

## 3. Strict Design Contract Rules

### A. Typography Thresholds
- **Metadata & Subtext**: `>= 12.sp`
- **Body & Supporting Explanations**: `>= 15.sp`
- **Learning Labels & Role Badges**: `>= 16.sp`
- **Important English Learning Text**: `>= 18.sp` (`FontWeight.Bold`)
- **Primary Target Sentence**: `18.sp` – `22.sp` (`FontWeight.ExtraBold`)
- **Strict 100% Opacity Rule**: All learning text must maintain `alpha = 1.0f`. Never fade words to `alpha = 0.35f` to communicate disabled/used states.

### B. Card Sizing & Touch Targets
- **Minimum Visual Card Width**: `180.dp`
- **Standard Card Width**: `240.dp`
- **Expanded Card Width**: `300.dp`
- **Minimum Interactive Touch Target**: `48.dp` (buttons, word tokens, chips, check targets)
- **Card Padding**: `14.dp` – `18.dp`
- **Rail End Peek**: `28.dp` (always ensure the learner sees a peek of the next card)

### C. Visual Anchors
Every major section must include at least one strong visual anchor:
- Contextual Icon / Emoji (👤 Subject, ⚡ Action, 🎯 Object, 📍 Location, ⏰ Time, 💬 Request, 🧩 Formula)
- Visual Progress Block / Segmented Bar
- Connected Construction Rail with `+` connectors
- Interactive Highlight State (linking tapped tokens directly to target sentences)

### D. Multilingual & Directional Safety
- English sentences and model phrases MUST remain **LTR** (`LayoutDirection.Ltr`).
- Native translations, cultural notes, and prompts in Arabic (`ar`) MUST render **RTL** (`LayoutDirection.Rtl`) using:
  ```kotlin
  val isArabic = nativeLanguageCode == "ar"
  CompositionLocalProvider(
      LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
  ) {
      ESYText(
          text = nativePrompt,
          style = MaterialTheme.typography.bodyMedium,
          textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
      )
  }
  ```

---

## 4. New Section Implementation Checklist

Before submitting a new Section (or modifying an existing one), verify:

- [ ] **No Shrinking Typography**: All text sizes meet or exceed `RealLifeVisualTokens.Typography` minimums.
- [ ] **100% Text Opacity**: No primary/secondary learning text uses low opacity hacks.
- [ ] **Horizontal Rail**: Collections of cards or long token chains use `HorizontalLearningRail`.
- [ ] **Accessible Touch Targets**: Every clickable token/button has `>= 48.dp` touch area.
- [ ] **Progressive Disclosure**: Explanations longer than 120 characters are in `ExpandableLearningDetail`.
- [ ] **RTL / LTR Safety**: English targets are LTR; Arabic prompts render RTL properly.
- [ ] **High Contrast**: Active and inactive states are distinguished via border, surface color, or icons.
- [ ] **Unit Tests**: Add tests in `features/reallife/` verifying visual tokens, bilingual resolution, and state management.
- [ ] **Automated Audit**: Run `RealLifeVisualUxAudit.performSectionAudit` to verify 100% compliance.
