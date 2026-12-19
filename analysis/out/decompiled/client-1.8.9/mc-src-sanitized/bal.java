import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class bal implements bag, bah {
   private final List<bah> a = Lists.newArrayList();

   public bal() {
      ave snowman = ave.A();

      for (aul snowmanx : snowman.f.Z().g()) {
         this.a.add(new bal.a(snowmanx));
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
      snowman.a(this);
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
      for (bah snowman : this.a) {
         if (snowman.B_()) {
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
         this.b = snowman;
         this.d = Lists.newArrayList();

         for (String snowman : snowman.d()) {
            bdc snowmanx = ave.A().u().a(snowman);
            if (snowmanx != null) {
               this.d.add(snowmanx);
            }
         }

         if (!this.d.isEmpty()) {
            String snowmanx = this.d.get(new Random().nextInt(this.d.size())).a().getName();
            this.c = bet.c(snowmanx);
            bet.a(this.c, snowmanx);
         } else {
            this.c = bmz.a();
         }
      }

      @Override
      public void a(baf var1) {
         snowman.a(new bak(this.d));
      }

      @Override
      public eu A_() {
         return new fa(this.b.c());
      }

      @Override
      public void a(float var1, int var2) {
         int snowman = -1;
         String snowmanx = avn.b(this.b.e());
         if (snowmanx.length() >= 2) {
            snowman = ave.A().k.b(snowmanx.charAt(1));
         }

         if (snowman >= 0) {
            float snowmanxx = (snowman >> 16 & 0xFF) / 255.0F;
            float snowmanxxx = (snowman >> 8 & 0xFF) / 255.0F;
            float snowmanxxxx = (snowman & 0xFF) / 255.0F;
            avp.a(1, 1, 15, 15, ns.b(snowmanxx * snowman, snowmanxxx * snowman, snowmanxxxx * snowman) | snowman << 24);
         }

         ave.A().P().a(this.c);
         bfl.c(snowman, snowman, snowman, snowman / 255.0F);
         avp.a(2, 2, 8.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
         avp.a(2, 2, 40.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
      }

      @Override
      public boolean B_() {
         return !this.d.isEmpty();
      }
   }
}
