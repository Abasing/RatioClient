/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  bny
 *  boj
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.hash.Hashing
 *  com.google.common.io.Files
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.SettableFuture
 *  jy
 *  nj
 *  nu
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
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.OK;
import net.badlion.a.WK;
import net.badlion.a.aPd;
import net.badlion.a.aQm;
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.m;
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
            boolean bl3 = file.isDirectory() && new File(file, "pack.mcmeta").isFile();
            return bl2 || bl3;
        }
    };
    private final File e;
    public final bnk a;
    public final File f;
    public final bny b;
    public bnk g;
    private final ReentrantLock h = new ReentrantLock();
    private ListenableFuture<Object> i;
    private List<a> j = Lists.newArrayList();
    public List<a> k = Lists.newArrayList();

    public bnm(File file, File file2, bnk bnk2, bny bny2, avh avh2) {
        this.e = file;
        this.f = file2;
        this.a = bnk2;
        this.b = bny2;
        this.g();
        this.a();
        Iterator<String> iterator = OK.B(avh2.k).iterator();
        if (!this.f.exists()) {
            this.f.mkdirs();
        }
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

    private List h() {
        return this.e.isDirectory() ? Arrays.asList(this.e.listFiles(d)) : Collections.emptyList();
    }

    public void a() {
        ArrayList arrayList = Lists.newArrayList();
        for (WK object : OK.a(new aPd(this))) {
            arrayList.add(((aQm)object).bJD());
        }
        for (a a2 : this.j) {
            a2.b();
        }
        c.info("Update Resource Packs Before : " + this.j.size());
        this.j = arrayList;
        c.info("Update Resource Packs After : " + this.j.size());
    }

    public List<a> b() {
        return ImmutableList.copyOf(this.j);
    }

    public List getMutableRepositoryEntries() {
        return this.k;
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
    public ListenableFuture<Object> a(String string, final String string2) {
        String string3 = string2.matches("^[a-f0-9]{40}$") ? string2 : "legacy";
        final File file = new File(this.f, string3);
        this.h.lock();
        try {
            ListenableFuture<Object> listenableFuture;
            Object object;
            this.f();
            if (file.exists() && string2.length() == 40) {
                block8: {
                    ListenableFuture<Object> listenableFuture2;
                    object = Hashing.sha1().hashBytes(Files.toByteArray((File)file)).toString();
                    if (!((String)object).equals(string2)) break block8;
                    db.getInstance().fC().b(file, string2);
                    ListenableFuture<Object> listenableFuture3 = listenableFuture2 = this.a(file);
                    return listenableFuture3;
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
            Map<String, String> map = ave.ak();
            final ave ave2 = ave.A();
            Futures.getUnchecked(ave2.a(new Runnable((axr)object){
                final /* synthetic */ axr val$guiscreenworking;
                {
                    this.val$guiscreenworking = axr2;
                }

                @Override
                public void run() {
                    ave2.a(this.val$guiscreenworking);
                }
            }));
            final SettableFuture settableFuture = SettableFuture.create();
            this.i = nj.a((File)file, (String)string, map, (int)0x3200000, (nu)object, (Proxy)ave2.O());
            Futures.addCallback(this.i, (FutureCallback)new FutureCallback<Object>(){

                public void onSuccess(Object object) {
                    db.getInstance().fC().b(file, string2);
                    bnm.this.a(file);
                    settableFuture.set(null);
                }

                public void onFailure(Throwable throwable) {
                    settableFuture.setException(throwable);
                }
            });
            ListenableFuture<Object> listenableFuture4 = listenableFuture = this.i;
            return listenableFuture4;
        }
        finally {
            this.h.unlock();
        }
    }

    private void i() {
        ArrayList arrayList = Lists.newArrayList((Iterable)FileUtils.listFiles((File)this.f, (IOFileFilter)TrueFileFilter.TRUE, (IOFileFilter)null));
        Collections.sort(arrayList, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
        int n2 = 0;
        for (File file : arrayList) {
            if (n2++ < 10) continue;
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
        public jy f;

        public a(File file) {
            this.b = file;
        }

        public void a() {
            this.c = this.b.isDirectory() ? new bnd(this.b) : new bnc(this.b);
            this.d = (boj)this.c.a(bnm.this.b, "pack");
            this.b();
        }

        public void a(bmj bmj2) {
            if (this.f == null) {
                BufferedImage bufferedImage = null;
                try {
                    bufferedImage = this.c.a();
                }
                catch (Exception exception) {
                    c.info("Failed to bind texture pack Icon for: " + this.d());
                    c.catching((Throwable)exception);
                }
                if (bufferedImage == null) {
                    try {
                        bufferedImage = bnm.this.a.a();
                    }
                    catch (IOException iOException) {
                        c.info("Failed to bind default texture pack Icon for: " + this.d());
                        c.catching((Throwable)iOException);
                    }
                }
                if (bufferedImage != null) {
                    bufferedImage = m.g(bufferedImage);
                    this.f = bmj2.a("texturepackicon", new blz(bufferedImage));
                }
                this.b();
            }
            if (this.f != null) {
                bmj2.a(this.f);
            }
        }

        public void unbindTexturePackIcon(bmj bmj2) {
            if (this.f != null) {
                bmj2.c(this.f);
                this.f = null;
            }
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
            return this.d == null ? a.m + "Invalid pack.mcmeta (or missing 'pack' section)" : this.d.a().d();
        }

        public int f() {
            return this.d == null ? 0 : this.d.b();
        }

        public File getResourcePackFile() {
            return this.b;
        }

        public boolean equals(Object object) {
            return this == object ? true : (object instanceof a ? this.toString().equals(object.toString()) : false);
        }

        public int hashCode() {
            return this.toString().hashCode();
        }

        public String toString() {
            return String.format("%s:%s:%d", this.b.getName(), this.b.isDirectory() ? "folder" : "zip", this.b.lastModified());
        }
    }
}

