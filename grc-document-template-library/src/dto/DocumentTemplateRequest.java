package com.internship.tool.dto;

import lombok.Data;

@Data
public class DocumentTemplateRequest {

    private String templateName;
    private String description;
    private String content;
}