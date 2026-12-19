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
      this.g = snowman;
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
         List<bpq.a> snowman = this.A.c();
         this.A.b();
         this.h.a(snowman);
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
      if (snowman.l) {
         awd.a snowman = this.h.e() < 0 ? null : this.h.b(this.h.e());
         if (snowman.k == 2 && snowman instanceof azk) {
            String snowmanx = ((azk)snowman).a().a;
            if (snowmanx != null) {
               this.u = true;
               String snowmanxx = bnq.a("selectServer.deleteQuestion");
               String snowmanxxx = "'" + snowmanx + "' " + bnq.a("selectServer.deleteWarning");
               String snowmanxxxx = bnq.a("selectServer.deleteButton");
               String snowmanxxxxx = bnq.a("gui.cancel");
               awy snowmanxxxxxx = new awy(this, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, this.h.e());
               this.j.a(snowmanxxxxxx);
            }
         } else if (snowman.k == 1) {
            this.f();
         } else if (snowman.k == 4) {
            this.x = true;
            this.j.a(new axg(this, this.z = new bde(bnq.a("selectServer.defaultName"), "", false)));
         } else if (snowman.k == 3) {
            this.v = true;
            this.j.a(new axi(this, this.z = new bde(bnq.a("selectServer.defaultName"), "", false)));
         } else if (snowman.k == 7 && snowman instanceof azk) {
            this.w = true;
            bde snowmanx = ((azk)snowman).a();
            this.z = new bde(snowmanx.a, snowmanx.b, false);
            this.z.a(snowmanx);
            this.j.a(new axi(this, this.z));
         } else if (snowman.k == 0) {
            this.j.a(this.g);
         } else if (snowman.k == 8) {
            this.i();
         }
      }
   }

   private void i() {
      this.j.a(new azh(this.g));
   }

   @Override
   public void a(boolean var1, int var2) {
      awd.a snowman = this.h.e() < 0 ? null : this.h.b(this.h.e());
      if (this.u) {
         this.u = false;
         if (snowman && snowman instanceof azk) {
            this.i.b(this.h.e());
            this.i.b();
            this.h.c(-1);
            this.h.a(this.i);
         }

         this.j.a(this);
      } else if (this.x) {
         this.x = false;
         if (snowman) {
            this.a(this.z);
         } else {
            this.j.a(this);
         }
      } else if (this.v) {
         this.v = false;
         if (snowman) {
            this.i.a(this.z);
            this.i.b();
            this.h.c(-1);
            this.h.a(this.i);
         }

         this.j.a(this);
      } else if (this.w) {
         this.w = false;
         if (snowman && snowman instanceof azk) {
            bde snowmanx = ((azk)snowman).a();
            snowmanx.a = this.z.a;
            snowmanx.b = this.z.b;
            snowmanx.a(this.z);
            this.i.b();
            this.h.a(this.i);
         }

         this.j.a(this);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      int snowman = this.h.e();
      awd.a snowmanx = snowman < 0 ? null : this.h.b(snowman);
      if (snowman == 63) {
         this.i();
      } else {
         if (snowman >= 0) {
            if (snowman == 200) {
               if (r()) {
                  if (snowman > 0 && snowmanx instanceof azk) {
                     this.i.a(snowman, snowman - 1);
                     this.b(this.h.e() - 1);
                     this.h.h(-this.h.r());
                     this.h.a(this.i);
                  }
               } else if (snowman > 0) {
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
            } else if (snowman == 208) {
               if (r()) {
                  if (snowman < this.i.c() - 1) {
                     this.i.a(snowman, snowman + 1);
                     this.b(snowman + 1);
                     this.h.h(this.h.r());
                     this.h.a(this.i);
                  }
               } else if (snowman < this.h.b()) {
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
            } else if (snowman != 28 && snowman != 156) {
               super.a(snowman, snowman);
            } else {
               this.a(this.n.get(2));
            }
         } else {
            super.a(snowman, snowman);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.y = null;
      this.c();
      this.h.a(snowman, snowman, snowman);
      this.a(this.q, bnq.a("multiplayer.title"), this.l / 2, 20, 16777215);
      super.a(snowman, snowman, snowman);
      if (this.y != null) {
         this.a(Lists.newArrayList(Splitter.on("\n").split(this.y)), snowman, snowman);
      }
   }

   public void f() {
      awd.a snowman = this.h.e() < 0 ? null : this.h.b(this.h.e());
      if (snowman instanceof azk) {
         this.a(((azk)snowman).a());
      } else if (snowman instanceof azj) {
         bpq.a snowmanx = ((azj)snowman).a();
         this.a(new bde(snowmanx.a(), snowmanx.b(), true));
      }
   }

   private void a(bde var1) {
      this.j.a(new awz(this, this.j, snowman));
   }

   public void b(int var1) {
      this.h.c(snowman);
      awd.a snowman = snowman < 0 ? null : this.h.b(snowman);
      this.s.l = false;
      this.r.l = false;
      this.t.l = false;
      if (snowman != null && !(snowman instanceof azi)) {
         this.s.l = true;
         if (snowman instanceof azk) {
            this.r.l = true;
            this.t.l = true;
         }
      }
   }

   public bdg g() {
      return this.f;
   }

   public void a(String var1) {
      this.y = snowman;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      this.h.b(snowman, snowman, snowman);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(snowman, snowman, snowman);
      this.h.c(snowman, snowman, snowman);
   }

   public bdf h() {
      return this.i;
   }

   public boolean a(azk var1, int var2) {
      return snowman > 0;
   }

   public boolean b(azk var1, int var2) {
      return snowman < this.i.c() - 1;
   }

   public void a(azk var1, int var2, boolean var3) {
      int snowman = snowman ? 0 : snowman - 1;
      this.i.a(snowman, snowman);
      if (this.h.e() == snowman) {
         this.b(snowman);
      }

      this.h.a(this.i);
   }

   public void b(azk var1, int var2, boolean var3) {
      int snowman = snowman ? this.i.c() - 1 : snowman + 1;
      this.i.a(snowman, snowman);
      if (this.h.e() == snowman) {
         this.b(snowman);
      }

      this.h.a(this.i);
   }
}
