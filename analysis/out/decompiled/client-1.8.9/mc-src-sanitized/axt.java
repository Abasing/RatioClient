import org.lwjgl.input.Keyboard;

public class axt extends axu {
   private axu a;
   private avw f;
   private final String g;

   public axt(axu var1, String var2) {
      this.a = snowman;
      this.g = snowman;
   }

   @Override
   public void e() {
      this.f.a();
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 96 + 12, bnq.a("selectWorld.renameButton")));
      this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 120 + 12, bnq.a("gui.cancel")));
      atr snowman = this.j.f();
      ato snowmanx = snowman.c(this.g);
      String snowmanxx = snowmanx.k();
      this.f = new avw(2, this.q, this.l / 2 - 100, 60, 200, 20);
      this.f.b(true);
      this.f.a(snowmanxx);
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 1) {
            this.j.a(this.a);
         } else if (snowman.k == 0) {
            atr snowman = this.j.f();
            snowman.a(this.g, this.f.b().trim());
            this.j.a(this.a);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      this.f.a(snowman, snowman);
      this.n.get(0).l = this.f.b().trim().length() > 0;
      if (snowman == 28 || snowman == 156) {
         this.a(this.n.get(0));
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      this.f.a(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("selectWorld.renameTitle"), this.l / 2, 20, 16777215);
      this.c(this.q, bnq.a("selectWorld.enterName"), this.l / 2 - 100, 47, 10526880);
      this.f.g();
      super.a(snowman, snowman, snowman);
   }
}
