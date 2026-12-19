/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.hash.Hashing
 *  com.google.common.io.Files
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.SettableFuture
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.io.comparator.LastModifiedFileComparator
 *  org.apache.commons.io.filefilter.IOFileFilter
 *  org.apache.commons.io.filefilter.TrueFileFilter
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnm {
    private static final Logger c = LogManager.getLogger();
    private static final FileFilter d = new FileFilter(){

        @Override
        public boolean accept(File file) {
            boolean bl2 = file.isFile() && file.getName().endsWith(".zip");
            cfr_renamed_1 = file.isDirectory() && new File(file, "pack.mcmeta").isFile();
            return bl2 || cfr_renamed_1;
        }
    };
    private final File e;
    public final bnk a;
    private final File f;
    public final bny b;
    private bnk g;
    private final ReentrantLock h = new ReentrantLock();
    private ListenableFuture<Object> i;
    private List<a> j = Lists.newArrayList();
    private List<a> k = Lists.newArrayList();

    public bnm(File file, File file2, bnk bnk2, bny bny2, avh avh2) {
        this.e = file;
        this.f = file2;
        this.a = bnk2;
        this.b = bny2;
        this.g();
        this.a();
        Iterator<String> iterator = avh2.k.iterator();
        block0: while (iterator.hasNext()) {
            String string = iterator.next();
            for (a a2 : this.j) {
                if (!a2.d().equals(string)) continue;
                if (a2.f() == 1 || avh2.l.contains(a2.d())) {
                    this.k.add(a2);
                    continue block0;
                }
                iterator.remove();
                c.warn("Removed selected resource pack {} because it's no longer compatible", new Object[]{a2.d()});
            }
        }
    }

    private void g() {
        if (this.e.exists()) {
            if (!(this.e.isDirectory() || this.e.delete() && this.e.mkdirs())) {
                c.warn("Unable to recreate resourcepack folder, it exists but is not a directory: " + this.e);
            }
        } else if (!this.e.mkdirs()) {
            c.warn("Unable to create resourcepack folder: " + this.e);
        }
    }

    private List<File> h() {
        if (this.e.isDirectory()) {
            return Arrays.asList(this.e.listFiles(d));
        }
        return Collections.emptyList();
    }

    public void a() {
        ArrayList arrayList = Lists.newArrayList();
        for (File file : this.h()) {
            a a2 = new a(file);
            if (!this.j.contains(a2)) {
                try {
                    a2.a();
                    arrayList.add(a2);
                }
                catch (Exception exception) {
                    arrayList.remove(a2);
                }
                continue;
            }
            int cfr_renamed_0 = this.j.indexOf(a2);
            if (cfr_renamed_0 <= -1 || cfr_renamed_0 >= this.j.size()) continue;
            arrayList.add(this.j.get(cfr_renamed_0));
        }
        this.j.removeAll(arrayList);
        for (a a2 : this.j) {
            a2.b();
        }
        this.j = arrayList;
    }

    public List<a> b() {
        return ImmutableList.copyOf(this.j);
    }

    public List<a> c() {
        return ImmutableList.copyOf(this.k);
    }

    public void a(List<a> list) {
        this.k.clear();
        this.k.addAll(list);
    }

    public File d() {
        return this.e;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ListenableFuture<Object> a(String string, String string2) {
        cfr_renamed_1 = string2.matches("^[a-f0-9]{40}$") ? string2 : "legacy";
        final File file = new File(this.f, cfr_renamed_1);
        this.h.lock();
        try {
            Object object;
            this.f();
            if (file.exists() && string2.length() == 40) {
                block8: {
                    object = Hashing.sha1().hashBytes(Files.toByteArray((File)file)).toString();
                    if (!((String)object).equals(string2)) break block8;
                    ListenableFuture<Object> listenableFuture = this.a(file);
                    return listenableFuture;
                }
                try {
                    c.warn("File " + file + " had wrong hash (expected " + string2 + ", found " + (String)object + "). Deleting it.");
                    FileUtils.deleteQuietly((File)file);
                }
                catch (IOException iOException) {
                    c.warn("File " + file + " couldn't be hashed. Deleting it.", (Throwable)iOException);
                    FileUtils.deleteQuietly((File)file);
                }
            }
            this.i();
            object = new axr();
            Map<String, String> cfr_renamed_0 = ave.ak();
            final ave cfr_renamed_2 = ave.A();
            Futures.getUnchecked(cfr_renamed_2.a(new Runnable((axr)object){
                final /* synthetic */ axr b;
                {
                    this.b = axr2;
                }

                @Override
                public void run() {
                    cfr_renamed_2.a(this.b);
                }
            }));
            final SettableFuture cfr_renamed_4 = SettableFuture.create();
            this.i = nj.a(file, string, cfr_renamed_0, 0x3200000, (nu)object, cfr_renamed_2.O());
            Futures.addCallback(this.i, (FutureCallback)new FutureCallback<Object>(){

                public void onSuccess(Object object) {
                    bnm.this.a(file);
                    cfr_renamed_4.set(null);
                }

                public void onFailure(Throwable throwable) {
                    cfr_renamed_4.setException(throwable);
                }
            });
            ListenableFuture<Object> listenableFuture = this.i;
            return listenableFuture;
        }
        finally {
            this.h.unlock();
        }
    }

    private void i() {
        ArrayList arrayList = Lists.newArrayList((Iterable)FileUtils.listFiles((File)this.f, (IOFileFilter)TrueFileFilter.TRUE, null));
        Collections.sort(arrayList, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
        int cfr_renamed_0 = 0;
        for (File file : arrayList) {
            if (cfr_renamed_0++ < 10) continue;
            c.info("Deleting old server resource pack " + file.getName());
            FileUtils.deleteQuietly((File)file);
        }
    }

    public ListenableFuture<Object> a(File file) {
        this.g = new bnc(file);
        return ave.A().B();
    }

    public bnk e() {
        return this.g;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void f() {
        this.h.lock();
        try {
            if (this.i != null) {
                this.i.cancel(true);
            }
            this.i = null;
            if (this.g != null) {
                this.g = null;
                ave.A().B();
            }
        }
        finally {
            this.h.unlock();
        }
    }

    public class a {
        private final File b;
        private bnk c;
        private boj d;
        private BufferedImage e;
        private jy f;

        private a(File file) {
            this.b = file;
        }

        public void a() throws IOException {
            this.c = this.b.isDirectory() ? new bnd(this.b) : new bnc(this.b);
            this.d = (boj)this.c.a(bnm.this.b, "pack");
            try {
                this.e = this.c.a();
            }
            catch (IOException iOException) {
                // empty catch block
            }
            if (this.e == null) {
                this.e = bnm.this.a.a();
            }
            this.b();
        }

        public void a(bmj bmj2) {
            if (this.f == null) {
                this.f = bmj2.a("texturepackicon", new blz(this.e));
            }
            bmj2.a(this.f);
        }

        public void b() {
            if (this.c instanceof Closeable) {
                IOUtils.closeQuietly((Closeable)((Closeable)((Object)this.c)));
            }
        }

        public bnk c() {
            return this.c;
        }

        public String d() {
            return this.c.b();
        }

        public String e() {
            return this.d == null ? (Object)((Object)a.m) + "Invalid pack.mcmeta (or missing 'pack' section)" : this.d.a().d();
        }

        public int f() {
            return this.d.b();
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object instanceof a) {
                return this.toString().equals(object.toString());
            }
            return false;
        }

        public int hashCode() {
            return this.toString().hashCode();
        }

        public String toString() {
            return String.format("%s:%s:%d", this.b.getName(), this.b.isDirectory() ? "folder" : "zip", this.b.lastModified());
        }
    }
}

