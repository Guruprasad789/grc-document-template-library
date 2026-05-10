package com.internship.tool.service;

import com.internship.tool.entity.DocumentTemplate;
import com.internship.tool.repository.DocumentTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentTemplateService {

    private final DocumentTemplateRepository repository;

    public DocumentTemplate create(DocumentTemplate template) {
        return repository.save(template);
    }

    public List<DocumentTemplate> getAll() {
        return repository.findAll();
    }

    public DocumentTemplate getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}