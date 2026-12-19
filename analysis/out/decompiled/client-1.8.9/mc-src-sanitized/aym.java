import io.netty.buffer.Unpooled;
import java.util.List;
import org.lwjgl.input.Keyboard;

public class aym extends ayl implements xn {
   private static final jy u = new jy("textures/gui/container/anvil.png");
   private xk v;
   private avw w;
   private wm x;

   public aym(wm var1, adm var2) {
      super(new xk(snowman, snowman, ave.A().h));
      this.x = snowman;
      this.v = (xk)this.h;
   }

   @Override
   public void b() {
      super.b();
      Keyboard.enableRepeatEvents(true);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.w = new avw(0, this.q, snowman + 62, snowmanx + 24, 103, 12);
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
         int snowman = 8453920;
         boolean snowmanx = true;
         String snowmanxx = bnq.a("container.repair.cost", this.v.a);
         if (this.v.a >= 40 && !this.j.h.bA.d) {
            snowmanxx = bnq.a("container.repair.expensive");
            snowman = 16736352;
         } else if (!this.v.a(2).e()) {
            snowmanx = false;
         } else if (!this.v.a(2).a(this.x.d)) {
            snowman = 16736352;
         }

         if (snowmanx) {
            int snowmanxxx = 0xFF000000 | (snowman & 16579836) >> 2 | snowman & 0xFF000000;
            int snowmanxxxx = this.f - 8 - this.q.a(snowmanxx);
            int snowmanxxxxx = 67;
            if (this.q.a()) {
               a(snowmanxxxx - 3, snowmanxxxxx - 2, this.f - 7, snowmanxxxxx + 10, -16777216);
               a(snowmanxxxx - 2, snowmanxxxxx - 1, this.f - 8, snowmanxxxxx + 9, -12895429);
            } else {
               this.q.a(snowmanxx, snowmanxxxx, snowmanxxxxx + 1, snowmanxxx);
               this.q.a(snowmanxx, snowmanxxxx + 1, snowmanxxxxx, snowmanxxx);
               this.q.a(snowmanxx, snowmanxxxx + 1, snowmanxxxxx + 1, snowmanxxx);
            }

            this.q.a(snowmanxx, snowmanxxxx, snowmanxxxxx, snowman);
         }
      }

      bfl.e();
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.w.a(snowman, snowman)) {
         this.a();
      } else {
         super.a(snowman, snowman);
      }
   }

   private void a() {
      String snowman = this.w.b();
      yg snowmanx = this.v.a(0);
      if (snowmanx != null && snowmanx.e() && !snowmanx.d().s() && snowman.equals(snowmanx.d().q())) {
         snowman = "";
      }

      this.v.a(snowman);
      this.j.h.a.a(new im("MC|ItemName", new em(Unpooled.buffer()).a(snowman)));
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      this.w.a(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(snowman, snowman, snowman);
      bfl.f();
      bfl.k();
      this.w.g();
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      this.b(snowman + 59, snowmanx + 20, 0, this.g + (this.v.a(0).e() ? 0 : 16), 110, 16);
      if ((this.v.a(0).e() || this.v.a(1).e()) && !this.v.a(2).e()) {
         this.b(snowman + 99, snowmanx + 45, this.f, 0, 28, 21);
      }
   }

   @Override
   public void a(xi var1, List<zx> var2) {
      this.a(snowman, 0, snowman.a(0).d());
   }

   @Override
   public void a(xi var1, int var2, zx var3) {
      if (snowman == 0) {
         this.w.a(snowman == null ? "" : snowman.q());
         this.w.c(snowman != null);
         if (snowman != null) {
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
