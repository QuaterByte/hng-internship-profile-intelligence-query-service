package com.hng.internship.profile_intelligence.model.helper;

import java.time.Instant;

public class ISO8601Formatter {

    public static String utc8601ToString(){
        StringBuilder builder = new StringBuilder(Instant.now().toString());
        builder = builder.delete(21, 28);
        return  builder.toString();
    }
}
