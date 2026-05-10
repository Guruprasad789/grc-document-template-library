package com.campuspe.grc_document_template_library.service.impl;

import com.campuspe.grc_document_template_library.entity.DocumentTemplate;
import com.campuspe.grc_document_template_library.repository.DocumentTemplateRepository;
import com.campuspe.grc_document_template_library.service.DocumentTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentTemplateServiceImpl implements DocumentTemplateService {

    private final DocumentTemplateRepository repository;

    @Override
    public DocumentTemplate create(DocumentTemplate dto) {
        return repository.save(dto);
    }

    @Override
    public List<DocumentTemplate> getAll() {
        return repository.findAll();
    }

    @Override
    public List<DocumentTemplate> getByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public DocumentTemplate getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));
    }

    @Override
    public DocumentTemplate update(Long id, DocumentTemplate dto) {
        DocumentTemplate existing = getById(id);
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setCategory(dto.getCategory());
        existing.setStatus(dto.getStatus());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
