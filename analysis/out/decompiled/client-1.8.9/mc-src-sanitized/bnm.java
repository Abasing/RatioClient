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
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnm {
   private static final Logger c = LogManager.getLogger();
   private static final FileFilter d = new FileFilter() {
      @Override
      public boolean accept(File var1) {
         boolean snowman = snowman.isFile() && snowman.getName().endsWith(".zip");
         boolean snowmanx = snowman.isDirectory() && new File(snowman, "pack.mcmeta").isFile();
         return snowman || snowmanx;
      }
   };
   private final File e;
   public final bnk a;
   private final File f;
   public final bny b;
   private bnk g;
   private final ReentrantLock h = new ReentrantLock();
   private ListenableFuture<Object> i;
   private List<bnm.a> j = Lists.newArrayList();
   private List<bnm.a> k = Lists.newArrayList();

   public bnm(File var1, File var2, bnk var3, bny var4, avh var5) {
      this.e = snowman;
      this.f = snowman;
      this.a = snowman;
      this.b = snowman;
      this.g();
      this.a();
      Iterator<String> snowman = snowman.k.iterator();

      while (snowman.hasNext()) {
         String snowmanx = snowman.next();

         for (bnm.a snowmanxx : this.j) {
            if (snowmanxx.d().equals(snowmanx)) {
               if (snowmanxx.f() == 1 || snowman.l.contains(snowmanxx.d())) {
                  this.k.add(snowmanxx);
                  break;
               }

               snowman.remove();
               c.warn("Removed selected resource pack {} because it's no longer compatible", new Object[]{snowmanxx.d()});
            }
         }
      }
   }

   private void g() {
      if (this.e.exists()) {
         if (!this.e.isDirectory() && (!this.e.delete() || !this.e.mkdirs())) {
            c.warn("Unable to recreate resourcepack folder, it exists but is not a directory: " + this.e);
         }
      } else if (!this.e.mkdirs()) {
         c.warn("Unable to create resourcepack folder: " + this.e);
      }
   }

   private List<File> h() {
      return this.e.isDirectory() ? Arrays.asList(this.e.listFiles(d)) : Collections.emptyList();
   }

   public void a() {
      List<bnm.a> snowman = Lists.newArrayList();

      for (File snowmanx : this.h()) {
         bnm.a snowmanxx = new bnm.a(snowmanx);
         if (!this.j.contains(snowmanxx)) {
            try {
               snowmanxx.a();
               snowman.add(snowmanxx);
            } catch (Exception var6) {
               snowman.remove(snowmanxx);
            }
         } else {
            int snowmanxxx = this.j.indexOf(snowmanxx);
            if (snowmanxxx > -1 && snowmanxxx < this.j.size()) {
               snowman.add(this.j.get(snowmanxxx));
            }
         }
      }

      this.j.removeAll(snowman);

      for (bnm.a snowmanxx : this.j) {
         snowmanxx.b();
      }

      this.j = snowman;
   }

   public List<bnm.a> b() {
      return ImmutableList.copyOf(this.j);
   }

   public List<bnm.a> c() {
      return ImmutableList.copyOf(this.k);
   }

   public void a(List<bnm.a> var1) {
      this.k.clear();
      this.k.addAll(snowman);
   }

   public File d() {
      return this.e;
   }

   public ListenableFuture<Object> a(String var1, String var2) {
      String snowman;
      if (snowman.matches("^[a-f0-9]{40}$")) {
         snowman = snowman;
      } else {
         snowman = "legacy";
      }

      final File snowmanx = new File(this.f, snowman);
      this.h.lock();

      try {
         this.f();
         if (snowmanx.exists() && snowman.length() == 40) {
            try {
               String snowmanxx = Hashing.sha1().hashBytes(Files.toByteArray(snowmanx)).toString();
               if (snowmanxx.equals(snowman)) {
                  return this.a(snowmanx);
               }

               c.warn("File " + snowmanx + " had wrong hash (expected " + snowman + ", found " + snowmanxx + "). Deleting it.");
               FileUtils.deleteQuietly(snowmanx);
            } catch (IOException var13) {
               c.warn("File " + snowmanx + " couldn't be hashed. Deleting it.", var13);
               FileUtils.deleteQuietly(snowmanx);
            }
         }

         this.i();
         final axr snowmanxx = new axr();
         Map<String, String> snowmanxxx = ave.ak();
         final ave snowmanxxxx = ave.A();
         Futures.getUnchecked(snowmanxxxx.a(new Runnable() {
            @Override
            public void run() {
               snowman.a(snowman);
            }
         }));
         final SettableFuture<Object> snowmanxxxxx = SettableFuture.create();
         this.i = nj.a(snowmanx, snowman, snowmanxxx, 52428800, snowmanxx, snowmanxxxx.O());
         Futures.addCallback(this.i, new FutureCallback<Object>() {
            public void onSuccess(Object var1) {
               bnm.this.a(snowman);
               snowman.set(null);
            }

            public void onFailure(Throwable var1) {
               snowman.setException(snowman);
            }
         });
         return this.i;
      } finally {
         this.h.unlock();
      }
   }

   private void i() {
      List<File> snowman = Lists.newArrayList(FileUtils.listFiles(this.f, TrueFileFilter.TRUE, null));
      Collections.sort(snowman, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
      int snowmanx = 0;

      for (File snowmanxx : snowman) {
         if (snowmanx++ >= 10) {
            c.info("Deleting old server resource pack " + snowmanxx.getName());
            FileUtils.deleteQuietly(snowmanxx);
         }
      }
   }

   public ListenableFuture<Object> a(File var1) {
      this.g = new bnc(snowman);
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
      } finally {
         this.h.unlock();
      }
   }

   public class a {
      private final File b;
      private bnk c;
      private boj d;
      private BufferedImage e;
      private jy f;

      private a(File var2) {
         this.b = snowman;
      }

      public void a() throws IOException {
         this.c = (bnk)(this.b.isDirectory() ? new bnd(this.b) : new bnc(this.b));
         this.d = this.c.a(bnm.this.b, "pack");

         try {
            this.e = this.c.a();
         } catch (IOException var2) {
         }

         if (this.e == null) {
            this.e = bnm.this.a.a();
         }

         this.b();
      }

      public void a(bmj var1) {
         if (this.f == null) {
            this.f = snowman.a("texturepackicon", new blz(this.e));
         }

         snowman.a(this.f);
      }

      public void b() {
         if (this.c instanceof Closeable) {
            IOUtils.closeQuietly((Closeable)this.c);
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
         return this.d.b();
      }

      @Override
      public boolean equals(Object var1) {
         if (this == snowman) {
            return true;
         } else {
            return snowman instanceof bnm.a ? this.toString().equals(snowman.toString()) : false;
         }
      }

      @Override
      public int hashCode() {
         return this.toString().hashCode();
      }

      @Override
      public String toString() {
         return String.format("%s:%s:%d", this.b.getName(), this.b.isDirectory() ? "folder" : "zip", this.b.lastModified());
      }
   }
}
