public class avs extends avp {
   protected static final jy a = new jy("textures/gui/widgets.png");
   protected int f = 200;
   protected int g = 20;
   public int h;
   public int i;
   public String j;
   public int k;
   public boolean l = true;
   public boolean m = true;
   protected boolean n;

   public avs(int var1, int var2, int var3, String var4) {
      this(☃, ☃, ☃, 200, 20, ☃);
   }

   public avs(int var1, int var2, int var3, int var4, int var5, String var6) {
      this.k = ☃;
      this.h = ☃;
      this.i = ☃;
      this.f = ☃;
      this.g = ☃;
      this.j = ☃;
   }

   protected int a(boolean var1) {
      int ☃ = 1;
      if (!this.l) {
         ☃ = 0;
      } else if (☃) {
         ☃ = 2;
      }

      return ☃;
   }

   public void a(ave var1, int var2, int var3) {
      if (this.m) {
         avn ☃ = ☃.k;
         ☃.P().a(a);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.n = ☃ >= this.h && ☃ >= this.i && ☃ < this.h + this.f && ☃ < this.i + this.g;
         int ☃x = this.a(this.n);
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.b(770, 771);
         this.b(this.h, this.i, 0, 46 + ☃x * 20, this.f / 2, this.g);
         this.b(this.h + this.f / 2, this.i, 200 - this.f / 2, 46 + ☃x * 20, this.f / 2, this.g);
         this.b(☃, ☃, ☃);
         int ☃xx = 14737632;
         if (!this.l) {
            ☃xx = 10526880;
         } else if (this.n) {
            ☃xx = 16777120;
         }

         this.a(☃, this.j, this.h + this.f / 2, this.i + (this.g - 8) / 2, ☃xx);
      }
   }

   protected void b(ave var1, int var2, int var3) {
   }

   public void a(int var1, int var2) {
   }

   public boolean c(ave var1, int var2, int var3) {
      return this.l && this.m && ☃ >= this.h && ☃ >= this.i && ☃ < this.h + this.f && ☃ < this.i + this.g;
   }

   public boolean a() {
      return this.n;
   }

   public void b(int var1, int var2) {
   }

   public void a(bpz var1) {
      ☃.a(bpf.a(new jy("gui.button.press"), 1.0F));
   }

   public int b() {
      return this.f;
   }

   public void a(int var1) {
      this.f = ☃;
   }
}
