import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public class ayi extends awd {
   private final ayj u;
   private final ave v;
   private final awd.a[] w;
   private int x = 0;

   public ayi(ayj var1, ave var2) {
      super(snowman, snowman.l, snowman.m, 63, snowman.m - 32, 20);
      this.u = snowman;
      this.v = snowman;
      avb[] snowman = (avb[])ArrayUtils.clone(snowman.t.ax);
      this.w = new awd.a[snowman.length + avb.c().size()];
      Arrays.sort((Object[])snowman);
      int snowmanx = 0;
      String snowmanxx = null;

      for (avb snowmanxxx : snowman) {
         String snowmanxxxx = snowmanxxx.e();
         if (!snowmanxxxx.equals(snowmanxx)) {
            snowmanxx = snowmanxxxx;
            this.w[snowmanx++] = new ayi.a(snowmanxxxx);
         }

         int snowmanxxxxx = snowman.k.a(bnq.a(snowmanxxx.g()));
         if (snowmanxxxxx > this.x) {
            this.x = snowmanxxxxx;
         }

         this.w[snowmanx++] = new ayi.b(snowmanxxx);
      }
   }

   @Override
   protected int b() {
      return this.w.length;
   }

   @Override
   public awd.a b(int var1) {
      return this.w[snowman];
   }

   @Override
   protected int d() {
      return super.d() + 15;
   }

   @Override
   public int c() {
      return super.c() + 32;
   }

   public class a implements awd.a {
      private final String b;
      private final int c;

      public a(String var2) {
         this.b = bnq.a(snowman);
         this.c = ayi.this.v.k.a(this.b);
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         ayi.this.v.k.a(this.b, ayi.this.v.m.l / 2 - this.c / 2, snowman + snowman - ayi.this.v.k.a - 1, 16777215);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return false;
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }

   public class b implements awd.a {
      private final avb b;
      private final String c;
      private final avs d;
      private final avs e;

      private b(avb var2) {
         this.b = snowman;
         this.c = bnq.a(snowman.g());
         this.d = new avs(0, 0, 0, 75, 20, bnq.a(snowman.g()));
         this.e = new avs(0, 0, 0, 50, 20, bnq.a("controls.reset"));
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         boolean snowman = ayi.this.u.f == this.b;
         ayi.this.v.k.a(this.c, snowman + 90 - ayi.this.x, snowman + snowman / 2 - ayi.this.v.k.a / 2, 16777215);
         this.e.h = snowman + 190;
         this.e.i = snowman;
         this.e.l = this.b.i() != this.b.h();
         this.e.a(ayi.this.v, snowman, snowman);
         this.d.h = snowman + 105;
         this.d.i = snowman;
         this.d.j = avh.c(this.b.i());
         boolean snowmanx = false;
         if (this.b.i() != 0) {
            for (avb snowmanxx : ayi.this.v.t.ax) {
               if (snowmanxx != this.b && snowmanxx.i() == this.b.i()) {
                  snowmanx = true;
                  break;
               }
            }
         }

         if (snowman) {
            this.d.j = a.p + "> " + a.o + this.d.j + a.p + " <";
         } else if (snowmanx) {
            this.d.j = a.m + this.d.j;
         }

         this.d.a(ayi.this.v, snowman, snowman);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.d.c(ayi.this.v, snowman, snowman)) {
            ayi.this.u.f = this.b;
            return true;
         } else if (this.e.c(ayi.this.v, snowman, snowman)) {
            ayi.this.v.t.a(this.b, this.b.h());
            avb.b();
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.d.a(snowman, snowman);
         this.e.a(snowman, snowman);
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }
}
