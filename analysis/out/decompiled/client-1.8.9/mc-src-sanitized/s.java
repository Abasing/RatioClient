import java.util.List;

public class s extends i {
   @Override
   public String c() {
      return "blockdata";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.blockdata.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 4) {
         throw new cf("commands.blockdata.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         adm snowmanx = snowman.e();
         if (!snowmanx.e(snowman)) {
            throw new bz("commands.blockdata.outOfWorld");
         } else {
            akw snowmanxx = snowmanx.s(snowman);
            if (snowmanxx == null) {
               throw new bz("commands.blockdata.notValid");
            } else {
               dn snowmanxxx = new dn();
               snowmanxx.b(snowmanxxx);
               dn snowmanxxxx = (dn)snowmanxxx.b();

               dn snowmanxxxxx;
               try {
                  snowmanxxxxx = ed.a(a(snowman, snowman, 3).c());
               } catch (ec var10) {
                  throw new bz("commands.blockdata.tagError", var10.getMessage());
               }

               snowmanxxx.a(snowmanxxxxx);
               snowmanxxx.a("x", snowman.n());
               snowmanxxx.a("y", snowman.o());
               snowmanxxx.a("z", snowman.p());
               if (snowmanxxx.equals(snowmanxxxx)) {
                  throw new bz("commands.blockdata.failed", snowmanxxx.toString());
               } else {
                  snowmanxx.a(snowmanxxx);
                  snowmanxx.p_();
                  snowmanx.h(snowman);
                  snowman.a(n.a.b, 1);
                  a(snowman, this, "commands.blockdata.success", new Object[]{snowmanxxx.toString()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length > 0 && snowman.length <= 3 ? a(snowman, 0, snowman) : null;
   }
}
