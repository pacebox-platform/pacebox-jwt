package tech.mhuang.pacebox.jwt.admin.bean;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * JWT 配置类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class Jwt {

    /**
     * 可指定多个key,value
     */
    private Map<String, JwtBean> beanMap = new ConcurrentHashMap<>();

    public Map<String, JwtBean> getBeanMap() {
        return beanMap;
    }

    public void setBeanMap(Map<String, JwtBean> beanMap) {
        this.beanMap = beanMap;
    }

    /**
     * jwt的bean
     */
    public static class JwtBean {
        public JwtBean() {
            this.clientId = JwtConsts.DEFAULT_CLIENT_ID;
            this.secret = JwtConsts.DEFAULT_SECRET;
            this.name = JwtConsts.DEFAULT_NAME;
            this.type = JwtConsts.DEFAULT_TYPE;
            this.headerName = JwtConsts.DEFAULT_HEADER_NAME;
            this.expireMinute = JwtConsts.DEFAULT_EXPIRE_MINUTE;
        }

        /**
         * 是否开启JWT
         */
        private boolean enable;
        /**
         * 默认是authToken
         */
        private String clientId;

        /**
         * 默认是YXV0aGVyIGlzIG1odWFuZywgcGFjZWJveCBpcyBnb29kIGZyYW1ld29yayBsaXN0LHBhY2Vib3ggc3VwcG9ydCBhbGwgZnJhbWV3b3Jr
         */
        private String secret;

        /**
         * 默认是mhuang
         */
        private String name;

        /**
         * 默认是Authorization，请求Header的头
         */
        private String type;

        /**
         * header值前缀必带参数,默认是Bearer
         */
        private String headerName;

        /**
         * 过期时间、分钟、默认30天
         */
        private Long expireMinute;

        public boolean isEnable() {
            return enable;
        }

        public void setEnable(boolean enable) {
            this.enable = enable;
        }

        public String getClientId() {
            return clientId;
        }

        public void setClientId(String clientId) {
            this.clientId = clientId;
        }

        public String getSecret() {
            return secret;
        }

        public void setSecret(String secret) {
            this.secret = secret;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getHeaderName() {
            return headerName;
        }

        public void setHeaderName(String headerName) {
            this.headerName = headerName;
        }

        public Long getExpireMinute() {
            return expireMinute;
        }

        public void setExpireMinute(Long expireMinute) {
            this.expireMinute = expireMinute;
        }
    }
}