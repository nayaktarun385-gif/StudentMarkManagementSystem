package com.university.erp.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;

@RestController
@RequestMapping("/api/download")
public class DownloadController {

    private static final String DESKTOP_DIR = "c:\\Users\\ramesh\\OneDrive\\Desktop\\";
    private static final String PROJECT_DIR = "c:\\Users\\ramesh\\OneDrive\\Desktop\\mini project\\";

    @GetMapping("/{type}")
    public ResponseEntity<Resource> downloadZip(@PathVariable String type) {
        String filename;
        if ("source".equalsIgnoreCase(type) || "sourcecode".equalsIgnoreCase(type)) {
            filename = "Apex-University-ERP-SourceCode.zip";
        } else {
            filename = "Apex-University-ERP.zip";
        }

        File file = new File(DESKTOP_DIR + filename);
        if (!file.exists()) {
            file = new File(PROJECT_DIR + filename);
        }

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .header(HttpHeaders.CONTENT_LENGTH, String.valueOf(file.length()))
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
