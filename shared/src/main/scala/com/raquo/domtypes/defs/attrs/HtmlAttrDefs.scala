package com.raquo.domtypes.defs.attrs

import com.raquo.domtypes.common.{AttrDef, HtmlTagType}

/** HTML attributes that don't reflect onto props. See also: Props, ReflectedHtmlAttrs, SvgAttrs */
object HtmlAttrDefs {

  val defs: List[AttrDef] = List(

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "charset",
      domName = "charset",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "Declares the character encoding of the page or script. Used on meta and",
        "script elements.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/meta#charset",
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/script#charset",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "contentEditable",
      domName = "contenteditable",
      namespace = None,
      scalaValueType = "Boolean",
      codec = "BooleanAsTrueFalseString",
      reflectedProp = None,
      commentLines = List(
        "Indicates whether the element should be editable by the user.",
        "If so, the browser modifies its widget to allow editing.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/API/HTMLElement/contentEditable",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "contextMenuId",
      domName = "contextmenu",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "Specifies a context menu for an element by its element id.",
        "The context menu appears when a user right-clicks on the element",
        "",
        "Note: This attribute is obsolete and not supported by browsers.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Global_attributes/contextmenu",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "dropZone",
      domName = "dropzone",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "Specifies whether the dragged data is copied, moved, or linked, when dropped",
        "Acceptable values: `copy` | `move` | `link`",
        "",
        "Note: This attribute was removed from the HTML spec and is not supported by browsers.",
      ),
      docUrls = Nil,
    ),

    // This is NOT a true reflected attribute – the `formAction` prop value does not match the
    // `formAction` attribute value when reading: the prop contains the full absolute URL,
    // whereas the attr can have a relative URL if that's what you provide as its value.
    // Also, if formAction is not set for this input element, the attr value is an empty string,
    // whereas the prop value contains the value of the form's action property.
    AttrDef(
      tagType = HtmlTagType,
      scalaName = "formAction",
      domName = "formaction",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "The `formaction` attribute provides the URL that will process the input control ",
        "when the form is submitted and overrides the default `action` attribute of the ",
        "`form` element. This should be used only with `input` elements of `type` ",
        "submit or image.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/input#formaction",
      ),
    ),

    // This is NOT a true reflected attribute - the `form` property contains a reference
    // the form element itself (an instance of dom.html.Form), whereas the form attribute
    // contains the ID attribute of that element.
    AttrDef(
      tagType = HtmlTagType,
      scalaName = "formId",
      domName = "form",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "The form attribute specifies an ID of the form an `<input>` element belongs to.",
      ),
      docUrls = Nil,
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "heightAttr",
      domName = "height",
      namespace = None,
      scalaValueType = "Int",
      codec = "IntAsString",
      reflectedProp = None,
      commentLines = List(
        "The `height` attribute specifies the pixel height of the following elements:",
        "`<canvas>, <embed>, <iframe>, <img>, <input type=\"image\">, <object>, <video>`",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/object#height",
      ),
    ),

    // This is NOT a true reflected attribute – the `href` prop value does not match the
    // `href` attribute value when reading: the prop contains the full absolute URL,
    // whereas the attr can have a relative URL if that's what you provide as its value.
    AttrDef(
      tagType = HtmlTagType,
      scalaName = "href",
      domName = "href",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "This is the single required attribute for anchors defining a hypertext",
        "source link. It indicates the link target, either a URL or a URL fragment.",
        "A URL fragment is a name preceded by a hash mark (#), which specifies an",
        "internal target location (an ID) within the current document. URLs are not",
        "restricted to Web (HTTP)-based documents. URLs might use any protocol",
        "supported by the browser. For example, file, ftp, and mailto work in most",
        "user agents.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/a#href",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "listId",
      domName = "list",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "Identifies a list of pre-defined options to suggest to the user. The value must be",
        "the id of a `<datalist>` element in",
        "the same document. The browser displays only options that are valid values for this",
        "input element. This attribute is ignored when the type attribute's value is hidden,",
        "checkbox, radio, file, or a button type.",
      ),
      docUrls = Nil,
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "maxAttr",
      domName = "max",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "The max attribute specifies the maximum value for an `<input>` element of type",
        "number, range, date, datetime, datetime-local, month, time, or week.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Attributes/max",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "minAttr",
      domName = "min",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "The min attribute specifies the minimum value for an `<input>` element of type",
        "number, range, date, datetime, datetime-local, month, time, or week.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Attributes/min",
      ),
    ),

    // This is NOT a true reflected attribute – the `src` prop value does not match the
    // `src` attribute value when reading: the prop contains the full absolute URL,
    // whereas the attr can have a relative URL if that's what you provide as its value.
    AttrDef(
      tagType = HtmlTagType,
      scalaName = "src",
      domName = "src",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "Specifies the URL of an image for `<img>` tag, for `type=\"image\"` input buttons, ",
        "or the URL of some other network resources like `<iframe>`.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/img#src",
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/input#src",
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/iframe#src",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "stepAttr",
      domName = "step",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "The step attribute specifies the numeric intervals for an `<input>` element",
        "that should be considered legal for the input. For example, if step is 2",
        "on a number typed `<input>` then the legal numbers could be -2, 0, 2, 4, 6",
        "etc. The step attribute should be used in conjunction with the min and",
        "max attributes to specify the full range and interval of the legal values.",
        "The step attribute is applicable to `<input>` elements of the following",
        "types: number, range, date, datetime, datetime-local, month, time and week.",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Attributes/step",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "`type`",
      scalaAliases = List("typ", "tpe"),
      domName = "type",
      namespace = None,
      scalaValueType = "String",
      codec = "StringAsIs",
      reflectedProp = None,
      commentLines = List(
        "This attribute has several meanings depending on what element it's applied to. ",
        "It could indicate the type of a button, an input, a script, a stylesheet, etc."
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/input#input_types",
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/button#type",
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/object#type",
      ),
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "unselectable",
      domName = "unselectable",
      namespace = None,
      scalaValueType = "Boolean",
      codec = "BooleanAsOnOffString",
      reflectedProp = None,
      commentLines = List(
        "IE-specific property to prevent user selection",
        "",
        "Note: This attribute is non-standard and obsolete. Use the CSS user-select property instead.",
      ),
      docUrls = Nil,
    ),

    AttrDef(
      tagType = HtmlTagType,
      scalaName = "widthAttr",
      domName = "width",
      namespace = None,
      scalaValueType = "Int",
      codec = "IntAsString",
      reflectedProp = None,
      commentLines = List(
        "The `width` attribute specifies the pixel width of the following elements:",
        "`<canvas>, <embed>, <iframe>, <img>, <input type=\"image\">, <object>, <video>`",
      ),
      docUrls = List(
        "https://developer.mozilla.org/en-US/docs/Web/HTML/Element/object#width",
      ),
    ),

  )

}
