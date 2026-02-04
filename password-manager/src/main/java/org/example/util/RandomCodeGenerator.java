package org.example.util;

import java.util.Random;

public class RandomCodeGenerator {

    public static String generate() {
        Random r = new Random();
        int code = 100000 + r.nextInt(900000);
        return String.valueOf(code);
    }
}
