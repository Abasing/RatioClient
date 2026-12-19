import com.google.common.collect.Lists;
import java.util.List;

public abstract class afe extends afh {
   protected final boolean a;

   public static boolean e(adm var0, cj var1) {
      return d(snowman.p(snowman));
   }

   public static boolean d(alz var0) {
      afh snowman = snowman.c();
      return snowman == afi.av || snowman == afi.D || snowman == afi.E || snowman == afi.cs;
   }

   protected afe(boolean var1) {
      super(arm.q);
      this.a = snowman;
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
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      afe.b snowmanx = snowman.c() == this ? snowman.b(this.n()) : null;
      if (snowmanx != null && snowmanx.c()) {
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
      return adm.a(snowman, snowman.b());
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         snowman = this.a(snowman, snowman, snowman, true);
         if (this.a) {
            this.a(snowman, snowman, snowman, this);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         afe.b snowman = snowman.b(this.n());
         boolean snowmanx = false;
         if (!adm.a(snowman, snowman.b())) {
            snowmanx = true;
         }

         if (snowman == afe.b.c && !adm.a(snowman, snowman.f())) {
            snowmanx = true;
         } else if (snowman == afe.b.d && !adm.a(snowman, snowman.e())) {
            snowmanx = true;
         } else if (snowman == afe.b.e && !adm.a(snowman, snowman.c())) {
            snowmanx = true;
         } else if (snowman == afe.b.f && !adm.a(snowman, snowman.d())) {
            snowmanx = true;
         }

         if (snowmanx) {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
         } else {
            this.b(snowman, snowman, snowman, snowman);
         }
      }
   }

   protected void b(adm var1, cj var2, alz var3, afh var4) {
   }

   protected alz a(adm var1, cj var2, alz var3, boolean var4) {
      return snowman.D ? snowman : new afe.a(snowman, snowman, snowman).a(snowman.z(snowman), snowman).b();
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
      super.b(snowman, snowman, snowman);
      if (snowman.b(this.n()).c()) {
         snowman.c(snowman.a(), this);
      }

      if (this.a) {
         snowman.c(snowman, this);
         snowman.c(snowman.b(), this);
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
         this.b = snowman;
         this.c = snowman;
         this.e = snowman;
         this.d = (afe)snowman.c();
         afe.b snowman = snowman.b(afe.this.n());
         this.f = this.d.a;
         this.a(snowman);
      }

      private void a(afe.b var1) {
         this.g.clear();
         switch (snowman) {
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
         for (int snowman = 0; snowman < this.g.size(); snowman++) {
            afe.a snowmanx = this.b(this.g.get(snowman));
            if (snowmanx != null && snowmanx.a(this)) {
               this.g.set(snowman, snowmanx.c);
            } else {
               this.g.remove(snowman--);
            }
         }
      }

      private boolean a(cj var1) {
         return afe.e(this.b, snowman) || afe.e(this.b, snowman.a()) || afe.e(this.b, snowman.b());
      }

      private afe.a b(cj var1) {
         alz snowman = this.b.p(snowman);
         if (afe.d(snowman)) {
            return afe.this.new a(this.b, snowman, snowman);
         } else {
            cj var2 = snowman.a();
            snowman = this.b.p(var2);
            if (afe.d(snowman)) {
               return afe.this.new a(this.b, var2, snowman);
            } else {
               var2 = snowman.b();
               snowman = this.b.p(var2);
               return afe.d(snowman) ? afe.this.new a(this.b, var2, snowman) : null;
            }
         }
      }

      private boolean a(afe.a var1) {
         return this.c(snowman.c);
      }

      private boolean c(cj var1) {
         for (int snowman = 0; snowman < this.g.size(); snowman++) {
            cj snowmanx = this.g.get(snowman);
            if (snowmanx.n() == snowman.n() && snowmanx.p() == snowman.p()) {
               return true;
            }
         }

         return false;
      }

      protected int a() {
         int snowman = 0;

         for (cq snowmanx : cq.c.a) {
            if (this.a(this.c.a(snowmanx))) {
               snowman++;
            }
         }

         return snowman;
      }

      private boolean b(afe.a var1) {
         return this.a(snowman) || this.g.size() != 2;
      }

      private void c(afe.a var1) {
         this.g.add(snowman.c);
         cj snowman = this.c.c();
         cj snowmanx = this.c.d();
         cj snowmanxx = this.c.e();
         cj snowmanxxx = this.c.f();
         boolean snowmanxxxx = this.c(snowman);
         boolean snowmanxxxxx = this.c(snowmanx);
         boolean snowmanxxxxxx = this.c(snowmanxx);
         boolean snowmanxxxxxxx = this.c(snowmanxxx);
         afe.b snowmanxxxxxxxx = null;
         if (snowmanxxxx || snowmanxxxxx) {
            snowmanxxxxxxxx = afe.b.a;
         }

         if (snowmanxxxxxx || snowmanxxxxxxx) {
            snowmanxxxxxxxx = afe.b.b;
         }

         if (!this.f) {
            if (snowmanxxxxx && snowmanxxxxxxx && !snowmanxxxx && !snowmanxxxxxx) {
               snowmanxxxxxxxx = afe.b.g;
            }

            if (snowmanxxxxx && snowmanxxxxxx && !snowmanxxxx && !snowmanxxxxxxx) {
               snowmanxxxxxxxx = afe.b.h;
            }

            if (snowmanxxxx && snowmanxxxxxx && !snowmanxxxxx && !snowmanxxxxxxx) {
               snowmanxxxxxxxx = afe.b.i;
            }

            if (snowmanxxxx && snowmanxxxxxxx && !snowmanxxxxx && !snowmanxxxxxx) {
               snowmanxxxxxxxx = afe.b.j;
            }
         }

         if (snowmanxxxxxxxx == afe.b.a) {
            if (afe.e(this.b, snowman.a())) {
               snowmanxxxxxxxx = afe.b.e;
            }

            if (afe.e(this.b, snowmanx.a())) {
               snowmanxxxxxxxx = afe.b.f;
            }
         }

         if (snowmanxxxxxxxx == afe.b.b) {
            if (afe.e(this.b, snowmanxxx.a())) {
               snowmanxxxxxxxx = afe.b.c;
            }

            if (afe.e(this.b, snowmanxx.a())) {
               snowmanxxxxxxxx = afe.b.d;
            }
         }

         if (snowmanxxxxxxxx == null) {
            snowmanxxxxxxxx = afe.b.a;
         }

         this.e = this.e.a(this.d.n(), snowmanxxxxxxxx);
         this.b.a(this.c, this.e, 3);
      }

      private boolean d(cj var1) {
         afe.a snowman = this.b(snowman);
         if (snowman == null) {
            return false;
         } else {
            snowman.c();
            return snowman.b(this);
         }
      }

      public afe.a a(boolean var1, boolean var2) {
         cj snowman = this.c.c();
         cj snowmanx = this.c.d();
         cj snowmanxx = this.c.e();
         cj snowmanxxx = this.c.f();
         boolean snowmanxxxx = this.d(snowman);
         boolean snowmanxxxxx = this.d(snowmanx);
         boolean snowmanxxxxxx = this.d(snowmanxx);
         boolean snowmanxxxxxxx = this.d(snowmanxxx);
         afe.b snowmanxxxxxxxx = null;
         if ((snowmanxxxx || snowmanxxxxx) && !snowmanxxxxxx && !snowmanxxxxxxx) {
            snowmanxxxxxxxx = afe.b.a;
         }

         if ((snowmanxxxxxx || snowmanxxxxxxx) && !snowmanxxxx && !snowmanxxxxx) {
            snowmanxxxxxxxx = afe.b.b;
         }

         if (!this.f) {
            if (snowmanxxxxx && snowmanxxxxxxx && !snowmanxxxx && !snowmanxxxxxx) {
               snowmanxxxxxxxx = afe.b.g;
            }

            if (snowmanxxxxx && snowmanxxxxxx && !snowmanxxxx && !snowmanxxxxxxx) {
               snowmanxxxxxxxx = afe.b.h;
            }

            if (snowmanxxxx && snowmanxxxxxx && !snowmanxxxxx && !snowmanxxxxxxx) {
               snowmanxxxxxxxx = afe.b.i;
            }

            if (snowmanxxxx && snowmanxxxxxxx && !snowmanxxxxx && !snowmanxxxxxx) {
               snowmanxxxxxxxx = afe.b.j;
            }
         }

         if (snowmanxxxxxxxx == null) {
            if (snowmanxxxx || snowmanxxxxx) {
               snowmanxxxxxxxx = afe.b.a;
            }

            if (snowmanxxxxxx || snowmanxxxxxxx) {
               snowmanxxxxxxxx = afe.b.b;
            }

            if (!this.f) {
               if (snowman) {
                  if (snowmanxxxxx && snowmanxxxxxxx) {
                     snowmanxxxxxxxx = afe.b.g;
                  }

                  if (snowmanxxxxxx && snowmanxxxxx) {
                     snowmanxxxxxxxx = afe.b.h;
                  }

                  if (snowmanxxxxxxx && snowmanxxxx) {
                     snowmanxxxxxxxx = afe.b.j;
                  }

                  if (snowmanxxxx && snowmanxxxxxx) {
                     snowmanxxxxxxxx = afe.b.i;
                  }
               } else {
                  if (snowmanxxxx && snowmanxxxxxx) {
                     snowmanxxxxxxxx = afe.b.i;
                  }

                  if (snowmanxxxxxxx && snowmanxxxx) {
                     snowmanxxxxxxxx = afe.b.j;
                  }

                  if (snowmanxxxxxx && snowmanxxxxx) {
                     snowmanxxxxxxxx = afe.b.h;
                  }

                  if (snowmanxxxxx && snowmanxxxxxxx) {
                     snowmanxxxxxxxx = afe.b.g;
                  }
               }
            }
         }

         if (snowmanxxxxxxxx == afe.b.a) {
            if (afe.e(this.b, snowman.a())) {
               snowmanxxxxxxxx = afe.b.e;
            }

            if (afe.e(this.b, snowmanx.a())) {
               snowmanxxxxxxxx = afe.b.f;
            }
         }

         if (snowmanxxxxxxxx == afe.b.b) {
            if (afe.e(this.b, snowmanxxx.a())) {
               snowmanxxxxxxxx = afe.b.c;
            }

            if (afe.e(this.b, snowmanxx.a())) {
               snowmanxxxxxxxx = afe.b.d;
            }
         }

         if (snowmanxxxxxxxx == null) {
            snowmanxxxxxxxx = afe.b.a;
         }

         this.a(snowmanxxxxxxxx);
         this.e = this.e.a(this.d.n(), snowmanxxxxxxxx);
         if (snowman || this.b.p(this.c) != this.e) {
            this.b.a(this.c, this.e, 3);

            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < this.g.size(); snowmanxxxxxxxxx++) {
               afe.a snowmanxxxxxxxxxx = this.b(this.g.get(snowmanxxxxxxxxx));
               if (snowmanxxxxxxxxxx != null) {
                  snowmanxxxxxxxxxx.c();
                  if (snowmanxxxxxxxxxx.b(this)) {
                     snowmanxxxxxxxxxx.c(this);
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
         this.l = snowman;
         this.m = snowman;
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
         if (snowman < 0 || snowman >= k.length) {
            snowman = 0;
         }

         return k[snowman];
      }

      @Override
      public String l() {
         return this.m;
      }

      static {
         for (afe.b snowman : values()) {
            k[snowman.a()] = snowman;
         }
      }
   }
}
