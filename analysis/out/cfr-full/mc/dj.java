/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Maps
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 */
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.IllegalFormatException;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class dj {
    private static final Pattern a = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    private static final Splitter b = Splitter.on((char)'=').limit(2);
    private static dj c = new dj();
    private final Map<String, String> d = Maps.newHashMap();
    private long e;

    public dj() {
        try {
            InputStream inputStream = dj.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");
            for (String string : IOUtils.readLines((InputStream)inputStream, (Charset)Charsets.UTF_8)) {
                if (string.isEmpty() || string.charAt(0) == '#' || (cfr_renamed_1 = (String[])Iterables.toArray((Iterable)b.split((CharSequence)string), String.class)) == null || cfr_renamed_1.length != 2) continue;
                cfr_renamed_1 = cfr_renamed_1[0];
                cfr_renamed_1 = a.matcher(cfr_renamed_1[1]).replaceAll("%$1s");
                this.d.put(cfr_renamed_1, cfr_renamed_1);
            }
            this.e = System.currentTimeMillis();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    static dj a() {
        return c;
    }

    public static synchronized void a(Map<String, String> map) {
        dj.c.d.clear();
        dj.c.d.putAll(map);
        dj.c.e = System.currentTimeMillis();
    }

    public synchronized String a(String string) {
        return this.c(string);
    }

    public synchronized String a(String string, Object ... objectArray) {
        String string2 = this.c(string);
        try {
            return String.format(string2, objectArray);
        }
        catch (IllegalFormatException cfr_renamed_0) {
            return "Format error: " + string2;
        }
    }

    private String c(String string) {
        cfr_renamed_1 = this.d.get(string);
        return cfr_renamed_1 == null ? string : cfr_renamed_1;
    }

    public synchronized boolean b(String string) {
        return this.d.containsKey(string);
    }

    public long c() {
        return this.e;
    }
}

