public class ac extends i {
   @Override
   public String c() {
      return "entitydata";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.entitydata.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 2) {
         throw new cf("commands.entitydata.usage");
      } else {
         pk snowman = b(snowman, snowman[0]);
         if (snowman instanceof wn) {
            throw new bz("commands.entitydata.noPlayers", snowman.f_());
         } else {
            dn snowmanx = new dn();
            snowman.e(snowmanx);
            dn snowmanxx = (dn)snowmanx.b();

            dn snowmanxxx;
            try {
               snowmanxxx = ed.a(a(snowman, snowman, 1).c());
            } catch (ec var8) {
               throw new bz("commands.entitydata.tagError", var8.getMessage());
            }

            snowmanxxx.o("UUIDMost");
            snowmanxxx.o("UUIDLeast");
            snowmanx.a(snowmanxxx);
            if (snowmanx.equals(snowmanxx)) {
               throw new bz("commands.entitydata.failed", snowmanx.toString());
            } else {
               snowman.f(snowmanx);
               a(snowman, this, "commands.entitydata.success", new Object[]{snowmanx.toString()});
            }
         }
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
