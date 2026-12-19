import com.google.common.collect.Maps;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.BufferUtils;

public class blt {
   private final blt.a a;
   private final String b;
   private int c;
   private int d = 0;

   private blt(blt.a var1, int var2, String var3) {
      this.a = ☃;
      this.c = ☃;
      this.b = ☃;
   }

   public void a(blq var1) {
      this.d++;
      bqs.b(☃.h(), this.c);
   }

   public void b(blq var1) {
      this.d--;
      if (this.d <= 0) {
         bqs.a(this.c);
         this.a.d().remove(this.b);
      }
   }

   public String a() {
      return this.b;
   }

   public static blt a(bni var0, blt.a var1, String var2) throws IOException {
      blt ☃ = ☃.d().get(☃);
      if (☃ == null) {
         jy ☃x = new jy("shaders/program/" + ☃ + ☃.b());
         BufferedInputStream ☃xx = new BufferedInputStream(☃.a(☃x).b());
         byte[] ☃xxx = a(☃xx);
         ByteBuffer ☃xxxx = BufferUtils.createByteBuffer(☃xxx.length);
         ☃xxxx.put(☃xxx);
         ((Buffer)☃xxxx).position(0);
         int ☃xxxxx = bqs.b(☃.c());
         bqs.a(☃xxxxx, ☃xxxx);
         bqs.c(☃xxxxx);
         if (bqs.c(☃xxxxx, bqs.n) == 0) {
            String ☃xxxxxx = StringUtils.trim(bqs.d(☃xxxxx, 32768));
            kc ☃xxxxxxx = new kc("Couldn't compile " + ☃.a() + " program: " + ☃xxxxxx);
            ☃xxxxxxx.b(☃x.a());
            throw ☃xxxxxxx;
         }

         ☃ = new blt(☃, ☃xxxxx, ☃);
         ☃.d().put(☃, ☃);
      }

      return ☃;
   }

   protected static byte[] a(BufferedInputStream var0) throws IOException {
      byte[] var1;
      try {
         var1 = IOUtils.toByteArray(☃);
      } finally {
         ☃.close();
      }

      return var1;
   }

   public static enum a {
      a("vertex", ".vsh", bqs.o),
      b("fragment", ".fsh", bqs.p);

      private final String c;
      private final String d;
      private final int e;
      private final Map<String, blt> f = Maps.newHashMap();

      private a(String var3, String var4, int var5) {
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
      }

      public String a() {
         return this.c;
      }

      protected String b() {
         return this.d;
      }

      protected int c() {
         return this.e;
      }

      protected Map<String, blt> d() {
         return this.f;
      }
   }
}
