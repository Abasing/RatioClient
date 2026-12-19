import io.netty.buffer.Unpooled;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azd extends ayl {
   private static final Logger u = LogManager.getLogger();
   private static final jy v = new jy("textures/gui/container/villager.png");
   private acy w;
   private azd.a x;
   private azd.a y;
   private int z;
   private eu A;

   public azd(wm var1, acy var2, adm var3) {
      super(new yb(snowman, snowman, snowman));
      this.w = snowman;
      this.A = snowman.f_();
   }

   @Override
   public void b() {
      super.b();
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.n.add(this.x = new azd.a(1, snowman + 120 + 27, snowmanx + 24 - 1, true));
      this.n.add(this.y = new azd.a(2, snowman + 36 - 19, snowmanx + 24 - 1, false));
      this.x.l = false;
      this.y.l = false;
   }

   @Override
   protected void b(int var1, int var2) {
      String snowman = this.A.c();
      this.q.a(snowman, this.f / 2 - this.q.a(snowman) / 2, 6, 4210752);
      this.q.a(bnq.a("container.inventory"), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   public void e() {
      super.e();
      ada snowman = this.w.b_(this.j.h);
      if (snowman != null) {
         this.x.l = this.z < snowman.size() - 1;
         this.y.l = this.z > 0;
      }
   }

   @Override
   protected void a(avs var1) {
      boolean snowman = false;
      if (snowman == this.x) {
         this.z++;
         ada snowmanx = this.w.b_(this.j.h);
         if (snowmanx != null && this.z >= snowmanx.size()) {
            this.z = snowmanx.size() - 1;
         }

         snowman = true;
      } else if (snowman == this.y) {
         this.z--;
         if (this.z < 0) {
            this.z = 0;
         }

         snowman = true;
      }

      if (snowman) {
         ((yb)this.h).d(this.z);
         em snowmanx = new em(Unpooled.buffer());
         snowmanx.writeInt(this.z);
         this.j.u().a(new im("MC|TrSel", snowmanx));
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(v);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      ada snowmanxx = this.w.b_(this.j.h);
      if (snowmanxx != null && !snowmanxx.isEmpty()) {
         int snowmanxxx = this.z;
         if (snowmanxxx < 0 || snowmanxxx >= snowmanxx.size()) {
            return;
         }

         acz snowmanxxxx = snowmanxx.get(snowmanxxx);
         if (snowmanxxxx.h()) {
            this.j.P().a(v);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.f();
            this.b(this.i + 83, this.r + 21, 212, 0, 28, 21);
            this.b(this.i + 83, this.r + 51, 212, 0, 28, 21);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(snowman, snowman, snowman);
      ada snowman = this.w.b_(this.j.h);
      if (snowman != null && !snowman.isEmpty()) {
         int snowmanx = (this.l - this.f) / 2;
         int snowmanxx = (this.m - this.g) / 2;
         int snowmanxxx = this.z;
         acz snowmanxxxx = snowman.get(snowmanxxx);
         zx snowmanxxxxx = snowmanxxxx.a();
         zx snowmanxxxxxx = snowmanxxxx.b();
         zx snowmanxxxxxxx = snowmanxxxx.d();
         bfl.E();
         avc.c();
         bfl.f();
         bfl.B();
         bfl.g();
         bfl.e();
         this.k.a = 100.0F;
         this.k.b(snowmanxxxxx, snowmanx + 36, snowmanxx + 24);
         this.k.a(this.q, snowmanxxxxx, snowmanx + 36, snowmanxx + 24);
         if (snowmanxxxxxx != null) {
            this.k.b(snowmanxxxxxx, snowmanx + 62, snowmanxx + 24);
            this.k.a(this.q, snowmanxxxxxx, snowmanx + 62, snowmanxx + 24);
         }

         this.k.b(snowmanxxxxxxx, snowmanx + 120, snowmanxx + 24);
         this.k.a(this.q, snowmanxxxxxxx, snowmanx + 120, snowmanxx + 24);
         this.k.a = 0.0F;
         bfl.f();
         if (this.c(36, 24, 16, 16, snowman, snowman) && snowmanxxxxx != null) {
            this.a(snowmanxxxxx, snowman, snowman);
         } else if (snowmanxxxxxx != null && this.c(62, 24, 16, 16, snowman, snowman) && snowmanxxxxxx != null) {
            this.a(snowmanxxxxxx, snowman, snowman);
         } else if (snowmanxxxxxxx != null && this.c(120, 24, 16, 16, snowman, snowman) && snowmanxxxxxxx != null) {
            this.a(snowmanxxxxxxx, snowman, snowman);
         } else if (snowmanxxxx.h() && (this.c(83, 21, 28, 21, snowman, snowman) || this.c(83, 51, 28, 21, snowman, snowman))) {
            this.a(bnq.a("merchant.deprecated"), snowman, snowman);
         }

         bfl.F();
         bfl.e();
         bfl.j();
         avc.b();
      }
   }

   public acy a() {
      return this.w;
   }

   static class a extends avs {
      private final boolean o;

      public a(int var1, int var2, int var3, boolean var4) {
         super(snowman, snowman, snowman, 12, 19, "");
         this.o = snowman;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            snowman.P().a(azd.v);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            boolean snowman = snowman >= this.h && snowman >= this.i && snowman < this.h + this.f && snowman < this.i + this.g;
            int snowmanx = 0;
            int snowmanxx = 176;
            if (!this.l) {
               snowmanxx += this.f * 2;
            } else if (snowman) {
               snowmanxx += this.f;
            }

            if (!this.o) {
               snowmanx += this.g;
            }

            this.b(this.h, this.i, snowmanxx, snowmanx, this.f, this.g);
         }
      }
   }
}
