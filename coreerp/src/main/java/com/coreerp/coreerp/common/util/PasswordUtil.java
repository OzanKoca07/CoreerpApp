// src/main/java/com/coreerp/common/util/PasswordUtil.java
package com.coreerp.coreerp.common.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class PasswordUtil {
    private static final PasswordEncoder encoder = new BCryptPasswordEncoder();

    private PasswordUtil() {
    }

    public static String hash(String raw) {
        return encoder.encode(raw);
    }

    public static boolean matches(String raw, String hash) {
        return encoder.matches(raw, hash);
    }
}
