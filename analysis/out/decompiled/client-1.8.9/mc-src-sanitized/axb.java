import java.util.Random;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.input.Keyboard;

public class axb extends axu {
   private axu f;
   private avw g;
   private avw h;
   private String i;
   private String r = "survival";
   private String s;
   private boolean t = true;
   private boolean u;
   private boolean v;
   private boolean w;
   private boolean x;
   private boolean y;
   private boolean z;
   private avs A;
   private avs B;
   private avs C;
   private avs D;
   private avs E;
   private avs F;
   private avs G;
   private String H;
   private String I;
   private String J;
   private String K;
   private int L;
   public String a = "";
   private static final String[] M = new String[]{
      "CON",
      "COM",
      "PRN",
      "AUX",
      "CLOCK$",
      "NUL",
      "COM1",
      "COM2",
      "COM3",
      "COM4",
      "COM5",
      "COM6",
      "COM7",
      "COM8",
      "COM9",
      "LPT1",
      "LPT2",
      "LPT3",
      "LPT4",
      "LPT5",
      "LPT6",
      "LPT7",
      "LPT8",
      "LPT9"
   };

   public axb(axu var1) {
      this.f = snowman;
      this.J = "";
      this.K = bnq.a("selectWorld.newWorld");
   }

   @Override
   public void e() {
      this.g.a();
      this.h.a();
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 155, this.m - 28, 150, 20, bnq.a("selectWorld.create")));
      this.n.add(new avs(1, this.l / 2 + 5, this.m - 28, 150, 20, bnq.a("gui.cancel")));
      this.n.add(this.A = new avs(2, this.l / 2 - 75, 115, 150, 20, bnq.a("selectWorld.gameMode")));
      this.n.add(this.B = new avs(3, this.l / 2 - 75, 187, 150, 20, bnq.a("selectWorld.moreWorldOptions")));
      this.n.add(this.C = new avs(4, this.l / 2 - 155, 100, 150, 20, bnq.a("selectWorld.mapFeatures")));
      this.C.m = false;
      this.n.add(this.D = new avs(7, this.l / 2 + 5, 151, 150, 20, bnq.a("selectWorld.bonusItems")));
      this.D.m = false;
      this.n.add(this.E = new avs(5, this.l / 2 + 5, 100, 150, 20, bnq.a("selectWorld.mapType")));
      this.E.m = false;
      this.n.add(this.F = new avs(6, this.l / 2 - 155, 151, 150, 20, bnq.a("selectWorld.allowCommands")));
      this.F.m = false;
      this.n.add(this.G = new avs(8, this.l / 2 + 5, 120, 150, 20, bnq.a("selectWorld.customizeType")));
      this.G.m = false;
      this.g = new avw(9, this.q, this.l / 2 - 100, 60, 200, 20);
      this.g.b(true);
      this.g.a(this.K);
      this.h = new avw(10, this.q, this.l / 2 - 100, 60, 200, 20);
      this.h.a(this.J);
      this.a(this.z);
      this.a();
      this.f();
   }

   private void a() {
      this.i = this.g.b().trim();

      for (char snowman : f.a) {
         this.i = this.i.replace(snowman, '_');
      }

      if (StringUtils.isEmpty(this.i)) {
         this.i = "World";
      }

      this.i = a(this.j.f(), this.i);
   }

   private void f() {
      this.A.j = bnq.a("selectWorld.gameMode") + ": " + bnq.a("selectWorld.gameMode." + this.r);
      this.H = bnq.a("selectWorld.gameMode." + this.r + ".line1");
      this.I = bnq.a("selectWorld.gameMode." + this.r + ".line2");
      this.C.j = bnq.a("selectWorld.mapFeatures") + " ";
      if (this.t) {
         this.C.j = this.C.j + bnq.a("options.on");
      } else {
         this.C.j = this.C.j + bnq.a("options.off");
      }

      this.D.j = bnq.a("selectWorld.bonusItems") + " ";
      if (this.w && !this.x) {
         this.D.j = this.D.j + bnq.a("options.on");
      } else {
         this.D.j = this.D.j + bnq.a("options.off");
      }

      this.E.j = bnq.a("selectWorld.mapType") + " " + bnq.a(adr.a[this.L].b());
      this.F.j = bnq.a("selectWorld.allowCommands") + " ";
      if (this.u && !this.x) {
         this.F.j = this.F.j + bnq.a("options.on");
      } else {
         this.F.j = this.F.j + bnq.a("options.off");
      }
   }

   public static String a(atr var0, String var1) {
      snowman = snowman.replaceAll("[\\./\"]", "_");

      for (String snowman : M) {
         if (snowman.equalsIgnoreCase(snowman)) {
            snowman = "_" + snowman + "_";
         }
      }

      while (snowman.c(snowman) != null) {
         snowman = snowman + "-";
      }

      return snowman;
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 1) {
            this.j.a(this.f);
         } else if (snowman.k == 0) {
            this.j.a(null);
            if (this.y) {
               return;
            }

            this.y = true;
            long snowman = new Random().nextLong();
            String snowmanx = this.h.b();
            if (!StringUtils.isEmpty(snowmanx)) {
               try {
                  long snowmanxx = Long.parseLong(snowmanx);
                  if (snowmanxx != 0L) {
                     snowman = snowmanxx;
                  }
               } catch (NumberFormatException var7) {
                  snowman = snowmanx.hashCode();
               }
            }

            adp.a snowmanxx = adp.a.a(this.r);
            adp snowmanxxx = new adp(snowman, snowmanxx, this.t, this.x, adr.a[this.L]);
            snowmanxxx.a(this.a);
            if (this.w && !this.x) {
               snowmanxxx.a();
            }

            if (this.u && !this.x) {
               snowmanxxx.b();
            }

            this.j.a(this.i, this.g.b().trim(), snowmanxxx);
         } else if (snowman.k == 3) {
            this.h();
         } else if (snowman.k == 2) {
            if (this.r.equals("survival")) {
               if (!this.v) {
                  this.u = false;
               }

               this.x = false;
               this.r = "hardcore";
               this.x = true;
               this.F.l = false;
               this.D.l = false;
               this.f();
            } else if (this.r.equals("hardcore")) {
               if (!this.v) {
                  this.u = true;
               }

               this.x = false;
               this.r = "creative";
               this.f();
               this.x = false;
               this.F.l = true;
               this.D.l = true;
            } else {
               if (!this.v) {
                  this.u = false;
               }

               this.r = "survival";
               this.f();
               this.F.l = true;
               this.D.l = true;
               this.x = false;
            }

            this.f();
         } else if (snowman.k == 4) {
            this.t = !this.t;
            this.f();
         } else if (snowman.k == 7) {
            this.w = !this.w;
            this.f();
         } else if (snowman.k == 5) {
            this.L++;
            if (this.L >= adr.a.length) {
               this.L = 0;
            }

            while (!this.g()) {
               this.L++;
               if (this.L >= adr.a.length) {
                  this.L = 0;
               }
            }

            this.a = "";
            this.f();
            this.a(this.z);
         } else if (snowman.k == 6) {
            this.v = true;
            this.u = !this.u;
            this.f();
         } else if (snowman.k == 8) {
            if (adr.a[this.L] == adr.c) {
               this.j.a(new axa(this, this.a));
            } else {
               this.j.a(new axd(this, this.a));
            }
         }
      }
   }

   private boolean g() {
      adr snowman = adr.a[this.L];
      if (snowman == null || !snowman.e()) {
         return false;
      } else {
         return snowman == adr.g ? r() : true;
      }
   }

   private void h() {
      this.a(!this.z);
   }

   private void a(boolean var1) {
      this.z = snowman;
      if (adr.a[this.L] == adr.g) {
         this.A.m = !this.z;
         this.A.l = false;
         if (this.s == null) {
            this.s = this.r;
         }

         this.r = "spectator";
         this.C.m = false;
         this.D.m = false;
         this.E.m = this.z;
         this.F.m = false;
         this.G.m = false;
      } else {
         this.A.m = !this.z;
         this.A.l = true;
         if (this.s != null) {
            this.r = this.s;
            this.s = null;
         }

         this.C.m = this.z && adr.a[this.L] != adr.f;
         this.D.m = this.z;
         this.E.m = this.z;
         this.F.m = this.z;
         this.G.m = this.z && (adr.a[this.L] == adr.c || adr.a[this.L] == adr.f);
      }

      this.f();
      if (this.z) {
         this.B.j = bnq.a("gui.done");
      } else {
         this.B.j = bnq.a("selectWorld.moreWorldOptions");
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.g.m() && !this.z) {
         this.g.a(snowman, snowman);
         this.K = this.g.b();
      } else if (this.h.m() && this.z) {
         this.h.a(snowman, snowman);
         this.J = this.h.b();
      }

      if (snowman == 28 || snowman == 156) {
         this.a(this.n.get(0));
      }

      this.n.get(0).l = this.g.b().length() > 0;
      this.a();
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      if (this.z) {
         this.h.a(snowman, snowman, snowman);
      } else {
         this.g.a(snowman, snowman, snowman);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("selectWorld.create"), this.l / 2, 20, -1);
      if (this.z) {
         this.c(this.q, bnq.a("selectWorld.enterSeed"), this.l / 2 - 100, 47, -6250336);
         this.c(this.q, bnq.a("selectWorld.seedInfo"), this.l / 2 - 100, 85, -6250336);
         if (this.C.m) {
            this.c(this.q, bnq.a("selectWorld.mapFeatures.info"), this.l / 2 - 150, 122, -6250336);
         }

         if (this.F.m) {
            this.c(this.q, bnq.a("selectWorld.allowCommands.info"), this.l / 2 - 150, 172, -6250336);
         }

         this.h.g();
         if (adr.a[this.L].h()) {
            this.q.a(bnq.a(adr.a[this.L].c()), this.E.h + 2, this.E.i + 22, this.E.b(), 10526880);
         }
      } else {
         this.c(this.q, bnq.a("selectWorld.enterName"), this.l / 2 - 100, 47, -6250336);
         this.c(this.q, bnq.a("selectWorld.resultFolder") + " " + this.i, this.l / 2 - 100, 85, -6250336);
         this.g.g();
         this.c(this.q, this.H, this.l / 2 - 100, 137, -6250336);
         this.c(this.q, this.I, this.l / 2 - 100, 149, -6250336);
      }

      super.a(snowman, snowman, snowman);
   }

   public void a(ato var1) {
      this.K = bnq.a("selectWorld.newWorld.copyOf", snowman.k());
      this.J = snowman.b() + "";
      this.L = snowman.u().g();
      this.a = snowman.B();
      this.t = snowman.s();
      this.u = snowman.v();
      if (snowman.t()) {
         this.r = "hardcore";
      } else if (snowman.r().e()) {
         this.r = "survival";
      } else if (snowman.r().d()) {
         this.r = "creative";
      }
   }
}
