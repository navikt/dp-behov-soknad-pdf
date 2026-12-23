package no.nav.dagpenger.innsending.pdf

import org.junit.jupiter.api.Test
import kotlin.test.assertContains
import kotlin.test.assertTrue

internal class PdfBuilderTest {
    private val htmlUtenSluttTagg =
        """
        <html lang="no"><head><title>Søknad</title></head><body>
        <div><ul><li>Punkt én<li>Punkt to</div><p>Avsnitt<br>med linjeskift</p>
        </body></html>
        """.trimIndent()

    @Test
    fun `lager pdf av html med manglende sluttagger`() {
        val pdf = PdfBuilder.lagPdf(htmlUtenSluttTagg)
        assertTrue(pdf.decodeToString(endIndex = 5).startsWith("%PDF"))
    }

    @Test
    fun `normaliserer til gyldig xhtml`() {
        val xhtml = PdfBuilder.tilXhtml(htmlUtenSluttTagg)
        assertContains(xhtml, "</ul>")
        assertContains(xhtml, "<br />")
    }
}
