import java.net.URI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axf extends axu {
   private static final Logger a = LogManager.getLogger();
   private static final jy f = new jy("textures/gui/demo_background.png");

   @Override
   public void b() {
      this.n.clear();
      int ☃ = -16;
      this.n.add(new avs(1, this.l / 2 - 116, this.m / 2 + 62 + ☃, 114, 20, bnq.a("demo.help.buy")));
      this.n.add(new avs(2, this.l / 2 + 2, this.m / 2 + 62 + ☃, 114, 20, bnq.a("demo.help.later")));
   }

   @Override
   protected void a(avs var1) {
      switch (☃.k) {
         case 1:
            ☃.l = false;

            try {
               Class<?> ☃ = Class.forName("java.awt.Desktop");
               Object ☃x = ☃.getMethod("getDesktop").invoke(null);
               ☃.getMethod("browse", URI.class).invoke(☃x, new URI("http://www.minecraft.net/store?source=demo"));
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
      int ☃ = (this.l - 248) / 2;
      int ☃x = (this.m - 166) / 2;
      this.b(☃, ☃x, 0, 0, 248, 166);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      int ☃ = (this.l - 248) / 2 + 10;
      int ☃x = (this.m - 166) / 2 + 8;
      this.q.a(bnq.a("demo.help.title"), ☃, ☃x, 2039583);
      ☃x += 12;
      avh ☃xx = this.j.t;
      this.q.a(bnq.a("demo.help.movementShort", avh.c(☃xx.Y.i()), avh.c(☃xx.Z.i()), avh.c(☃xx.aa.i()), avh.c(☃xx.ab.i())), ☃, ☃x, 5197647);
      this.q.a(bnq.a("demo.help.movementMouse"), ☃, ☃x + 12, 5197647);
      this.q.a(bnq.a("demo.help.jump", avh.c(☃xx.ac.i())), ☃, ☃x + 24, 5197647);
      this.q.a(bnq.a("demo.help.inventory", avh.c(☃xx.af.i())), ☃, ☃x + 36, 5197647);
      this.q.a(bnq.a("demo.help.fullWrapped"), ☃, ☃x + 68, 218, 2039583);
      super.a(☃, ☃, ☃);
   }
}
