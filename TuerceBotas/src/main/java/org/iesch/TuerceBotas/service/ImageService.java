package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.InternalServerException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.iesch.TuerceBotas.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final String UPLOAD_DIR = "uploads/images/";
    private final TeamRepository teamRepository;

    @Transactional
    public String uploadImage(MultipartFile file, String uuid) {
        Team team = teamRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));

        Path uploadPath = Paths.get(UPLOAD_DIR);

        try {
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());

            if (extension == null){
                extension = "png";
            }

            String imageName = UUID.randomUUID()+"-"+team.getAbbreviation()+"."+extension;
            Path imagePath = uploadPath.resolve(imageName);

            Files.copy(file.getInputStream(), imagePath, StandardCopyOption.REPLACE_EXISTING);

            if (team.getImageName() != null){
                Path existingImage = uploadPath.resolve(team.getImageName());
                Files.deleteIfExists(existingImage);
            }

            team.setImageName(imageName);

            return imageName;
        } catch (java.io.IOException e) {
            throw new InternalServerException("There was an error trying to save the image");
        }
    }
}
