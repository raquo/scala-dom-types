package com.raquo.domtypes.defs.styles

/** Constants to be used in StylePropDefs and StyleTraitDefs */
object StyleDefs {

  object valueTypes {

    val String = "String"

    val Int = "Int | String"

    val Double = "Double | String"
  }

  object implNames {

    // -- Basic types --

    val stringStyle = "stringStyle"

    val intStyle = "intStyle"

    val doubleStyle = "doubleStyle"


    // -- Shared types --

    val autoStyle_ = "autoStyle[_]"

    val colorStyle = "colorStyle"

    val flexPositionStyle = "flexPositionStyle"

    val imageStyle = "imageStyle"

    val imageNoneStyle = "imageNoneStyle"

    val lengthStyle = "lengthStyle"

    val lengthAutoStyle = "lengthAutoStyle"

    val lengthNoneStyle = "lengthNoneStyle"

    val borderLineStyle = "borderLineStyle"

    val lineWidthStyle = "lineWidthStyle"

    val minMaxLengthNoneStyle = "minMaxLengthNoneStyle"

    val minMaxLengthAutoStyle = "minMaxLengthAutoStyle"

    val noneStyle_ = "noneStyle[_]"

    val normalStyle_ = "normalStyle[_]"

    val overflowStyle = "overflowStyle"

    val paddingBoxSizingStyle = "paddingBoxSizingStyle"

    val pageBreakStyle = "pageBreakStyle"

    val textAlignStyle = "textAlignStyle"

    val timeStyle = "timeStyle"

    val urlNoneStyle = "urlNoneStyle"


    // -- Unique types --

    val alignContentStyle = "alignContentStyle"

    val animationIterationCountStyle = "animationIterationCountStyle"

    val backfaceVisibilityStyle = "backfaceVisibilityStyle"

    val backgroundAttachmentStyle = "backgroundAttachmentStyle"

    val backgroundPositionStyle = "backgroundPositionStyle"

    val backgroundSizeStyle = "backgroundSizeStyle"

    val borderCollapseStyle = "borderCollapseStyle"

    val boxSizingStyle = "boxSizingStyle"

    val clearStyle = "clearStyle"

    val columnSpanStyle = "columnSpanStyle"

    val colorUrlNoneStyle = "colorUrlNoneStyle"

    val colorImageNoneStyle = "colorImageNoneStyle"

    val cursorStyle = "cursorStyle"

    val directionStyle = "directionStyle"

    val displayStyle = "displayStyle"

    val emptyCellsStyle = "emptyCellsStyle"

    val flexDirectionStyle = "flexDirectionStyle"

    val flexPositionAutoStyle = "flexPositionAutoStyle"

    val flexWrapStyle = "flexWrapStyle"

    val floatStyle = "floatStyle"

    val fontFeatureSettingsStyle = "fontFeatureSettings"

    val fontSizeStyle = "fontSizeStyle"

    val fontStyleStyle = "fontStyleStyle"

    val fontWeightStyle = "fontWeightStyle"

    val isolationStyle = "isolationStyle"

    val justifyContentStyle = "justifyContentStyle"

    val lengthNormalStyle = "lengthNormalStyle"

    val lineAutoStyle = "lineAutoStyle"

    val listStylePositionStyle = "listStylePositionStyle"

    val listStyleTypeStyle = "listStyleTypeStyle"

    val mixBlendModeStyle = "mixBlendModeStyle"

    val overflowWrapStyle = "overflowWrapStyle"

    val pointerEventsStyle = "pointerEventsStyle"

    val positionStyle = "positionStyle"

    val tableLayoutStyle = "tableLayoutStyle"

    val textDecorationStyle = "textDecorationStyle"

    val textOverflowStyle = "textOverflowStyle"

    val textTransformStyle = "textTransformStyle"

    val textUnderlinePositionStyle = "textUnderlinePositionStyle"

    val userSelectStyle = "userSelectStyle"

    val verticalAlignStyle = "verticalAlignStyle"

    val visibilityStyle = "visibilityStyle"

    val whiteSpaceStyle = "whiteSpaceStyle"

    val wordBreakStyle = "wordBreakStyle"


  }

  object valueTraits {

    /**
      * All value traits are assumed to extend this trait.
      * - Do NOT add it to the list of valueTraits / extendsValueTraits in the defs here.
      */
    val GlobalKeywords_ = "GlobalKeywords[_]"

    // -- Shared traits --

    val Auto_ = "Auto[_]"

    val BorderLine = "BorderLine"

    val Color = "Color"

    val FlexPosition = "FlexPosition"

    val FontFeatureSettings = "FontFeatureSettings"

    val Line = "Line"

    val LineWidth = "LineWidth"

    val MinMaxLength = "MinMaxLength"

    val None_ = "None[_]"

    val Normal_ = "Normal[_]"

    val Overflow = "Overflow"

    val PageBreak = "PageBreak"

    val PaddingBoxSizing = "PaddingBoxSizing"

    val TextAlign = "TextAlign"


    // -- Unique traits --

    val AlignContent = "AlignContent"

    val AnimationIterationCount_ = "AnimationIterationCount[_]"

    val BackfaceVisibility = "BackfaceVisibility"

    val BackgroundAttachment = "BackgroundAttachment"

    val BackgroundPosition = "BackgroundPosition"

    val BackgroundSize = "BackgroundSize"

    val BorderCollapse = "BorderCollapse"

    val BoxSizing = "BoxSizing"

    val Clear = "Clear"

    val ColumnSpan_ = "ColumnSpan[_]"

    val Cursor = "Cursor"

    val Direction = "Direction"

    val Display = "Display"

    val EmptyCells = "EmptyCells"

    val FlexDirection = "FlexDirection"

    val FlexWrap = "FlexWrap"

    val Float = "Float"

    val FontSize = "FontSize"

    val FontStyle = "FontStyle"

    val FontWeight = "FontWeight"

    val Isolation = "Isolation"

    val JustifyContent = "JustifyContent"

    val ListStylePosition = "ListStylePosition"

    val ListStyleType = "ListStyleType"

    val MixBlendMode = "MixBlendMode"

    val OverflowWrap = "OverflowWrap"

    val PointerEvents = "PointerEvents"

    val Position = "Position"

    val TableLayout = "TableLayout"

    val TextDecoration = "TextDecoration"

    val TextOverflow = "TextOverflow"

    val TextTransform = "TextTransform"

    val TextUnderlinePosition = "TextUnderlinePosition"

    val UserSelect = "UserSelect"

    val VerticalAlign = "VerticalAlign"

    val Visibility = "Visibility"

    val WhiteSpace = "WhiteSpace"

    val WordBreak = "WordBreak"

  }

  object valueUnits {

    val Time = "Time"

    val Color = "Color"

    val Length = "Length"

    val Url = "Url"

    val Gradient = "Gradient"

    val Calc = "Calc"
  }

}
