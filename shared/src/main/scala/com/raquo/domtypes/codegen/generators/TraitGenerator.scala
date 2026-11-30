package com.raquo.domtypes.codegen.generators

import com.raquo.domtypes.codegen.CodeFormatting

abstract class TraitGenerator[Def](format: CodeFormatting) extends SourceGenerator(format) {

  protected val defs: List[Def]

  protected val defAliases: Def => List[String]

  protected val defGroupComments: Def => List[String]

  protected val headerLines: List[String]

  protected val traitCommentLines: List[String]

  protected val traitModifiers: List[String]

  protected val traitName: String

  protected val traitTypeParam: Option[String] = None

  protected val traitExtends: List[String]

  protected val traitExtendsFallbackTypeParam: Option[String] = None

  protected val traitThisType: Option[String]

  protected val keyImplName: Def => String

  protected val keyImplNameArgName: String

  protected val outputImplDefs: Boolean

  def printTrait(): this.type = {
    headerLines.foreach(line)
    line()
    blockCommentLines(traitCommentLines)
    printTraitDef {
      printBeforeAllDefs()
      defs.foreach { keyDef =>
        printBeforeDefGroupComments(keyDef)
        printDefGroupComment(keyDef)
        printAfterDefGroupComments(keyDef)
        printBeforeDef()
        printDef(keyDef, alias = None)
        printAfterDef()
        val aliases = defAliases(keyDef)
        if (aliases.nonEmpty) {
          aliases.foreach { alias =>
            printBeforeDef()
            printDef(keyDef, Some(alias))
            printAfterDef()
          }
        }
      }
      printAfterAllDefs()
    }
    this
  }

  protected def printTraitDef(inside: => Unit): Unit = {
    val modifiers = traitModifiers.map(_ + " ").mkString

    val traitWithTypeParam = traitName.replace("[_]", traitTypeParam.map("[" + _ + "]").getOrElse(""))

    val traitHasTypeParam = traitTypeParam.isDefined && traitName != traitWithTypeParam

    val traitExtendsWithTypeParams = if (traitHasTypeParam) {
      traitExtends.map(traitExtend => traitExtend.replace("[_]", "[" + traitTypeParam.get + "]"))
    } else {
      traitExtends.map(traitExtend => traitExtend.replace("[_]", traitExtendsFallbackTypeParam.map("[" + _ + "]").getOrElse("")))
    }

    val withTraits = if (traitExtendsWithTypeParams.nonEmpty) {
      s"extends ${traitExtendsWithTypeParams.head}" + traitExtendsWithTypeParams.tail.map(" with " + _).mkString + " "
    } else ""

    val traitThisTypeStr = traitThisType match {
      case Some(thisType) => s" this: $thisType =>"
      case None => ""
    }

    enter(s"${modifiers}trait $traitWithTypeParam $withTraits{$traitThisTypeStr", "}")(inside)
  }

  protected def printBeforeAllDefs(): Unit = {
    if (outputImplDefs) {
      line()
      line()
      printImplDefs()
      line()
      line()
    } else {
      line()
      line()
    }
  }

  protected def printAfterAllDefs(): Unit = {}

  protected def printBeforeDef(): Unit = {}

  protected def printAfterDef(): Unit = {
    line()
    line()
  }

  protected def printBeforeDefGroupComments(keyDef: Def): Unit = {}

  protected def printAfterDefGroupComments(keyDef: Def): Unit = {
    val comments = defGroupComments(keyDef)
    if (comments.nonEmpty) {
      if (!(comments.size == 1 && comments.head.isEmpty)) {
        line()
      }
      line()
    }
  }

  protected def printDefGroupComment(keyDef: Def): Unit = {
    val groupComments = defGroupComments(keyDef)
    if (groupComments.size == 1 && groupComments.head.isEmpty) {
      line()
    } else {
      groupComments.foreach { l =>
        line("// " + l)
      }
    }
  }

  protected def printDef(keyDef: Def, alias: Option[String]): Unit

  protected def printImplDefs(): Unit

  protected def commentLinesWithDocs(
    commentLines: List[String],
    scalaAliases: List[String],
    docUrls: List[String]
  ): List[String] = {
    val aliasLines = if (scalaAliases.isEmpty) {
      Nil
    } else {
      List(s"Aliases: ${scalaAliases.map(alias => s"[[$alias]]").mkString(", ")}")
    }
    val docLines = if (docUrls.isEmpty) {
      Nil
    } else {
      docUrls.map(urlDocLink(_, prefix = if (docUrls.size > 1) " - " else ""))
    }
    // Scaladoc treats everything after a tag like `@see` as part of that tag,
    // so a tag here would swallow the alias and doc lines that follow.
    commentLines.find(_.trim.startsWith("@")).foreach { tagLine =>
      throw new Exception(
        s"Scaladoc tags are not supported in commentLines, use plain text instead: `${tagLine.trim}`"
      )
    }
    // Intersperse with empty lines between sections
    val lines = List(commentLines, aliasLines, docLines)
      .filter(_.nonEmpty)
      .flatMap(list => "" +: list)
    if (lines.isEmpty) lines else lines.tail
  }

  protected def urlDocLink(url: String, prefix: String): String = {
    if (url.startsWith("https://developer.mozilla.org")) {
      val slashIx = url.lastIndexOf("/")
      val caption = url.substring(slashIx + 1)
      s"$prefix[[$url $caption @ MDN]]"
    } else if (url.startsWith("https://www.w3.org")) {
      val slashIx = url.lastIndexOf("/")
      val caption = url.substring(slashIx + 1)
      s"$prefix[[$url $caption @ W3C]]"
    } else if (url.startsWith("https://css-tricks.com/snippets/css/a-guide-to-flexbox/")) {
      s"$prefix[[$url Guide to Flexbox @ CSS-Tricks]]"
    } else if (url.startsWith("https://css-tricks.com")) {
      val caption = url.stripSuffix("/").split('/').last
      s"$prefix[[$url $caption @ CSS-Tricks]]"
    } else {
      fallbackDocLink(url, prefix)
    }
  }

  protected def fallbackDocLink(url: String, prefix: String): String = {
    // Print a warning in generator output.
    println("WARNING: uncaptioned doc link: " + url)
    s"$prefix[[$url]]"
  }

  def distinctImplNames(): List[String] = {
    defs.map(keyImplName).distinct.sorted
  }

  def distinctByImpl[A](implName: String, f: Def => A): List[A] = {
    defs
      .filter(keyImplName(_) == implName)
      .foldLeft(List[A]())((acc, k) => (acc :+ f(k)).distinct)
  }

  def uniqueValueForImpl[A](implName: String, f: Def => A, clue: String): A = {
    val values = distinctByImpl(implName, f)
    if (values.isEmpty) {
      throw new Exception(s"No ${clue} found for implName `${implName}`")
    } else if (values.size > 1) {
      throw new Exception(s"Multiple different ${clue}-s found for the same implName: `${implName}` -> (${values.map(_.toString).mkString(", ")}). All of your StylePropDef-s with the same implName (${implName}) must have the exact same list of ${clue}.")
    } else {
      values.head
    }
  }
}
