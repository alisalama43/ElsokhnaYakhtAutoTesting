package com.elsokhna.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class JsonDataReader {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private JsonDataReader() {
    }

    public static <T> List<T> readList(String resourcePath, TypeReference<List<T>> typeReference) {
        try (InputStream inputStream = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new RuntimeException("JSON resource not found in classpath: " + resourcePath);
            }
            return objectMapper.readValue(inputStream, typeReference);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON resource: " + resourcePath, e);
        }
    }

    public static <T> Object[][] readAsDataProvider(String resourcePath, TypeReference<List<T>> typeReference) {
        List<T> dataList = readList(resourcePath, typeReference);
        return dataList.stream()
                .map(item -> new Object[]{item})
                .toArray(Object[][]::new);
    }
}