package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;



import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.FileRecord;

import java.util.List;
import java.util.Optional;

public interface FileRecordService {
    void saveFileRecord(String fileName, byte[] file, String contentType);
    FileRecord saveFileRecord(String fileName, byte[] file);
    void deleteFileRecord(long id);
    FileRecord getFileRecordByName(String fileName);
    List<FileRecord> getAllFileRecords();

    Optional<Object> findById(Long id);
}
