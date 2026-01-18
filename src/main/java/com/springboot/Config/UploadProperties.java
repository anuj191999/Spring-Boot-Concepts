package com.springboot.Config;

import lombok.Data;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
public class UploadProperties {

    private String tempRoot;
    private String finalRoot;
    private long urlExpirySeconds;

}
