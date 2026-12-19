import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class bnc extends bmx implements Closeable {
   public static final Splitter b = Splitter.on('/').omitEmptyStrings().limit(3);
   private ZipFile c;

   public bnc(File var1) {
      super(☃);
   }

   private ZipFile d() throws IOException {
      if (this.c == null) {
         this.c = new ZipFile(this.a);
      }

      return this.c;
   }

   @Override
   protected InputStream a(String var1) throws IOException {
      ZipFile ☃ = this.d();
      ZipEntry ☃x = ☃.getEntry(☃);
      if (☃x == null) {
         throw new bnl(this.a, ☃);
      } else {
         return ☃.getInputStream(☃x);
      }
   }

   @Override
   public boolean b(String var1) {
      try {
         return this.d().getEntry(☃) != null;
      } catch (IOException var3) {
         return false;
      }
   }

   @Override
   public Set<String> c() {
      ZipFile ☃;
      try {
         ☃ = this.d();
      } catch (IOException var8) {
         return Collections.emptySet();
      }

      Enumeration<? extends ZipEntry> ☃x = ☃.entries();
      Set<String> ☃xx = Sets.newHashSet();

      while (☃x.hasMoreElements()) {
         ZipEntry ☃xxx = ☃x.nextElement();
         String ☃xxxx = ☃xxx.getName();
         if (☃xxxx.startsWith("assets/")) {
            List<String> ☃xxxxx = Lists.newArrayList(b.split(☃xxxx));
            if (☃xxxxx.size() > 1) {
               String ☃xxxxxx = ☃xxxxx.get(1);
               if (!☃xxxxxx.equals(☃xxxxxx.toLowerCase())) {
                  this.c(☃xxxxxx);
               } else {
                  ☃xx.add(☃xxxxxx);
               }
            }
         }
      }

      return ☃xx;
   }

   @Override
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
