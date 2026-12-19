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
      BufferedReader snowman = null;

      try {
         List<String> snowmanx = Lists.newArrayList();
         snowman = new BufferedReader(new InputStreamReader(ave.A().Q().a(A).b(), Charsets.UTF_8));

         String snowmanxx;
         while ((snowmanxx = snowman.readLine()) != null) {
            snowmanxx = snowmanxx.trim();
            if (!snowmanxx.isEmpty()) {
               snowmanx.add(snowmanxx);
            }
         }

         if (!snowmanx.isEmpty()) {
            do {
               this.r = snowmanx.get(h.nextInt(snowmanx.size()));
            } while (this.r.hashCode() == 125780783);
         }
      } catch (IOException var12) {
      } finally {
         if (snowman != null) {
            try {
               snowman.close();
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
      Calendar snowman = Calendar.getInstance();
      snowman.setTime(new Date());
      if (snowman.get(2) + 1 == 12 && snowman.get(5) == 24) {
         this.r = "Merry X-mas!";
      } else if (snowman.get(2) + 1 == 1 && snowman.get(5) == 1) {
         this.r = "Happy new year!";
      } else if (snowman.get(2) + 1 == 10 && snowman.get(5) == 31) {
         this.r = "OOoooOOOoooo! Spooky!";
      }

      int snowmanx = 24;
      int snowmanxx = this.m / 4 + 48;
      if (this.j.t()) {
         this.c(snowmanxx, 24);
      } else {
         this.b(snowmanxx, 24);
      }

      this.n.add(new avs(0, this.l / 2 - 100, snowmanxx + 72 + 12, 98, 20, bnq.a("menu.options")));
      this.n.add(new avs(4, this.l / 2 + 2, snowmanxx + 72 + 12, 98, 20, bnq.a("menu.quit")));
      this.n.add(new avz(5, this.l / 2 - 124, snowmanxx + 72 + 12));
      synchronized (this.w) {
         this.E = this.q.a(this.x);
         this.D = this.q.a(this.y);
         int snowmanxxx = Math.max(this.E, this.D);
         this.F = (this.l - snowmanxxx) / 2;
         this.G = this.n.get(0).i - 24;
         this.H = this.F + snowmanxxx;
         this.I = this.G + 24;
      }

      this.j.a(false);
      if (ave.A().t.b(avh.a.S) && !this.L) {
         RealmsBridge snowmanxxx = new RealmsBridge();
         this.M = snowmanxxx.getNotificationScreen(this);
         this.L = true;
      }

      if (this.a()) {
         this.M.a(this.l, this.m);
         this.M.b();
      }
   }

   private void b(int var1, int var2) {
      this.n.add(new avs(1, this.l / 2 - 100, snowman, bnq.a("menu.singleplayer")));
      this.n.add(new avs(2, this.l / 2 - 100, snowman + snowman * 1, bnq.a("menu.multiplayer")));
      this.n.add(this.K = new avs(14, this.l / 2 - 100, snowman + snowman * 2, bnq.a("menu.online")));
   }

   private void c(int var1, int var2) {
      this.n.add(new avs(11, this.l / 2 - 100, snowman, bnq.a("menu.playdemo")));
      this.n.add(this.s = new avs(12, this.l / 2 - 100, snowman + snowman * 1, bnq.a("menu.resetdemo")));
      atr snowman = this.j.f();
      ato snowmanx = snowman.c("Demo_World");
      if (snowmanx == null) {
         this.s.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 0) {
         this.j.a(new axn(this, this.j.t));
      }

      if (snowman.k == 5) {
         this.j.a(new axl(this, this.j.t, this.j.S()));
      }

      if (snowman.k == 1) {
         this.j.a(new axv(this));
      }

      if (snowman.k == 2) {
         this.j.a(new azh(this));
      }

      if (snowman.k == 14 && this.K.m) {
         this.f();
      }

      if (snowman.k == 4) {
         this.j.m();
      }

      if (snowman.k == 11) {
         this.j.a("Demo_World", "Demo_World", kx.a);
      }

      if (snowman.k == 12) {
         atr snowman = this.j.f();
         ato snowmanx = snowman.c("Demo_World");
         if (snowmanx != null) {
            awy snowmanxx = axv.a(this, snowmanx.k(), 12);
            this.j.a(snowmanxx);
         }
      }
   }

   private void f() {
      RealmsBridge snowman = new RealmsBridge();
      snowman.switchToRealms(this);
   }

   @Override
   public void a(boolean var1, int var2) {
      if (snowman && snowman == 12) {
         atr snowman = this.j.f();
         snowman.d();
         snowman.e("Demo_World");
         this.j.a(this);
      } else if (snowman == 13) {
         if (snowman) {
            try {
               Class<?> snowman = Class.forName("java.awt.Desktop");
               Object snowmanx = snowman.getMethod("getDesktop").invoke(null);
               snowman.getMethod("browse", URI.class).invoke(snowmanx, new URI(this.z));
            } catch (Throwable var5) {
               g.error("Couldn't open link", var5);
            }
         }

         this.j.a(this);
      }
   }

   private void b(int var1, int var2, float var3) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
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
      int snowmanxx = 8;

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx * snowmanxx; snowmanxxx++) {
         bfl.E();
         float snowmanxxxx = ((float)(snowmanxxx % snowmanxx) / snowmanxx - 0.5F) / 64.0F;
         float snowmanxxxxx = ((float)(snowmanxxx / snowmanxx) / snowmanxx - 0.5F) / 64.0F;
         float snowmanxxxxxx = 0.0F;
         bfl.b(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
         bfl.b(ns.a((this.t + snowman) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
         bfl.b(-(this.t + snowman) * 0.1F, 0.0F, 1.0F, 0.0F);

         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 6; snowmanxxxxxxx++) {
            bfl.E();
            if (snowmanxxxxxxx == 1) {
               bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (snowmanxxxxxxx == 2) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            if (snowmanxxxxxxx == 3) {
               bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (snowmanxxxxxxx == 4) {
               bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (snowmanxxxxxxx == 5) {
               bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            this.j.P().a(C[snowmanxxxxxxx]);
            snowmanx.a(7, bms.i);
            int snowmanxxxxxxxx = 255 / (snowmanxxx + 1);
            float snowmanxxxxxxxxx = 0.0F;
            snowmanx.b(-1.0, -1.0, 1.0).a(0.0, 0.0).b(255, 255, 255, snowmanxxxxxxxx).d();
            snowmanx.b(1.0, -1.0, 1.0).a(1.0, 0.0).b(255, 255, 255, snowmanxxxxxxxx).d();
            snowmanx.b(1.0, 1.0, 1.0).a(1.0, 1.0).b(255, 255, 255, snowmanxxxxxxxx).d();
            snowmanx.b(-1.0, 1.0, 1.0).a(0.0, 1.0).b(255, 255, 255, snowmanxxxxxxxx).d();
            snowman.b();
            bfl.F();
         }

         bfl.F();
         bfl.a(true, true, true, false);
      }

      snowmanx.c(0.0, 0.0, 0.0);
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
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      snowmanx.a(7, bms.i);
      bfl.c();
      int snowmanxx = 3;

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
         float snowmanxxxx = 1.0F / (snowmanxxx + 1);
         int snowmanxxxxx = this.l;
         int snowmanxxxxxx = this.m;
         float snowmanxxxxxxx = (snowmanxxx - snowmanxx / 2) / 256.0F;
         snowmanx.b((double)snowmanxxxxx, (double)snowmanxxxxxx, (double)this.e).a((double)(0.0F + snowmanxxxxxxx), 1.0).a(1.0F, 1.0F, 1.0F, snowmanxxxx).d();
         snowmanx.b((double)snowmanxxxxx, 0.0, (double)this.e).a((double)(1.0F + snowmanxxxxxxx), 1.0).a(1.0F, 1.0F, 1.0F, snowmanxxxx).d();
         snowmanx.b(0.0, 0.0, (double)this.e).a((double)(1.0F + snowmanxxxxxxx), 0.0).a(1.0F, 1.0F, 1.0F, snowmanxxxx).d();
         snowmanx.b(0.0, (double)snowmanxxxxxx, (double)this.e).a((double)(0.0F + snowmanxxxxxxx), 0.0).a(1.0F, 1.0F, 1.0F, snowmanxxxx).d();
      }

      snowman.b();
      bfl.d();
      bfl.a(true, true, true, true);
   }

   private void c(int var1, int var2, float var3) {
      this.j.b().e();
      bfl.b(0, 0, 256, 256);
      this.b(snowman, snowman, snowman);
      this.a(snowman);
      this.a(snowman);
      this.a(snowman);
      this.a(snowman);
      this.a(snowman);
      this.a(snowman);
      this.a(snowman);
      this.j.b().a(true);
      bfl.b(0, 0, this.j.d, this.j.e);
      float snowman = this.l > this.m ? 120.0F / this.l : 120.0F / this.m;
      float snowmanx = this.m * snowman / 256.0F;
      float snowmanxx = this.l * snowman / 256.0F;
      int snowmanxxx = this.l;
      int snowmanxxxx = this.m;
      bfx snowmanxxxxx = bfx.a();
      bfd snowmanxxxxxx = snowmanxxxxx.c();
      snowmanxxxxxx.a(7, bms.i);
      snowmanxxxxxx.b(0.0, (double)snowmanxxxx, (double)this.e).a((double)(0.5F - snowmanx), (double)(0.5F + snowmanxx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanxxxxxx.b((double)snowmanxxx, (double)snowmanxxxx, (double)this.e).a((double)(0.5F - snowmanx), (double)(0.5F - snowmanxx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanxxxxxx.b((double)snowmanxxx, 0.0, (double)this.e).a((double)(0.5F + snowmanx), (double)(0.5F - snowmanxx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanxxxxxx.b(0.0, 0.0, (double)this.e).a((double)(0.5F + snowmanx), (double)(0.5F + snowmanxx)).a(1.0F, 1.0F, 1.0F, 1.0F).d();
      snowmanxxxxx.b();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      bfl.c();
      this.c(snowman, snowman, snowman);
      bfl.d();
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      int snowmanxx = 274;
      int snowmanxxx = this.l / 2 - snowmanxx / 2;
      int snowmanxxxx = 30;
      this.a(0, 0, this.l, this.m, -2130706433, 16777215);
      this.a(0, 0, this.l, this.m, 0, Integer.MIN_VALUE);
      this.j.P().a(B);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.i < 1.0E-4) {
         this.b(snowmanxxx + 0, snowmanxxxx + 0, 0, 0, 99, 44);
         this.b(snowmanxxx + 99, snowmanxxxx + 0, 129, 0, 27, 44);
         this.b(snowmanxxx + 99 + 26, snowmanxxxx + 0, 126, 0, 3, 44);
         this.b(snowmanxxx + 99 + 26 + 3, snowmanxxxx + 0, 99, 0, 26, 44);
         this.b(snowmanxxx + 155, snowmanxxxx + 0, 0, 45, 155, 44);
      } else {
         this.b(snowmanxxx + 0, snowmanxxxx + 0, 0, 0, 155, 44);
         this.b(snowmanxxx + 155, snowmanxxxx + 0, 0, 45, 155, 44);
      }

      bfl.E();
      bfl.b((float)(this.l / 2 + 90), 70.0F, 0.0F);
      bfl.b(-20.0F, 0.0F, 0.0F, 1.0F);
      float snowmanxxxxx = 1.8F - ns.e(ns.a((float)(ave.J() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F);
      snowmanxxxxx = snowmanxxxxx * 100.0F / (this.q.a(this.r) + 32);
      bfl.a(snowmanxxxxx, snowmanxxxxx, snowmanxxxxx);
      this.a(this.q, this.r, 0, -8, -256);
      bfl.F();
      String snowmanxxxxxx = "Minecraft 1.8.9";
      if (this.j.t()) {
         snowmanxxxxxx = snowmanxxxxxx + " Demo";
      }

      this.c(this.q, snowmanxxxxxx, 2, this.m - 10, -1);
      String snowmanxxxxxxx = "Copyright Mojang AB. Do not distribute!";
      this.c(this.q, snowmanxxxxxxx, this.l - this.q.a(snowmanxxxxxxx) - 2, this.m - 10, -1);
      if (this.x != null && this.x.length() > 0) {
         a(this.F - 2, this.G - 2, this.H + 2, this.I - 1, 1428160512);
         this.c(this.q, this.x, this.F, this.G, -1);
         this.c(this.q, this.y, (this.l - this.D) / 2, this.n.get(0).i - 12, -1);
      }

      super.a(snowman, snowman, snowman);
      if (this.a()) {
         this.M.a(snowman, snowman, snowman);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      synchronized (this.w) {
         if (this.x.length() > 0 && snowman >= this.F && snowman <= this.H && snowman >= this.G && snowman <= this.I) {
            aww snowman = new aww(this, this.z, 13, true);
            snowman.f();
            this.j.a(snowman);
         }
      }

      if (this.a()) {
         this.M.a(snowman, snowman, snowman);
      }
   }

   @Override
   public void m() {
      if (this.M != null) {
         this.M.m();
      }
   }
}
