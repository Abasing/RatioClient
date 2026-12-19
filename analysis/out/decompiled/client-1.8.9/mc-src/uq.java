import com.google.common.collect.Lists;
import java.util.List;

public class uq extends un {
   public uq.a c;

   public uq(adm var1) {
      super(☃);
   }

   public uq(adm var1, cj var2, cq var3) {
      super(☃, ☃);
      List<uq.a> ☃ = Lists.newArrayList();

      for (uq.a ☃x : uq.a.values()) {
         this.c = ☃x;
         this.a(☃);
         if (this.j()) {
            ☃.add(☃x);
         }
      }

      if (!☃.isEmpty()) {
         this.c = ☃.get(this.V.nextInt(☃.size()));
      }

      this.a(☃);
   }

   public uq(adm var1, cj var2, cq var3, String var4) {
      this(☃, ☃, ☃);

      for (uq.a ☃ : uq.a.values()) {
         if (☃.B.equals(☃)) {
            this.c = ☃;
            break;
         }
      }

      this.a(☃);
   }

   @Override
   public void b(dn var1) {
      ☃.a("Motive", this.c.B);
      super.b(☃);
   }

   @Override
   public void a(dn var1) {
      String ☃ = ☃.j("Motive");

      for (uq.a ☃x : uq.a.values()) {
         if (☃x.B.equals(☃)) {
            this.c = ☃x;
         }
      }

      if (this.c == null) {
         this.c = uq.a.a;
      }

      super.a(☃);
   }

   @Override
   public int l() {
      return this.c.C;
   }

   @Override
   public int m() {
      return this.c.D;
   }

   @Override
   public void b(pk var1) {
      if (this.o.Q().b("doEntityDrops")) {
         if (☃ instanceof wn) {
            wn ☃ = (wn)☃;
            if (☃.bA.d) {
               return;
            }
         }

         this.a(new zx(zy.an), 0.0F);
      }
   }

   @Override
   public void b(double var1, double var3, double var5, float var7, float var8) {
      cj ☃ = this.a.a(☃ - this.s, ☃ - this.t, ☃ - this.u);
      this.b(☃.n(), ☃.o(), ☃.p());
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      cj ☃ = this.a.a(☃ - this.s, ☃ - this.t, ☃ - this.u);
      this.b(☃.n(), ☃.o(), ☃.p());
   }

   public static enum a {
      a("Kebab", 16, 16, 0, 0),
      b("Aztec", 16, 16, 16, 0),
      c("Alban", 16, 16, 32, 0),
      d("Aztec2", 16, 16, 48, 0),
      e("Bomb", 16, 16, 64, 0),
      f("Plant", 16, 16, 80, 0),
      g("Wasteland", 16, 16, 96, 0),
      h("Pool", 32, 16, 0, 32),
      i("Courbet", 32, 16, 32, 32),
      j("Sea", 32, 16, 64, 32),
      k("Sunset", 32, 16, 96, 32),
      l("Creebet", 32, 16, 128, 32),
      m("Wanderer", 16, 32, 0, 64),
      n("Graham", 16, 32, 16, 64),
      o("Match", 32, 32, 0, 128),
      p("Bust", 32, 32, 32, 128),
      q("Stage", 32, 32, 64, 128),
      r("Void", 32, 32, 96, 128),
      s("SkullAndRoses", 32, 32, 128, 128),
      t("Wither", 32, 32, 160, 128),
      u("Fighters", 64, 32, 0, 96),
      v("Pointer", 64, 64, 0, 192),
      w("Pigscene", 64, 64, 64, 192),
      x("BurningSkull", 64, 64, 128, 192),
      y("Skeleton", 64, 48, 192, 64),
      z("DonkeyKong", 64, 48, 192, 112);

      public static final int A = "SkullAndRoses".length();
      public final String B;
      public final int C;
      public final int D;
      public final int E;
      public final int F;

      private a(String var3, int var4, int var5, int var6, int var7) {
         this.B = ☃;
         this.C = ☃;
         this.D = ☃;
         this.E = ☃;
         this.F = ☃;
      }
   }
}
