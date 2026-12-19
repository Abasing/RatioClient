/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

import java.util.HashMap;
import java.util.Map;

public enum l {
    HTML("html", "text/html"),
    PNG("png", "image/png"),
    WEBM("webm", "video/webm"),
    SVG("svg", "image/svg+xml"),
    JS("js", "text/javascript"),
    ICO("ico", "image/vnd.microsoft.icon"),
    TTF("ttf", "font/ttf"),
    CSS("css", "text/css"),
    MP4("mp4", "video/mp4"),
    GIF("gif", "image/gif");

    private final String fileEnding;
    private final String mimeType;
    private static final Map<String, l> mimeNameToType;

    private l(String string2, String string3) {
        this.fileEnding = string2;
        this.mimeType = string3;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public static l getMimeType(String string) {
        int n2 = string.lastIndexOf(".");
        if (n2 == -1) {
            return null;
        }
        if (n2 + 1 >= string.length()) {
            return null;
        }
        String string2 = string.substring(n2 + 1);
        return mimeNameToType.get(string2);
    }

    static {
        mimeNameToType = new HashMap<String, l>();
        for (l l2 : l.values()) {
            mimeNameToType.put(l2.fileEnding, l2);
        }
    }
}

