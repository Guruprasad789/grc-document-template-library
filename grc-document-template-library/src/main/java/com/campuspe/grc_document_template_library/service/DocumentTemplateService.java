package com.campuspe.grc_document_template_library.service;

import com.campuspe.grc_document_template_library.entity.DocumentTemplate;

import java.util.List;

public interface DocumentTemplateService {

    DocumentTemplate create(DocumentTemplate dto);

    List<DocumentTemplate> getAll();

    List<DocumentTemplate> getByTitle(String title);

    DocumentTemplate getById(Long id);

    DocumentTemplate update(Long id, DocumentTemplate dto);

    void delete(Long id);
}
