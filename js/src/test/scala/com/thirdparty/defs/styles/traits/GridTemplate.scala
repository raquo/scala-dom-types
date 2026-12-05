package com.thirdparty.defs.styles.traits

import com.thirdparty.keys.StyleProp
import com.thirdparty.setters.StyleSetter
import com.thirdparty.defs.styles.{units => u}
import com.thirdparty.keys.DerivedStyleProp

// #NOTE: GENERATED CODE
//  - This file is generated at compile time from the data in Scala DOM Types
//  - See `GeneratorSpec.scala` for code generation params
//  - Contribute to https://github.com/raquo/scala-dom-types to add missing tags / attrs / props / etc.

trait GridTemplate extends GridTrackSize with None[String] with u.GridTrackList[DerivedStyleProp] { this: StyleProp[String] =>

  /**
    * Use the parent grid's tracks for this axis, instead of defining new ones.
    * The element must itself be an item of a grid.
    */
  lazy val subgrid: StyleSetter[String, String] = this := "subgrid"

}
