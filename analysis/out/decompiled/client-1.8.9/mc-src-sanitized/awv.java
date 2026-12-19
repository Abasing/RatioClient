import com.google.common.collect.Lists;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class awv extends axu {
   private static final Logger f = LogManager.getLogger();
   private String g = "";
   private int h = -1;
   private boolean i;
   private boolean r;
   private int s;
   private List<String> t = Lists.newArrayList();
   protected avw a;
   private String u = "";

   public awv() {
   }

   public awv(String var1) {
      this.u = snowman;
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.h = this.j.q.d().c().size();
      this.a = new avw(0, this.q, 4, this.m - 12, this.l - 4, 12);
      this.a.f(100);
      this.a.a(false);
      this.a.b(true);
      this.a.a(this.u);
      this.a.d(false);
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
      this.j.q.d().d();
   }

   @Override
   public void e() {
      this.a.a();
   }

   @Override
   protected void a(char var1, int var2) {
      this.r = false;
      if (snowman == 15) {
         this.a();
      } else {
         this.i = false;
      }

      if (snowman == 1) {
         this.j.a(null);
      } else if (snowman == 28 || snowman == 156) {
         String snowman = this.a.b().trim();
         if (snowman.length() > 0) {
            this.f(snowman);
         }

         this.j.a(null);
      } else if (snowman == 200) {
         this.b(-1);
      } else if (snowman == 208) {
         this.b(1);
      } else if (snowman == 201) {
         this.j.q.d().b(this.j.q.d().i() - 1);
      } else if (snowman == 209) {
         this.j.q.d().b(-this.j.q.d().i() + 1);
      } else {
         this.a.a(snowman, snowman);
      }
   }

   @Override
   public void k() {
      super.k();
      int snowman = Mouse.getEventDWheel();
      if (snowman != 0) {
         if (snowman > 1) {
            snowman = 1;
         }

         if (snowman < -1) {
            snowman = -1;
         }

         if (!r()) {
            snowman *= 7;
         }

         this.j.q.d().b(snowman);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (snowman == 0) {
         eu snowman = this.j.q.d().a(Mouse.getX(), Mouse.getY());
         if (this.a(snowman)) {
            return;
         }
      }

      this.a.a(snowman, snowman, snowman);
      super.a(snowman, snowman, snowman);
   }

   @Override
   protected void a(String var1, boolean var2) {
      if (snowman) {
         this.a.a(snowman);
      } else {
         this.a.b(snowman);
      }
   }

   public void a() {
      if (this.i) {
         this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
         if (this.s >= this.t.size()) {
            this.s = 0;
         }
      } else {
         int snowman = this.a.a(-1, this.a.i(), false);
         this.t.clear();
         this.s = 0;
         String snowmanx = this.a.b().substring(snowman).toLowerCase();
         String snowmanxx = this.a.b().substring(0, this.a.i());
         this.a(snowmanxx, snowmanx);
         if (this.t.isEmpty()) {
            return;
         }

         this.i = true;
         this.a.b(snowman - this.a.i());
      }

      if (this.t.size() > 1) {
         StringBuilder snowman = new StringBuilder();

         for (String snowmanx : this.t) {
            if (snowman.length() > 0) {
               snowman.append(", ");
            }

            snowman.append(snowmanx);
         }

         this.j.q.d().a(new fa(snowman.toString()), 1);
      }

      this.a.b(this.t.get(this.s++));
   }

   private void a(String var1, String var2) {
      if (snowman.length() >= 1) {
         cj snowman = null;
         if (this.j.s != null && this.j.s.a == auh.a.b) {
            snowman = this.j.s.a();
         }

         this.j.h.a.a(new id(snowman, snowman));
         this.r = true;
      }
   }

   public void b(int var1) {
      int snowman = this.h + snowman;
      int snowmanx = this.j.q.d().c().size();
      snowman = ns.a(snowman, 0, snowmanx);
      if (snowman != this.h) {
         if (snowman == snowmanx) {
            this.h = snowmanx;
            this.a.a(this.g);
         } else {
            if (this.h == snowmanx) {
               this.g = this.a.b();
            }

            this.a.a(this.j.q.d().c().get(snowman));
            this.h = snowman;
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      a(2, this.m - 14, this.l - 2, this.m - 2, Integer.MIN_VALUE);
      this.a.g();
      eu snowman = this.j.q.d().a(Mouse.getX(), Mouse.getY());
      if (snowman != null && snowman.b().i() != null) {
         this.a(snowman, snowman, snowman);
      }

      super.a(snowman, snowman, snowman);
   }

   public void a(String[] var1) {
      if (this.r) {
         this.i = false;
         this.t.clear();

         for (String snowman : snowman) {
            if (snowman.length() > 0) {
               this.t.add(snowman);
            }
         }

         String snowmanx = this.a.b().substring(this.a.a(-1, this.a.i(), false));
         String snowmanxx = StringUtils.getCommonPrefix(snowman);
         if (snowmanxx.length() > 0 && !snowmanx.equalsIgnoreCase(snowmanxx)) {
            this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
            this.a.b(snowmanxx);
         } else if (this.t.size() > 0) {
            this.i = true;
            this.a();
         }
      }
   }

   @Override
   public boolean d() {
      return false;
   }
}
