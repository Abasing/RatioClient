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
      if (snowman.length < 2) {
         throw new cf("commands.effect.usage");
      } else {
         pr snowman = a(snowman, snowman[0], pr.class);
         if (snowman[1].equals("clear")) {
            if (snowman.bl().isEmpty()) {
               throw new bz("commands.effect.failure.notActive.all", snowman.e_());
            } else {
               snowman.bk();
               a(snowman, this, "commands.effect.success.removed.all", new Object[]{snowman.e_()});
            }
         } else {
            int snowmanx;
            try {
               snowmanx = a(snowman[1], 1);
            } catch (cb var11) {
               pe snowmanxx = pe.b(snowman[1]);
               if (snowmanxx == null) {
                  throw var11;
               }

               snowmanx = snowmanxx.H;
            }

            int snowmanxx = 600;
            int snowmanxxx = 30;
            int snowmanxxxx = 0;
            if (snowmanx >= 0 && snowmanx < pe.a.length && pe.a[snowmanx] != null) {
               pe snowmanxxxxx = pe.a[snowmanx];
               if (snowman.length >= 3) {
                  snowmanxxx = a(snowman[2], 0, 1000000);
                  if (snowmanxxxxx.b()) {
                     snowmanxx = snowmanxxx;
                  } else {
                     snowmanxx = snowmanxxx * 20;
                  }
               } else if (snowmanxxxxx.b()) {
                  snowmanxx = 1;
               }

               if (snowman.length >= 4) {
                  snowmanxxxx = a(snowman[3], 0, 255);
               }

               boolean snowmanxxxxxx = true;
               if (snowman.length >= 5 && "true".equalsIgnoreCase(snowman[4])) {
                  snowmanxxxxxx = false;
               }

               if (snowmanxxx > 0) {
                  pf snowmanxxxxxxx = new pf(snowmanx, snowmanxx, snowmanxxxx, false, snowmanxxxxxx);
                  snowman.c(snowmanxxxxxxx);
                  a(snowman, this, "commands.effect.success", new Object[]{new fb(snowmanxxxxxxx.g()), snowmanx, snowmanxxxx, snowman.e_(), snowmanxxx});
               } else if (snowman.k(snowmanx)) {
                  snowman.m(snowmanx);
                  a(snowman, this, "commands.effect.success.removed", new Object[]{new fb(snowmanxxxxx.a()), snowman.e_()});
               } else {
                  throw new bz("commands.effect.failure.notActive", new fb(snowmanxxxxx.a()), snowman.e_());
               }
            } else {
               throw new cb("commands.effect.notFound", snowmanx);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, this.d());
      } else if (snowman.length == 2) {
         return a(snowman, pe.c());
      } else {
         return snowman.length == 5 ? a(snowman, new String[]{"true", "false"}) : null;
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
