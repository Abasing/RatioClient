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
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class bnt {
    private static final Splitter b = Splitter.on((char)'=').limit(2);
    private static final Pattern c = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    Map<String, String> a = Maps.newHashMap();
    private boolean d;

    public synchronized void a(bni bni2, List<String> list) {
        this.a.clear();
        for (String string : list) {
            cfr_renamed_1 = String.format("lang/%s.lang", string);
            for (String string2 : bni2.a()) {
                try {
                    this.a(bni2.b(new jy(string2, cfr_renamed_1)));
                }
                catch (IOException iOException) {}
            }
        }
        this.b();
    }

    public boolean a() {
        return this.d;
    }

    private void b() {
        this.d = false;
        int n2 = 0;
        cfr_renamed_1 = 0;
        for (String string : this.a.values()) {
            int n3 = string.length();
            cfr_renamed_1 += n3;
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n3; ++cfr_renamed_1) {
                if (string.charAt(cfr_renamed_1) < '\u0100') continue;
                ++n2;
            }
        }
        float cfr_renamed_0 = (float)n2 / (float)cfr_renamed_1;
        this.d = (double)cfr_renamed_0 > 0.1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(List<bnh> list) throws IOException {
        for (bnh bnh2 : list) {
            InputStream inputStream = bnh2.b();
            try {
                this.a(inputStream);
            }
            finally {
                IOUtils.closeQuietly((InputStream)inputStream);
            }
        }
    }

    private void a(InputStream inputStream) throws IOException {
        for (String string : IOUtils.readLines((InputStream)inputStream, (Charset)Charsets.UTF_8)) {
            if (string.isEmpty() || string.charAt(0) == '#' || (cfr_renamed_1 = (String[])Iterables.toArray((Iterable)b.split((CharSequence)string), String.class)) == null || cfr_renamed_1.length != 2) continue;
            cfr_renamed_1 = cfr_renamed_1[0];
            cfr_renamed_1 = c.matcher(cfr_renamed_1[1]).replaceAll("%$1s");
            this.a.put(cfr_renamed_1, cfr_renamed_1);
        }
    }

    private String b(String string) {
        cfr_renamed_1 = this.a.get(string);
        return cfr_renamed_1 == null ? string : cfr_renamed_1;
    }

    public String a(String string, Object[] objectArray) {
        String string2 = this.b(string);
        try {
            return String.format(string2, objectArray);
        }
        catch (IllegalFormatException cfr_renamed_0) {
            return "Format error: " + string2;
        }
    }
}

