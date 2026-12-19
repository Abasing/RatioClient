public class bpd extends bpb {
   private final va k;
   private float l = 0.0F;

   public bpd(va var1) {
      super(new jy("minecraft:minecart.base"));
      this.k = snowman;
      this.g = true;
      this.h = 0;
   }

   @Override
   public void c() {
      if (this.k.I) {
         this.j = true;
      } else {
         this.d = (float)this.k.s;
         this.e = (float)this.k.t;
         this.f = (float)this.k.u;
         float snowman = ns.a(this.k.v * this.k.v + this.k.x * this.k.x);
         if (snowman >= 0.01) {
            this.l = ns.a(this.l + 0.0025F, 0.0F, 1.0F);
            this.b = 0.0F + ns.a(snowman, 0.0F, 0.5F) * 0.7F;
         } else {
            this.l = 0.0F;
            this.b = 0.0F;
         }
      }
   }
}
