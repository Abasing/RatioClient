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
      super(snowman, snowman, snowman);
   }

   protected void a(tp var1, float var2) {
      float snowman = 1.0F;
      int snowmanx = snowman.cl();
      if (snowmanx == 1) {
         snowman *= 0.87F;
      } else if (snowmanx == 2) {
         snowman *= 0.92F;
      }

      bfl.a(snowman, snowman, snowman);
      super.a(snowman, snowman);
   }

   protected jy a(tp var1) {
      if (!snowman.cJ()) {
         switch (snowman.cl()) {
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
         return this.b(snowman);
      }
   }

   private jy b(tp var1) {
      String snowman = snowman.cL();
      if (!snowman.cK()) {
         return null;
      } else {
         jy snowmanx = a.get(snowman);
         if (snowmanx == null) {
            snowmanx = new jy(snowman);
            ave.A().P().a(snowmanx, new bmd(snowman.cM()));
            a.put(snowman, snowmanx);
         }

         return snowmanx;
      }
   }
}
