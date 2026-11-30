package no.nav.klage.controller

import no.nav.klage.getLogger
import no.nav.klage.service.AttachmentService
import org.springframework.core.io.Resource
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile
import java.io.FileNotFoundException

@RestController
@RequestMapping("attachment")
class AttachmentController(
    private val attachmentService: AttachmentService,
) {
    companion object {
        @Suppress("JAVA_CLASS_ON_COMPANION")
        private val logger = getLogger(javaClass.enclosingClass)
    }

    @GetMapping("{id}")
    fun getAttachment(
        @PathVariable("id") id: String,
    ): ResponseEntity<Resource> {
        logger.debug("Get attachment requested with id {}", id)
        return try {
            val resource = attachmentService.getAttachmentAsResource(id)
            ResponseEntity
                .ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource)
        } catch (fnfe: FileNotFoundException) {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("{id}/exists")
    fun attachmentExists(
        @PathVariable("id") id: String,
    ): Boolean {
        logger.debug("Attachment exists requested with id {}", id)
        return attachmentService.attachmentExists(id)
    }

    @PostMapping
    fun addAttachment(
        @RequestParam("file") file: MultipartFile,
    ): ResponseEntity<AttachmentCreatedResponse> {
        logger.debug("Add attachment requested.")
        val id = attachmentService.saveAttachment(file)
        return ResponseEntity(
            AttachmentCreatedResponse(id),
            HttpStatus.CREATED,
        )
    }

    @DeleteMapping("{id}")
    fun deleteAttachment(
        @PathVariable("id") id: String,
    ): Boolean {
        logger.debug("Delete attachment requested.")
        return attachmentService.deleteAttachment(id)
    }

    data class AttachmentCreatedResponse(
        val id: String,
    )
}
