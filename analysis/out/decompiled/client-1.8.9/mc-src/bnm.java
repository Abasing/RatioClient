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
         boolean ☃ = ☃.isFile() && ☃.getName().endsWith(".zip");
         boolean ☃x = ☃.isDirectory() && new File(☃, "pack.mcmeta").isFile();
         return ☃ || ☃x;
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
      this.e = ☃;
      this.f = ☃;
      this.a = ☃;
      this.b = ☃;
      this.g();
      this.a();
      Iterator<String> ☃ = ☃.k.iterator();

      while (☃.hasNext()) {
         String ☃x = ☃.next();

         for (bnm.a ☃xx : this.j) {
            if (☃xx.d().equals(☃x)) {
               if (☃xx.f() == 1 || ☃.l.contains(☃xx.d())) {
                  this.k.add(☃xx);
                  break;
               }

               ☃.remove();
               c.warn("Removed selected resource pack {} because it's no longer compatible", new Object[]{☃xx.d()});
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
      List<bnm.a> ☃ = Lists.newArrayList();

      for (File ☃x : this.h()) {
         bnm.a ☃xx = new bnm.a(☃x);
         if (!this.j.contains(☃xx)) {
            try {
               ☃xx.a();
               ☃.add(☃xx);
            } catch (Exception var6) {
               ☃.remove(☃xx);
            }
         } else {
            int ☃xxx = this.j.indexOf(☃xx);
            if (☃xxx > -1 && ☃xxx < this.j.size()) {
               ☃.add(this.j.get(☃xxx));
            }
         }
      }

      this.j.removeAll(☃);

      for (bnm.a ☃xx : this.j) {
         ☃xx.b();
      }

      this.j = ☃;
   }

   public List<bnm.a> b() {
      return ImmutableList.copyOf(this.j);
   }

   public List<bnm.a> c() {
      return ImmutableList.copyOf(this.k);
   }

   public void a(List<bnm.a> var1) {
      this.k.clear();
      this.k.addAll(☃);
   }

   public File d() {
      return this.e;
   }

   public ListenableFuture<Object> a(String var1, String var2) {
      String ☃;
      if (☃.matches("^[a-f0-9]{40}$")) {
         ☃ = ☃;
      } else {
         ☃ = "legacy";
      }

      final File ☃x = new File(this.f, ☃);
      this.h.lock();

      try {
         this.f();
         if (☃x.exists() && ☃.length() == 40) {
            try {
               String ☃xx = Hashing.sha1().hashBytes(Files.toByteArray(☃x)).toString();
               if (☃xx.equals(☃)) {
                  return this.a(☃x);
               }

               c.warn("File " + ☃x + " had wrong hash (expected " + ☃ + ", found " + ☃xx + "). Deleting it.");
               FileUtils.deleteQuietly(☃x);
            } catch (IOException var13) {
               c.warn("File " + ☃x + " couldn't be hashed. Deleting it.", var13);
               FileUtils.deleteQuietly(☃x);
            }
         }

         this.i();
         final axr ☃xx = new axr();
         Map<String, String> ☃xxx = ave.ak();
         final ave ☃xxxx = ave.A();
         Futures.getUnchecked(☃xxxx.a(new Runnable() {
            @Override
            public void run() {
               ☃.a(☃);
            }
         }));
         final SettableFuture<Object> ☃xxxxx = SettableFuture.create();
         this.i = nj.a(☃x, ☃, ☃xxx, 52428800, ☃xx, ☃xxxx.O());
         Futures.addCallback(this.i, new FutureCallback<Object>() {
            public void onSuccess(Object var1) {
               bnm.this.a(☃);
               ☃.set(null);
            }

            public void onFailure(Throwable var1) {
               ☃.setException(☃);
            }
         });
         return this.i;
      } finally {
         this.h.unlock();
      }
   }

   private void i() {
      List<File> ☃ = Lists.newArrayList(FileUtils.listFiles(this.f, TrueFileFilter.TRUE, null));
      Collections.sort(☃, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
      int ☃x = 0;

      for (File ☃xx : ☃) {
         if (☃x++ >= 10) {
            c.info("Deleting old server resource pack " + ☃xx.getName());
            FileUtils.deleteQuietly(☃xx);
         }
      }
   }

   public ListenableFuture<Object> a(File var1) {
      this.g = new bnc(☃);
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
         this.b = ☃;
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
            this.f = ☃.a("texturepackicon", new blz(this.e));
         }

         ☃.a(this.f);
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
         if (this == ☃) {
            return true;
         } else {
            return ☃ instanceof bnm.a ? this.toString().equals(☃.toString()) : false;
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
