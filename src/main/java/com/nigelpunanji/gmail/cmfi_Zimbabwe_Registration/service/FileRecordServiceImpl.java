package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.FileRecord;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.FileRecordRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Data
@Service
public class FileRecordServiceImpl implements FileRecordService {

    @Autowired
    private FileRecordRepository fileRecordRepository;

    @Override
    public void saveFileRecord(String fileName, byte[] file, String contentType) {
        FileRecord fileRecord = new FileRecord();
        fileRecord.setFileName(fileName);
        fileRecord.setFile(file);
        fileRecord.setContentType(contentType);
        fileRecordRepository.save(fileRecord);
    }

    @Override
    public FileRecord saveFileRecord(String fileName, byte[] file) {
        return fileRecordRepository.save(new FileRecord());
    }

    @Override
    public void deleteFileRecord(long id) {
        fileRecordRepository.deleteById(id);
    }

    @Override
    public FileRecord getFileRecordByName(String fileName) {
        return fileRecordRepository.findByFileName(fileName).orElse(null);
    }

    @Override
    public List<FileRecord> getAllFileRecords() {
        List<FileRecord> records = fileRecordRepository.findAll();
        for (FileRecord record : records) {
            String base64 = Base64.getEncoder().encodeToString(record.getFileContent());
            record.setFileContentBase64(base64);
            String filenameLower = record.getFileName().toLowerCase();
            boolean isImage = filenameLower.matches(".*\\.(png|jpg|jpeg|gif|bmp)$");
            record.setIsImage(isImage);
        }
        return records;
    }

    @Override
    public Optional<Object> findById(Long id) {
        return fileRecordRepository.findById(id).map(record -> (Object) record);
    }
}