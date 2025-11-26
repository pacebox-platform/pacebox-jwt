package tech.mhuang.pacebox.jwt.admin;

import io.jsonwebtoken.io.DeserializationException;
import io.jsonwebtoken.io.Deserializer;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;

import java.io.Reader;

public class JacksonDeserializer<T> implements Deserializer<T> {

    private final JacksonJsonService jacksonJsonService;
    private final Class<T> returnType;
    public JacksonDeserializer(JacksonJsonService jacksonJsonService, Class<T> returnType) {
        this.jacksonJsonService = jacksonJsonService;
        this.returnType = returnType;
    }

    @Override
    public T deserialize(byte[] bytes) throws DeserializationException {
        return jacksonJsonService.readToData( bytes,returnType);
    }

    @Override
    public T deserialize(Reader reader) throws DeserializationException {
        return jacksonJsonService.readToData( reader,returnType);
    }
}
