import net.minecraft.server.MinecraftServer;

public class ln implements jd {
   private final MinecraftServer a;
   private final ek b;

   public ln(MinecraftServer var1, ek var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public void a(jc var1) {
      switch (snowman.a()) {
         case d:
            this.b.a(el.d);
            if (snowman.b() > 47) {
               fa snowman = new fa("Outdated server! I'm still on 1.8.9");
               this.b.a(new jj(snowman));
               this.b.a(snowman);
            } else if (snowman.b() < 47) {
               fa snowman = new fa("Outdated client! Please use 1.8.9");
               this.b.a(new jj(snowman));
               this.b.a(snowman);
            } else {
               this.b.a(new lo(this.a, this.b));
            }
            break;
         case c:
            this.b.a(el.c);
            this.b.a(new lp(this.a, this.b));
            break;
         default:
            throw new UnsupportedOperationException("Invalid intention " + snowman.a());
      }
   }

   @Override
   public void a(eu var1) {
   }
}
