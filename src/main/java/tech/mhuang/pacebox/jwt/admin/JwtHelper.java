package tech.mhuang.pacebox.jwt.admin;

import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import tech.mhuang.pacebox.core.date.DateTimeUtil;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;
import tech.mhuang.pacebox.jwt.admin.bean.Jwt;
import tech.mhuang.pacebox.jwt.admin.external.IJwtProducer;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.security.Key;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * jwt帮助类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class JwtHelper implements IJwtProducer {

    private Jwt.JwtBean jwt;

    @Override
    public void name(String name) {
    }

    @Override
    public void add(Jwt.JwtBean jwt) {
        this.jwt = jwt;
    }

    @Override
    public Jwt.JwtBean jwt() {
        return this.jwt;
    }

    /**
     * 解析Token
     *
     * @param jsonWebToken 解析的token
     * @return 解析后的数据
     */
    @Override
    public Map<String, Object> parse(String jsonWebToken) {
        SecretKey key = Keys.hmacShaKeyFor(DatatypeConverter.parseBase64Binary(jwt.getSecret()));
        jsonWebToken = jsonWebToken.replaceAll(" ", "");
        return Jwts.parser()
                .json(new JacksonDeserializer(new JacksonJsonService(),Map.class))
                .verifyWith(key).build()
                .parseSignedClaims(jsonWebToken).getPayload();
    }

    /**
     * 刷新Token
     *
     * @param claims 刷新的数据
     * @return 返回新token
     */
    @Override
    public String refresh(Map<String, Object> claims) {
        return create(claims);
    }

    private final static String TYPE = "type";
    private final static String VALUE = "JWT";

    /**
     * 创建Token
     *
     * @param claims 需要创建的数据
     * @return token
     */
    @Override
    public String create(Map<String, Object> claims) {
        byte[] apiKeySecretBytes = DatatypeConverter.parseBase64Binary(jwt.getSecret());
        Key signingKey = new SecretKeySpec(apiKeySecretBytes, "HmacSHA512");
        JwtBuilder builder = Jwts.builder()
                .json(new JacksonSerializer(new JacksonJsonService()))
                .header().add(TYPE, VALUE)
                .and().claims(claims)
                .issuer(jwt.getName())
                .audience().add(jwt.getClientId()).and()
                .signWith(signingKey);

        LocalDateTime currentTime = LocalDateTime.now();
        LocalDateTime dateTime = currentTime.plusMinutes(jwt.getExpireMinute());
        builder.expiration(DateTimeUtil.localDateTimeToDate(dateTime)).notBefore(DateTimeUtil.localDateTimeToDate(currentTime));
        return builder.compact();
    }
}