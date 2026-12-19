public class ays extends ayl {
   private static final jy u = new jy("textures/gui/container/crafting_table.png");

   public ays(wm var1, adm var2) {
      this(snowman, snowman, cj.a);
   }

   public ays(wm var1, adm var2, cj var3) {
      super(new xq(snowman, snowman, snowman));
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(bnq.a("container.crafting"), 28, 6, 4210752);
      this.q.a(bnq.a("container.inventory"), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
   }
}
