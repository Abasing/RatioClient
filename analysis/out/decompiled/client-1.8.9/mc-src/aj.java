import java.util.List;
import net.minecraft.server.MinecraftServer;

public class aj extends i {
   @Override
   public String c() {
      return "give";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.give.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 2) {
         throw new cf("commands.give.usage");
      } else {
         wn ☃ = a(☃, ☃[0]);
         zw ☃x = f(☃, ☃[1]);
         int ☃xx = ☃.length >= 3 ? a(☃[2], 1, 64) : 1;
         int ☃xxx = ☃.length >= 4 ? a(☃[3]) : 0;
         zx ☃xxxx = new zx(☃x, ☃xx, ☃xxx);
         if (☃.length >= 5) {
            String ☃xxxxx = a(☃, ☃, 4).c();

            try {
               ☃xxxx.d(ed.a(☃xxxxx));
            } catch (ec var10) {
               throw new bz("commands.give.tagError", var10.getMessage());
            }
         }

         boolean ☃xxxxx = ☃.bi.a(☃xxxx);
         if (☃xxxxx) {
            ☃.o.a((pk)☃, "random.pop", 0.2F, ((☃.bc().nextFloat() - ☃.bc().nextFloat()) * 0.7F + 1.0F) * 2.0F);
            ☃.bj.b();
         }

         if (☃xxxxx && ☃xxxx.b <= 0) {
            ☃xxxx.b = 1;
            ☃.a(n.a.d, ☃xx);
            uz ☃xxxxxx = ☃.a(☃xxxx, false);
            if (☃xxxxxx != null) {
               ☃xxxxxx.v();
            }
         } else {
            ☃.a(n.a.d, ☃xx - ☃xxxx.b);
            uz ☃xxxxxx = ☃.a(☃xxxx, false);
            if (☃xxxxxx != null) {
               ☃xxxxxx.q();
               ☃xxxxxx.b(☃.e_());
            }
         }

         a(☃, this, "commands.give.success", new Object[]{☃xxxx.C(), ☃xx, ☃.e_()});
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, this.d());
      } else {
         return ☃.length == 2 ? a(☃, zw.e.c()) : null;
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
