package tech.mhuang.pacebox.jwt.admin;

import io.jsonwebtoken.io.SerializationException;
import io.jsonwebtoken.io.Serializer;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

public class JacksonSerializer implements Serializer<Map<String, ?>> {

    private final JacksonJsonService jsonService;

    public JacksonSerializer(JacksonJsonService jsonService) {
        this.jsonService = jsonService;
    }

    @Override
    public byte[] serialize(Map<String, ?> stringMap) throws SerializationException {
        return jsonService.toMapByte(stringMap);
    }

    @Override
    public void serialize(Map<String, ?> stringMap, OutputStream out) throws SerializationException {
        try {
            out.write(serialize(stringMap));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}