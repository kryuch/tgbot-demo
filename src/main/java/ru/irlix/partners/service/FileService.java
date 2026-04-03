package ru.irlix.partners.service;

import org.telegram.telegrambots.meta.api.objects.Document;
import ru.irlix.partners.api.PathDto;

public interface FileService {

    PathDto save(Document document, String userId);
}
