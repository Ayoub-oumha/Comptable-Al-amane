package com.comptablealamanapi.controller;

import com.comptablealamanapi.dto.response.DocumentResponse;
import com.comptablealamanapi.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comptable")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('COMPTABLE')")
public class ComptableDocumentController {
    private final DocumentService documentService;
    
    @GetMapping("/pending")
    public ResponseEntity<List<DocumentResponse>> getAllPendingDocuments() {
        return ResponseEntity.ok(documentService.getPendingDocuments());
    }
    
    @GetMapping("/pending/societe/{societeId}")
    public ResponseEntity<List<DocumentResponse>> getPendingDocumentsBySociete(@PathVariable Long societeId) {
        return ResponseEntity.ok(documentService.getPendingDocumentsBySociete(societeId));
    }
    
    @PutMapping("/{documentId}/validate")
    public ResponseEntity<DocumentResponse> validateDocument(
            @PathVariable Long documentId,
            @RequestBody(required = false) String commentaire) {
        return ResponseEntity.ok(documentService.validateDocument(documentId, commentaire));
    }
    
    @PutMapping("/{documentId}/reject")
    public ResponseEntity<DocumentResponse> rejectDocument(
            @PathVariable Long documentId,
            @RequestBody String motif) {
        return ResponseEntity.ok(documentService.rejectDocument(documentId, motif));
    }
    
    @GetMapping("/documents/societe/{societeId}")
    public ResponseEntity<List<DocumentResponse>> getDocumentsBySociete(@PathVariable Long societeId) {
        return ResponseEntity.ok(documentService.getDocumentsBySociete(societeId));
    }
}
