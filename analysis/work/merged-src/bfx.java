import net.optifine.SmartAnimations;

public class bfx {
   private bfd a;
   private bfe b = new bfe();
   private static final bfx c = new bfx(2097152);

   public static bfx a() {
      return c;
   }

   public bfx(int var1) {
      this.a = new bfd(var1);
   }

   public void b() {
      boolean var1 = ave.A().g != null && ave.A().g.renderingTileEntities && this == a();
      if (var1) {
         ave.A().g.finishTileEntities();
      }

      if (this.a.animatedSprites != null) {
         SmartAnimations.spritesRendered(this.a.animatedSprites);
      }

      this.a.e();
      this.b.a(this.a);
      if (var1) {
         ave.A().g.startTileEntities();
      }
   }

   public bfd c() {
      return this.a;
   }
}
