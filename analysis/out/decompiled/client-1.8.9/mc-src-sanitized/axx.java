public class axx extends axu {
   private final axu a;
   private String f;

   public axx(axu var1) {
      this.a = snowman;
   }

   @Override
   public void b() {
      int snowman = 0;
      this.f = bnq.a("options.skinCustomisation.title");

      for (wo snowmanx : wo.values()) {
         this.n.add(new axx.a(snowmanx.b(), this.l / 2 - 155 + snowman % 2 * 160, this.m / 6 + 24 * (snowman >> 1), 150, 20, snowmanx));
         snowman++;
      }

      if (snowman % 2 == 1) {
         snowman++;
      }

      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 24 * (snowman >> 1), bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 200) {
            this.j.t.b();
            this.j.a(this.a);
         } else if (snowman instanceof axx.a) {
            wo snowman = ((axx.a)snowman).p;
            this.j.t.a(snowman);
            snowman.j = this.a(snowman);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(snowman, snowman, snowman);
   }

   private String a(wo var1) {
      String snowman;
      if (this.j.t.d().contains(snowman)) {
         snowman = bnq.a("options.on");
      } else {
         snowman = bnq.a("options.off");
      }

      return snowman.d().d() + ": " + snowman;
   }

   class a extends avs {
      private final wo p;

      private a(int var2, int var3, int var4, int var5, int var6, wo var7) {
         super(snowman, snowman, snowman, snowman, snowman, axx.this.a(snowman));
         this.p = snowman;
      }
   }
}
