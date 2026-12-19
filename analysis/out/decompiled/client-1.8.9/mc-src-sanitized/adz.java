import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class adz {
   private final aec a;
   private long b;
   private nq<adz.a> c = new nq<>();
   private List<adz.a> d = Lists.newArrayList();

   public adz(aec var1) {
      this.a = snowman;
   }

   public adz.a a(int var1, int var2) {
      snowman >>= 4;
      snowman >>= 4;
      long snowman = snowman & 4294967295L | (snowman & 4294967295L) << 32;
      adz.a snowmanx = this.c.a(snowman);
      if (snowmanx == null) {
         snowmanx = new adz.a(snowman, snowman);
         this.c.a(snowman, snowmanx);
         this.d.add(snowmanx);
      }

      snowmanx.e = MinecraftServer.az();
      return snowmanx;
   }

   public ady a(int var1, int var2, ady var3) {
      ady snowman = this.a(snowman, snowman).a(snowman, snowman);
      return snowman == null ? snowman : snowman;
   }

   public void a() {
      long snowman = MinecraftServer.az();
      long snowmanx = snowman - this.b;
      if (snowmanx > 7500L || snowmanx < 0L) {
         this.b = snowman;

         for (int snowmanxx = 0; snowmanxx < this.d.size(); snowmanxx++) {
            adz.a snowmanxxx = this.d.get(snowmanxx);
            long snowmanxxxx = snowman - snowmanxxx.e;
            if (snowmanxxxx > 30000L || snowmanxxxx < 0L) {
               this.d.remove(snowmanxx--);
               long snowmanxxxxx = snowmanxxx.c & 4294967295L | (snowmanxxx.d & 4294967295L) << 32;
               this.c.d(snowmanxxxxx);
            }
         }
      }
   }

   public ady[] c(int var1, int var2) {
      return this.a(snowman, snowman).b;
   }

   public class a {
      public float[] a = new float[256];
      public ady[] b = new ady[256];
      public int c;
      public int d;
      public long e;

      public a(int var2, int var3) {
         this.c = snowman;
         this.d = snowman;
         adz.this.a.a(this.a, snowman << 4, snowman << 4, 16, 16);
         adz.this.a.a(this.b, snowman << 4, snowman << 4, 16, 16, false);
      }

      public ady a(int var1, int var2) {
         return this.b[snowman & 15 | (snowman & 15) << 4];
      }
   }
}
