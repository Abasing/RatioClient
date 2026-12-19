/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.apache.commons.io.filefilter.DirectoryFileFilter
 */
import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class bnd
extends bmx {
    public bnd(File file) {
        super(file);
    }

    @Override
    protected InputStream a(String string) throws IOException {
        return new BufferedInputStream(new FileInputStream(new File(this.a, string)));
    }

    @Override
    protected boolean b(String string) {
        return new File(this.a, string).isFile();
    }

    @Override
    public Set<String> c() {
        HashSet hashSet = Sets.newHashSet();
        File cfr_renamed_0 = new File(this.a, "assets/");
        if (cfr_renamed_0.isDirectory()) {
            for (File file : cfr_renamed_0.listFiles((FileFilter)DirectoryFileFilter.DIRECTORY)) {
                String string = bnd.a(cfr_renamed_0, file);
                if (!string.equals(string.toLowerCase())) {
                    this.c(string);
                    continue;
                }
                hashSet.add(string.substring(0, string.length() - 1));
            }
        }
        return hashSet;
    }
}

