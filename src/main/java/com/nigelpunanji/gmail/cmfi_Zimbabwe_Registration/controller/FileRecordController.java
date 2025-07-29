package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.FileRecord;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service.FileRecordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Controller
public class FileRecordController {

    @Autowired
    private FileRecordService fileRecordService;

    // Utility method to check token validity
    private boolean isAuthenticated(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("authToken") == null) {
            return false;
        }
        String token = (String) session.getAttribute("authToken");
        return validateToken(token);
    }

    private boolean validateToken(String token) {
        // Your token validation logic here
        return true; // Replace with real validation if needed
    }

    @GetMapping("/upload")
//   @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String showUploadForm(HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }
        return "upload";
    }
    @GetMapping("/read")
    public String reads(){
        return "file";
    }

    @PostMapping("/upload")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String handleFileUpload(@RequestParam("fileName") String fileName,
                                   @RequestParam("file") MultipartFile file,
                                   Model model,
                                   HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }
        try {
            byte[] fileBytes = file.getBytes();
            String contentType = file.getContentType();

            System.out.println("Uploading file: " + file.getOriginalFilename());
            System.out.println("ContentType: " + contentType);
            System.out.println("Size: " + fileBytes.length + " bytes");

            fileRecordService.saveFileRecord(fileName, fileBytes, contentType);
            model.addAttribute("message", "File uploaded successfully!");
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("message", "Failed to upload file.");
        }
        return "result";
    }

    @GetMapping("/files")
//    @Secured("ROLE_ADMIN")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String listAllFileRecords(Model model, HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }

        // Insert debug here:
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String authorities = auth.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .collect(Collectors.joining(", "));
        System.out.println("User authorities: " + authorities);

        List<FileRecord> fileRecords = fileRecordService.getAllFileRecords();
        model.addAttribute("fileRecords", fileRecords);
        return "fileList";
    }

    @GetMapping("/user")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String userAllFileRecords(HttpServletRequest request, Model model) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }
        List<FileRecord> fileRecords = fileRecordService.getAllFileRecords();
        model.addAttribute("fileRecords", fileRecords);
        return "userfile";
    }

    @GetMapping("/file")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String getFileByName(@RequestParam("name") String fileName, Model model, HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }
        FileRecord fileRecord = fileRecordService.getFileRecordByName(fileName);
        if (fileRecord == null) {
            model.addAttribute("error", "File not found");
            return "error";
        }
        model.addAttribute("fileRecord", fileRecord);
        return "fileList";
    }
    @GetMapping("/view3d")
    public String show3DView() {
//        @PathVariable Long id, Model model, HttpServletRequest request
        // Optional: check authentication
//        String imageUrl = "/media/4" ; // URL to access the image
//        model.addAttribute("imageUrl", imageUrl);
        return "view3d"; // your template name
    }

    @GetMapping("/media/{id}")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<byte[]> serveFile(@PathVariable Long id, HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            // Since this returns a ResponseEntity, better to throw an exception or return 401
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
        }
        FileRecord fileRecord = (FileRecord) fileRecordService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        String contentType = fileRecord.getContentType();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(contentType));
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileRecord.getFileName() + "\"");

        System.out.println("Serving file ID: " + id);
        System.out.println("ContentType: " + contentType);
        System.out.println("Size: " + fileRecord.getFileContent().length + " bytes");

        return new ResponseEntity<>(fileRecord.getFileContent(), headers, HttpStatus.OK);
    }

    @PostMapping("/delete/{id}")
//    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String deleteFile(@PathVariable Long id, HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return "redirect:/auth/login";
        }
        fileRecordService.deleteFileRecord(id);
        return "redirect:/files"; // after deletion, redirect to list
    }
    @GetMapping("/tm")
    public String version(){
        return"ai";
    }
}