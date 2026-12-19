/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class bnc
extends bmx
implements Closeable {
    public static final Splitter b = Splitter.on((char)'/').omitEmptyStrings().limit(3);
    private ZipFile c;

    public bnc(File file) {
        super(file);
    }

    private ZipFile d() throws IOException {
        if (this.c == null) {
            this.c = new ZipFile(this.a);
        }
        return this.c;
    }

    @Override
    protected InputStream a(String string) throws IOException {
        ZipFile zipFile = this.d();
        ZipEntry cfr_renamed_0 = zipFile.getEntry(string);
        if (cfr_renamed_0 == null) {
            throw new bnl(this.a, string);
        }
        return zipFile.getInputStream(cfr_renamed_0);
    }

    @Override
    public boolean b(String string) {
        try {
            return this.d().getEntry(string) != null;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    @Override
    public Set<String> c() {
        try {
            ZipFile zipFile = this.d();
        }
        catch (IOException iOException) {
            return Collections.emptySet();
        }
        Enumeration<? extends ZipEntry> enumeration = zipFile.entries();
        HashSet cfr_renamed_0 = Sets.newHashSet();
        while (enumeration.hasMoreElements()) {
            ZipEntry zipEntry = enumeration.nextElement();
            String cfr_renamed_2 = zipEntry.getName();
            if (!cfr_renamed_2.startsWith("assets/") || (cfr_renamed_1 = Lists.newArrayList((Iterable)b.split((CharSequence)cfr_renamed_2))).size() <= 1) continue;
            String cfr_renamed_4 = (String)cfr_renamed_1.get(1);
            if (!cfr_renamed_4.equals(cfr_renamed_4.toLowerCase())) {
                this.c(cfr_renamed_4);
                continue;
            }
            cfr_renamed_0.add(cfr_renamed_4);
        }
        return cfr_renamed_0;
    }

    protected void finalize() throws Throwable {
        this.close();
        super.finalize();
    }

    @Override
    public void close() throws IOException {
        if (this.c != null) {
            this.c.close();
            this.c = null;
        }
    }
}

