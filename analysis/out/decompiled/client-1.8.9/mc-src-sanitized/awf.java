import com.google.common.collect.Lists;
import java.util.List;

public class awf extends awd {
   private final List<awf.a> u = Lists.newArrayList();

   public awf(ave var1, int var2, int var3, int var4, int var5, int var6, avh.a... var7) {
      super(snowman, snowman, snowman, snowman, snowman, snowman);
      this.k = false;

      for (int snowman = 0; snowman < snowman.length; snowman += 2) {
         avh.a snowmanx = snowman[snowman];
         avh.a snowmanxx = snowman < snowman.length - 1 ? snowman[snowman + 1] : null;
         avs snowmanxxx = this.a(snowman, snowman / 2 - 155, 0, snowmanx);
         avs snowmanxxxx = this.a(snowman, snowman / 2 - 155 + 160, 0, snowmanxx);
         this.u.add(new awf.a(snowmanxxx, snowmanxxxx));
      }
   }

   private avs a(ave var1, int var2, int var3, avh.a var4) {
      if (snowman == null) {
         return null;
      } else {
         int snowman = snowman.c();
         return (avs)(snowman.a() ? new awj(snowman, snowman, snowman, snowman) : new awe(snowman, snowman, snowman, snowman, snowman.t.c(snowman)));
      }
   }

   public awf.a c(int var1) {
      return this.u.get(snowman);
   }

   @Override
   protected int b() {
      return this.u.size();
   }

   @Override
   public int c() {
      return 400;
   }

   @Override
   protected int d() {
      return super.d() + 32;
   }

   public static class a implements awd.a {
      private final ave a = ave.A();
      private final avs b;
      private final avs c;

      public a(avs var1, avs var2) {
         this.b = snowman;
         this.c = snowman;
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         if (this.b != null) {
            this.b.i = snowman;
            this.b.a(this.a, snowman, snowman);
         }

         if (this.c != null) {
            this.c.i = snowman;
            this.c.a(this.a, snowman, snowman);
         }
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.b.c(this.a, snowman, snowman)) {
            if (this.b instanceof awe) {
               this.a.t.a(((awe)this.b).c(), 1);
               this.b.j = this.a.t.c(avh.a.a(this.b.k));
            }

            return true;
         } else if (this.c != null && this.c.c(this.a, snowman, snowman)) {
            if (this.c instanceof awe) {
               this.a.t.a(((awe)this.c).c(), 1);
               this.c.j = this.a.t.c(avh.a.a(this.c.k));
            }

            return true;
         } else {
            return false;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.b != null) {
            this.b.a(snowman, snowman);
         }

         if (this.c != null) {
            this.c.a(snowman, snowman);
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }
}
