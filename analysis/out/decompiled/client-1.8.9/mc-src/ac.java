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
      if (☃.length < 2) {
         throw new cf("commands.entitydata.usage");
      } else {
         pk ☃ = b(☃, ☃[0]);
         if (☃ instanceof wn) {
            throw new bz("commands.entitydata.noPlayers", ☃.f_());
         } else {
            dn ☃x = new dn();
            ☃.e(☃x);
            dn ☃xx = (dn)☃x.b();

            dn ☃xxx;
            try {
               ☃xxx = ed.a(a(☃, ☃, 1).c());
            } catch (ec var8) {
               throw new bz("commands.entitydata.tagError", var8.getMessage());
            }

            ☃xxx.o("UUIDMost");
            ☃xxx.o("UUIDLeast");
            ☃x.a(☃xxx);
            if (☃x.equals(☃xx)) {
               throw new bz("commands.entitydata.failed", ☃x.toString());
            } else {
               ☃.f(☃x);
               a(☃, this, "commands.entitydata.success", new Object[]{☃x.toString()});
            }
         }
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
