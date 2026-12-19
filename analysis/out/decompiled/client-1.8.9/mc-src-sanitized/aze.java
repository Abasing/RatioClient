import org.lwjgl.input.Keyboard;

public class aze extends axu {
   private aln a;
   private int f;
   private int g;
   private avs h;

   public aze(aln var1) {
      this.a = snowman;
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
      bcy snowman = this.j.u();
      if (snowman != null) {
         snowman.a(new ix(this.a.v(), this.a.a));
      }

      this.a.a(true);
   }

   @Override
   public void e() {
      this.f++;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 0) {
            this.a.p_();
            this.j.a(null);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (snowman == 200) {
         this.g = this.g - 1 & 3;
      }

      if (snowman == 208 || snowman == 28 || snowman == 156) {
         this.g = this.g + 1 & 3;
      }

      String snowman = this.a.a[this.g].c();
      if (snowman == 14 && snowman.length() > 0) {
         snowman = snowman.substring(0, snowman.length() - 1);
      }

      if (f.a(snowman) && this.q.a(snowman + snowman) <= 90) {
         snowman = snowman + snowman;
      }

      this.a.a[this.g] = new fa(snowman);
      if (snowman == 1) {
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
      float snowman = 93.75F;
      bfl.a(-snowman, -snowman, -snowman);
      bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
      afh snowmanx = this.a.w();
      if (snowmanx == afi.an) {
         float snowmanxx = this.a.u() * 360 / 16.0F;
         bfl.b(snowmanxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -1.0625F, 0.0F);
      } else {
         int snowmanxx = this.a.u();
         float snowmanxxx = 0.0F;
         if (snowmanxx == 2) {
            snowmanxxx = 180.0F;
         }

         if (snowmanxx == 4) {
            snowmanxxx = 90.0F;
         }

         if (snowmanxx == 5) {
            snowmanxxx = -90.0F;
         }

         bfl.b(snowmanxxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -1.0625F, 0.0F);
      }

      if (this.f / 6 % 2 == 0) {
         this.a.f = this.g;
      }

      bhc.a.a(this.a, -0.5, -0.75, -0.5, 0.0F);
      this.a.f = -1;
      bfl.F();
      super.a(snowman, snowman, snowman);
   }
}
