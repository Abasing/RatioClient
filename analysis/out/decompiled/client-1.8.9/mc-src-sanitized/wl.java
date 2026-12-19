public class wl {
   public boolean a;
   public boolean b;
   public boolean c;
   public boolean d;
   public boolean e = true;
   private float f = 0.05F;
   private float g = 0.1F;

   public void a(dn var1) {
      dn snowman = new dn();
      snowman.a("invulnerable", this.a);
      snowman.a("flying", this.b);
      snowman.a("mayfly", this.c);
      snowman.a("instabuild", this.d);
      snowman.a("mayBuild", this.e);
      snowman.a("flySpeed", this.f);
      snowman.a("walkSpeed", this.g);
      snowman.a("abilities", snowman);
   }

   public void b(dn var1) {
      if (snowman.b("abilities", 10)) {
         dn snowman = snowman.m("abilities");
         this.a = snowman.n("invulnerable");
         this.b = snowman.n("flying");
         this.c = snowman.n("mayfly");
         this.d = snowman.n("instabuild");
         if (snowman.b("flySpeed", 99)) {
            this.f = snowman.h("flySpeed");
            this.g = snowman.h("walkSpeed");
         }

         if (snowman.b("mayBuild", 1)) {
            this.e = snowman.n("mayBuild");
         }
      }
   }

   public float a() {
      return this.f;
   }

   public void a(float var1) {
      this.f = snowman;
   }

   public float b() {
      return this.g;
   }

   public void b(float var1) {
      this.g = snowman;
   }
}
