# Misc TODOs

- `transformUnitTraitName` requires hardcoding of certain traits
- `transformUnitTraitName` and `generateStyleKeywordsTrait` require hardcoding of units that extend `Length` (for `lengthUnitsNumType`), and no test covers a non-empty `lengthUnitsNumType`
- Remove the `fill`, `fill-opacity` and `fill-rule` CSS props (breaking). They only apply to SVG elements, and duplicate the SVG attributes of the same name, which also accept `var()`. Other SVG-only CSS props like `stroke` are deliberately not included for the same reason.
