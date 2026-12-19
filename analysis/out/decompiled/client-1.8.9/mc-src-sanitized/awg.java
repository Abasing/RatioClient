import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import java.util.List;

public class awg extends awd {
   private final List<awg.d> u = Lists.newArrayList();
   private final nm<avp> v = new nm<>();
   private final List<avw> w = Lists.newArrayList();
   private final awg.f[][] x;
   private int y;
   private awg.b z;
   private avp A;

   public awg(ave var1, int var2, int var3, int var4, int var5, int var6, awg.b var7, awg.f[]... var8) {
      super(snowman, snowman, snowman, snowman, snowman, snowman);
      this.z = snowman;
      this.x = snowman;
      this.k = false;
      this.s();
      this.t();
   }

   private void s() {
      for (awg.f[] snowman : this.x) {
         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx += 2) {
            awg.f snowmanxx = snowman[snowmanx];
            awg.f snowmanxxx = snowmanx < snowman.length - 1 ? snowman[snowmanx + 1] : null;
            avp snowmanxxxx = this.a(snowmanxx, 0, snowmanxxx == null);
            avp snowmanxxxxx = this.a(snowmanxxx, 160, snowmanxx == null);
            awg.d snowmanxxxxxx = new awg.d(snowmanxxxx, snowmanxxxxx);
            this.u.add(snowmanxxxxxx);
            if (snowmanxx != null && snowmanxxxx != null) {
               this.v.a(snowmanxx.b(), snowmanxxxx);
               if (snowmanxxxx instanceof avw) {
                  this.w.add((avw)snowmanxxxx);
               }
            }

            if (snowmanxxx != null && snowmanxxxxx != null) {
               this.v.a(snowmanxxx.b(), snowmanxxxxx);
               if (snowmanxxxxx instanceof avw) {
                  this.w.add((avw)snowmanxxxxx);
               }
            }
         }
      }
   }

   private void t() {
      this.u.clear();

      for (int snowman = 0; snowman < this.x[this.y].length; snowman += 2) {
         awg.f snowmanx = this.x[this.y][snowman];
         awg.f snowmanxx = snowman < this.x[this.y].length - 1 ? this.x[this.y][snowman + 1] : null;
         avp snowmanxxx = this.v.a(snowmanx.b());
         avp snowmanxxxx = snowmanxx != null ? this.v.a(snowmanxx.b()) : null;
         awg.d snowmanxxxxx = new awg.d(snowmanxxx, snowmanxxxx);
         this.u.add(snowmanxxxxx);
      }
   }

   public void c(int var1) {
      if (snowman != this.y) {
         int snowman = this.y;
         this.y = snowman;
         this.t();
         this.e(snowman, snowman);
         this.n = 0.0F;
      }
   }

   public int e() {
      return this.y;
   }

   public int f() {
      return this.x.length;
   }

   public avp g() {
      return this.A;
   }

   public void h() {
      if (this.y > 0) {
         this.c(this.y - 1);
      }
   }

   public void i() {
      if (this.y < this.x.length - 1) {
         this.c(this.y + 1);
      }
   }

   public avp d(int var1) {
      return this.v.a(snowman);
   }

   private void e(int var1, int var2) {
      for (awg.f snowman : this.x[snowman]) {
         if (snowman != null) {
            this.a(this.v.a(snowman.b()), false);
         }
      }

      for (awg.f snowmanx : this.x[snowman]) {
         if (snowmanx != null) {
            this.a(this.v.a(snowmanx.b()), true);
         }
      }
   }

   private void a(avp var1, boolean var2) {
      if (snowman instanceof avs) {
         ((avs)snowman).m = snowman;
      } else if (snowman instanceof avw) {
         ((avw)snowman).e(snowman);
      } else if (snowman instanceof avy) {
         ((avy)snowman).j = snowman;
      }
   }

   private avp a(awg.f var1, int var2, boolean var3) {
      if (snowman instanceof awg.g) {
         return this.a(this.b / 2 - 155 + snowman, 0, (awg.g)snowman);
      } else if (snowman instanceof awg.a) {
         return this.a(this.b / 2 - 155 + snowman, 0, (awg.a)snowman);
      } else if (snowman instanceof awg.c) {
         return this.a(this.b / 2 - 155 + snowman, 0, (awg.c)snowman);
      } else {
         return snowman instanceof awg.e ? this.a(this.b / 2 - 155 + snowman, 0, (awg.e)snowman, snowman) : null;
      }
   }

   public void a(boolean var1) {
      for (awg.d snowman : this.u) {
         if (snowman.b instanceof avs) {
            ((avs)snowman.b).l = snowman;
         }

         if (snowman.c instanceof avs) {
            ((avs)snowman.c).l = snowman;
         }
      }
   }

   @Override
   public boolean b(int var1, int var2, int var3) {
      boolean snowman = super.b(snowman, snowman, snowman);
      int snowmanx = this.c(snowman, snowman);
      if (snowmanx >= 0) {
         awg.d snowmanxx = this.e(snowmanx);
         if (this.A != snowmanxx.d && this.A != null && this.A instanceof avw) {
            ((avw)this.A).b(false);
         }

         this.A = snowmanxx.d;
      }

      return snowman;
   }

   private avx a(int var1, int var2, awg.g var3) {
      avx snowman = new avx(this.z, snowman.b(), snowman, snowman, snowman.c(), snowman.e(), snowman.f(), snowman.g(), snowman.a());
      snowman.m = snowman.d();
      return snowman;
   }

   private awb a(int var1, int var2, awg.a var3) {
      awb snowman = new awb(this.z, snowman.b(), snowman, snowman, snowman.c(), snowman.a());
      snowman.m = snowman.d();
      return snowman;
   }

   private avw a(int var1, int var2, awg.c var3) {
      avw snowman = new avw(snowman.b(), this.a.k, snowman, snowman, 150, 20);
      snowman.a(snowman.c());
      snowman.a(this.z);
      snowman.e(snowman.d());
      snowman.a(snowman.a());
      return snowman;
   }

   private avy a(int var1, int var2, awg.e var3, boolean var4) {
      avy snowman;
      if (snowman) {
         snowman = new avy(this.a.k, snowman.b(), snowman, snowman, this.b - snowman * 2, 20, -1);
      } else {
         snowman = new avy(this.a.k, snowman.b(), snowman, snowman, 150, 20, -1);
      }

      snowman.j = snowman.d();
      snowman.a(snowman.c());
      snowman.a();
      return snowman;
   }

   public void a(char var1, int var2) {
      if (this.A instanceof avw) {
         avw snowman = (avw)this.A;
         if (!axu.e(snowman)) {
            if (snowman == 15) {
               snowman.b(false);
               int snowmanx = this.w.indexOf(this.A);
               if (axu.r()) {
                  if (snowmanx == 0) {
                     snowmanx = this.w.size() - 1;
                  } else {
                     snowmanx--;
                  }
               } else if (snowmanx == this.w.size() - 1) {
                  snowmanx = 0;
               } else {
                  snowmanx++;
               }

               this.A = this.w.get(snowmanx);
               snowman = (avw)this.A;
               snowman.b(true);
               int snowmanxx = snowman.f + this.h;
               int snowmanxxx = snowman.f;
               if (snowmanxx > this.e) {
                  this.n = this.n + (snowmanxx - this.e);
               } else if (snowmanxxx < this.d) {
                  this.n = snowmanxxx;
               }
            } else {
               snowman.a(snowman, snowman);
            }
         } else {
            String snowmanxx = axu.o();
            String[] snowmanxxx = snowmanxx.split(";");
            int snowmanxxxx = this.w.indexOf(this.A);
            int snowmanxxxxx = snowmanxxxx;

            for (String snowmanxxxxxx : snowmanxxx) {
               this.w.get(snowmanxxxxx).a(snowmanxxxxxx);
               if (snowmanxxxxx == this.w.size() - 1) {
                  snowmanxxxxx = 0;
               } else {
                  snowmanxxxxx++;
               }

               if (snowmanxxxxx == snowmanxxxx) {
                  break;
               }
            }
         }
      }
   }

   public awg.d e(int var1) {
      return this.u.get(snowman);
   }

   @Override
   public int b() {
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

   public static class a extends awg.f {
      private final boolean a;

      public a(int var1, String var2, boolean var3, boolean var4) {
         super(snowman, snowman, snowman);
         this.a = snowman;
      }

      public boolean a() {
         return this.a;
      }
   }

   public interface b {
      void a(int var1, boolean var2);

      void a(int var1, float var2);

      void a(int var1, String var2);
   }

   public static class c extends awg.f {
      private final Predicate<String> a;

      public c(int var1, String var2, boolean var3, Predicate<String> var4) {
         super(snowman, snowman, snowman);
         this.a = (Predicate<String>)Objects.firstNonNull(snowman, Predicates.alwaysTrue());
      }

      public Predicate<String> a() {
         return this.a;
      }
   }

   public static class d implements awd.a {
      private final ave a = ave.A();
      private final avp b;
      private final avp c;
      private avp d;

      public d(avp var1, avp var2) {
         this.b = snowman;
         this.c = snowman;
      }

      public avp a() {
         return this.b;
      }

      public avp b() {
         return this.c;
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         this.a(this.b, snowman, snowman, snowman, false);
         this.a(this.c, snowman, snowman, snowman, false);
      }

      private void a(avp var1, int var2, int var3, int var4, boolean var5) {
         if (snowman != null) {
            if (snowman instanceof avs) {
               this.a((avs)snowman, snowman, snowman, snowman, snowman);
            } else if (snowman instanceof avw) {
               this.a((avw)snowman, snowman, snowman);
            } else if (snowman instanceof avy) {
               this.a((avy)snowman, snowman, snowman, snowman, snowman);
            }
         }
      }

      private void a(avs var1, int var2, int var3, int var4, boolean var5) {
         snowman.i = snowman;
         if (!snowman) {
            snowman.a(this.a, snowman, snowman);
         }
      }

      private void a(avw var1, int var2, boolean var3) {
         snowman.f = snowman;
         if (!snowman) {
            snowman.g();
         }
      }

      private void a(avy var1, int var2, int var3, int var4, boolean var5) {
         snowman.h = snowman;
         if (!snowman) {
            snowman.a(this.a, snowman, snowman);
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
         this.a(this.b, snowman, 0, 0, true);
         this.a(this.c, snowman, 0, 0, true);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         boolean snowman = this.a(this.b, snowman, snowman, snowman);
         boolean snowmanx = this.a(this.c, snowman, snowman, snowman);
         return snowman || snowmanx;
      }

      private boolean a(avp var1, int var2, int var3, int var4) {
         if (snowman == null) {
            return false;
         } else if (snowman instanceof avs) {
            return this.a((avs)snowman, snowman, snowman, snowman);
         } else {
            if (snowman instanceof avw) {
               this.a((avw)snowman, snowman, snowman, snowman);
            }

            return false;
         }
      }

      private boolean a(avs var1, int var2, int var3, int var4) {
         boolean snowman = snowman.c(this.a, snowman, snowman);
         if (snowman) {
            this.d = snowman;
         }

         return snowman;
      }

      private void a(avw var1, int var2, int var3, int var4) {
         snowman.a(snowman, snowman, snowman);
         if (snowman.m()) {
            this.d = snowman;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.b(this.b, snowman, snowman, snowman);
         this.b(this.c, snowman, snowman, snowman);
      }

      private void b(avp var1, int var2, int var3, int var4) {
         if (snowman != null) {
            if (snowman instanceof avs) {
               this.b((avs)snowman, snowman, snowman, snowman);
            }
         }
      }

      private void b(avs var1, int var2, int var3, int var4) {
         snowman.a(snowman, snowman);
      }
   }

   public static class e extends awg.f {
      public e(int var1, String var2, boolean var3) {
         super(snowman, snowman, snowman);
      }
   }

   public static class f {
      private final int a;
      private final String b;
      private final boolean c;

      public f(int var1, String var2, boolean var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
      }

      public int b() {
         return this.a;
      }

      public String c() {
         return this.b;
      }

      public boolean d() {
         return this.c;
      }
   }

   public static class g extends awg.f {
      private final avx.a a;
      private final float b;
      private final float c;
      private final float d;

      public g(int var1, String var2, boolean var3, avx.a var4, float var5, float var6, float var7) {
         super(snowman, snowman, snowman);
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
      }

      public avx.a a() {
         return this.a;
      }

      public float e() {
         return this.b;
      }

      public float f() {
         return this.c;
      }

      public float g() {
         return this.d;
      }
   }
}
