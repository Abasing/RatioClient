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
      if (☃.length < 4) {
         throw new cf("commands.blockdata.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         adm ☃x = ☃.e();
         if (!☃x.e(☃)) {
            throw new bz("commands.blockdata.outOfWorld");
         } else {
            akw ☃xx = ☃x.s(☃);
            if (☃xx == null) {
               throw new bz("commands.blockdata.notValid");
            } else {
               dn ☃xxx = new dn();
               ☃xx.b(☃xxx);
               dn ☃xxxx = (dn)☃xxx.b();

               dn ☃xxxxx;
               try {
                  ☃xxxxx = ed.a(a(☃, ☃, 3).c());
               } catch (ec var10) {
                  throw new bz("commands.blockdata.tagError", var10.getMessage());
               }

               ☃xxx.a(☃xxxxx);
               ☃xxx.a("x", ☃.n());
               ☃xxx.a("y", ☃.o());
               ☃xxx.a("z", ☃.p());
               if (☃xxx.equals(☃xxxx)) {
                  throw new bz("commands.blockdata.failed", ☃xxx.toString());
               } else {
                  ☃xx.a(☃xxx);
                  ☃xx.p_();
                  ☃x.h(☃);
                  ☃.a(n.a.b, 1);
                  a(☃, this, "commands.blockdata.success", new Object[]{☃xxx.toString()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length > 0 && ☃.length <= 3 ? a(☃, 0, ☃) : null;
   }
}
