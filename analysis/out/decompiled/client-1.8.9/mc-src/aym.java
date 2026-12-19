import io.netty.buffer.Unpooled;
import java.util.List;
import org.lwjgl.input.Keyboard;

public class aym extends ayl implements xn {
   private static final jy u = new jy("textures/gui/container/anvil.png");
   private xk v;
   private avw w;
   private wm x;

   public aym(wm var1, adm var2) {
      super(new xk(☃, ☃, ave.A().h));
      this.x = ☃;
      this.v = (xk)this.h;
   }

   @Override
   public void b() {
      super.b();
      Keyboard.enableRepeatEvents(true);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.w = new avw(0, this.q, ☃ + 62, ☃x + 24, 103, 12);
      this.w.g(-1);
      this.w.h(-1);
      this.w.a(false);
      this.w.f(30);
      this.h.b(this);
      this.h.a(this);
   }

   @Override
   public void m() {
      super.m();
      Keyboard.enableRepeatEvents(false);
      this.h.b(this);
   }

   @Override
   protected void b(int var1, int var2) {
      bfl.f();
      bfl.k();
      this.q.a(bnq.a("container.repair"), 60, 6, 4210752);
      if (this.v.a > 0) {
         int ☃ = 8453920;
         boolean ☃x = true;
         String ☃xx = bnq.a("container.repair.cost", this.v.a);
         if (this.v.a >= 40 && !this.j.h.bA.d) {
            ☃xx = bnq.a("container.repair.expensive");
            ☃ = 16736352;
         } else if (!this.v.a(2).e()) {
            ☃x = false;
         } else if (!this.v.a(2).a(this.x.d)) {
            ☃ = 16736352;
         }

         if (☃x) {
            int ☃xxx = 0xFF000000 | (☃ & 16579836) >> 2 | ☃ & 0xFF000000;
            int ☃xxxx = this.f - 8 - this.q.a(☃xx);
            int ☃xxxxx = 67;
            if (this.q.a()) {
               a(☃xxxx - 3, ☃xxxxx - 2, this.f - 7, ☃xxxxx + 10, -16777216);
               a(☃xxxx - 2, ☃xxxxx - 1, this.f - 8, ☃xxxxx + 9, -12895429);
            } else {
               this.q.a(☃xx, ☃xxxx, ☃xxxxx + 1, ☃xxx);
               this.q.a(☃xx, ☃xxxx + 1, ☃xxxxx, ☃xxx);
               this.q.a(☃xx, ☃xxxx + 1, ☃xxxxx + 1, ☃xxx);
            }

            this.q.a(☃xx, ☃xxxx, ☃xxxxx, ☃);
         }
      }

      bfl.e();
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.w.a(☃, ☃)) {
         this.a();
      } else {
         super.a(☃, ☃);
      }
   }

   private void a() {
      String ☃ = this.w.b();
      yg ☃x = this.v.a(0);
      if (☃x != null && ☃x.e() && !☃x.d().s() && ☃.equals(☃x.d().q())) {
         ☃ = "";
      }

      this.v.a(☃);
      this.j.h.a.a(new im("MC|ItemName", new em(Unpooled.buffer()).a(☃)));
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      this.w.a(☃, ☃, ☃);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(☃, ☃, ☃);
      bfl.f();
      bfl.k();
      this.w.g();
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      this.b(☃ + 59, ☃x + 20, 0, this.g + (this.v.a(0).e() ? 0 : 16), 110, 16);
      if ((this.v.a(0).e() || this.v.a(1).e()) && !this.v.a(2).e()) {
         this.b(☃ + 99, ☃x + 45, this.f, 0, 28, 21);
      }
   }

   @Override
   public void a(xi var1, List<zx> var2) {
      this.a(☃, 0, ☃.a(0).d());
   }

   @Override
   public void a(xi var1, int var2, zx var3) {
      if (☃ == 0) {
         this.w.a(☃ == null ? "" : ☃.q());
         this.w.c(☃ != null);
         if (☃ != null) {
            this.a();
         }
      }
   }

   @Override
   public void a(xi var1, int var2, int var3) {
   }

   @Override
   public void a(xi var1, og var2) {
   }
}
