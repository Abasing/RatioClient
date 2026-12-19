import com.google.common.collect.Sets;
import java.util.Set;

public class aag extends za {
   private static final Set<afh> c = Sets.newHashSet(
      new afh[]{
         afi.cs,
         afi.q,
         afi.e,
         afi.E,
         afi.ah,
         afi.ag,
         afi.T,
         afi.D,
         afi.R,
         afi.o,
         afi.aI,
         afi.S,
         afi.p,
         afi.y,
         afi.x,
         afi.aD,
         afi.Y,
         afi.aV,
         afi.cB,
         afi.av,
         afi.aC,
         afi.A,
         afi.cM,
         afi.b,
         afi.U
      }
   );

   protected aag(zw.a var1) {
      super(2.0F, snowman, c);
   }

   @Override
   public boolean b(afh var1) {
      if (snowman == afi.Z) {
         return this.b.d() == 3;
      } else if (snowman == afi.ah || snowman == afi.ag) {
         return this.b.d() >= 2;
      } else if (snowman == afi.bP || snowman == afi.bT) {
         return this.b.d() >= 2;
      } else if (snowman == afi.R || snowman == afi.o) {
         return this.b.d() >= 2;
      } else if (snowman == afi.S || snowman == afi.p) {
         return this.b.d() >= 1;
      } else if (snowman == afi.y || snowman == afi.x) {
         return this.b.d() >= 1;
      } else if (snowman != afi.aC && snowman != afi.aD) {
         if (snowman.t() == arm.e) {
            return true;
         } else {
            return snowman.t() == arm.f ? true : snowman.t() == arm.g;
         }
      } else {
         return this.b.d() >= 2;
      }
   }

   @Override
   public float a(zx var1, afh var2) {
      return snowman.t() != arm.f && snowman.t() != arm.g && snowman.t() != arm.e ? super.a(snowman, snowman) : this.a;
   }
}
