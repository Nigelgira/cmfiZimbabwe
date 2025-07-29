package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "file_record")
public class FileRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Lob
    private byte[] file;
    private String fileContentBase64; // for images
    private boolean isImage;

    private String contentType; // MIME type

    public byte[] getFileContent() {
        if (file != null) {
            return file;
        } else if (fileContentBase64 != null) {
            return java.util.Base64.getDecoder().decode(fileContentBase64);
        } else {
            return new byte[0]; // fallback
        }
    }

    public String getContentType() {
        return contentType != null ? contentType : "application/octet-stream";
    }

    public void setIsImage(boolean isImage) {
    }
}