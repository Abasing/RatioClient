import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axv extends axu implements awx {
   private static final Logger g = LogManager.getLogger();
   private final DateFormat h = new SimpleDateFormat();
   protected axu a;
   protected String f = "Select world";
   private boolean i;
   private int r;
   private List<ats> s;
   private axv.a t;
   private String u;
   private String v;
   private String[] w = new String[4];
   private boolean x;
   private avs y;
   private avs z;
   private avs A;
   private avs B;

   public axv(axu var1) {
      this.a = snowman;
   }

   @Override
   public void b() {
      this.f = bnq.a("selectWorld.title");

      try {
         this.f();
      } catch (atq var2) {
         g.error("Couldn't load level list", var2);
         this.j.a(new axj("Unable to load worlds", var2.getMessage()));
         return;
      }

      this.u = bnq.a("selectWorld.world");
      this.v = bnq.a("selectWorld.conversion");
      this.w[adp.a.b.a()] = bnq.a("gameMode.survival");
      this.w[adp.a.c.a()] = bnq.a("gameMode.creative");
      this.w[adp.a.d.a()] = bnq.a("gameMode.adventure");
      this.w[adp.a.e.a()] = bnq.a("gameMode.spectator");
      this.t = new axv.a(this.j);
      this.t.d(4, 5);
      this.a();
   }

   @Override
   public void k() {
      super.k();
      this.t.p();
   }

   private void f() throws atq {
      atr snowman = this.j.f();
      this.s = snowman.b();
      Collections.sort(this.s);
      this.r = -1;
   }

   protected String b(int var1) {
      return this.s.get(snowman).a();
   }

   protected String h(int var1) {
      String snowman = this.s.get(snowman).b();
      if (StringUtils.isEmpty(snowman)) {
         snowman = bnq.a("selectWorld.world") + " " + (snowman + 1);
      }

      return snowman;
   }

   public void a() {
      this.n.add(this.z = new avs(1, this.l / 2 - 154, this.m - 52, 150, 20, bnq.a("selectWorld.select")));
      this.n.add(new avs(3, this.l / 2 + 4, this.m - 52, 150, 20, bnq.a("selectWorld.create")));
      this.n.add(this.A = new avs(6, this.l / 2 - 154, this.m - 28, 72, 20, bnq.a("selectWorld.rename")));
      this.n.add(this.y = new avs(2, this.l / 2 - 76, this.m - 28, 72, 20, bnq.a("selectWorld.delete")));
      this.n.add(this.B = new avs(7, this.l / 2 + 4, this.m - 28, 72, 20, bnq.a("selectWorld.recreate")));
      this.n.add(new avs(0, this.l / 2 + 82, this.m - 28, 72, 20, bnq.a("gui.cancel")));
      this.z.l = false;
      this.y.l = false;
      this.A.l = false;
      this.B.l = false;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 2) {
            String snowman = this.h(this.r);
            if (snowman != null) {
               this.x = true;
               awy snowmanx = a(this, snowman, this.r);
               this.j.a(snowmanx);
            }
         } else if (snowman.k == 1) {
            this.i(this.r);
         } else if (snowman.k == 3) {
            this.j.a(new axb(this));
         } else if (snowman.k == 6) {
            this.j.a(new axt(this, this.b(this.r)));
         } else if (snowman.k == 0) {
            this.j.a(this.a);
         } else if (snowman.k == 7) {
            axb snowman = new axb(this);
            atp snowmanx = this.j.f().a(this.b(this.r), false);
            ato snowmanxx = snowmanx.d();
            snowmanx.a();
            snowman.a(snowmanxx);
            this.j.a(snowman);
         } else {
            this.t.a(snowman);
         }
      }
   }

   public void i(int var1) {
      this.j.a(null);
      if (!this.i) {
         this.i = true;
         String snowman = this.b(snowman);
         if (snowman == null) {
            snowman = "World" + snowman;
         }

         String snowmanx = this.h(snowman);
         if (snowmanx == null) {
            snowmanx = "World" + snowman;
         }

         if (this.j.f().f(snowman)) {
            this.j.a(snowman, snowmanx, null);
         }
      }
   }

   @Override
   public void a(boolean var1, int var2) {
      if (this.x) {
         this.x = false;
         if (snowman) {
            atr snowman = this.j.f();
            snowman.d();
            snowman.e(this.b(snowman));

            try {
               this.f();
            } catch (atq var5) {
               g.error("Couldn't load level list", var5);
            }
         }

         this.j.a(this);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.t.a(snowman, snowman, snowman);
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(snowman, snowman, snowman);
   }

   public static awy a(awx var0, String var1, int var2) {
      String snowman = bnq.a("selectWorld.deleteQuestion");
      String snowmanx = "'" + snowman + "' " + bnq.a("selectWorld.deleteWarning");
      String snowmanxx = bnq.a("selectWorld.deleteButton");
      String snowmanxxx = bnq.a("gui.cancel");
      return new awy(snowman, snowman, snowmanx, snowmanxx, snowmanxxx, snowman);
   }

   class a extends awi {
      public a(ave var2) {
         super(snowman, axv.this.l, axv.this.m, 32, axv.this.m - 64, 36);
      }

      @Override
      protected int b() {
         return axv.this.s.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         axv.this.r = snowman;
         boolean snowman = axv.this.r >= 0 && axv.this.r < this.b();
         axv.this.z.l = snowman;
         axv.this.y.l = snowman;
         axv.this.A.l = snowman;
         axv.this.B.l = snowman;
         if (snowman && snowman) {
            axv.this.i(snowman);
         }
      }

      @Override
      protected boolean a(int var1) {
         return snowman == axv.this.r;
      }

      @Override
      protected int k() {
         return axv.this.s.size() * 36;
      }

      @Override
      protected void a() {
         axv.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         ats snowman = axv.this.s.get(snowman);
         String snowmanx = snowman.b();
         if (StringUtils.isEmpty(snowmanx)) {
            snowmanx = axv.this.u + " " + (snowman + 1);
         }

         String snowmanxx = snowman.a();
         snowmanxx = snowmanxx + " (" + axv.this.h.format(new Date(snowman.e()));
         snowmanxx = snowmanxx + ")";
         String snowmanxxx = "";
         if (snowman.d()) {
            snowmanxxx = axv.this.v + " " + snowmanxxx;
         } else {
            snowmanxxx = axv.this.w[snowman.f().a()];
            if (snowman.g()) {
               snowmanxxx = a.e + bnq.a("gameMode.hardcore") + a.v;
            }

            if (snowman.h()) {
               snowmanxxx = snowmanxxx + ", " + bnq.a("selectWorld.cheats");
            }
         }

         axv.this.c(axv.this.q, snowmanx, snowman + 2, snowman + 1, 16777215);
         axv.this.c(axv.this.q, snowmanxx, snowman + 2, snowman + 12, 8421504);
         axv.this.c(axv.this.q, snowmanxxx, snowman + 2, snowman + 12 + 10, 8421504);
      }
   }
}
