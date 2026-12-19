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
      this.a = ☃;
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
      atr ☃ = this.j.f();
      this.s = ☃.b();
      Collections.sort(this.s);
      this.r = -1;
   }

   protected String b(int var1) {
      return this.s.get(☃).a();
   }

   protected String h(int var1) {
      String ☃ = this.s.get(☃).b();
      if (StringUtils.isEmpty(☃)) {
         ☃ = bnq.a("selectWorld.world") + " " + (☃ + 1);
      }

      return ☃;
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
      if (☃.l) {
         if (☃.k == 2) {
            String ☃ = this.h(this.r);
            if (☃ != null) {
               this.x = true;
               awy ☃x = a(this, ☃, this.r);
               this.j.a(☃x);
            }
         } else if (☃.k == 1) {
            this.i(this.r);
         } else if (☃.k == 3) {
            this.j.a(new axb(this));
         } else if (☃.k == 6) {
            this.j.a(new axt(this, this.b(this.r)));
         } else if (☃.k == 0) {
            this.j.a(this.a);
         } else if (☃.k == 7) {
            axb ☃ = new axb(this);
            atp ☃x = this.j.f().a(this.b(this.r), false);
            ato ☃xx = ☃x.d();
            ☃x.a();
            ☃.a(☃xx);
            this.j.a(☃);
         } else {
            this.t.a(☃);
         }
      }
   }

   public void i(int var1) {
      this.j.a(null);
      if (!this.i) {
         this.i = true;
         String ☃ = this.b(☃);
         if (☃ == null) {
            ☃ = "World" + ☃;
         }

         String ☃x = this.h(☃);
         if (☃x == null) {
            ☃x = "World" + ☃;
         }

         if (this.j.f().f(☃)) {
            this.j.a(☃, ☃x, null);
         }
      }
   }

   @Override
   public void a(boolean var1, int var2) {
      if (this.x) {
         this.x = false;
         if (☃) {
            atr ☃ = this.j.f();
            ☃.d();
            ☃.e(this.b(☃));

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
      this.t.a(☃, ☃, ☃);
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(☃, ☃, ☃);
   }

   public static awy a(awx var0, String var1, int var2) {
      String ☃ = bnq.a("selectWorld.deleteQuestion");
      String ☃x = "'" + ☃ + "' " + bnq.a("selectWorld.deleteWarning");
      String ☃xx = bnq.a("selectWorld.deleteButton");
      String ☃xxx = bnq.a("gui.cancel");
      return new awy(☃, ☃, ☃x, ☃xx, ☃xxx, ☃);
   }

   class a extends awi {
      public a(ave var2) {
         super(☃, axv.this.l, axv.this.m, 32, axv.this.m - 64, 36);
      }

      @Override
      protected int b() {
         return axv.this.s.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         axv.this.r = ☃;
         boolean ☃ = axv.this.r >= 0 && axv.this.r < this.b();
         axv.this.z.l = ☃;
         axv.this.y.l = ☃;
         axv.this.A.l = ☃;
         axv.this.B.l = ☃;
         if (☃ && ☃) {
            axv.this.i(☃);
         }
      }

      @Override
      protected boolean a(int var1) {
         return ☃ == axv.this.r;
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
         ats ☃ = axv.this.s.get(☃);
         String ☃x = ☃.b();
         if (StringUtils.isEmpty(☃x)) {
            ☃x = axv.this.u + " " + (☃ + 1);
         }

         String ☃xx = ☃.a();
         ☃xx = ☃xx + " (" + axv.this.h.format(new Date(☃.e()));
         ☃xx = ☃xx + ")";
         String ☃xxx = "";
         if (☃.d()) {
            ☃xxx = axv.this.v + " " + ☃xxx;
         } else {
            ☃xxx = axv.this.w[☃.f().a()];
            if (☃.g()) {
               ☃xxx = a.e + bnq.a("gameMode.hardcore") + a.v;
            }

            if (☃.h()) {
               ☃xxx = ☃xxx + ", " + bnq.a("selectWorld.cheats");
            }
         }

         axv.this.c(axv.this.q, ☃x, ☃ + 2, ☃ + 1, 16777215);
         axv.this.c(axv.this.q, ☃xx, ☃ + 2, ☃ + 12, 8421504);
         axv.this.c(axv.this.q, ☃xxx, ☃ + 2, ☃ + 12 + 10, 8421504);
      }
   }
}
