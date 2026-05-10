package com.campuspe.grc_document_template_library.repository;

import com.campuspe.grc_document_template_library.entity.DocumentTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentTemplateRepository extends JpaRepository<DocumentTemplate, Long> {

    List<DocumentTemplate> findByCategory(String category);

    List<DocumentTemplate> findByTitleContainingIgnoreCase(String title);
}
