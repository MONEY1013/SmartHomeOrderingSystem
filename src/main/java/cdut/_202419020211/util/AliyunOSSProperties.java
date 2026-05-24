package cdut._202419020211.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Data
@Component
@ConfigurationProperties(prefix = "aliyun.oss")
public class AliyunOSSProperties {

    private String endpoint = "oss-cn-chengdu.aliyuncs.com";
    private String bucketName = "java-money";
    private String region = "cn-chengdu";
}
