import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bx extends i {
   @Override
   public String c() {
      return "worldborder";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.worldborder.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 1) {
         throw new cf("commands.worldborder.usage");
      } else {
         ams ☃ = this.d();
         if (☃[0].equals("set")) {
            if (☃.length != 2 && ☃.length != 3) {
               throw new cf("commands.worldborder.set.usage");
            }

            double ☃x = ☃.j();
            double ☃xx = a(☃[1], 1.0, 6.0E7);
            long ☃xxx = ☃.length > 2 ? a(☃[2], 0L, 9223372036854775L) * 1000L : 0L;
            if (☃xxx > 0L) {
               ☃.a(☃x, ☃xx, ☃xxx);
               if (☃x > ☃xx) {
                  a(
                     ☃,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x), Long.toString(☃xxx / 1000L)}
                  );
               } else {
                  a(
                     ☃,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x), Long.toString(☃xxx / 1000L)}
                  );
               }
            } else {
               ☃.a(☃xx);
               a(☃, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x)});
            }
         } else if (☃[0].equals("add")) {
            if (☃.length != 2 && ☃.length != 3) {
               throw new cf("commands.worldborder.add.usage");
            }

            double ☃x = ☃.h();
            double ☃xx = ☃x + a(☃[1], -☃x, 6.0E7 - ☃x);
            long ☃xxx = ☃.i() + (☃.length > 2 ? a(☃[2], 0L, 9223372036854775L) * 1000L : 0L);
            if (☃xxx > 0L) {
               ☃.a(☃x, ☃xx, ☃xxx);
               if (☃x > ☃xx) {
                  a(
                     ☃,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x), Long.toString(☃xxx / 1000L)}
                  );
               } else {
                  a(
                     ☃,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x), Long.toString(☃xxx / 1000L)}
                  );
               }
            } else {
               ☃.a(☃xx);
               a(☃, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", ☃xx), String.format("%.1f", ☃x)});
            }
         } else if (☃[0].equals("center")) {
            if (☃.length != 3) {
               throw new cf("commands.worldborder.center.usage");
            }

            cj ☃x = ☃.c();
            double ☃xx = b(☃x.n() + 0.5, ☃[1], true);
            double ☃xxx = b(☃x.p() + 0.5, ☃[2], true);
            ☃.c(☃xx, ☃xxx);
            a(☃, this, "commands.worldborder.center.success", new Object[]{☃xx, ☃xxx});
         } else if (☃[0].equals("damage")) {
            if (☃.length < 2) {
               throw new cf("commands.worldborder.damage.usage");
            }

            if (☃[1].equals("buffer")) {
               if (☃.length != 3) {
                  throw new cf("commands.worldborder.damage.buffer.usage");
               }

               double ☃x = a(☃[2], 0.0);
               double ☃xx = ☃.m();
               ☃.b(☃x);
               a(☃, this, "commands.worldborder.damage.buffer.success", new Object[]{String.format("%.1f", ☃x), String.format("%.1f", ☃xx)});
            } else if (☃[1].equals("amount")) {
               if (☃.length != 3) {
                  throw new cf("commands.worldborder.damage.amount.usage");
               }

               double ☃x = a(☃[2], 0.0);
               double ☃xx = ☃.n();
               ☃.c(☃x);
               a(☃, this, "commands.worldborder.damage.amount.success", new Object[]{String.format("%.2f", ☃x), String.format("%.2f", ☃xx)});
            }
         } else if (☃[0].equals("warning")) {
            if (☃.length < 2) {
               throw new cf("commands.worldborder.warning.usage");
            }

            int ☃x = a(☃[2], 0);
            if (☃[1].equals("time")) {
               if (☃.length != 3) {
                  throw new cf("commands.worldborder.warning.time.usage");
               }

               int ☃xx = ☃.p();
               ☃.b(☃x);
               a(☃, this, "commands.worldborder.warning.time.success", new Object[]{☃x, ☃xx});
            } else if (☃[1].equals("distance")) {
               if (☃.length != 3) {
                  throw new cf("commands.worldborder.warning.distance.usage");
               }

               int ☃xx = ☃.q();
               ☃.c(☃x);
               a(☃, this, "commands.worldborder.warning.distance.success", new Object[]{☃x, ☃xx});
            }
         } else {
            if (!☃[0].equals("get")) {
               throw new cf("commands.worldborder.usage");
            }

            double ☃x = ☃.h();
            ☃.a(n.a.e, ns.c(☃x + 0.5));
            ☃.a(new fb("commands.worldborder.get.success", String.format("%.0f", ☃x)));
         }
      }
   }

   protected ams d() {
      return MinecraftServer.N().d[0].af();
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"set", "center", "damage", "warning", "add", "get"});
      } else if (☃.length == 2 && ☃[0].equals("damage")) {
         return a(☃, new String[]{"buffer", "amount"});
      } else if (☃.length >= 2 && ☃.length <= 3 && ☃[0].equals("center")) {
         return b(☃, 1, ☃);
      } else {
         return ☃.length == 2 && ☃[0].equals("warning") ? a(☃, new String[]{"time", "distance"}) : null;
      }
   }
}
