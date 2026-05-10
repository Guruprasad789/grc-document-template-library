package com.internship.tool.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class DocumentTemplateResponse {

    private Long id;
    private String templateName;
    private String description;
    private String content;
}