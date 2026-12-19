import net.minecraft.server.MinecraftServer;

public class lp implements jt {
   private static final eu a = new fa("Status request has been handled.");
   private final MinecraftServer b;
   private final ek c;
   private boolean d;

   public lp(MinecraftServer var1, ek var2) {
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(eu var1) {
   }

   @Override
   public void a(jv var1) {
      if (this.d) {
         this.c.a(a);
      } else {
         this.d = true;
         this.c.a(new jr(this.b.aG()));
      }
   }

   @Override
   public void a(ju var1) {
      this.c.a(new jq(snowman.a()));
      this.c.a(a);
   }
}
