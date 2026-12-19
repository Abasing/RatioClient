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
      super(☃, ☃, ☃, ☃, ☃, ☃);
      this.z = ☃;
      this.x = ☃;
      this.k = false;
      this.s();
      this.t();
   }

   private void s() {
      for (awg.f[] ☃ : this.x) {
         for (int ☃x = 0; ☃x < ☃.length; ☃x += 2) {
            awg.f ☃xx = ☃[☃x];
            awg.f ☃xxx = ☃x < ☃.length - 1 ? ☃[☃x + 1] : null;
            avp ☃xxxx = this.a(☃xx, 0, ☃xxx == null);
            avp ☃xxxxx = this.a(☃xxx, 160, ☃xx == null);
            awg.d ☃xxxxxx = new awg.d(☃xxxx, ☃xxxxx);
            this.u.add(☃xxxxxx);
            if (☃xx != null && ☃xxxx != null) {
               this.v.a(☃xx.b(), ☃xxxx);
               if (☃xxxx instanceof avw) {
                  this.w.add((avw)☃xxxx);
               }
            }

            if (☃xxx != null && ☃xxxxx != null) {
               this.v.a(☃xxx.b(), ☃xxxxx);
               if (☃xxxxx instanceof avw) {
                  this.w.add((avw)☃xxxxx);
               }
            }
         }
      }
   }

   private void t() {
      this.u.clear();

      for (int ☃ = 0; ☃ < this.x[this.y].length; ☃ += 2) {
         awg.f ☃x = this.x[this.y][☃];
         awg.f ☃xx = ☃ < this.x[this.y].length - 1 ? this.x[this.y][☃ + 1] : null;
         avp ☃xxx = this.v.a(☃x.b());
         avp ☃xxxx = ☃xx != null ? this.v.a(☃xx.b()) : null;
         awg.d ☃xxxxx = new awg.d(☃xxx, ☃xxxx);
         this.u.add(☃xxxxx);
      }
   }

   public void c(int var1) {
      if (☃ != this.y) {
         int ☃ = this.y;
         this.y = ☃;
         this.t();
         this.e(☃, ☃);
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
      return this.v.a(☃);
   }

   private void e(int var1, int var2) {
      for (awg.f ☃ : this.x[☃]) {
         if (☃ != null) {
            this.a(this.v.a(☃.b()), false);
         }
      }

      for (awg.f ☃x : this.x[☃]) {
         if (☃x != null) {
            this.a(this.v.a(☃x.b()), true);
         }
      }
   }

   private void a(avp var1, boolean var2) {
      if (☃ instanceof avs) {
         ((avs)☃).m = ☃;
      } else if (☃ instanceof avw) {
         ((avw)☃).e(☃);
      } else if (☃ instanceof avy) {
         ((avy)☃).j = ☃;
      }
   }

   private avp a(awg.f var1, int var2, boolean var3) {
      if (☃ instanceof awg.g) {
         return this.a(this.b / 2 - 155 + ☃, 0, (awg.g)☃);
      } else if (☃ instanceof awg.a) {
         return this.a(this.b / 2 - 155 + ☃, 0, (awg.a)☃);
      } else if (☃ instanceof awg.c) {
         return this.a(this.b / 2 - 155 + ☃, 0, (awg.c)☃);
      } else {
         return ☃ instanceof awg.e ? this.a(this.b / 2 - 155 + ☃, 0, (awg.e)☃, ☃) : null;
      }
   }

   public void a(boolean var1) {
      for (awg.d ☃ : this.u) {
         if (☃.b instanceof avs) {
            ((avs)☃.b).l = ☃;
         }

         if (☃.c instanceof avs) {
            ((avs)☃.c).l = ☃;
         }
      }
   }

   @Override
   public boolean b(int var1, int var2, int var3) {
      boolean ☃ = super.b(☃, ☃, ☃);
      int ☃x = this.c(☃, ☃);
      if (☃x >= 0) {
         awg.d ☃xx = this.e(☃x);
         if (this.A != ☃xx.d && this.A != null && this.A instanceof avw) {
            ((avw)this.A).b(false);
         }

         this.A = ☃xx.d;
      }

      return ☃;
   }

   private avx a(int var1, int var2, awg.g var3) {
      avx ☃ = new avx(this.z, ☃.b(), ☃, ☃, ☃.c(), ☃.e(), ☃.f(), ☃.g(), ☃.a());
      ☃.m = ☃.d();
      return ☃;
   }

   private awb a(int var1, int var2, awg.a var3) {
      awb ☃ = new awb(this.z, ☃.b(), ☃, ☃, ☃.c(), ☃.a());
      ☃.m = ☃.d();
      return ☃;
   }

   private avw a(int var1, int var2, awg.c var3) {
      avw ☃ = new avw(☃.b(), this.a.k, ☃, ☃, 150, 20);
      ☃.a(☃.c());
      ☃.a(this.z);
      ☃.e(☃.d());
      ☃.a(☃.a());
      return ☃;
   }

   private avy a(int var1, int var2, awg.e var3, boolean var4) {
      avy ☃;
      if (☃) {
         ☃ = new avy(this.a.k, ☃.b(), ☃, ☃, this.b - ☃ * 2, 20, -1);
      } else {
         ☃ = new avy(this.a.k, ☃.b(), ☃, ☃, 150, 20, -1);
      }

      ☃.j = ☃.d();
      ☃.a(☃.c());
      ☃.a();
      return ☃;
   }

   public void a(char var1, int var2) {
      if (this.A instanceof avw) {
         avw ☃ = (avw)this.A;
         if (!axu.e(☃)) {
            if (☃ == 15) {
               ☃.b(false);
               int ☃x = this.w.indexOf(this.A);
               if (axu.r()) {
                  if (☃x == 0) {
                     ☃x = this.w.size() - 1;
                  } else {
                     ☃x--;
                  }
               } else if (☃x == this.w.size() - 1) {
                  ☃x = 0;
               } else {
                  ☃x++;
               }

               this.A = this.w.get(☃x);
               ☃ = (avw)this.A;
               ☃.b(true);
               int ☃xx = ☃.f + this.h;
               int ☃xxx = ☃.f;
               if (☃xx > this.e) {
                  this.n = this.n + (☃xx - this.e);
               } else if (☃xxx < this.d) {
                  this.n = ☃xxx;
               }
            } else {
               ☃.a(☃, ☃);
            }
         } else {
            String ☃xx = axu.o();
            String[] ☃xxx = ☃xx.split(";");
            int ☃xxxx = this.w.indexOf(this.A);
            int ☃xxxxx = ☃xxxx;

            for (String ☃xxxxxx : ☃xxx) {
               this.w.get(☃xxxxx).a(☃xxxxxx);
               if (☃xxxxx == this.w.size() - 1) {
                  ☃xxxxx = 0;
               } else {
                  ☃xxxxx++;
               }

               if (☃xxxxx == ☃xxxx) {
                  break;
               }
            }
         }
      }
   }

   public awg.d e(int var1) {
      return this.u.get(☃);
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
         super(☃, ☃, ☃);
         this.a = ☃;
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
         super(☃, ☃, ☃);
         this.a = (Predicate<String>)Objects.firstNonNull(☃, Predicates.alwaysTrue());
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
         this.b = ☃;
         this.c = ☃;
      }

      public avp a() {
         return this.b;
      }

      public avp b() {
         return this.c;
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         this.a(this.b, ☃, ☃, ☃, false);
         this.a(this.c, ☃, ☃, ☃, false);
      }

      private void a(avp var1, int var2, int var3, int var4, boolean var5) {
         if (☃ != null) {
            if (☃ instanceof avs) {
               this.a((avs)☃, ☃, ☃, ☃, ☃);
            } else if (☃ instanceof avw) {
               this.a((avw)☃, ☃, ☃);
            } else if (☃ instanceof avy) {
               this.a((avy)☃, ☃, ☃, ☃, ☃);
            }
         }
      }

      private void a(avs var1, int var2, int var3, int var4, boolean var5) {
         ☃.i = ☃;
         if (!☃) {
            ☃.a(this.a, ☃, ☃);
         }
      }

      private void a(avw var1, int var2, boolean var3) {
         ☃.f = ☃;
         if (!☃) {
            ☃.g();
         }
      }

      private void a(avy var1, int var2, int var3, int var4, boolean var5) {
         ☃.h = ☃;
         if (!☃) {
            ☃.a(this.a, ☃, ☃);
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
         this.a(this.b, ☃, 0, 0, true);
         this.a(this.c, ☃, 0, 0, true);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         boolean ☃ = this.a(this.b, ☃, ☃, ☃);
         boolean ☃x = this.a(this.c, ☃, ☃, ☃);
         return ☃ || ☃x;
      }

      private boolean a(avp var1, int var2, int var3, int var4) {
         if (☃ == null) {
            return false;
         } else if (☃ instanceof avs) {
            return this.a((avs)☃, ☃, ☃, ☃);
         } else {
            if (☃ instanceof avw) {
               this.a((avw)☃, ☃, ☃, ☃);
            }

            return false;
         }
      }

      private boolean a(avs var1, int var2, int var3, int var4) {
         boolean ☃ = ☃.c(this.a, ☃, ☃);
         if (☃) {
            this.d = ☃;
         }

         return ☃;
      }

      private void a(avw var1, int var2, int var3, int var4) {
         ☃.a(☃, ☃, ☃);
         if (☃.m()) {
            this.d = ☃;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.b(this.b, ☃, ☃, ☃);
         this.b(this.c, ☃, ☃, ☃);
      }

      private void b(avp var1, int var2, int var3, int var4) {
         if (☃ != null) {
            if (☃ instanceof avs) {
               this.b((avs)☃, ☃, ☃, ☃);
            }
         }
      }

      private void b(avs var1, int var2, int var3, int var4) {
         ☃.a(☃, ☃);
      }
   }

   public static class e extends awg.f {
      public e(int var1, String var2, boolean var3) {
         super(☃, ☃, ☃);
      }
   }

   public static class f {
      private final int a;
      private final String b;
      private final boolean c;

      public f(int var1, String var2, boolean var3) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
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
         super(☃, ☃, ☃);
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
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
