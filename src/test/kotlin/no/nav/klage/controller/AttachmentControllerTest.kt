package no.nav.klage.controller

import no.nav.klage.service.AttachmentService
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

class AttachmentControllerTest {
    private val attachmentService = mock(AttachmentService::class.java)
    private val attachmentController = AttachmentController(attachmentService)

    @Test
    fun `attachmentExists returns true when file exists`() {
        `when`(attachmentService.attachmentExists("abc")).thenReturn(true)

        assertThat(attachmentController.attachmentExists("abc")).isTrue()
    }

    @Test
    fun `attachmentExists returns false when file is missing`() {
        `when`(attachmentService.attachmentExists("abc")).thenReturn(false)

        assertThat(attachmentController.attachmentExists("abc")).isFalse()
    }
}
