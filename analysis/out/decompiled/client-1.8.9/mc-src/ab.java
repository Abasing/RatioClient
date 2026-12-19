import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ab extends i {
   @Override
   public String c() {
      return "enchant";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.enchant.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 2) {
         throw new cf("commands.enchant.usage");
      } else {
         wn ☃ = a(☃, ☃[0]);
         ☃.a(n.a.d, 0);

         int ☃x;
         try {
            ☃x = a(☃[1], 0);
         } catch (cb var12) {
            aci ☃xx = aci.b(☃[1]);
            if (☃xx == null) {
               throw var12;
            }

            ☃x = ☃xx.B;
         }

         int ☃xx = 1;
         zx ☃xxx = ☃.bZ();
         if (☃xxx == null) {
            throw new bz("commands.enchant.noItem");
         } else {
            aci ☃xxxx = aci.c(☃x);
            if (☃xxxx == null) {
               throw new cb("commands.enchant.notFound", ☃x);
            } else if (!☃xxxx.a(☃xxx)) {
               throw new bz("commands.enchant.cantEnchant");
            } else {
               if (☃.length >= 3) {
                  ☃xx = a(☃[2], ☃xxxx.e(), ☃xxxx.b());
               }

               if (☃xxx.n()) {
                  du ☃xxxxx = ☃xxx.p();
                  if (☃xxxxx != null) {
                     for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx.c(); ☃xxxxxx++) {
                        int ☃xxxxxxx = ☃xxxxx.b(☃xxxxxx).e("id");
                        if (aci.c(☃xxxxxxx) != null) {
                           aci ☃xxxxxxxx = aci.c(☃xxxxxxx);
                           if (!☃xxxxxxxx.a(☃xxxx)) {
                              throw new bz("commands.enchant.cantCombine", ☃xxxx.d(☃xx), ☃xxxxxxxx.d(☃xxxxx.b(☃xxxxxx).e("lvl")));
                           }
                        }
                     }
                  }
               }

               ☃xxx.a(☃xxxx, ☃xx);
               a(☃, this, "commands.enchant.success", new Object[0]);
               ☃.a(n.a.d, 1);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, this.d());
      } else {
         return ☃.length == 2 ? a(☃, aci.c()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
