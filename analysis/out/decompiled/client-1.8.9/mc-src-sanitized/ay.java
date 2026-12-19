import net.minecraft.server.MinecraftServer;

public class ay extends i {
   @Override
   public String c() {
      return "save-all";
   }

   @Override
   public String c(m var1) {
      return "commands.save.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      MinecraftServer snowman = MinecraftServer.N();
      snowman.a(new fb("commands.save.start"));
      if (snowman.ap() != null) {
         snowman.ap().j();
      }

      try {
         for (int snowmanx = 0; snowmanx < snowman.d.length; snowmanx++) {
            if (snowman.d[snowmanx] != null) {
               le snowmanxx = snowman.d[snowmanx];
               boolean snowmanxxx = snowmanxx.c;
               snowmanxx.c = false;
               snowmanxx.a(true, null);
               snowmanxx.c = snowmanxxx;
            }
         }

         if (snowman.length > 0 && "flush".equals(snowman[0])) {
            snowman.a(new fb("commands.save.flushStart"));

            for (int snowmanxx = 0; snowmanxx < snowman.d.length; snowmanxx++) {
               if (snowman.d[snowmanxx] != null) {
                  le snowmanxxx = snowman.d[snowmanxx];
                  boolean snowmanxxxx = snowmanxxx.c;
                  snowmanxxx.c = false;
                  snowmanxxx.n();
                  snowmanxxx.c = snowmanxxxx;
               }
            }

            snowman.a(new fb("commands.save.flushEnd"));
         }
      } catch (adn var7) {
         a(snowman, this, "commands.save.failed", new Object[]{var7.getMessage()});
         return;
      }

      a(snowman, this, "commands.save.success", new Object[0]);
   }
}
