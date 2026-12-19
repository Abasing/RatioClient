import net.minecraft.server.MinecraftServer;

public class kz extends le {
   private le a;

   public kz(MinecraftServer var1, atp var2, int var3, le var4, nt var5) {
      super(snowman, snowman, new atl(snowman.P()), snowman, snowman);
      this.a = snowman;
      snowman.af().a(new amq() {
         @Override
         public void a(ams var1, double var2x) {
            kz.this.af().a(var2x);
         }

         @Override
         public void a(ams var1, double var2x, double var4x, long var6) {
            kz.this.af().a(var2x, var4x, snowman);
         }

         @Override
         public void a(ams var1, double var2x, double var4x) {
            kz.this.af().c(var2x, var4x);
         }

         @Override
         public void a(ams var1, int var2x) {
            kz.this.af().b(var2x);
         }

         @Override
         public void b(ams var1, int var2x) {
            kz.this.af().c(var2x);
         }

         @Override
         public void b(ams var1, double var2x) {
            kz.this.af().c(var2x);
         }

         @Override
         public void c(ams var1, double var2x) {
            kz.this.af().b(var2x);
         }
      });
   }

   @Override
   protected void a() {
   }

   @Override
   public adm b() {
      this.z = this.a.T();
      this.C = this.a.Z();
      String snowman = th.a(this.t);
      th snowmanx = (th)this.z.a(th.class, snowman);
      if (snowmanx == null) {
         this.A = new th(this);
         this.z.a(snowman, this.A);
      } else {
         this.A = snowmanx;
         this.A.a(this);
      }

      return this;
   }
}
