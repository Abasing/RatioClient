import java.util.Random;

public class aim extends afh {
   public aim() {
      this(arm.e.r());
   }

   public aim(arn var1) {
      super(arm.e, snowman);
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
      return this == afi.x ? 4 + snowman.nextInt(5) : 1;
   }

   @Override
   public int a(int var1, Random var2) {
      if (snowman > 0 && zw.a(this) != this.a((alz)this.P().a().iterator().next(), snowman, snowman)) {
         int snowman = snowman.nextInt(snowman + 2) - 1;
         if (snowman < 0) {
            snowman = 0;
         }

         return this.a(snowman) * (snowman + 1);
      } else {
         return this.a(snowman);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (this.a(snowman, snowman.s, snowman) != zw.a(this)) {
         int snowman = 0;
         if (this == afi.q) {
            snowman = ns.a(snowman.s, 0, 2);
         } else if (this == afi.ag) {
            snowman = ns.a(snowman.s, 3, 7);
         } else if (this == afi.bP) {
            snowman = ns.a(snowman.s, 3, 7);
         } else if (this == afi.x) {
            snowman = ns.a(snowman.s, 2, 5);
         } else if (this == afi.co) {
            snowman = ns.a(snowman.s, 2, 5);
         }

         this.b(snowman, snowman, snowman);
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
