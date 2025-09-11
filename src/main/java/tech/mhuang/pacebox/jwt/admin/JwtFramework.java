package tech.mhuang.pacebox.jwt.admin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.jwt.admin.bean.Jwt;
import tech.mhuang.pacebox.jwt.admin.external.IJwtExternal;
import tech.mhuang.pacebox.jwt.admin.external.IJwtProducer;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Jwt框架实现
 *
 * @author mhuang
 * @since 1.0.0
 */
public class JwtFramework {
    private static final Logger log = LoggerFactory.getLogger(JwtFramework.class);
    /**
     * jwt参数
     */
    private final Jwt jwt;

    /**
     * jwt扩展
     */
    private IJwtExternal external;

    private final Map<String, IJwtProducer> producerMap = new ConcurrentHashMap<>();

    /**
     * 获取对应创建key的生产类
     *
     * @param key 键
     * @return jwt生产类
     */
    public IJwtProducer getProducer(String key) {
        return this.producerMap.get(key);
    }

    /**
     * 自定义jwt扩展、可通过重构IJwtExternal方法重写Jwt实现、默认通过JwtHelper实现
     *
     * @param external 扩展接口、可实现后进行重构
     * @return jwt框架
     */
    public JwtFramework external(IJwtExternal external) {
        this.external = external;
        return this;
    }

    public JwtFramework(Jwt jwt) {
        this.jwt = jwt;
    }

    /**
     * 运行
     */
    public void start() {
        log.info("正在启动JWT配置");
        if (external == null) {
            external = new IJwtExternal() {
            };
        }
        CheckAssert.check(jwt, "没有找到JWT对象配置");
        jwt.getBeanMap().forEach((key, bean) -> {
            IJwtProducer jwtProducer = external.create(key);
            jwtProducer.add(bean);
            jwtProducer.name(key);
            this.producerMap.put(key, jwtProducer);
        });
        log.info("JWT启动成功");
    }

    public Jwt getJwt() {
        return jwt;
    }

    public IJwtExternal getExternal() {
        return external;
    }

    public void setExternal(IJwtExternal external) {
        this.external = external;
    }

    public Map<String, IJwtProducer> getProducerMap() {
        return producerMap;
    }
}