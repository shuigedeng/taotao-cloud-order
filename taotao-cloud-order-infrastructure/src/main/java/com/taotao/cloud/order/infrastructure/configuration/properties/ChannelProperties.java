package com.taotao.cloud.order.infrastructure.configuration.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * ChannelProperties
 *
 * @author shuigedeng
 * @version 2026.04
 * @since 2025-12-19 09:30:45
 */
@Data
@Configuration(proxyBeanMethods = false)
@ConfigurationProperties(prefix = "taotao.cloud.goods.channel")
public class ChannelProperties {

}
