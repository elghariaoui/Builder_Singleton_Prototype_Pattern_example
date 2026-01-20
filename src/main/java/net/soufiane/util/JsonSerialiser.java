package net.soufiane.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonSerialiser<T> {

        public String toJson(T dataObject){
            ObjectMapper objectMapper = new ObjectMapper();
            try {
                String json = objectMapper.writer().withDefaultPrettyPrinter().writeValueAsString(dataObject);
                return json;
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }
}

