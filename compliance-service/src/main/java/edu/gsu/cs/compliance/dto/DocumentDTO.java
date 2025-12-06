package edu.gsu.cs.compliance.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DocumentDTO {
    private Long id;
    private String documentType;
    private LocalDate expirationDate;
    private String fileUrl;
    private Long entityId;
}
