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
      MinecraftServer ☃ = MinecraftServer.N();
      ☃.a(new fb("commands.save.start"));
      if (☃.ap() != null) {
         ☃.ap().j();
      }

      try {
         for (int ☃x = 0; ☃x < ☃.d.length; ☃x++) {
            if (☃.d[☃x] != null) {
               le ☃xx = ☃.d[☃x];
               boolean ☃xxx = ☃xx.c;
               ☃xx.c = false;
               ☃xx.a(true, null);
               ☃xx.c = ☃xxx;
            }
         }

         if (☃.length > 0 && "flush".equals(☃[0])) {
            ☃.a(new fb("commands.save.flushStart"));

            for (int ☃xx = 0; ☃xx < ☃.d.length; ☃xx++) {
               if (☃.d[☃xx] != null) {
                  le ☃xxx = ☃.d[☃xx];
                  boolean ☃xxxx = ☃xxx.c;
                  ☃xxx.c = false;
                  ☃xxx.n();
                  ☃xxx.c = ☃xxxx;
               }
            }

            ☃.a(new fb("commands.save.flushEnd"));
         }
      } catch (adn var7) {
         a(☃, this, "commands.save.failed", new Object[]{var7.getMessage()});
         return;
      }

      a(☃, this, "commands.save.success", new Object[0]);
   }
}
