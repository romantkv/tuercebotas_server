package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.service.ImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api/images")
@RequiredArgsConstructor
public class ImageController {

    private final ImageService imageService;

    @PatchMapping("{teamUuid}")
    public ResponseEntity<String> uploadImages(@RequestParam("file") MultipartFile file, @PathVariable String teamUuid){
        String response = imageService.uploadImage(file, teamUuid);
        return ResponseEntity.ok(response);
    }
}
