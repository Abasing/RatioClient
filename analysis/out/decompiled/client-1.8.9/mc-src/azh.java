import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class azh extends axu implements awx {
   private static final Logger a = LogManager.getLogger();
   private final bdg f = new bdg();
   private axu g;
   private azl h;
   private bdf i;
   private avs r;
   private avs s;
   private avs t;
   private boolean u;
   private boolean v;
   private boolean w;
   private boolean x;
   private String y;
   private bde z;
   private bpq.c A;
   private bpq.b B;
   private boolean C;

   public azh(axu var1) {
      this.g = ☃;
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.n.clear();
      if (!this.C) {
         this.C = true;
         this.i = new bdf(this.j);
         this.i.a();
         this.A = new bpq.c();

         try {
            this.B = new bpq.b(this.A);
            this.B.start();
         } catch (Exception var2) {
            a.warn("Unable to start LAN server detection: " + var2.getMessage());
         }

         this.h = new azl(this, this.j, this.l, this.m, 32, this.m - 64, 36);
         this.h.a(this.i);
      } else {
         this.h.a(this.l, this.m, 32, this.m - 64);
      }

      this.a();
   }

   @Override
   public void k() {
      super.k();
      this.h.p();
   }

   public void a() {
      this.n.add(this.r = new avs(7, this.l / 2 - 154, this.m - 28, 70, 20, bnq.a("selectServer.edit")));
      this.n.add(this.t = new avs(2, this.l / 2 - 74, this.m - 28, 70, 20, bnq.a("selectServer.delete")));
      this.n.add(this.s = new avs(1, this.l / 2 - 154, this.m - 52, 100, 20, bnq.a("selectServer.select")));
      this.n.add(new avs(4, this.l / 2 - 50, this.m - 52, 100, 20, bnq.a("selectServer.direct")));
      this.n.add(new avs(3, this.l / 2 + 4 + 50, this.m - 52, 100, 20, bnq.a("selectServer.add")));
      this.n.add(new avs(8, this.l / 2 + 4, this.m - 28, 70, 20, bnq.a("selectServer.refresh")));
      this.n.add(new avs(0, this.l / 2 + 4 + 76, this.m - 28, 75, 20, bnq.a("gui.cancel")));
      this.b(this.h.e());
   }

   @Override
   public void e() {
      super.e();
      if (this.A.a()) {
         List<bpq.a> ☃ = this.A.c();
         this.A.b();
         this.h.a(☃);
      }

      this.f.a();
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
      if (this.B != null) {
         this.B.interrupt();
         this.B = null;
      }

      this.f.b();
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         awd.a ☃ = this.h.e() < 0 ? null : this.h.b(this.h.e());
         if (☃.k == 2 && ☃ instanceof azk) {
            String ☃x = ((azk)☃).a().a;
            if (☃x != null) {
               this.u = true;
               String ☃xx = bnq.a("selectServer.deleteQuestion");
               String ☃xxx = "'" + ☃x + "' " + bnq.a("selectServer.deleteWarning");
               String ☃xxxx = bnq.a("selectServer.deleteButton");
               String ☃xxxxx = bnq.a("gui.cancel");
               awy ☃xxxxxx = new awy(this, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, this.h.e());
               this.j.a(☃xxxxxx);
            }
         } else if (☃.k == 1) {
            this.f();
         } else if (☃.k == 4) {
            this.x = true;
            this.j.a(new axg(this, this.z = new bde(bnq.a("selectServer.defaultName"), "", false)));
         } else if (☃.k == 3) {
            this.v = true;
            this.j.a(new axi(this, this.z = new bde(bnq.a("selectServer.defaultName"), "", false)));
         } else if (☃.k == 7 && ☃ instanceof azk) {
            this.w = true;
            bde ☃x = ((azk)☃).a();
            this.z = new bde(☃x.a, ☃x.b, false);
            this.z.a(☃x);
            this.j.a(new axi(this, this.z));
         } else if (☃.k == 0) {
            this.j.a(this.g);
         } else if (☃.k == 8) {
            this.i();
         }
      }
   }

   private void i() {
      this.j.a(new azh(this.g));
   }

   @Override
   public void a(boolean var1, int var2) {
      awd.a ☃ = this.h.e() < 0 ? null : this.h.b(this.h.e());
      if (this.u) {
         this.u = false;
         if (☃ && ☃ instanceof azk) {
            this.i.b(this.h.e());
            this.i.b();
            this.h.c(-1);
            this.h.a(this.i);
         }

         this.j.a(this);
      } else if (this.x) {
         this.x = false;
         if (☃) {
            this.a(this.z);
         } else {
            this.j.a(this);
         }
      } else if (this.v) {
         this.v = false;
         if (☃) {
            this.i.a(this.z);
            this.i.b();
            this.h.c(-1);
            this.h.a(this.i);
         }

         this.j.a(this);
      } else if (this.w) {
         this.w = false;
         if (☃ && ☃ instanceof azk) {
            bde ☃x = ((azk)☃).a();
            ☃x.a = this.z.a;
            ☃x.b = this.z.b;
            ☃x.a(this.z);
            this.i.b();
            this.h.a(this.i);
         }

         this.j.a(this);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      int ☃ = this.h.e();
      awd.a ☃x = ☃ < 0 ? null : this.h.b(☃);
      if (☃ == 63) {
         this.i();
      } else {
         if (☃ >= 0) {
            if (☃ == 200) {
               if (r()) {
                  if (☃ > 0 && ☃x instanceof azk) {
                     this.i.a(☃, ☃ - 1);
                     this.b(this.h.e() - 1);
                     this.h.h(-this.h.r());
                     this.h.a(this.i);
                  }
               } else if (☃ > 0) {
                  this.b(this.h.e() - 1);
                  this.h.h(-this.h.r());
                  if (this.h.b(this.h.e()) instanceof azi) {
                     if (this.h.e() > 0) {
                        this.b(this.h.b() - 1);
                        this.h.h(-this.h.r());
                     } else {
                        this.b(-1);
                     }
                  }
               } else {
                  this.b(-1);
               }
            } else if (☃ == 208) {
               if (r()) {
                  if (☃ < this.i.c() - 1) {
                     this.i.a(☃, ☃ + 1);
                     this.b(☃ + 1);
                     this.h.h(this.h.r());
                     this.h.a(this.i);
                  }
               } else if (☃ < this.h.b()) {
                  this.b(this.h.e() + 1);
                  this.h.h(this.h.r());
                  if (this.h.b(this.h.e()) instanceof azi) {
                     if (this.h.e() < this.h.b() - 1) {
                        this.b(this.h.b() + 1);
                        this.h.h(this.h.r());
                     } else {
                        this.b(-1);
                     }
                  }
               } else {
                  this.b(-1);
               }
            } else if (☃ != 28 && ☃ != 156) {
               super.a(☃, ☃);
            } else {
               this.a(this.n.get(2));
            }
         } else {
            super.a(☃, ☃);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.y = null;
      this.c();
      this.h.a(☃, ☃, ☃);
      this.a(this.q, bnq.a("multiplayer.title"), this.l / 2, 20, 16777215);
      super.a(☃, ☃, ☃);
      if (this.y != null) {
         this.a(Lists.newArrayList(Splitter.on("\n").split(this.y)), ☃, ☃);
      }
   }

   public void f() {
      awd.a ☃ = this.h.e() < 0 ? null : this.h.b(this.h.e());
      if (☃ instanceof azk) {
         this.a(((azk)☃).a());
      } else if (☃ instanceof azj) {
         bpq.a ☃x = ((azj)☃).a();
         this.a(new bde(☃x.a(), ☃x.b(), true));
      }
   }

   private void a(bde var1) {
      this.j.a(new awz(this, this.j, ☃));
   }

   public void b(int var1) {
      this.h.c(☃);
      awd.a ☃ = ☃ < 0 ? null : this.h.b(☃);
      this.s.l = false;
      this.r.l = false;
      this.t.l = false;
      if (☃ != null && !(☃ instanceof azi)) {
         this.s.l = true;
         if (☃ instanceof azk) {
            this.r.l = true;
            this.t.l = true;
         }
      }
   }

   public bdg g() {
      return this.f;
   }

   public void a(String var1) {
      this.y = ☃;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      this.h.b(☃, ☃, ☃);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(☃, ☃, ☃);
      this.h.c(☃, ☃, ☃);
   }

   public bdf h() {
      return this.i;
   }

   public boolean a(azk var1, int var2) {
      return ☃ > 0;
   }

   public boolean b(azk var1, int var2) {
      return ☃ < this.i.c() - 1;
   }

   public void a(azk var1, int var2, boolean var3) {
      int ☃ = ☃ ? 0 : ☃ - 1;
      this.i.a(☃, ☃);
      if (this.h.e() == ☃) {
         this.b(☃);
      }

      this.h.a(this.i);
   }

   public void b(azk var1, int var2, boolean var3) {
      int ☃ = ☃ ? this.i.c() - 1 : ☃ + 1;
      this.i.a(☃, ☃);
      if (this.h.e() == ☃) {
         this.b(☃);
      }

      this.h.a(this.i);
   }
}
