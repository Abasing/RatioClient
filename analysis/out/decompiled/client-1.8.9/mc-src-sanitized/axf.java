import java.net.URI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axf extends axu {
   private static final Logger a = LogManager.getLogger();
   private static final jy f = new jy("textures/gui/demo_background.png");

   @Override
   public void b() {
      this.n.clear();
      int snowman = -16;
      this.n.add(new avs(1, this.l / 2 - 116, this.m / 2 + 62 + snowman, 114, 20, bnq.a("demo.help.buy")));
      this.n.add(new avs(2, this.l / 2 + 2, this.m / 2 + 62 + snowman, 114, 20, bnq.a("demo.help.later")));
   }

   @Override
   protected void a(avs var1) {
      switch (snowman.k) {
         case 1:
            snowman.l = false;

            try {
               Class<?> snowman = Class.forName("java.awt.Desktop");
               Object snowmanx = snowman.getMethod("getDesktop").invoke(null);
               snowman.getMethod("browse", URI.class).invoke(snowmanx, new URI("http://www.minecraft.net/store?source=demo"));
            } catch (Throwable var4) {
               a.error("Couldn't open link", var4);
            }
            break;
         case 2:
            this.j.a(null);
            this.j.n();
      }
   }

   @Override
   public void e() {
      super.e();
   }

   @Override
   public void c() {
      super.c();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(f);
      int snowman = (this.l - 248) / 2;
      int snowmanx = (this.m - 166) / 2;
      this.b(snowman, snowmanx, 0, 0, 248, 166);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      int snowman = (this.l - 248) / 2 + 10;
      int snowmanx = (this.m - 166) / 2 + 8;
      this.q.a(bnq.a("demo.help.title"), snowman, snowmanx, 2039583);
      snowmanx += 12;
      avh snowmanxx = this.j.t;
      this.q.a(bnq.a("demo.help.movementShort", avh.c(snowmanxx.Y.i()), avh.c(snowmanxx.Z.i()), avh.c(snowmanxx.aa.i()), avh.c(snowmanxx.ab.i())), snowman, snowmanx, 5197647);
      this.q.a(bnq.a("demo.help.movementMouse"), snowman, snowmanx + 12, 5197647);
      this.q.a(bnq.a("demo.help.jump", avh.c(snowmanxx.ac.i())), snowman, snowmanx + 24, 5197647);
      this.q.a(bnq.a("demo.help.inventory", avh.c(snowmanxx.af.i())), snowman, snowmanx + 36, 5197647);
      this.q.a(bnq.a("demo.help.fullWrapped"), snowman, snowmanx + 68, 218, 2039583);
      super.a(snowman, snowman, snowman);
   }
}
