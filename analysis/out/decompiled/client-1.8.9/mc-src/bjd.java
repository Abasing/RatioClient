import com.google.common.collect.Maps;
import java.util.Map;

public class bjd extends bjo<tp> {
   private static final Map<String, jy> a = Maps.newHashMap();
   private static final jy e = new jy("textures/entity/horse/horse_white.png");
   private static final jy j = new jy("textures/entity/horse/mule.png");
   private static final jy k = new jy("textures/entity/horse/donkey.png");
   private static final jy l = new jy("textures/entity/horse/horse_zombie.png");
   private static final jy m = new jy("textures/entity/horse/horse_skeleton.png");

   public bjd(biu var1, bbh var2, float var3) {
      super(☃, ☃, ☃);
   }

   protected void a(tp var1, float var2) {
      float ☃ = 1.0F;
      int ☃x = ☃.cl();
      if (☃x == 1) {
         ☃ *= 0.87F;
      } else if (☃x == 2) {
         ☃ *= 0.92F;
      }

      bfl.a(☃, ☃, ☃);
      super.a(☃, ☃);
   }

   protected jy a(tp var1) {
      if (!☃.cJ()) {
         switch (☃.cl()) {
            case 0:
            default:
               return e;
            case 1:
               return k;
            case 2:
               return j;
            case 3:
               return l;
            case 4:
               return m;
         }
      } else {
         return this.b(☃);
      }
   }

   private jy b(tp var1) {
      String ☃ = ☃.cL();
      if (!☃.cK()) {
         return null;
      } else {
         jy ☃x = a.get(☃);
         if (☃x == null) {
            ☃x = new jy(☃);
            ave.A().P().a(☃x, new bmd(☃.cM()));
            a.put(☃, ☃x);
         }

         return ☃x;
      }
   }
}
