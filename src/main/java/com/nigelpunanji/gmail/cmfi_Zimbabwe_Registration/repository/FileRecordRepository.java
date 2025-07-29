package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.FileRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FileRecordRepository extends JpaRepository<FileRecord, Long> {
    Optional<FileRecord> findByFileName(String fileName);
}
