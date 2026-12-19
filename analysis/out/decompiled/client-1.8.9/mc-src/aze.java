import org.lwjgl.input.Keyboard;

public class aze extends axu {
   private aln a;
   private int f;
   private int g;
   private avs h;

   public aze(aln var1) {
      this.a = ☃;
   }

   @Override
   public void b() {
      this.n.clear();
      Keyboard.enableRepeatEvents(true);
      this.n.add(this.h = new avs(0, this.l / 2 - 100, this.m / 4 + 120, bnq.a("gui.done")));
      this.a.a(false);
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
      bcy ☃ = this.j.u();
      if (☃ != null) {
         ☃.a(new ix(this.a.v(), this.a.a));
      }

      this.a.a(true);
   }

   @Override
   public void e() {
      this.f++;
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 0) {
            this.a.p_();
            this.j.a(null);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (☃ == 200) {
         this.g = this.g - 1 & 3;
      }

      if (☃ == 208 || ☃ == 28 || ☃ == 156) {
         this.g = this.g + 1 & 3;
      }

      String ☃ = this.a.a[this.g].c();
      if (☃ == 14 && ☃.length() > 0) {
         ☃ = ☃.substring(0, ☃.length() - 1);
      }

      if (f.a(☃) && this.q.a(☃ + ☃) <= 90) {
         ☃ = ☃ + ☃;
      }

      this.a.a[this.g] = new fa(☃);
      if (☃ == 1) {
         this.a(this.h);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("sign.edit"), this.l / 2, 40, 16777215);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.E();
      bfl.b((float)(this.l / 2), 0.0F, 50.0F);
      float ☃ = 93.75F;
      bfl.a(-☃, -☃, -☃);
      bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
      afh ☃x = this.a.w();
      if (☃x == afi.an) {
         float ☃xx = this.a.u() * 360 / 16.0F;
         bfl.b(☃xx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -1.0625F, 0.0F);
      } else {
         int ☃xx = this.a.u();
         float ☃xxx = 0.0F;
         if (☃xx == 2) {
            ☃xxx = 180.0F;
         }

         if (☃xx == 4) {
            ☃xxx = 90.0F;
         }

         if (☃xx == 5) {
            ☃xxx = -90.0F;
         }

         bfl.b(☃xxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -1.0625F, 0.0F);
      }

      if (this.f / 6 % 2 == 0) {
         this.a.f = this.g;
      }

      bhc.a.a(this.a, -0.5, -0.75, -0.5, 0.0F);
      this.a.f = -1;
      bfl.F();
      super.a(☃, ☃, ☃);
   }
}
