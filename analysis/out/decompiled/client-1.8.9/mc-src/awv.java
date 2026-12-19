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
      this.u = ☃;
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
      if (☃ == 15) {
         this.a();
      } else {
         this.i = false;
      }

      if (☃ == 1) {
         this.j.a(null);
      } else if (☃ == 28 || ☃ == 156) {
         String ☃ = this.a.b().trim();
         if (☃.length() > 0) {
            this.f(☃);
         }

         this.j.a(null);
      } else if (☃ == 200) {
         this.b(-1);
      } else if (☃ == 208) {
         this.b(1);
      } else if (☃ == 201) {
         this.j.q.d().b(this.j.q.d().i() - 1);
      } else if (☃ == 209) {
         this.j.q.d().b(-this.j.q.d().i() + 1);
      } else {
         this.a.a(☃, ☃);
      }
   }

   @Override
   public void k() {
      super.k();
      int ☃ = Mouse.getEventDWheel();
      if (☃ != 0) {
         if (☃ > 1) {
            ☃ = 1;
         }

         if (☃ < -1) {
            ☃ = -1;
         }

         if (!r()) {
            ☃ *= 7;
         }

         this.j.q.d().b(☃);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (☃ == 0) {
         eu ☃ = this.j.q.d().a(Mouse.getX(), Mouse.getY());
         if (this.a(☃)) {
            return;
         }
      }

      this.a.a(☃, ☃, ☃);
      super.a(☃, ☃, ☃);
   }

   @Override
   protected void a(String var1, boolean var2) {
      if (☃) {
         this.a.a(☃);
      } else {
         this.a.b(☃);
      }
   }

   public void a() {
      if (this.i) {
         this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
         if (this.s >= this.t.size()) {
            this.s = 0;
         }
      } else {
         int ☃ = this.a.a(-1, this.a.i(), false);
         this.t.clear();
         this.s = 0;
         String ☃x = this.a.b().substring(☃).toLowerCase();
         String ☃xx = this.a.b().substring(0, this.a.i());
         this.a(☃xx, ☃x);
         if (this.t.isEmpty()) {
            return;
         }

         this.i = true;
         this.a.b(☃ - this.a.i());
      }

      if (this.t.size() > 1) {
         StringBuilder ☃ = new StringBuilder();

         for (String ☃x : this.t) {
            if (☃.length() > 0) {
               ☃.append(", ");
            }

            ☃.append(☃x);
         }

         this.j.q.d().a(new fa(☃.toString()), 1);
      }

      this.a.b(this.t.get(this.s++));
   }

   private void a(String var1, String var2) {
      if (☃.length() >= 1) {
         cj ☃ = null;
         if (this.j.s != null && this.j.s.a == auh.a.b) {
            ☃ = this.j.s.a();
         }

         this.j.h.a.a(new id(☃, ☃));
         this.r = true;
      }
   }

   public void b(int var1) {
      int ☃ = this.h + ☃;
      int ☃x = this.j.q.d().c().size();
      ☃ = ns.a(☃, 0, ☃x);
      if (☃ != this.h) {
         if (☃ == ☃x) {
            this.h = ☃x;
            this.a.a(this.g);
         } else {
            if (this.h == ☃x) {
               this.g = this.a.b();
            }

            this.a.a(this.j.q.d().c().get(☃));
            this.h = ☃;
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      a(2, this.m - 14, this.l - 2, this.m - 2, Integer.MIN_VALUE);
      this.a.g();
      eu ☃ = this.j.q.d().a(Mouse.getX(), Mouse.getY());
      if (☃ != null && ☃.b().i() != null) {
         this.a(☃, ☃, ☃);
      }

      super.a(☃, ☃, ☃);
   }

   public void a(String[] var1) {
      if (this.r) {
         this.i = false;
         this.t.clear();

         for (String ☃ : ☃) {
            if (☃.length() > 0) {
               this.t.add(☃);
            }
         }

         String ☃x = this.a.b().substring(this.a.a(-1, this.a.i(), false));
         String ☃xx = StringUtils.getCommonPrefix(☃);
         if (☃xx.length() > 0 && !☃x.equalsIgnoreCase(☃xx)) {
            this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
            this.a.b(☃xx);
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
