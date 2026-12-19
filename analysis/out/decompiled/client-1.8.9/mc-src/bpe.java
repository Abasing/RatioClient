public class bpe extends bpb {
   private final wn k;
   private final va l;

   public bpe(wn var1, va var2) {
      super(new jy("minecraft:minecart.inside"));
      this.k = ☃;
      this.l = ☃;
      this.i = bpj.a.a;
      this.g = true;
      this.h = 0;
   }

   @Override
   public void c() {
      if (!this.l.I && this.k.au() && this.k.m == this.l) {
         float ☃ = ns.a(this.l.v * this.l.v + this.l.x * this.l.x);
         if (☃ >= 0.01) {
            this.b = 0.0F + ns.a(☃, 0.0F, 1.0F) * 0.75F;
         } else {
            this.b = 0.0F;
         }
      } else {
         this.j = true;
      }
   }
}
