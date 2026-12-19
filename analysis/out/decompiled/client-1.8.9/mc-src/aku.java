import com.google.common.collect.Lists;
import java.util.List;

public class aku extends akw {
   private int a;
   private du f;
   private boolean g;
   private List<aku.a> h;
   private List<zd> i;
   private String j;

   public void a(zx var1) {
      this.f = null;
      if (☃.n() && ☃.o().b("BlockEntityTag", 10)) {
         dn ☃ = ☃.o().m("BlockEntityTag");
         if (☃.c("Patterns")) {
            this.f = (du)☃.c("Patterns", 10).b();
         }

         if (☃.b("Base", 99)) {
            this.a = ☃.f("Base");
         } else {
            this.a = ☃.i() & 15;
         }
      } else {
         this.a = ☃.i() & 15;
      }

      this.h = null;
      this.i = null;
      this.j = "";
      this.g = true;
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      a(☃, this.a, this.f);
   }

   public static void a(dn var0, int var1, du var2) {
      ☃.a("Base", ☃);
      if (☃ != null) {
         ☃.a("Patterns", ☃);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a = ☃.f("Base");
      this.f = ☃.c("Patterns", 10);
      this.h = null;
      this.i = null;
      this.j = null;
      this.g = true;
   }

   @Override
   public ff y_() {
      dn ☃ = new dn();
      this.b(☃);
      return new ft(this.c, 6, ☃);
   }

   public int b() {
      return this.a;
   }

   public static int b(zx var0) {
      dn ☃ = ☃.a("BlockEntityTag", false);
      return ☃ != null && ☃.c("Base") ? ☃.f("Base") : ☃.i();
   }

   public static int c(zx var0) {
      dn ☃ = ☃.a("BlockEntityTag", false);
      return ☃ != null && ☃.c("Patterns") ? ☃.c("Patterns", 10).c() : 0;
   }

   public List<aku.a> c() {
      this.h();
      return this.h;
   }

   public du d() {
      return this.f;
   }

   public List<zd> e() {
      this.h();
      return this.i;
   }

   public String g() {
      this.h();
      return this.j;
   }

   private void h() {
      if (this.h == null || this.i == null || this.j == null) {
         if (!this.g) {
            this.j = "";
         } else {
            this.h = Lists.newArrayList();
            this.i = Lists.newArrayList();
            this.h.add(aku.a.a);
            this.i.add(zd.a(this.a));
            this.j = "b" + this.a;
            if (this.f != null) {
               for (int ☃ = 0; ☃ < this.f.c(); ☃++) {
                  dn ☃x = this.f.b(☃);
                  aku.a ☃xx = aku.a.a(☃x.j("Pattern"));
                  if (☃xx != null) {
                     this.h.add(☃xx);
                     int ☃xxx = ☃x.f("Color");
                     this.i.add(zd.a(☃xxx));
                     this.j = this.j + ☃xx.b() + ☃xxx;
                  }
               }
            }
         }
      }
   }

   public static void e(zx var0) {
      dn ☃ = ☃.a("BlockEntityTag", false);
      if (☃ != null && ☃.b("Patterns", 9)) {
         du ☃x = ☃.c("Patterns", 10);
         if (☃x.c() > 0) {
            ☃x.a(☃x.c() - 1);
            if (☃x.c_()) {
               ☃.o().o("BlockEntityTag");
               if (☃.o().c_()) {
                  ☃.d(null);
               }
            }
         }
      }
   }

   public static enum a {
      a("base", "b"),
      b("square_bottom_left", "bl", "   ", "   ", "#  "),
      c("square_bottom_right", "br", "   ", "   ", "  #"),
      d("square_top_left", "tl", "#  ", "   ", "   "),
      e("square_top_right", "tr", "  #", "   ", "   "),
      f("stripe_bottom", "bs", "   ", "   ", "###"),
      g("stripe_top", "ts", "###", "   ", "   "),
      h("stripe_left", "ls", "#  ", "#  ", "#  "),
      i("stripe_right", "rs", "  #", "  #", "  #"),
      j("stripe_center", "cs", " # ", " # ", " # "),
      k("stripe_middle", "ms", "   ", "###", "   "),
      l("stripe_downright", "drs", "#  ", " # ", "  #"),
      m("stripe_downleft", "dls", "  #", " # ", "#  "),
      n("small_stripes", "ss", "# #", "# #", "   "),
      o("cross", "cr", "# #", " # ", "# #"),
      p("straight_cross", "sc", " # ", "###", " # "),
      q("triangle_bottom", "bt", "   ", " # ", "# #"),
      r("triangle_top", "tt", "# #", " # ", "   "),
      s("triangles_bottom", "bts", "   ", "# #", " # "),
      t("triangles_top", "tts", " # ", "# #", "   "),
      u("diagonal_left", "ld", "## ", "#  ", "   "),
      v("diagonal_up_right", "rd", "   ", "  #", " ##"),
      w("diagonal_up_left", "lud", "   ", "#  ", "## "),
      x("diagonal_right", "rud", " ##", "  #", "   "),
      y("circle", "mc", "   ", " # ", "   "),
      z("rhombus", "mr", " # ", "# #", " # "),
      A("half_vertical", "vh", "## ", "## ", "## "),
      B("half_horizontal", "hh", "###", "###", "   "),
      C("half_vertical_right", "vhr", " ##", " ##", " ##"),
      D("half_horizontal_bottom", "hhb", "   ", "###", "###"),
      E("border", "bo", "###", "# #", "###"),
      F("curly_border", "cbo", new zx(afi.bn)),
      G("creeper", "cre", new zx(zy.bX, 1, 4)),
      H("gradient", "gra", "# #", " # ", " # "),
      I("gradient_up", "gru", " # ", " # ", "# #"),
      J("bricks", "bri", new zx(afi.V)),
      K("skull", "sku", new zx(zy.bX, 1, 1)),
      L("flower", "flo", new zx(afi.O, 1, agw.a.j.b())),
      M("mojang", "moj", new zx(zy.ao, 1, 1));

      private String N;
      private String O;
      private String[] P = new String[3];
      private zx Q;

      private a(String var3, String var4) {
         this.N = ☃;
         this.O = ☃;
      }

      private a(String var3, String var4, zx var5) {
         this(☃, ☃);
         this.Q = ☃;
      }

      private a(String var3, String var4, String var5, String var6, String var7) {
         this(☃, ☃);
         this.P[0] = ☃;
         this.P[1] = ☃;
         this.P[2] = ☃;
      }

      public String a() {
         return this.N;
      }

      public String b() {
         return this.O;
      }

      public String[] c() {
         return this.P;
      }

      public boolean d() {
         return this.Q != null || this.P[0] != null;
      }

      public boolean e() {
         return this.Q != null;
      }

      public zx f() {
         return this.Q;
      }

      public static aku.a a(String var0) {
         for (aku.a ☃ : values()) {
            if (☃.O.equals(☃)) {
               return ☃;
            }
         }

         return null;
      }
   }
}
