public class vb extends vd {
   public vb(adm var1) {
      super(snowman);
   }

   public vb(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (this.o.Q().b("doEntityDrops")) {
         this.a(zw.a(afi.ae), 1, 0.0F);
      }
   }

   @Override
   public int o_() {
      return 27;
   }

   @Override
   public va.a s() {
      return va.a.b;
   }

   @Override
   public alz u() {
      return afi.ae.Q().a(afs.a, cq.c);
   }

   @Override
   public int w() {
      return 8;
   }

   @Override
   public String k() {
      return "minecraft:chest";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xo(snowman, this, snowman);
   }
}
