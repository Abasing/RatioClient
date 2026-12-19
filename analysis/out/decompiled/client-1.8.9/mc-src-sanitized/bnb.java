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
      this.c = snowman;
   }

   public void a(bnk var1) {
      this.a.add(snowman);
   }

   @Override
   public Set<String> a() {
      return null;
   }

   @Override
   public bnh a(jy var1) throws IOException {
      bnk snowman = null;
      jy snowmanx = c(snowman);

      for (int snowmanxx = this.a.size() - 1; snowmanxx >= 0; snowmanxx--) {
         bnk snowmanxxx = this.a.get(snowmanxx);
         if (snowman == null && snowmanxxx.b(snowmanx)) {
            snowman = snowmanxxx;
         }

         if (snowmanxxx.b(snowman)) {
            InputStream snowmanxxxx = null;
            if (snowman != null) {
               snowmanxxxx = this.a(snowmanx, snowman);
            }

            return new bno(snowmanxxx.b(), snowman, this.a(snowman, snowmanxxx), snowmanxxxx, this.c);
         }
      }

      throw new FileNotFoundException(snowman.toString());
   }

   protected InputStream a(jy var1, bnk var2) throws IOException {
      InputStream snowman = snowman.a(snowman);
      return (InputStream)(b.isDebugEnabled() ? new bnb.a(snowman, snowman, snowman.b()) : snowman);
   }

   @Override
   public List<bnh> b(jy var1) throws IOException {
      List<bnh> snowman = Lists.newArrayList();
      jy snowmanx = c(snowman);

      for (bnk snowmanxx : this.a) {
         if (snowmanxx.b(snowman)) {
            InputStream snowmanxxx = snowmanxx.b(snowmanx) ? this.a(snowmanx, snowmanxx) : null;
            snowman.add(new bno(snowmanxx.b(), snowman, this.a(snowman, snowmanxx), snowmanxxx, this.c));
         }
      }

      if (snowman.isEmpty()) {
         throw new FileNotFoundException(snowman.toString());
      } else {
         return snowman;
      }
   }

   static jy c(jy var0) {
      return new jy(snowman.b(), snowman.a() + ".mcmeta");
   }

   static class a extends InputStream {
      private final InputStream a;
      private final String b;
      private boolean c = false;

      public a(InputStream var1, jy var2, String var3) {
         this.a = snowman;
         ByteArrayOutputStream snowman = new ByteArrayOutputStream();
         new Exception().printStackTrace(new PrintStream(snowman));
         this.b = "Leaked resource: '" + snowman + "' loaded from pack: '" + snowman + "'\n" + snowman.toString();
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
