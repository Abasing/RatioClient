import net.minecraft.realms.RealmsBridge;

public class axp extends axu {
   private int a;
   private int f;

   @Override
   public void b() {
      this.a = 0;
      this.n.clear();
      int snowman = -16;
      int snowmanx = 98;
      this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 120 + snowman, bnq.a("menu.returnToMenu")));
      if (!this.j.E()) {
         this.n.get(0).j = bnq.a("menu.disconnect");
      }

      this.n.add(new avs(4, this.l / 2 - 100, this.m / 4 + 24 + snowman, bnq.a("menu.returnToGame")));
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 96 + snowman, 98, 20, bnq.a("menu.options")));
      avs snowmanxx;
      this.n.add(snowmanxx = new avs(7, this.l / 2 + 2, this.m / 4 + 96 + snowman, 98, 20, bnq.a("menu.shareToLan")));
      this.n.add(new avs(5, this.l / 2 - 100, this.m / 4 + 48 + snowman, 98, 20, bnq.a("gui.achievements")));
      this.n.add(new avs(6, this.l / 2 + 2, this.m / 4 + 48 + snowman, 98, 20, bnq.a("gui.stats")));
      snowmanxx.l = this.j.F() && !this.j.G().b();
   }

   @Override
   protected void a(avs var1) {
      switch (snowman.k) {
         case 0:
            this.j.a(new axn(this, this.j.t));
            break;
         case 1:
            boolean snowman = this.j.E();
            boolean snowmanx = this.j.al();
            snowman.l = false;
            this.j.f.H();
            this.j.a(null);
            if (snowman) {
               this.j.a(new aya());
            } else if (snowmanx) {
               RealmsBridge snowmanxx = new RealmsBridge();
               snowmanxx.switchToRealms(new aya());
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
      super.a(snowman, snowman, snowman);
   }
}
