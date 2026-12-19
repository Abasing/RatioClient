import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhj extends bhd<aln> {
   private static final jy c = new jy("textures/entity/sign.png");
   private final bbx d = new bbx();

   public void a(aln var1, double var2, double var4, double var6, float var8, int var9) {
      afh ☃ = ☃.w();
      bfl.E();
      float ☃x = 0.6666667F;
      if (☃ == afi.an) {
         bfl.b((float)☃ + 0.5F, (float)☃ + 0.75F * ☃x, (float)☃ + 0.5F);
         float ☃xx = ☃.u() * 360 / 16.0F;
         bfl.b(-☃xx, 0.0F, 1.0F, 0.0F);
         this.d.b.j = true;
      } else {
         int ☃xx = ☃.u();
         float ☃xxx = 0.0F;
         if (☃xx == 2) {
            ☃xxx = 180.0F;
         }

         if (☃xx == 4) {
            ☃xxx = 90.0F;
         }

         if (☃xx == 5) {
            ☃xxx = -90.0F;
         }

         bfl.b((float)☃ + 0.5F, (float)☃ + 0.75F * ☃x, (float)☃ + 0.5F);
         bfl.b(-☃xxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -0.3125F, -0.4375F);
         this.d.b.j = false;
      }

      if (☃ >= 0) {
         this.a(a[☃]);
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
      bfl.a(☃x, -☃x, -☃x);
      this.d.a();
      bfl.F();
      avn ☃xxxx = this.c();
      float ☃xxxxx = 0.015625F * ☃x;
      bfl.b(0.0F, 0.5F * ☃x, 0.07F * ☃x);
      bfl.a(☃xxxxx, -☃xxxxx, ☃xxxxx);
      GL11.glNormal3f(0.0F, 0.0F, -1.0F * ☃xxxxx);
      bfl.a(false);
      int ☃xxxxxx = 0;
      if (☃ < 0) {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃.a.length; ☃xxxxxxx++) {
            if (☃.a[☃xxxxxxx] != null) {
               eu ☃xxxxxxxx = ☃.a[☃xxxxxxx];
               List<eu> ☃xxxxxxxxx = avu.a(☃xxxxxxxx, 90, ☃xxxx, false, true);
               String ☃xxxxxxxxxx = ☃xxxxxxxxx != null && ☃xxxxxxxxx.size() > 0 ? ☃xxxxxxxxx.get(0).d() : "";
               if (☃xxxxxxx == ☃.f) {
                  ☃xxxxxxxxxx = "> " + ☃xxxxxxxxxx + " <";
                  ☃xxxx.a(☃xxxxxxxxxx, -☃xxxx.a(☃xxxxxxxxxx) / 2, ☃xxxxxxx * 10 - ☃.a.length * 5, ☃xxxxxx);
               } else {
                  ☃xxxx.a(☃xxxxxxxxxx, -☃xxxx.a(☃xxxxxxxxxx) / 2, ☃xxxxxxx * 10 - ☃.a.length * 5, ☃xxxxxx);
               }
            }
         }
      }

      bfl.a(true);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
      if (☃ >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
