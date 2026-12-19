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
      super(new yb(☃, ☃, ☃));
      this.w = ☃;
      this.A = ☃.f_();
   }

   @Override
   public void b() {
      super.b();
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.n.add(this.x = new azd.a(1, ☃ + 120 + 27, ☃x + 24 - 1, true));
      this.n.add(this.y = new azd.a(2, ☃ + 36 - 19, ☃x + 24 - 1, false));
      this.x.l = false;
      this.y.l = false;
   }

   @Override
   protected void b(int var1, int var2) {
      String ☃ = this.A.c();
      this.q.a(☃, this.f / 2 - this.q.a(☃) / 2, 6, 4210752);
      this.q.a(bnq.a("container.inventory"), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   public void e() {
      super.e();
      ada ☃ = this.w.b_(this.j.h);
      if (☃ != null) {
         this.x.l = this.z < ☃.size() - 1;
         this.y.l = this.z > 0;
      }
   }

   @Override
   protected void a(avs var1) {
      boolean ☃ = false;
      if (☃ == this.x) {
         this.z++;
         ada ☃x = this.w.b_(this.j.h);
         if (☃x != null && this.z >= ☃x.size()) {
            this.z = ☃x.size() - 1;
         }

         ☃ = true;
      } else if (☃ == this.y) {
         this.z--;
         if (this.z < 0) {
            this.z = 0;
         }

         ☃ = true;
      }

      if (☃) {
         ((yb)this.h).d(this.z);
         em ☃x = new em(Unpooled.buffer());
         ☃x.writeInt(this.z);
         this.j.u().a(new im("MC|TrSel", ☃x));
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(v);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      ada ☃xx = this.w.b_(this.j.h);
      if (☃xx != null && !☃xx.isEmpty()) {
         int ☃xxx = this.z;
         if (☃xxx < 0 || ☃xxx >= ☃xx.size()) {
            return;
         }

         acz ☃xxxx = ☃xx.get(☃xxx);
         if (☃xxxx.h()) {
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
      super.a(☃, ☃, ☃);
      ada ☃ = this.w.b_(this.j.h);
      if (☃ != null && !☃.isEmpty()) {
         int ☃x = (this.l - this.f) / 2;
         int ☃xx = (this.m - this.g) / 2;
         int ☃xxx = this.z;
         acz ☃xxxx = ☃.get(☃xxx);
         zx ☃xxxxx = ☃xxxx.a();
         zx ☃xxxxxx = ☃xxxx.b();
         zx ☃xxxxxxx = ☃xxxx.d();
         bfl.E();
         avc.c();
         bfl.f();
         bfl.B();
         bfl.g();
         bfl.e();
         this.k.a = 100.0F;
         this.k.b(☃xxxxx, ☃x + 36, ☃xx + 24);
         this.k.a(this.q, ☃xxxxx, ☃x + 36, ☃xx + 24);
         if (☃xxxxxx != null) {
            this.k.b(☃xxxxxx, ☃x + 62, ☃xx + 24);
            this.k.a(this.q, ☃xxxxxx, ☃x + 62, ☃xx + 24);
         }

         this.k.b(☃xxxxxxx, ☃x + 120, ☃xx + 24);
         this.k.a(this.q, ☃xxxxxxx, ☃x + 120, ☃xx + 24);
         this.k.a = 0.0F;
         bfl.f();
         if (this.c(36, 24, 16, 16, ☃, ☃) && ☃xxxxx != null) {
            this.a(☃xxxxx, ☃, ☃);
         } else if (☃xxxxxx != null && this.c(62, 24, 16, 16, ☃, ☃) && ☃xxxxxx != null) {
            this.a(☃xxxxxx, ☃, ☃);
         } else if (☃xxxxxxx != null && this.c(120, 24, 16, 16, ☃, ☃) && ☃xxxxxxx != null) {
            this.a(☃xxxxxxx, ☃, ☃);
         } else if (☃xxxx.h() && (this.c(83, 21, 28, 21, ☃, ☃) || this.c(83, 51, 28, 21, ☃, ☃))) {
            this.a(bnq.a("merchant.deprecated"), ☃, ☃);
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
         super(☃, ☃, ☃, 12, 19, "");
         this.o = ☃;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            ☃.P().a(azd.v);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            boolean ☃ = ☃ >= this.h && ☃ >= this.i && ☃ < this.h + this.f && ☃ < this.i + this.g;
            int ☃x = 0;
            int ☃xx = 176;
            if (!this.l) {
               ☃xx += this.f * 2;
            } else if (☃) {
               ☃xx += this.f;
            }

            if (!this.o) {
               ☃x += this.g;
            }

            this.b(this.h, this.i, ☃xx, ☃x, this.f, this.g);
         }
      }
   }
}
