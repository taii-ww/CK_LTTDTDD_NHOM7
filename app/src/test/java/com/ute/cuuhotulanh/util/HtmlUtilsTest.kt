package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Test

class HtmlUtilsTest {
    @Test fun boldAndEntities() = assertEquals("Hi a & b", "<b>Hi</b> a &amp; b".stripHtml())
    @Test fun listItems() = assertEquals("One\nTwo", "<ol><li>One</li><li>Two</li></ol>".stripHtml())
    @Test fun breaks() = assertEquals("One\nTwo\nThree", "One<br>Two<br />Three".stripHtml())
    @Test fun entities() = assertEquals("\"a' <b> & c", "&quot;a&#39; &lt;b&gt; &amp; c".stripHtml())
    @Test fun extraWhitespace() = assertEquals("a\nb", " a &nbsp; <br><br>  b  ".stripHtml())
    @Test fun empty() = assertEquals("", "".stripHtml())
    @Test fun plainText() = assertEquals("hello world", "hello world".stripHtml())
}
