package ru.irlix.partners.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "FileUploadingClient", url = "https://api.telegram.org/")
public interface FilePathClient {

    @GetMapping(path = "bot${bot.token}/getFile?file_id={fileId}")
    DocumentPathResultDto getPath(@PathVariable("fileId") String fileId);

    @GetMapping(path = "file/bot${bot.token}/{filePath}")
    ByteArrayResource getFile(@PathVariable("filePath") String filePath);
}
