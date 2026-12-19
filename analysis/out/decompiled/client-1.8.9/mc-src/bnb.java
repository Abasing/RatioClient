import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnb implements bni {
   private static final Logger b = LogManager.getLogger();
   protected final List<bnk> a = Lists.newArrayList();
   private final bny c;

   public bnb(bny var1) {
      this.c = ☃;
   }

   public void a(bnk var1) {
      this.a.add(☃);
   }

   @Override
   public Set<String> a() {
      return null;
   }

   @Override
   public bnh a(jy var1) throws IOException {
      bnk ☃ = null;
      jy ☃x = c(☃);

      for (int ☃xx = this.a.size() - 1; ☃xx >= 0; ☃xx--) {
         bnk ☃xxx = this.a.get(☃xx);
         if (☃ == null && ☃xxx.b(☃x)) {
            ☃ = ☃xxx;
         }

         if (☃xxx.b(☃)) {
            InputStream ☃xxxx = null;
            if (☃ != null) {
               ☃xxxx = this.a(☃x, ☃);
            }

            return new bno(☃xxx.b(), ☃, this.a(☃, ☃xxx), ☃xxxx, this.c);
         }
      }

      throw new FileNotFoundException(☃.toString());
   }

   protected InputStream a(jy var1, bnk var2) throws IOException {
      InputStream ☃ = ☃.a(☃);
      return (InputStream)(b.isDebugEnabled() ? new bnb.a(☃, ☃, ☃.b()) : ☃);
   }

   @Override
   public List<bnh> b(jy var1) throws IOException {
      List<bnh> ☃ = Lists.newArrayList();
      jy ☃x = c(☃);

      for (bnk ☃xx : this.a) {
         if (☃xx.b(☃)) {
            InputStream ☃xxx = ☃xx.b(☃x) ? this.a(☃x, ☃xx) : null;
            ☃.add(new bno(☃xx.b(), ☃, this.a(☃, ☃xx), ☃xxx, this.c));
         }
      }

      if (☃.isEmpty()) {
         throw new FileNotFoundException(☃.toString());
      } else {
         return ☃;
      }
   }

   static jy c(jy var0) {
      return new jy(☃.b(), ☃.a() + ".mcmeta");
   }

   static class a extends InputStream {
      private final InputStream a;
      private final String b;
      private boolean c = false;

      public a(InputStream var1, jy var2, String var3) {
         this.a = ☃;
         ByteArrayOutputStream ☃ = new ByteArrayOutputStream();
         new Exception().printStackTrace(new PrintStream(☃));
         this.b = "Leaked resource: '" + ☃ + "' loaded from pack: '" + ☃ + "'\n" + ☃.toString();
      }

      @Override
      public void close() throws IOException {
         this.a.close();
         this.c = true;
      }

      @Override
      protected void finalize() throws Throwable {
         if (!this.c) {
            bnb.b.warn(this.b);
         }

         super.finalize();
      }

      @Override
      public int read() throws IOException {
         return this.a.read();
      }
   }
}
