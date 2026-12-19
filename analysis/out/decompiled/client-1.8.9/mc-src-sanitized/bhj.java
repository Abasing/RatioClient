import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhj extends bhd<aln> {
   private static final jy c = new jy("textures/entity/sign.png");
   private final bbx d = new bbx();

   public void a(aln var1, double var2, double var4, double var6, float var8, int var9) {
      afh snowman = snowman.w();
      bfl.E();
      float snowmanx = 0.6666667F;
      if (snowman == afi.an) {
         bfl.b((float)snowman + 0.5F, (float)snowman + 0.75F * snowmanx, (float)snowman + 0.5F);
         float snowmanxx = snowman.u() * 360 / 16.0F;
         bfl.b(-snowmanxx, 0.0F, 1.0F, 0.0F);
         this.d.b.j = true;
      } else {
         int snowmanxx = snowman.u();
         float snowmanxxx = 0.0F;
         if (snowmanxx == 2) {
            snowmanxxx = 180.0F;
         }

         if (snowmanxx == 4) {
            snowmanxxx = 90.0F;
         }

         if (snowmanxx == 5) {
            snowmanxxx = -90.0F;
         }

         bfl.b((float)snowman + 0.5F, (float)snowman + 0.75F * snowmanx, (float)snowman + 0.5F);
         bfl.b(-snowmanxxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -0.3125F, -0.4375F);
         this.d.b.j = false;
      }

      if (snowman >= 0) {
         this.a(a[snowman]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 2.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         this.a(c);
      }

      bfl.B();
      bfl.E();
      bfl.a(snowmanx, -snowmanx, -snowmanx);
      this.d.a();
      bfl.F();
      avn snowmanxxxx = this.c();
      float snowmanxxxxx = 0.015625F * snowmanx;
      bfl.b(0.0F, 0.5F * snowmanx, 0.07F * snowmanx);
      bfl.a(snowmanxxxxx, -snowmanxxxxx, snowmanxxxxx);
      GL11.glNormal3f(0.0F, 0.0F, -1.0F * snowmanxxxxx);
      bfl.a(false);
      int snowmanxxxxxx = 0;
      if (snowman < 0) {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman.a.length; snowmanxxxxxxx++) {
            if (snowman.a[snowmanxxxxxxx] != null) {
               eu snowmanxxxxxxxx = snowman.a[snowmanxxxxxxx];
               List<eu> snowmanxxxxxxxxx = avu.a(snowmanxxxxxxxx, 90, snowmanxxxx, false, true);
               String snowmanxxxxxxxxxx = snowmanxxxxxxxxx != null && snowmanxxxxxxxxx.size() > 0 ? snowmanxxxxxxxxx.get(0).d() : "";
               if (snowmanxxxxxxx == snowman.f) {
                  snowmanxxxxxxxxxx = "> " + snowmanxxxxxxxxxx + " <";
                  snowmanxxxx.a(snowmanxxxxxxxxxx, -snowmanxxxx.a(snowmanxxxxxxxxxx) / 2, snowmanxxxxxxx * 10 - snowman.a.length * 5, snowmanxxxxxx);
               } else {
                  snowmanxxxx.a(snowmanxxxxxxxxxx, -snowmanxxxx.a(snowmanxxxxxxxxxx) / 2, snowmanxxxxxxx * 10 - snowman.a.length * 5, snowmanxxxxxx);
               }
            }
         }
      }

      bfl.a(true);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
      if (snowman >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
