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
      if (snowman.length < 2) {
         throw new cf("commands.enchant.usage");
      } else {
         wn snowman = a(snowman, snowman[0]);
         snowman.a(n.a.d, 0);

         int snowmanx;
         try {
            snowmanx = a(snowman[1], 0);
         } catch (cb var12) {
            aci snowmanxx = aci.b(snowman[1]);
            if (snowmanxx == null) {
               throw var12;
            }

            snowmanx = snowmanxx.B;
         }

         int snowmanxx = 1;
         zx snowmanxxx = snowman.bZ();
         if (snowmanxxx == null) {
            throw new bz("commands.enchant.noItem");
         } else {
            aci snowmanxxxx = aci.c(snowmanx);
            if (snowmanxxxx == null) {
               throw new cb("commands.enchant.notFound", snowmanx);
            } else if (!snowmanxxxx.a(snowmanxxx)) {
               throw new bz("commands.enchant.cantEnchant");
            } else {
               if (snowman.length >= 3) {
                  snowmanxx = a(snowman[2], snowmanxxxx.e(), snowmanxxxx.b());
               }

               if (snowmanxxx.n()) {
                  du snowmanxxxxx = snowmanxxx.p();
                  if (snowmanxxxxx != null) {
                     for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx.c(); snowmanxxxxxx++) {
                        int snowmanxxxxxxx = snowmanxxxxx.b(snowmanxxxxxx).e("id");
                        if (aci.c(snowmanxxxxxxx) != null) {
                           aci snowmanxxxxxxxx = aci.c(snowmanxxxxxxx);
                           if (!snowmanxxxxxxxx.a(snowmanxxxx)) {
                              throw new bz("commands.enchant.cantCombine", snowmanxxxx.d(snowmanxx), snowmanxxxxxxxx.d(snowmanxxxxx.b(snowmanxxxxxx).e("lvl")));
                           }
                        }
                     }
                  }
               }

               snowmanxxx.a(snowmanxxxx, snowmanxx);
               a(snowman, this, "commands.enchant.success", new Object[0]);
               snowman.a(n.a.d, 1);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, this.d());
      } else {
         return snowman.length == 2 ? a(snowman, aci.c()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
