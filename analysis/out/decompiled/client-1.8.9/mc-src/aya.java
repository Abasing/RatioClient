import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.realms.RealmsBridge;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class aya extends axu implements awx {
   private static final AtomicInteger f = new AtomicInteger(0);
   private static final Logger g = LogManager.getLogger();
   private static final Random h = new Random();
   private float i;
   private String r;
   private avs s;
   private int t;
   private blz u;
   private boolean v = true;
   private final Object w = new Object();
   private String x;
   private String y;
   private String z;
   private static final jy A = new jy("texts/splashes.txt");
   private static final jy B = new jy("textures/gui/title/minecraft.png");
   private static final jy[] C = new jy[]{
      new jy("textures/gui/title/background/panorama_0.png"),
      new jy("textures/gui/title/background/panorama_1.png"),
      new jy("textures/gui/title/background/panorama_2.png"),
      new jy("textures/gui/title/background/panorama_3.png"),
      new jy("textures/gui/title/background/panorama_4.png"),
      new jy("textures/gui/title/background/panorama_5.png")
   };
   public static final String a = "Please click " + a.t + "here" + a.v + " for more information.";
   private int D;
   private int E;
   private int F;
   private int G;
   private int H;
   private int I;
   private jy J;
   private avs K;
   private boolean L;
   private axu M;

   public aya() {
      this.y = a;
      this.L = false;
      this.r = "missingno";
      BufferedReader ☃ = null;

      try {
         List<String> ☃x = Lists.newArrayList();
         ☃ = new BufferedReader(new InputStreamReader(ave.A().Q().a(A).b(), Charsets.UTF_8));

         String ☃xx;
         while ((☃xx = ☃.readLine()) != null) {
            ☃xx = ☃xx.trim();
            if (!☃xx.isEmpty()) {
               ☃x.add(☃xx);
            }
         }

         if (!☃x.isEmpty()) {
            do {
               this.r = ☃x.get(h.nextInt(☃x.size()));
            } while (this.r.hashCode() == 125780783);
         }
      } catch (IOException var12) {
      } finally {
         if (☃ != null) {
            try {
               ☃.close();
            } catch (IOException var11) {
            }
         }
      }

      this.i = h.nextFloat();
      this.x = "";
      if (!GLContext.getCapabilities().OpenGL20 && !bqs.b()) {
         this.x = bnq.a("title.oldgl1");
         this.y = bnq.a("title.oldgl2");
         this.z = "https://help.mojang.com/customer/portal/articles/325948?ref=game";
      }
   }

   private boolean a() {
      return ave.A().t.b(avh.a.S) && this.M != null;
   }

   @Override
   public void e() {
      this.t++;
      if (this.a()) {
         this.M.e();
      }
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
      this.u = new blz(256, 256);
      this.J = this.j.P().a("background", this.u);
      Calendar ☃ = Calendar.getInstance();
      ☃.setTime(new Date());
      if (☃.get(2) + 1 == 12 && ☃.get(5) == 24) {
         this.r = "Merry X-mas!";
      } else if (☃.get(2) + 1 == 1 && ☃.get(5) == 1) {
         this.r = "Happy new year!";
      } else if (☃.get(2) + 1 == 10 && ☃.get(5) == 31) {
         this.r = "OOoooOOOoooo! Spooky!";
      }

      int ☃x = 24;
      int ☃xx = this.m / 4 + 48;
      if (this.j.t()) {
         this.c(☃xx, 24);
      } else {
         this.b(☃xx, 24);
      }

      this.n.add(new avs(0, this.l / 2 - 100, ☃xx + 72 + 12, 98, 20, bnq.a("menu.options")));
      this.n.add(new avs(4, this.l / 2 + 2, ☃xx + 72 + 12, 98, 20, bnq.a("menu.quit")));
      this.n.add(new avz(5, this.l / 2 - 124, ☃xx + 72 + 12));
      synchronized (this.w) {
         this.E = this.q.a(this.x);
         this.D = this.q.a(this.y);
         int ☃xxx = Math.max(this.E, this.D);
         this.F = (this.l - ☃xxx) / 2;
         this.G = this.n.get(0).i - 24;
         this.H = this.F + ☃xxx;
         this.I = this.G + 24;
      }

      this.j.a(false);
      if (ave.A().t.b(avh.a.S) && !this.L) {
         RealmsBridge ☃xxx = new RealmsBridge();
         this.M = ☃xxx.getNotificationScreen(this);
         this.L = true;
      }

      if (this.a()) {
         this.M.a(this.l, this.m);
         this.M.b();
      }
   }

   private void b(int var1, int var2) {
      this.n.add(new avs(1, this.l / 2 - 100, ☃, bnq.a("menu.singleplayer")));
      this.n.add(new avs(2, this.l / 2 - 100, ☃ + ☃ * 1, bnq.a("menu.multiplayer")));
      this.n.add(this.K = new avs(14, this.l / 2 - 100, ☃ + ☃ * 2, bnq.a("menu.online")));
   }

   private void c(int var1, int var2) {
      this.n.add(new avs(11, this.l / 2 - 100, ☃, bnq.a("menu.playdemo")));
      this.n.add(this.s = new avs(12, this.l / 2 - 100, ☃ + ☃ * 1, bnq.a("menu.resetdemo")));
      atr ☃ = this.j.f();
      ato ☃x = ☃.c("Demo_World");
      if (☃x == null) {
         this.s.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 0) {
         this.j.a(new axn(this, this.j.t));
      }

      if (☃.k == 5) {
         this.j.a(new axl(this, this.j.t, this.j.S()));
      }

      if (☃.k == 1) {
         this.j.a(new axv(this));
      }

      if (☃.k == 2) {
         this.j.a(new azh(this));
      }

      if (☃.k == 14 && this.K.m) {
         this.f();
      }

      if (☃.k == 4) {
         this.j.m();
      }

      if (☃.k == 11) {
         this.j.a("Demo_World", "Demo_World", kx.a);
      }

      if (☃.k == 12) {
         atr ☃ = this.j.f();
         ato ☃x = ☃.c("Demo_World");
         if (☃x != null) {
            awy ☃xx = axv.a(this, ☃x.k(), 12);
            this.j.a(☃xx);
         }
      }
   }

   private void f() {
      RealmsBridge ☃ = new RealmsBridge();
      ☃.switchToRealms(this);
   }

   @Override
   public void a(boolean var1, int var2) {
      if (☃ && ☃ == 12) {
         atr ☃ = this.j.f();
         ☃.d();
         ☃.e("Demo_World");
         this.j.a(this);
      } else if (☃ == 13) {
         if (☃) {
            try {
               Class<?> ☃ = Class.forName("java.awt.Desktop");
               Object ☃x = ☃.getMethod("getDesktop").invoke(null);
               ☃.getMethod("browse", URI.class).invoke(☃x, new URI(this.z));
            } catch (Throwable var5) {
               g.error("Couldn't open link", var5);
            }
         }

         this.j.a(this);
      }
   }

   private void b(int var1, int var2, float var3) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      bfl.n(5889);
      bfl.E();
      bfl.D();
      Project.gluPerspective(120.0F, 1.0F, 0.05F, 10.0F);
      bfl.n(5888);
      bfl.E();
      bfl.D();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
      bfl.l();
      bfl.c();
      bfl.p();
      bfl.a(false);
      bfl.a(770, 771, 1, 0);
      int ☃xx = 8;

      for (int ☃xxx = 0; ☃xxx < ☃xx * ☃xx; ☃xxx++) {
         bfl.E();
         float ☃xxxx = ((float)(☃xxx % ☃xx) / ☃xx - 0.5F) / 64.0F;
         float ☃xxxxx = ((float)(☃xxx / ☃xx) / ☃xx - 0.5F) / 64.0F;
         float ☃xxxxxx = 0.0F;
         bfl.b(☃xxxx, ☃xxxxx, ☃xxxxxx);
         bfl.b(ns.a((this.t + ☃) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
         bfl.b(-(this.t + ☃) * 0.1F, 0.0F, 1.0F, 0.0F);

         for (int ☃xxxxxxx = 0; ☃xxxxxxx < 6; ☃xxxxxxx++) {
            bfl.E();
            if (☃xxxxxxx == 1) {
               bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (☃xxxxxxx == 2) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            if (☃xxxxxxx == 3) {
               bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (☃xxxxxxx == 4) {
               bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (☃xxxxxxx == 5) {
               bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            this.j.P().a(C[☃xxxxxxx]);
            ☃x.a(7, bms.i);
            int ☃xxxxxxxx = 255 / (☃xxx + 1);
            float ☃xxxxxxxxx = 0.0F;
            ☃x.b(-1.0, -1.0, 1.0).a(0.0, 0.0).b(255, 255, 255, ☃xxxxxxxx).d();
            ☃x.b(1.0, -1.0, 1.0).a(1.0, 0.0).b(255, 255, 255, ☃xxxxxxxx).d();
            ☃x.b(1.0, 1.0, 1.0).a(1.0, 1.0).b(255, 255, 255, ☃xxxxxxxx).d();
            ☃x.b(-1.0, 1.0, 1.0).a(0.0, 1.0).b(255, 255, 255, ☃xxxxxxxx).d();
            ☃.b();
            bfl.F();
         }

         bfl.F();
         bfl.a(true, true, true, false);
      }

      ☃x.c(0.0, 0.0, 0.0);
      bfl.a(true, true, true, true);
      bfl.n(5889);
      bfl.F();
      bfl.n(5888);
      bfl.F();
      bfl.a(true);
      bfl.o();
      bfl.j();
   }

   private void a(float var1) {
      this.j.P().a(this.J);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, 256, 256);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.a(true, true, true, false);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      ☃x.a(7, bms.i);
      bfl.c();
      int ☃xx = 3;

      for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
         float ☃xxxx = 1.0F / (☃xxx + 1);
         int ☃xxxxx = this.l;
         int ☃xxxxxx = this.m;
         float ☃xxxxxxx = (☃xxx - ☃xx / 2) / 256.0F;
         ☃x.b((double)☃xxxxx, (double)☃xxxxxx, (double)this.e).a((double)(0.0F + ☃xxxxxxx), 1.0).a(1.0F, 1.0F, 1.0F, ☃xxxx).d();
         ☃x.b((double)☃xxxxx, 0.0, (double)this.e).a((double)(1.0F + ☃xxxxxxx), 1.0).a(1.0F, 1.0F, 1.0F, ☃xxxx).d();
         ☃x.b(0.0, 0.0, (double)this.e).a((double)(1.0F + ☃xxxxxxx), 0.0).a(1.0F, 1.0F, 1.0F, ☃xxxx).d();
         ☃x.b(0.0, (double)☃xxxxxx, (double)this.e).a((double)(0.0F + ☃xxxxxxx), 0.0).a(1.0F, 1.0F, 1.0F, ☃xxxx).d();
      }

      ☃.b();
      bfl.d();
      bfl.a(true, true, true, true);
   }

   private void c(int var1, int var2, float var3) {
      this.j.b().e();
      bfl.b(0, 0, 256, 256);
      this.b(☃, ☃, ☃);
      this.a(☃);
      this.a(☃);
      this.a(☃);
      this.a(☃);
      this.a(☃);
      this.a(☃);
      this.a(☃);
      this.j.b().a(true);
      bfl.b(0, 0, this.j.d, this.j.e);
      float ☃ = this.l > this.m ? 120.0F / this.l : 120.0F / this.m;
      float ☃x = this.m * ☃ / 256.0F;
      float ☃xx = this.l * ☃ / 256.0F;
      int ☃xxx = this.l;
      int ☃xxxx = this.m;
      bfx ☃xxxxx = bfx.a();
      bfd ☃xxxxxx = ☃xxxxx.c();
      ☃xxxxxx.a(7, bms.i);
      ☃xxxxxx.b(0.0, (double)☃xxxx, (double)this.e).a((double)(0.5F - ☃x), (double)(0.5F + ☃xx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃xxxxxx.b((double)☃xxx, (double)☃xxxx, (double)this.e).a((double)(0.5F - ☃x), (double)(0.5F - ☃xx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃xxxxxx.b((double)☃xxx, 0.0, (double)this.e).a((double)(0.5F + ☃x), (double)(0.5F - ☃xx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃xxxxxx.b(0.0, 0.0, (double)this.e).a((double)(0.5F + ☃x), (double)(0.5F + ☃xx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      ☃xxxxx.b();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      bfl.c();
      this.c(☃, ☃, ☃);
      bfl.d();
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      int ☃xx = 274;
      int ☃xxx = this.l / 2 - ☃xx / 2;
      int ☃xxxx = 30;
      this.a(0, 0, this.l, this.m, -2130706433, 16777215);
      this.a(0, 0, this.l, this.m, 0, Integer.MIN_VALUE);
      this.j.P().a(B);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.i < 1.0E-4) {
         this.b(☃xxx + 0, ☃xxxx + 0, 0, 0, 99, 44);
         this.b(☃xxx + 99, ☃xxxx + 0, 129, 0, 27, 44);
         this.b(☃xxx + 99 + 26, ☃xxxx + 0, 126, 0, 3, 44);
         this.b(☃xxx + 99 + 26 + 3, ☃xxxx + 0, 99, 0, 26, 44);
         this.b(☃xxx + 155, ☃xxxx + 0, 0, 45, 155, 44);
      } else {
         this.b(☃xxx + 0, ☃xxxx + 0, 0, 0, 155, 44);
         this.b(☃xxx + 155, ☃xxxx + 0, 0, 45, 155, 44);
      }

      bfl.E();
      bfl.b((float)(this.l / 2 + 90), 70.0F, 0.0F);
      bfl.b(-20.0F, 0.0F, 0.0F, 1.0F);
      float ☃xxxxx = 1.8F - ns.e(ns.a((float)(ave.J() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F);
      ☃xxxxx = ☃xxxxx * 100.0F / (this.q.a(this.r) + 32);
      bfl.a(☃xxxxx, ☃xxxxx, ☃xxxxx);
      this.a(this.q, this.r, 0, -8, -256);
      bfl.F();
      String ☃xxxxxx = "Minecraft 1.8.9";
      if (this.j.t()) {
         ☃xxxxxx = ☃xxxxxx + " Demo";
      }

      this.c(this.q, ☃xxxxxx, 2, this.m - 10, -1);
      String ☃xxxxxxx = "Copyright Mojang AB. Do not distribute!";
      this.c(this.q, ☃xxxxxxx, this.l - this.q.a(☃xxxxxxx) - 2, this.m - 10, -1);
      if (this.x != null && this.x.length() > 0) {
         a(this.F - 2, this.G - 2, this.H + 2, this.I - 1, 1428160512);
         this.c(this.q, this.x, this.F, this.G, -1);
         this.c(this.q, this.y, (this.l - this.D) / 2, this.n.get(0).i - 12, -1);
      }

      super.a(☃, ☃, ☃);
      if (this.a()) {
         this.M.a(☃, ☃, ☃);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      synchronized (this.w) {
         if (this.x.length() > 0 && ☃ >= this.F && ☃ <= this.H && ☃ >= this.G && ☃ <= this.I) {
            aww ☃ = new aww(this, this.z, 13, true);
            ☃.f();
            this.j.a(☃);
         }
      }

      if (this.a()) {
         this.M.a(☃, ☃, ☃);
      }
   }

   @Override
   public void m() {
      if (this.M != null) {
         this.M.m();
      }
   }
}
