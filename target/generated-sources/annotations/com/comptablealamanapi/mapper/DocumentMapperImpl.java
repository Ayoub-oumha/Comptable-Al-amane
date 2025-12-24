package com.comptablealamanapi.mapper;

import com.comptablealamanapi.dto.response.DocumentResponse;
import com.comptablealamanapi.entity.Document;
import com.comptablealamanapi.entity.Societe;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-18T20:32:41+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Oracle Corporation)"
)
@Component
public class DocumentMapperImpl implements DocumentMapper {

    @Override
    public DocumentResponse toResponse(Document document) {
        if ( document == null ) {
            return null;
        }

        DocumentResponse.DocumentResponseBuilder documentResponse = DocumentResponse.builder();

        documentResponse.societeId( documentSocieteId( document ) );
        documentResponse.id( document.getId() );
        documentResponse.numeroPiece( document.getNumeroPiece() );
        documentResponse.type( document.getType() );
        documentResponse.categorieComptable( document.getCategorieComptable() );
        documentResponse.datePiece( document.getDatePiece() );
        documentResponse.montant( document.getMontant() );
        documentResponse.fournisseur( document.getFournisseur() );
        documentResponse.fichierPiece( document.getFichierPiece() );
        documentResponse.statut( document.getStatut() );
        documentResponse.dateValidation( document.getDateValidation() );
        documentResponse.commentaireComptable( document.getCommentaireComptable() );
        documentResponse.createdAt( document.getCreatedAt() );
        documentResponse.updatedAt( document.getUpdatedAt() );

        return documentResponse.build();
    }

    @Override
    public List<DocumentResponse> toResponseList(List<Document> documents) {
        if ( documents == null ) {
            return null;
        }

        List<DocumentResponse> list = new ArrayList<DocumentResponse>( documents.size() );
        for ( Document document : documents ) {
            list.add( toResponse( document ) );
        }

        return list;
    }

    private Long documentSocieteId(Document document) {
        if ( document == null ) {
            return null;
        }
        Societe societe = document.getSociete();
        if ( societe == null ) {
            return null;
        }
        Long id = societe.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
