package ru.irlix.partners.service.impl;

import com.amazonaws.services.s3.AmazonS3;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Document;
import ru.irlix.partners.api.DocumentPathResultDto;
import ru.irlix.partners.api.FilePathClient;
import ru.irlix.partners.api.PathDto;
import ru.irlix.partners.service.FileService;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FilePathClient filePathClient;

    private final AmazonS3 s3;

    @Value("${s3.bucket.name}")
    private String bucketName;

    @Value("${s3.storage.route}")
    private String s3StorageRoute;

    @Override
    public PathDto save(Document document, String userId) {
        DocumentPathResultDto documentPathResultDto = filePathClient.getPath(document.getFileId());
        String filePath = documentPathResultDto.result().filePath();
        String fileType = filePath.substring(filePath.lastIndexOf("."));
        var resource = filePathClient.getFile(filePath);
        String fileName = getFileName(userId, fileType);
        File file = byteArrayToFile(fileName, resource.getByteArray());
        s3.putObject(bucketName, fileName, file);
        log.info("Document with name {} for Chat by id {} successfully downloaded", fileName, userId);
        if (file.delete()) {
            log.info("Temporary file {} deleted", file.getPath());
        }
        return new PathDto(
                userId,
                s3StorageRoute + "/" + fileName);
    }

    private File byteArrayToFile(String name, byte[] content) {
        File file;
        String suffix = name.substring(name.lastIndexOf("."));
        try {
            file = File.createTempFile(name, suffix);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            outputStream.write(content);
        } catch (IOException e) {
            System.out.println("Incorrect filepath");
        }
        return file;
    }

    private String getFileName(String chatId, String fileType) {
        return "Document_" + chatId + "_" + UUID.randomUUID() + fileType;
    }
}
