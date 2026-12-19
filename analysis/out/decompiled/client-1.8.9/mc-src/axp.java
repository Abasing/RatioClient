import net.minecraft.realms.RealmsBridge;

public class axp extends axu {
   private int a;
   private int f;

   @Override
   public void b() {
      this.a = 0;
      this.n.clear();
      int ☃ = -16;
      int ☃x = 98;
      this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 120 + ☃, bnq.a("menu.returnToMenu")));
      if (!this.j.E()) {
         this.n.get(0).j = bnq.a("menu.disconnect");
      }

      this.n.add(new avs(4, this.l / 2 - 100, this.m / 4 + 24 + ☃, bnq.a("menu.returnToGame")));
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 96 + ☃, 98, 20, bnq.a("menu.options")));
      avs ☃xx;
      this.n.add(☃xx = new avs(7, this.l / 2 + 2, this.m / 4 + 96 + ☃, 98, 20, bnq.a("menu.shareToLan")));
      this.n.add(new avs(5, this.l / 2 - 100, this.m / 4 + 48 + ☃, 98, 20, bnq.a("gui.achievements")));
      this.n.add(new avs(6, this.l / 2 + 2, this.m / 4 + 48 + ☃, 98, 20, bnq.a("gui.stats")));
      ☃xx.l = this.j.F() && !this.j.G().b();
   }

   @Override
   protected void a(avs var1) {
      switch (☃.k) {
         case 0:
            this.j.a(new axn(this, this.j.t));
            break;
         case 1:
            boolean ☃ = this.j.E();
            boolean ☃x = this.j.al();
            ☃.l = false;
            this.j.f.H();
            this.j.a(null);
            if (☃) {
               this.j.a(new aya());
            } else if (☃x) {
               RealmsBridge ☃xx = new RealmsBridge();
               ☃xx.switchToRealms(new aya());
            } else {
               this.j.a(new azh(new aya()));
            }
         case 2:
         case 3:
         default:
            break;
         case 4:
            this.j.a(null);
            this.j.n();
            break;
         case 5:
            this.j.a(new aye(this, this.j.h.x()));
            break;
         case 6:
            this.j.a(new ayf(this, this.j.h.x()));
            break;
         case 7:
            this.j.a(new axw(this));
      }
   }

   @Override
   public void e() {
      super.e();
      this.f++;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("menu.game"), this.l / 2, 40, 16777215);
      super.a(☃, ☃, ☃);
   }
}
