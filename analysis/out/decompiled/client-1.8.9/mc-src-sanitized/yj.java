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
         cj snowman = snowman.d().a(agg.b(snowman.f()));
         int snowmanx = snowman.n();
         int snowmanxx = snowman.o();
         int snowmanxxx = snowman.p();
         aug snowmanxxxx = new aug(snowmanx, snowmanxx, snowmanxxx, snowmanx + 1, snowmanxx + 1, snowmanxxx + 1);
         List<pr> snowmanxxxxx = snowman.i().a(pr.class, snowmanxxxx, Predicates.and(po.d, new po.a(snowman)));
         if (snowmanxxxxx.size() > 0) {
            pr snowmanxxxxxx = snowmanxxxxx.get(0);
            int snowmanxxxxxxx = snowmanxxxxxx instanceof wn ? 1 : 0;
            int snowmanxxxxxxxx = ps.c(snowman);
            zx snowmanxxxxxxxxx = snowman.k();
            snowmanxxxxxxxxx.b = 1;
            snowmanxxxxxx.c(snowmanxxxxxxxx - snowmanxxxxxxx, snowmanxxxxxxxxx);
            if (snowmanxxxxxx instanceof ps) {
               ((ps)snowmanxxxxxx).a(snowmanxxxxxxxx, 2.0F);
            }

            snowman.b--;
            return snowman;
         } else {
            return super.b(snowman, snowman);
         }
      }
   };
   public final int b;
   public final int c;
   public final int d;
   private final yj.a m;

   public yj(yj.a var1, int var2, int var3) {
      this.m = snowman;
      this.b = snowman;
      this.d = snowman;
      this.c = snowman.b(snowman);
      this.d(snowman.a(snowman));
      this.h = 1;
      this.a(yz.j);
      agg.N.a(this, l);
   }

   @Override
   public int a(zx var1, int var2) {
      if (snowman > 0) {
         return 16777215;
      } else {
         int snowman = this.b(snowman);
         if (snowman < 0) {
            snowman = 16777215;
         }

         return snowman;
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
      } else if (!snowman.n()) {
         return false;
      } else {
         return !snowman.o().b("display", 10) ? false : snowman.o().m("display").b("color", 3);
      }
   }

   public int b(zx var1) {
      if (this.m != yj.a.a) {
         return -1;
      } else {
         dn snowman = snowman.o();
         if (snowman != null) {
            dn snowmanx = snowman.m("display");
            if (snowmanx != null && snowmanx.b("color", 3)) {
               return snowmanx.f("color");
            }
         }

         return 10511680;
      }
   }

   public void c(zx var1) {
      if (this.m == yj.a.a) {
         dn snowman = snowman.o();
         if (snowman != null) {
            dn snowmanx = snowman.m("display");
            if (snowmanx.c("color")) {
               snowmanx.o("color");
            }
         }
      }
   }

   public void b(zx var1, int var2) {
      if (this.m != yj.a.a) {
         throw new UnsupportedOperationException("Can't dye non-leather!");
      } else {
         dn snowman = snowman.o();
         if (snowman == null) {
            snowman = new dn();
            snowman.d(snowman);
         }

         dn snowmanx = snowman.m("display");
         if (!snowman.b("display", 10)) {
            snowman.a("display", snowmanx);
         }

         snowmanx.a("color", snowman);
      }
   }

   @Override
   public boolean a(zx var1, zx var2) {
      return this.m.b() == snowman.b() ? true : super.a(snowman, snowman);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      int snowman = ps.c(snowman) - 1;
      zx snowmanx = snowman.q(snowman);
      if (snowmanx == null) {
         snowman.c(snowman, snowman.k());
         snowman.b = 0;
      }

      return snowman;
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
         this.f = snowman;
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
      }

      public int a(int var1) {
         return yj.k[snowman] * this.g;
      }

      public int b(int var1) {
         return this.h[snowman];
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
