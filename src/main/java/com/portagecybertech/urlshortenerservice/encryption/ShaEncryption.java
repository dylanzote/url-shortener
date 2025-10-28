package com.portagecybertech.urlshortenerservice.encryption;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Component;

@Component
public class ShaEncryption {
    public String encryptString(String data) {
        return DigestUtils.sha512Hex(data);
    }
}
