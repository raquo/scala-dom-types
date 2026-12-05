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

    //
    // -- Shared types --
    //

    val autoStyle_ = "autoStyle[_]"

    val colorStyle = "colorStyle"

    val colorAutoStyle = "colorAutoStyle"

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

    //
    // -- Unique types --
    //

    val alignContentStyle = "alignContentStyle"

    val animationDirectionStyle = "animationDirectionStyle"

    val animationFillModeStyle = "animationFillModeStyle"

    val animationIterationCountStyle = "animationIterationCountStyle"

    val animationPlayStateStyle = "animationPlayStateStyle"

    val backfaceVisibilityStyle = "backfaceVisibilityStyle"

    val backgroundAttachmentStyle = "backgroundAttachmentStyle"

    val backgroundPositionStyle = "backgroundPositionStyle"

    val backgroundRepeatStyle = "backgroundRepeatStyle"

    val backgroundSizeStyle = "backgroundSizeStyle"

    val borderCollapseStyle = "borderCollapseStyle"

    val boxSizingStyle = "boxSizingStyle"

    val captionSideStyle = "captionSideStyle"

    val clearStyle = "clearStyle"

    val columnFillStyle = "columnFillStyle"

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

    val fontFamilyStyle = "fontFamilyStyle"

    val fontFeatureSettingsStyle = "fontFeatureSettings"

    val fontSizeStyle = "fontSizeStyle"

    val fontStyleStyle = "fontStyleStyle"

    val fontWeightStyle = "fontWeightStyle"

    val gridAutoFlowStyle = "gridAutoFlowStyle"

    val gridLineStyle = "gridLineStyle"

    val gridTemplateStyle = "gridTemplateStyle"

    val gridTrackSizeStyle = "gridTrackSizeStyle"

    val isolationStyle = "isolationStyle"

    val justifyContentStyle = "justifyContentStyle"

    val justifyItemsStyle = "justifyItemsStyle"

    val justifySelfAutoStyle = "justifySelfAutoStyle"

    val lengthNormalStyle = "lengthNormalStyle"

    val lineHeightStyle = "lineHeightStyle"

    val lineAutoStyle = "lineAutoStyle"

    val listStylePositionStyle = "listStylePositionStyle"

    val listStyleTypeStyle = "listStyleTypeStyle"

    val mixBlendModeStyle = "mixBlendModeStyle"

    val objectFitStyle = "objectFitStyle"

    val overflowWrapStyle = "overflowWrapStyle"

    val overscrollBehaviorStyle = "overscrollBehaviorStyle"

    val paintOrderStyle = "paintOrderStyle"

    val pointerEventsStyle = "pointerEventsStyle"

    val positionStyle = "positionStyle"

    val resizeStyle = "resizeStyle"

    val scrollBehaviorStyle = "scrollBehaviorStyle"

    val scrollSnapAlignStyle = "scrollSnapAlignStyle"

    val scrollSnapStopStyle = "scrollSnapStopStyle"

    val scrollSnapTypeStyle = "scrollSnapTypeStyle"

    val scrollbarGutterStyle = "scrollbarGutterStyle"

    val scrollbarWidthStyle = "scrollbarWidthStyle"

    val tableLayoutStyle = "tableLayoutStyle"

    val textDecorationLineStyle = "textDecorationLineStyle"

    val textDecorationStyleStyle = "textDecorationStyleStyle"

    val textDecorationThicknessStyle = "textDecorationThicknessStyle"

    val textOverflowStyle = "textOverflowStyle"

    val textTransformStyle = "textTransformStyle"

    val textUnderlinePositionStyle = "textUnderlinePositionStyle"

    val timingFunctionStyle = "timingFunctionStyle"

    val transformStyleStyle = "transformStyleStyle"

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

    //
    // -- Unique traits --
    //

    val AlignContent = "AlignContent"

    val AnimationDirection = "AnimationDirection"

    val AnimationFillMode = "AnimationFillMode"

    val AnimationIterationCount_ = "AnimationIterationCount[_]"

    val AnimationPlayState = "AnimationPlayState"

    val BackfaceVisibility = "BackfaceVisibility"

    val BackgroundAttachment = "BackgroundAttachment"

    val BackgroundPosition = "BackgroundPosition"

    val BackgroundRepeat = "BackgroundRepeat"

    val BackgroundSize = "BackgroundSize"

    val BorderCollapse = "BorderCollapse"

    val BoxSizing = "BoxSizing"

    val CaptionSide = "CaptionSide"

    val Clear = "Clear"

    val ColumnFill = "ColumnFill"

    val ColumnSpan_ = "ColumnSpan[_]"

    val ContentAlignment = "ContentAlignment"

    val Cursor = "Cursor"

    val Direction = "Direction"

    val Display = "Display"

    val EmptyCells = "EmptyCells"

    val FlexDirection = "FlexDirection"

    val FlexWrap = "FlexWrap"

    val Float = "Float"

    val FontFamily = "FontFamily"

    val FontSize = "FontSize"

    val FontStyle = "FontStyle"

    val FontWeight_ = "FontWeight[_]"

    val GridAutoFlow = "GridAutoFlow"

    val GridTemplate = "GridTemplate"

    val GridTrackSize = "GridTrackSize"

    val Isolation = "Isolation"

    val JustifyContent = "JustifyContent"

    val JustifyItems = "JustifyItems"

    val JustifySelf = "JustifySelf"

    val ListStylePosition = "ListStylePosition"

    val ListStyleType = "ListStyleType"

    val MixBlendMode = "MixBlendMode"

    val ObjectFit = "ObjectFit"

    val OverflowWrap = "OverflowWrap"

    val OverscrollBehavior = "OverscrollBehavior"

    val PaintOrder = "PaintOrder"

    val PointerEvents = "PointerEvents"

    val Position = "Position"

    val Resize = "Resize"

    val ScrollBehavior = "ScrollBehavior"

    val ScrollSnapAlign = "ScrollSnapAlign"

    val ScrollSnapStop = "ScrollSnapStop"

    val ScrollSnapType = "ScrollSnapType"

    val ScrollbarGutter = "ScrollbarGutter"

    val ScrollbarWidth = "ScrollbarWidth"

    val TableLayout = "TableLayout"

    val TextDecoration = "TextDecoration"

    val TextDecorationStyle = "TextDecorationStyle"

    val TextDecorationThickness = "TextDecorationThickness"

    val TextOverflow = "TextOverflow"

    val TextTransform = "TextTransform"

    val TextUnderlinePosition = "TextUnderlinePosition"

    val TimingFunction = "TimingFunction"

    val TransformStyle = "TransformStyle"

    val UserSelect = "UserSelect"

    val VerticalAlign = "VerticalAlign"

    val Visibility = "Visibility"

    val WhiteSpace = "WhiteSpace"

    val WordBreak = "WordBreak"

  }

  object valueUnits {

    val Angle = "Angle"

    val Time = "Time"

    val Color = "Color"

    val Length = "Length"

    val GridTrack = "GridTrack"

    val GridTrackList = "GridTrackList"

    val GridLine = "GridLine"

    val Url = "Url"

    val Gradient = "Gradient"

    val Calc = "Calc"

    val TimingFunction = "TimingFunction"
  }

}
