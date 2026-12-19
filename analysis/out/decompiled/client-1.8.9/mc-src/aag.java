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
      super(2.0F, ☃, c);
   }

   @Override
   public boolean b(afh var1) {
      if (☃ == afi.Z) {
         return this.b.d() == 3;
      } else if (☃ == afi.ah || ☃ == afi.ag) {
         return this.b.d() >= 2;
      } else if (☃ == afi.bP || ☃ == afi.bT) {
         return this.b.d() >= 2;
      } else if (☃ == afi.R || ☃ == afi.o) {
         return this.b.d() >= 2;
      } else if (☃ == afi.S || ☃ == afi.p) {
         return this.b.d() >= 1;
      } else if (☃ == afi.y || ☃ == afi.x) {
         return this.b.d() >= 1;
      } else if (☃ != afi.aC && ☃ != afi.aD) {
         if (☃.t() == arm.e) {
            return true;
         } else {
            return ☃.t() == arm.f ? true : ☃.t() == arm.g;
         }
      } else {
         return this.b.d() >= 2;
      }
   }

   @Override
   public float a(zx var1, afh var2) {
      return ☃.t() != arm.f && ☃.t() != arm.g && ☃.t() != arm.e ? super.a(☃, ☃) : this.a;
   }
}
