import java.util.List;
import net.minecraft.server.MinecraftServer;

public class z extends i {
   @Override
   public String c() {
      return "effect";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.effect.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 2) {
         throw new cf("commands.effect.usage");
      } else {
         pr ☃ = a(☃, ☃[0], pr.class);
         if (☃[1].equals("clear")) {
            if (☃.bl().isEmpty()) {
               throw new bz("commands.effect.failure.notActive.all", ☃.e_());
            } else {
               ☃.bk();
               a(☃, this, "commands.effect.success.removed.all", new Object[]{☃.e_()});
            }
         } else {
            int ☃x;
            try {
               ☃x = a(☃[1], 1);
            } catch (cb var11) {
               pe ☃xx = pe.b(☃[1]);
               if (☃xx == null) {
                  throw var11;
               }

               ☃x = ☃xx.H;
            }

            int ☃xx = 600;
            int ☃xxx = 30;
            int ☃xxxx = 0;
            if (☃x >= 0 && ☃x < pe.a.length && pe.a[☃x] != null) {
               pe ☃xxxxx = pe.a[☃x];
               if (☃.length >= 3) {
                  ☃xxx = a(☃[2], 0, 1000000);
                  if (☃xxxxx.b()) {
                     ☃xx = ☃xxx;
                  } else {
                     ☃xx = ☃xxx * 20;
                  }
               } else if (☃xxxxx.b()) {
                  ☃xx = 1;
               }

               if (☃.length >= 4) {
                  ☃xxxx = a(☃[3], 0, 255);
               }

               boolean ☃xxxxxx = true;
               if (☃.length >= 5 && "true".equalsIgnoreCase(☃[4])) {
                  ☃xxxxxx = false;
               }

               if (☃xxx > 0) {
                  pf ☃xxxxxxx = new pf(☃x, ☃xx, ☃xxxx, false, ☃xxxxxx);
                  ☃.c(☃xxxxxxx);
                  a(☃, this, "commands.effect.success", new Object[]{new fb(☃xxxxxxx.g()), ☃x, ☃xxxx, ☃.e_(), ☃xxx});
               } else if (☃.k(☃x)) {
                  ☃.m(☃x);
                  a(☃, this, "commands.effect.success.removed", new Object[]{new fb(☃xxxxx.a()), ☃.e_()});
               } else {
                  throw new bz("commands.effect.failure.notActive", new fb(☃xxxxx.a()), ☃.e_());
               }
            } else {
               throw new cb("commands.effect.notFound", ☃x);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, this.d());
      } else if (☃.length == 2) {
         return a(☃, pe.c());
      } else {
         return ☃.length == 5 ? a(☃, new String[]{"true", "false"}) : null;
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
