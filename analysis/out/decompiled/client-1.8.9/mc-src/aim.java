import java.util.Random;

public class aim extends afh {
   public aim() {
      this(arm.e.r());
   }

   public aim(arn var1) {
      super(arm.e, ☃);
      this.a(yz.b);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      if (this == afi.q) {
         return zy.h;
      } else if (this == afi.ag) {
         return zy.i;
      } else if (this == afi.x) {
         return zy.aW;
      } else if (this == afi.bP) {
         return zy.bO;
      } else {
         return this == afi.co ? zy.cg : zw.a(this);
      }
   }

   @Override
   public int a(Random var1) {
      return this == afi.x ? 4 + ☃.nextInt(5) : 1;
   }

   @Override
   public int a(int var1, Random var2) {
      if (☃ > 0 && zw.a(this) != this.a((alz)this.P().a().iterator().next(), ☃, ☃)) {
         int ☃ = ☃.nextInt(☃ + 2) - 1;
         if (☃ < 0) {
            ☃ = 0;
         }

         return this.a(☃) * (☃ + 1);
      } else {
         return this.a(☃);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (this.a(☃, ☃.s, ☃) != zw.a(this)) {
         int ☃ = 0;
         if (this == afi.q) {
            ☃ = ns.a(☃.s, 0, 2);
         } else if (this == afi.ag) {
            ☃ = ns.a(☃.s, 3, 7);
         } else if (this == afi.bP) {
            ☃ = ns.a(☃.s, 3, 7);
         } else if (this == afi.x) {
            ☃ = ns.a(☃.s, 2, 5);
         } else if (this == afi.co) {
            ☃ = ns.a(☃.s, 2, 5);
         }

         this.b(☃, ☃, ☃);
      }
   }

   @Override
   public int j(adm var1, cj var2) {
      return 0;
   }

   @Override
   public int a(alz var1) {
      return this == afi.x ? zd.l.b() : 0;
   }
}
