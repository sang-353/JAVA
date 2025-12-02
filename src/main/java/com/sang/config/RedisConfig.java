package com.sang.config;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    // 配置 RedisTemplate（Redis 操作模板，项目中直接注入使用）
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionfactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionfactory);

        // 1. 配置 JSON 序列化器，指定要序列化的对象类型（这里用 Object 表示支持所有对象）

        Jackson2JsonRedisSerializer<Object> jacksonSerializer = new Jackson2JsonRedisSerializer<>(Object.class);

        // 2. 配置 ObjectMapper

        ObjectMapper objectMapper = new ObjectMapper();
        // 让 Jackson 能访问对象的所有字段（包括 private，不用强制写 getter/setter）
        objectMapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        //启用“默认类型”：序列化时会把对象的类名存到 JSON 里，反序列化时能准确识别类型
        objectMapper.enableDefaultTyping(ObjectMapper.DefaultTyping.NON_FINAL);

        // 3. 把配置好的 ObjectMapper 交给序列化器

        jacksonSerializer.setObjectMapper(objectMapper);

        //4. 把序列化器交给 RedisTemplate，让 RedisTemplate 自动用它处理值的序列化

        // 1. 配置键（key）的序列化：用字符串序列化（Redis 键都是字符串）
        template.setKeySerializer(new StringRedisSerializer());
        // 2. 配置值（value）的序列化：用 Jackson JSON 序列化
        template.setValueSerializer(jacksonSerializer);
        // 3. 配置哈希类型的键和值序列化（可选，如需操作 Hash 结构）
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(jacksonSerializer);

        template.afterPropertiesSet();
        return template;
    }
}