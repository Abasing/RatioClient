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
      this.a = snowman;
      this.c = snowman;
      this.b = snowman;
   }

   public void a(blq var1) {
      this.d++;
      bqs.b(snowman.h(), this.c);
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
      blt snowman = snowman.d().get(snowman);
      if (snowman == null) {
         jy snowmanx = new jy("shaders/program/" + snowman + snowman.b());
         BufferedInputStream snowmanxx = new BufferedInputStream(snowman.a(snowmanx).b());
         byte[] snowmanxxx = a(snowmanxx);
         ByteBuffer snowmanxxxx = BufferUtils.createByteBuffer(snowmanxxx.length);
         snowmanxxxx.put(snowmanxxx);
         ((Buffer)snowmanxxxx).position(0);
         int snowmanxxxxx = bqs.b(snowman.c());
         bqs.a(snowmanxxxxx, snowmanxxxx);
         bqs.c(snowmanxxxxx);
         if (bqs.c(snowmanxxxxx, bqs.n) == 0) {
            String snowmanxxxxxx = StringUtils.trim(bqs.d(snowmanxxxxx, 32768));
            kc snowmanxxxxxxx = new kc("Couldn't compile " + snowman.a() + " program: " + snowmanxxxxxx);
            snowmanxxxxxxx.b(snowmanx.a());
            throw snowmanxxxxxxx;
         }

         snowman = new blt(snowman, snowmanxxxxx, snowman);
         snowman.d().put(snowman, snowman);
      }

      return snowman;
   }

   protected static byte[] a(BufferedInputStream var0) throws IOException {
      byte[] var1;
      try {
         var1 = IOUtils.toByteArray(snowman);
      } finally {
         snowman.close();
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
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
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
