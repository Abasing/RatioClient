public class aww extends awy {
   private final String r;
   private final String s;
   private final String t;
   private boolean u = true;

   public aww(awx var1, String var2, int var3, boolean var4) {
      super(snowman, bnq.a(snowman ? "chat.link.confirmTrusted" : "chat.link.confirm"), snowman, snowman);
      this.g = bnq.a(snowman ? "chat.link.open" : "gui.yes");
      this.h = bnq.a(snowman ? "gui.cancel" : "gui.no");
      this.s = bnq.a("chat.copy");
      this.r = bnq.a("chat.link.warning");
      this.t = snowman;
   }

   @Override
   public void b() {
      super.b();
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 50 - 105, this.m / 6 + 96, 100, 20, this.g));
      this.n.add(new avs(2, this.l / 2 - 50, this.m / 6 + 96, 100, 20, this.s));
      this.n.add(new avs(1, this.l / 2 - 50 + 105, this.m / 6 + 96, 100, 20, this.h));
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 2) {
         this.a();
      }

      this.a.a(snowman.k == 0, this.i);
   }

   public void a() {
      e(this.t);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(snowman, snowman, snowman);
      if (this.u) {
         this.a(this.q, this.r, this.l / 2, 110, 16764108);
      }
   }

   public void f() {
      this.u = false;
   }
}
