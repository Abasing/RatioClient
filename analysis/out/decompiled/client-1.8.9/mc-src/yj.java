import com.google.common.base.Predicates;
import java.util.List;

public class yj extends zw {
   private static final int[] k = new int[]{11, 16, 15, 13};
   public static final String[] a = new String[]{
      "minecraft:items/empty_armor_slot_helmet",
      "minecraft:items/empty_armor_slot_chestplate",
      "minecraft:items/empty_armor_slot_leggings",
      "minecraft:items/empty_armor_slot_boots"
   };
   private static final cr l = new cn() {
      @Override
      protected zx b(ck var1, zx var2) {
         cj ☃ = ☃.d().a(agg.b(☃.f()));
         int ☃x = ☃.n();
         int ☃xx = ☃.o();
         int ☃xxx = ☃.p();
         aug ☃xxxx = new aug(☃x, ☃xx, ☃xxx, ☃x + 1, ☃xx + 1, ☃xxx + 1);
         List<pr> ☃xxxxx = ☃.i().a(pr.class, ☃xxxx, Predicates.and(po.d, new po.a(☃)));
         if (☃xxxxx.size() > 0) {
            pr ☃xxxxxx = ☃xxxxx.get(0);
            int ☃xxxxxxx = ☃xxxxxx instanceof wn ? 1 : 0;
            int ☃xxxxxxxx = ps.c(☃);
            zx ☃xxxxxxxxx = ☃.k();
            ☃xxxxxxxxx.b = 1;
            ☃xxxxxx.c(☃xxxxxxxx - ☃xxxxxxx, ☃xxxxxxxxx);
            if (☃xxxxxx instanceof ps) {
               ((ps)☃xxxxxx).a(☃xxxxxxxx, 2.0F);
            }

            ☃.b--;
            return ☃;
         } else {
            return super.b(☃, ☃);
         }
      }
   };
   public final int b;
   public final int c;
   public final int d;
   private final yj.a m;

   public yj(yj.a var1, int var2, int var3) {
      this.m = ☃;
      this.b = ☃;
      this.d = ☃;
      this.c = ☃.b(☃);
      this.d(☃.a(☃));
      this.h = 1;
      this.a(yz.j);
      agg.N.a(this, l);
   }

   @Override
   public int a(zx var1, int var2) {
      if (☃ > 0) {
         return 16777215;
      } else {
         int ☃ = this.b(☃);
         if (☃ < 0) {
            ☃ = 16777215;
         }

         return ☃;
      }
   }

   @Override
   public int b() {
      return this.m.a();
   }

   public yj.a x_() {
      return this.m;
   }

   public boolean d_(zx var1) {
      if (this.m != yj.a.a) {
         return false;
      } else if (!☃.n()) {
         return false;
      } else {
         return !☃.o().b("display", 10) ? false : ☃.o().m("display").b("color", 3);
      }
   }

   public int b(zx var1) {
      if (this.m != yj.a.a) {
         return -1;
      } else {
         dn ☃ = ☃.o();
         if (☃ != null) {
            dn ☃x = ☃.m("display");
            if (☃x != null && ☃x.b("color", 3)) {
               return ☃x.f("color");
            }
         }

         return 10511680;
      }
   }

   public void c(zx var1) {
      if (this.m == yj.a.a) {
         dn ☃ = ☃.o();
         if (☃ != null) {
            dn ☃x = ☃.m("display");
            if (☃x.c("color")) {
               ☃x.o("color");
            }
         }
      }
   }

   public void b(zx var1, int var2) {
      if (this.m != yj.a.a) {
         throw new UnsupportedOperationException("Can't dye non-leather!");
      } else {
         dn ☃ = ☃.o();
         if (☃ == null) {
            ☃ = new dn();
            ☃.d(☃);
         }

         dn ☃x = ☃.m("display");
         if (!☃.b("display", 10)) {
            ☃.a("display", ☃x);
         }

         ☃x.a("color", ☃);
      }
   }

   @Override
   public boolean a(zx var1, zx var2) {
      return this.m.b() == ☃.b() ? true : super.a(☃, ☃);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      int ☃ = ps.c(☃) - 1;
      zx ☃x = ☃.q(☃);
      if (☃x == null) {
         ☃.c(☃, ☃.k());
         ☃.b = 0;
      }

      return ☃;
   }

   public static enum a {
      a("leather", 5, new int[]{1, 3, 2, 1}, 15),
      b("chainmail", 15, new int[]{2, 5, 4, 1}, 12),
      c("iron", 15, new int[]{2, 6, 5, 2}, 9),
      d("gold", 7, new int[]{2, 5, 3, 1}, 25),
      e("diamond", 33, new int[]{3, 8, 6, 3}, 10);

      private final String f;
      private final int g;
      private final int[] h;
      private final int i;

      private a(String var3, int var4, int[] var5, int var6) {
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
      }

      public int a(int var1) {
         return yj.k[☃] * this.g;
      }

      public int b(int var1) {
         return this.h[☃];
      }

      public int a() {
         return this.i;
      }

      public zw b() {
         if (this == a) {
            return zy.aF;
         } else if (this == b) {
            return zy.j;
         } else if (this == d) {
            return zy.k;
         } else if (this == c) {
            return zy.j;
         } else {
            return this == e ? zy.i : null;
         }
      }

      public String c() {
         return this.f;
      }
   }
}
