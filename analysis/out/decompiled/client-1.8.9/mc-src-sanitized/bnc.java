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
      super(snowman);
   }

   private ZipFile d() throws IOException {
      if (this.c == null) {
         this.c = new ZipFile(this.a);
      }

      return this.c;
   }

   @Override
   protected InputStream a(String var1) throws IOException {
      ZipFile snowman = this.d();
      ZipEntry snowmanx = snowman.getEntry(snowman);
      if (snowmanx == null) {
         throw new bnl(this.a, snowman);
      } else {
         return snowman.getInputStream(snowmanx);
      }
   }

   @Override
   public boolean b(String var1) {
      try {
         return this.d().getEntry(snowman) != null;
      } catch (IOException var3) {
         return false;
      }
   }

   @Override
   public Set<String> c() {
      ZipFile snowman;
      try {
         snowman = this.d();
      } catch (IOException var8) {
         return Collections.emptySet();
      }

      Enumeration<? extends ZipEntry> snowmanx = snowman.entries();
      Set<String> snowmanxx = Sets.newHashSet();

      while (snowmanx.hasMoreElements()) {
         ZipEntry snowmanxxx = snowmanx.nextElement();
         String snowmanxxxx = snowmanxxx.getName();
         if (snowmanxxxx.startsWith("assets/")) {
            List<String> snowmanxxxxx = Lists.newArrayList(b.split(snowmanxxxx));
            if (snowmanxxxxx.size() > 1) {
               String snowmanxxxxxx = snowmanxxxxx.get(1);
               if (!snowmanxxxxxx.equals(snowmanxxxxxx.toLowerCase())) {
                  this.c(snowmanxxxxxx);
               } else {
                  snowmanxx.add(snowmanxxxxxx);
               }
            }
         }
      }

      return snowmanxx;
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
