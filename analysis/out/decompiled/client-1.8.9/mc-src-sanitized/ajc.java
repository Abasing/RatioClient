import java.util.Random;

public class ajc extends afh {
   private final boolean a;

   public ajc(boolean var1) {
      super(arm.t);
      this.a = snowman;
      if (snowman) {
         this.a(1.0F);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         if (this.a && !snowman.z(snowman)) {
            snowman.a(snowman, afi.bJ.Q(), 2);
         } else if (!this.a && snowman.z(snowman)) {
            snowman.a(snowman, afi.bK.Q(), 2);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         if (this.a && !snowman.z(snowman)) {
            snowman.a(snowman, this, 4);
         } else if (!this.a && snowman.z(snowman)) {
            snowman.a(snowman, afi.bK.Q(), 2);
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (this.a && !snowman.z(snowman)) {
            snowman.a(snowman, afi.bJ.Q(), 2);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.bJ);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.bJ);
   }

   @Override
   protected zx i(alz var1) {
      return new zx(afi.bJ);
   }
}
