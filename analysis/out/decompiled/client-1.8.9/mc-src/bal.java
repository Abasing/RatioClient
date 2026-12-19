import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class bal implements bag, bah {
   private final List<bah> a = Lists.newArrayList();

   public bal() {
      ave ☃ = ave.A();

      for (aul ☃x : ☃.f.Z().g()) {
         this.a.add(new bal.a(☃x));
      }
   }

   @Override
   public List<bah> a() {
      return this.a;
   }

   @Override
   public eu b() {
      return new fa("Select a team to teleport to");
   }

   @Override
   public void a(baf var1) {
      ☃.a(this);
   }

   @Override
   public eu A_() {
      return new fa("Teleport to team member");
   }

   @Override
   public void a(float var1, int var2) {
      ave.A().P().a(awm.a);
      avp.a(0, 0, 16.0F, 0.0F, 16, 16, 256.0F, 256.0F);
   }

   @Override
   public boolean B_() {
      for (bah ☃ : this.a) {
         if (☃.B_()) {
            return true;
         }
      }

      return false;
   }

   class a implements bah {
      private final aul b;
      private final jy c;
      private final List<bdc> d;

      public a(aul var2) {
         this.b = ☃;
         this.d = Lists.newArrayList();

         for (String ☃ : ☃.d()) {
            bdc ☃x = ave.A().u().a(☃);
            if (☃x != null) {
               this.d.add(☃x);
            }
         }

         if (!this.d.isEmpty()) {
            String ☃x = this.d.get(new Random().nextInt(this.d.size())).a().getName();
            this.c = bet.c(☃x);
            bet.a(this.c, ☃x);
         } else {
            this.c = bmz.a();
         }
      }

      @Override
      public void a(baf var1) {
         ☃.a(new bak(this.d));
      }

      @Override
      public eu A_() {
         return new fa(this.b.c());
      }

      @Override
      public void a(float var1, int var2) {
         int ☃ = -1;
         String ☃x = avn.b(this.b.e());
         if (☃x.length() >= 2) {
            ☃ = ave.A().k.b(☃x.charAt(1));
         }

         if (☃ >= 0) {
            float ☃xx = (☃ >> 16 & 0xFF) / 255.0F;
            float ☃xxx = (☃ >> 8 & 0xFF) / 255.0F;
            float ☃xxxx = (☃ & 0xFF) / 255.0F;
            avp.a(1, 1, 15, 15, ns.b(☃xx * ☃, ☃xxx * ☃, ☃xxxx * ☃) | ☃ << 24);
         }

         ave.A().P().a(this.c);
         bfl.c(☃, ☃, ☃, ☃ / 255.0F);
         avp.a(2, 2, 8.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
         avp.a(2, 2, 40.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
      }

      @Override
      public boolean B_() {
         return !this.d.isEmpty();
      }
   }
}
