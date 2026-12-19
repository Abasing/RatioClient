import com.google.common.collect.Lists;
import java.util.List;

public abstract class afe extends afh {
   protected final boolean a;

   public static boolean e(adm var0, cj var1) {
      return d(☃.p(☃));
   }

   public static boolean d(alz var0) {
      afh ☃ = ☃.c();
      return ☃ == afi.av || ☃ == afi.D || ☃ == afi.E || ☃ == afi.cs;
   }

   protected afe(boolean var1) {
      super(arm.q);
      this.a = ☃;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      this.a(yz.e);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      afe.b ☃x = ☃.c() == this ? ☃.b(this.n()) : null;
      if (☃x != null && ☃x.c()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      }
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(☃, ☃.b());
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         ☃ = this.a(☃, ☃, ☃, true);
         if (this.a) {
            this.a(☃, ☃, ☃, this);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         afe.b ☃ = ☃.b(this.n());
         boolean ☃x = false;
         if (!adm.a(☃, ☃.b())) {
            ☃x = true;
         }

         if (☃ == afe.b.c && !adm.a(☃, ☃.f())) {
            ☃x = true;
         } else if (☃ == afe.b.d && !adm.a(☃, ☃.e())) {
            ☃x = true;
         } else if (☃ == afe.b.e && !adm.a(☃, ☃.c())) {
            ☃x = true;
         } else if (☃ == afe.b.f && !adm.a(☃, ☃.d())) {
            ☃x = true;
         }

         if (☃x) {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
         } else {
            this.b(☃, ☃, ☃, ☃);
         }
      }
   }

   protected void b(adm var1, cj var2, alz var3, afh var4) {
   }

   protected alz a(adm var1, cj var2, alz var3, boolean var4) {
      return ☃.D ? ☃ : new afe.a(☃, ☃, ☃).a(☃.z(☃), ☃).b();
   }

   @Override
   public int k() {
      return 0;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(☃, ☃, ☃);
      if (☃.b(this.n()).c()) {
         ☃.c(☃.a(), this);
      }

      if (this.a) {
         ☃.c(☃, this);
         ☃.c(☃.b(), this);
      }
   }

   public abstract amo<afe.b> n();

   public class a {
      private final adm b;
      private final cj c;
      private final afe d;
      private alz e;
      private final boolean f;
      private final List<cj> g = Lists.newArrayList();

      public a(adm var2, cj var3, alz var4) {
         this.b = ☃;
         this.c = ☃;
         this.e = ☃;
         this.d = (afe)☃.c();
         afe.b ☃ = ☃.b(afe.this.n());
         this.f = this.d.a;
         this.a(☃);
      }

      private void a(afe.b var1) {
         this.g.clear();
         switch (☃) {
            case a:
               this.g.add(this.c.c());
               this.g.add(this.c.d());
               break;
            case b:
               this.g.add(this.c.e());
               this.g.add(this.c.f());
               break;
            case c:
               this.g.add(this.c.e());
               this.g.add(this.c.f().a());
               break;
            case d:
               this.g.add(this.c.e().a());
               this.g.add(this.c.f());
               break;
            case e:
               this.g.add(this.c.c().a());
               this.g.add(this.c.d());
               break;
            case f:
               this.g.add(this.c.c());
               this.g.add(this.c.d().a());
               break;
            case g:
               this.g.add(this.c.f());
               this.g.add(this.c.d());
               break;
            case h:
               this.g.add(this.c.e());
               this.g.add(this.c.d());
               break;
            case i:
               this.g.add(this.c.e());
               this.g.add(this.c.c());
               break;
            case j:
               this.g.add(this.c.f());
               this.g.add(this.c.c());
         }
      }

      private void c() {
         for (int ☃ = 0; ☃ < this.g.size(); ☃++) {
            afe.a ☃x = this.b(this.g.get(☃));
            if (☃x != null && ☃x.a(this)) {
               this.g.set(☃, ☃x.c);
            } else {
               this.g.remove(☃--);
            }
         }
      }

      private boolean a(cj var1) {
         return afe.e(this.b, ☃) || afe.e(this.b, ☃.a()) || afe.e(this.b, ☃.b());
      }

      private afe.a b(cj var1) {
         alz ☃ = this.b.p(☃);
         if (afe.d(☃)) {
            return afe.this.new a(this.b, ☃, ☃);
         } else {
            cj var2 = ☃.a();
            ☃ = this.b.p(var2);
            if (afe.d(☃)) {
               return afe.this.new a(this.b, var2, ☃);
            } else {
               var2 = ☃.b();
               ☃ = this.b.p(var2);
               return afe.d(☃) ? afe.this.new a(this.b, var2, ☃) : null;
            }
         }
      }

      private boolean a(afe.a var1) {
         return this.c(☃.c);
      }

      private boolean c(cj var1) {
         for (int ☃ = 0; ☃ < this.g.size(); ☃++) {
            cj ☃x = this.g.get(☃);
            if (☃x.n() == ☃.n() && ☃x.p() == ☃.p()) {
               return true;
            }
         }

         return false;
      }

      protected int a() {
         int ☃ = 0;

         for (cq ☃x : cq.c.a) {
            if (this.a(this.c.a(☃x))) {
               ☃++;
            }
         }

         return ☃;
      }

      private boolean b(afe.a var1) {
         return this.a(☃) || this.g.size() != 2;
      }

      private void c(afe.a var1) {
         this.g.add(☃.c);
         cj ☃ = this.c.c();
         cj ☃x = this.c.d();
         cj ☃xx = this.c.e();
         cj ☃xxx = this.c.f();
         boolean ☃xxxx = this.c(☃);
         boolean ☃xxxxx = this.c(☃x);
         boolean ☃xxxxxx = this.c(☃xx);
         boolean ☃xxxxxxx = this.c(☃xxx);
         afe.b ☃xxxxxxxx = null;
         if (☃xxxx || ☃xxxxx) {
            ☃xxxxxxxx = afe.b.a;
         }

         if (☃xxxxxx || ☃xxxxxxx) {
            ☃xxxxxxxx = afe.b.b;
         }

         if (!this.f) {
            if (☃xxxxx && ☃xxxxxxx && !☃xxxx && !☃xxxxxx) {
               ☃xxxxxxxx = afe.b.g;
            }

            if (☃xxxxx && ☃xxxxxx && !☃xxxx && !☃xxxxxxx) {
               ☃xxxxxxxx = afe.b.h;
            }

            if (☃xxxx && ☃xxxxxx && !☃xxxxx && !☃xxxxxxx) {
               ☃xxxxxxxx = afe.b.i;
            }

            if (☃xxxx && ☃xxxxxxx && !☃xxxxx && !☃xxxxxx) {
               ☃xxxxxxxx = afe.b.j;
            }
         }

         if (☃xxxxxxxx == afe.b.a) {
            if (afe.e(this.b, ☃.a())) {
               ☃xxxxxxxx = afe.b.e;
            }

            if (afe.e(this.b, ☃x.a())) {
               ☃xxxxxxxx = afe.b.f;
            }
         }

         if (☃xxxxxxxx == afe.b.b) {
            if (afe.e(this.b, ☃xxx.a())) {
               ☃xxxxxxxx = afe.b.c;
            }

            if (afe.e(this.b, ☃xx.a())) {
               ☃xxxxxxxx = afe.b.d;
            }
         }

         if (☃xxxxxxxx == null) {
            ☃xxxxxxxx = afe.b.a;
         }

         this.e = this.e.a(this.d.n(), ☃xxxxxxxx);
         this.b.a(this.c, this.e, 3);
      }

      private boolean d(cj var1) {
         afe.a ☃ = this.b(☃);
         if (☃ == null) {
            return false;
         } else {
            ☃.c();
            return ☃.b(this);
         }
      }

      public afe.a a(boolean var1, boolean var2) {
         cj ☃ = this.c.c();
         cj ☃x = this.c.d();
         cj ☃xx = this.c.e();
         cj ☃xxx = this.c.f();
         boolean ☃xxxx = this.d(☃);
         boolean ☃xxxxx = this.d(☃x);
         boolean ☃xxxxxx = this.d(☃xx);
         boolean ☃xxxxxxx = this.d(☃xxx);
         afe.b ☃xxxxxxxx = null;
         if ((☃xxxx || ☃xxxxx) && !☃xxxxxx && !☃xxxxxxx) {
            ☃xxxxxxxx = afe.b.a;
         }

         if ((☃xxxxxx || ☃xxxxxxx) && !☃xxxx && !☃xxxxx) {
            ☃xxxxxxxx = afe.b.b;
         }

         if (!this.f) {
            if (☃xxxxx && ☃xxxxxxx && !☃xxxx && !☃xxxxxx) {
               ☃xxxxxxxx = afe.b.g;
            }

            if (☃xxxxx && ☃xxxxxx && !☃xxxx && !☃xxxxxxx) {
               ☃xxxxxxxx = afe.b.h;
            }

            if (☃xxxx && ☃xxxxxx && !☃xxxxx && !☃xxxxxxx) {
               ☃xxxxxxxx = afe.b.i;
            }

            if (☃xxxx && ☃xxxxxxx && !☃xxxxx && !☃xxxxxx) {
               ☃xxxxxxxx = afe.b.j;
            }
         }

         if (☃xxxxxxxx == null) {
            if (☃xxxx || ☃xxxxx) {
               ☃xxxxxxxx = afe.b.a;
            }

            if (☃xxxxxx || ☃xxxxxxx) {
               ☃xxxxxxxx = afe.b.b;
            }

            if (!this.f) {
               if (☃) {
                  if (☃xxxxx && ☃xxxxxxx) {
                     ☃xxxxxxxx = afe.b.g;
                  }

                  if (☃xxxxxx && ☃xxxxx) {
                     ☃xxxxxxxx = afe.b.h;
                  }

                  if (☃xxxxxxx && ☃xxxx) {
                     ☃xxxxxxxx = afe.b.j;
                  }

                  if (☃xxxx && ☃xxxxxx) {
                     ☃xxxxxxxx = afe.b.i;
                  }
               } else {
                  if (☃xxxx && ☃xxxxxx) {
                     ☃xxxxxxxx = afe.b.i;
                  }

                  if (☃xxxxxxx && ☃xxxx) {
                     ☃xxxxxxxx = afe.b.j;
                  }

                  if (☃xxxxxx && ☃xxxxx) {
                     ☃xxxxxxxx = afe.b.h;
                  }

                  if (☃xxxxx && ☃xxxxxxx) {
                     ☃xxxxxxxx = afe.b.g;
                  }
               }
            }
         }

         if (☃xxxxxxxx == afe.b.a) {
            if (afe.e(this.b, ☃.a())) {
               ☃xxxxxxxx = afe.b.e;
            }

            if (afe.e(this.b, ☃x.a())) {
               ☃xxxxxxxx = afe.b.f;
            }
         }

         if (☃xxxxxxxx == afe.b.b) {
            if (afe.e(this.b, ☃xxx.a())) {
               ☃xxxxxxxx = afe.b.c;
            }

            if (afe.e(this.b, ☃xx.a())) {
               ☃xxxxxxxx = afe.b.d;
            }
         }

         if (☃xxxxxxxx == null) {
            ☃xxxxxxxx = afe.b.a;
         }

         this.a(☃xxxxxxxx);
         this.e = this.e.a(this.d.n(), ☃xxxxxxxx);
         if (☃ || this.b.p(this.c) != this.e) {
            this.b.a(this.c, this.e, 3);

            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < this.g.size(); ☃xxxxxxxxx++) {
               afe.a ☃xxxxxxxxxx = this.b(this.g.get(☃xxxxxxxxx));
               if (☃xxxxxxxxxx != null) {
                  ☃xxxxxxxxxx.c();
                  if (☃xxxxxxxxxx.b(this)) {
                     ☃xxxxxxxxxx.c(this);
                  }
               }
            }
         }

         return this;
      }

      public alz b() {
         return this.e;
      }
   }

   public static enum b implements nw {
      a(0, "north_south"),
      b(1, "east_west"),
      c(2, "ascending_east"),
      d(3, "ascending_west"),
      e(4, "ascending_north"),
      f(5, "ascending_south"),
      g(6, "south_east"),
      h(7, "south_west"),
      i(8, "north_west"),
      j(9, "north_east");

      private static final afe.b[] k = new afe.b[values().length];
      private final int l;
      private final String m;

      private b(int var3, String var4) {
         this.l = ☃;
         this.m = ☃;
      }

      public int a() {
         return this.l;
      }

      @Override
      public String toString() {
         return this.m;
      }

      public boolean c() {
         return this == e || this == c || this == f || this == d;
      }

      public static afe.b a(int var0) {
         if (☃ < 0 || ☃ >= k.length) {
            ☃ = 0;
         }

         return k[☃];
      }

      @Override
      public String l() {
         return this.m;
      }

      static {
         for (afe.b ☃ : values()) {
            k[☃.a()] = ☃;
         }
      }
   }
}
