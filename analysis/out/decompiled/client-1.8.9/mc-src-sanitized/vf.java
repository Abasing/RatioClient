import java.util.List;

public class vf extends vd implements ali {
   private boolean a = true;
   private int b = -1;
   private cj c = cj.a;

   public vf(adm var1) {
      super(snowman);
   }

   public vf(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public va.a s() {
      return va.a.f;
   }

   @Override
   public alz u() {
      return afi.cp.Q();
   }

   @Override
   public int w() {
      return 1;
   }

   @Override
   public int o_() {
      return 5;
   }

   @Override
   public boolean e(wn var1) {
      if (!this.o.D) {
         snowman.a((og)this);
      }

      return true;
   }

   @Override
   public void a(int var1, int var2, int var3, boolean var4) {
      boolean snowman = !snowman;
      if (snowman != this.y()) {
         this.i(snowman);
      }
   }

   public boolean y() {
      return this.a;
   }

   public void i(boolean var1) {
      this.a = snowman;
   }

   @Override
   public adm z() {
      return this.o;
   }

   @Override
   public double A() {
      return this.s;
   }

   @Override
   public double B() {
      return this.t + 0.5;
   }

   @Override
   public double C() {
      return this.u;
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D && this.ai() && this.y()) {
         cj snowman = new cj(this);
         if (snowman.equals(this.c)) {
            this.b--;
         } else {
            this.m(0);
         }

         if (!this.E()) {
            this.m(0);
            if (this.D()) {
               this.m(4);
               this.p_();
            }
         }
      }
   }

   public boolean D() {
      if (alj.a(this)) {
         return true;
      } else {
         List<uz> snowman = this.o.a(uz.class, this.aR().b(0.25, 0.0, 0.25), po.a);
         if (snowman.size() > 0) {
            alj.a(this, snowman.get(0));
         }

         return false;
      }
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (this.o.Q().b("doEntityDrops")) {
         this.a(zw.a(afi.cp), 1, 0.0F);
      }
   }

   @Override
   protected void b(dn var1) {
      super.b(snowman);
      snowman.a("TransferCooldown", this.b);
   }

   @Override
   protected void a(dn var1) {
      super.a(snowman);
      this.b = snowman.f("TransferCooldown");
   }

   public void m(int var1) {
      this.b = snowman;
   }

   public boolean E() {
      return this.b > 0;
   }

   @Override
   public String k() {
      return "minecraft:hopper";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xw(snowman, this, snowman);
   }
}
