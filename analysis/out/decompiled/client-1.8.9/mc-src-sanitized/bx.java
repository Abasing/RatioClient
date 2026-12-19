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
      if (snowman.length < 1) {
         throw new cf("commands.worldborder.usage");
      } else {
         ams snowman = this.d();
         if (snowman[0].equals("set")) {
            if (snowman.length != 2 && snowman.length != 3) {
               throw new cf("commands.worldborder.set.usage");
            }

            double snowmanx = snowman.j();
            double snowmanxx = a(snowman[1], 1.0, 6.0E7);
            long snowmanxxx = snowman.length > 2 ? a(snowman[2], 0L, 9223372036854775L) * 1000L : 0L;
            if (snowmanxxx > 0L) {
               snowman.a(snowmanx, snowmanxx, snowmanxxx);
               if (snowmanx > snowmanxx) {
                  a(
                     snowman,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx), Long.toString(snowmanxxx / 1000L)}
                  );
               } else {
                  a(
                     snowman,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx), Long.toString(snowmanxxx / 1000L)}
                  );
               }
            } else {
               snowman.a(snowmanxx);
               a(snowman, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx)});
            }
         } else if (snowman[0].equals("add")) {
            if (snowman.length != 2 && snowman.length != 3) {
               throw new cf("commands.worldborder.add.usage");
            }

            double snowmanx = snowman.h();
            double snowmanxx = snowmanx + a(snowman[1], -snowmanx, 6.0E7 - snowmanx);
            long snowmanxxx = snowman.i() + (snowman.length > 2 ? a(snowman[2], 0L, 9223372036854775L) * 1000L : 0L);
            if (snowmanxxx > 0L) {
               snowman.a(snowmanx, snowmanxx, snowmanxxx);
               if (snowmanx > snowmanxx) {
                  a(
                     snowman,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx), Long.toString(snowmanxxx / 1000L)}
                  );
               } else {
                  a(
                     snowman,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx), Long.toString(snowmanxxx / 1000L)}
                  );
               }
            } else {
               snowman.a(snowmanxx);
               a(snowman, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", snowmanxx), String.format("%.1f", snowmanx)});
            }
         } else if (snowman[0].equals("center")) {
            if (snowman.length != 3) {
               throw new cf("commands.worldborder.center.usage");
            }

            cj snowmanx = snowman.c();
            double snowmanxx = b(snowmanx.n() + 0.5, snowman[1], true);
            double snowmanxxx = b(snowmanx.p() + 0.5, snowman[2], true);
            snowman.c(snowmanxx, snowmanxxx);
            a(snowman, this, "commands.worldborder.center.success", new Object[]{snowmanxx, snowmanxxx});
         } else if (snowman[0].equals("damage")) {
            if (snowman.length < 2) {
               throw new cf("commands.worldborder.damage.usage");
            }

            if (snowman[1].equals("buffer")) {
               if (snowman.length != 3) {
                  throw new cf("commands.worldborder.damage.buffer.usage");
               }

               double snowmanx = a(snowman[2], 0.0);
               double snowmanxx = snowman.m();
               snowman.b(snowmanx);
               a(snowman, this, "commands.worldborder.damage.buffer.success", new Object[]{String.format("%.1f", snowmanx), String.format("%.1f", snowmanxx)});
            } else if (snowman[1].equals("amount")) {
               if (snowman.length != 3) {
                  throw new cf("commands.worldborder.damage.amount.usage");
               }

               double snowmanx = a(snowman[2], 0.0);
               double snowmanxx = snowman.n();
               snowman.c(snowmanx);
               a(snowman, this, "commands.worldborder.damage.amount.success", new Object[]{String.format("%.2f", snowmanx), String.format("%.2f", snowmanxx)});
            }
         } else if (snowman[0].equals("warning")) {
            if (snowman.length < 2) {
               throw new cf("commands.worldborder.warning.usage");
            }

            int snowmanx = a(snowman[2], 0);
            if (snowman[1].equals("time")) {
               if (snowman.length != 3) {
                  throw new cf("commands.worldborder.warning.time.usage");
               }

               int snowmanxx = snowman.p();
               snowman.b(snowmanx);
               a(snowman, this, "commands.worldborder.warning.time.success", new Object[]{snowmanx, snowmanxx});
            } else if (snowman[1].equals("distance")) {
               if (snowman.length != 3) {
                  throw new cf("commands.worldborder.warning.distance.usage");
               }

               int snowmanxx = snowman.q();
               snowman.c(snowmanx);
               a(snowman, this, "commands.worldborder.warning.distance.success", new Object[]{snowmanx, snowmanxx});
            }
         } else {
            if (!snowman[0].equals("get")) {
               throw new cf("commands.worldborder.usage");
            }

            double snowmanx = snowman.h();
            snowman.a(n.a.e, ns.c(snowmanx + 0.5));
            snowman.a(new fb("commands.worldborder.get.success", String.format("%.0f", snowmanx)));
         }
      }
   }

   protected ams d() {
      return MinecraftServer.N().d[0].af();
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"set", "center", "damage", "warning", "add", "get"});
      } else if (snowman.length == 2 && snowman[0].equals("damage")) {
         return a(snowman, new String[]{"buffer", "amount"});
      } else if (snowman.length >= 2 && snowman.length <= 3 && snowman[0].equals("center")) {
         return b(snowman, 1, snowman);
      } else {
         return snowman.length == 2 && snowman[0].equals("warning") ? a(snowman, new String[]{"time", "distance"}) : null;
      }
   }
}
