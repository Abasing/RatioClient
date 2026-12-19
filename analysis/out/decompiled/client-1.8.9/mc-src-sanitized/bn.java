import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class bn extends i {
   @Override
   public String c() {
      return "tp";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.tp.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 1) {
         throw new cf("commands.tp.usage");
      } else {
         int snowman = 0;
         pk snowmanx;
         if (snowman.length != 2 && snowman.length != 4 && snowman.length != 6) {
            snowmanx = b(snowman);
         } else {
            snowmanx = b(snowman, snowman[0]);
            snowman = 1;
         }

         if (snowman.length == 1 || snowman.length == 2) {
            pk snowmanxx = b(snowman, snowman[snowman.length - 1]);
            if (snowmanxx.o != snowmanx.o) {
               throw new bz("commands.tp.notSameDimension");
            } else {
               snowmanx.a(null);
               if (snowmanx instanceof lf) {
                  ((lf)snowmanx).a.a(snowmanxx.s, snowmanxx.t, snowmanxx.u, snowmanxx.y, snowmanxx.z);
               } else {
                  snowmanx.b(snowmanxx.s, snowmanxx.t, snowmanxx.u, snowmanxx.y, snowmanxx.z);
               }

               a(snowman, this, "commands.tp.success", new Object[]{snowmanx.e_(), snowmanxx.e_()});
            }
         } else if (snowman.length < snowman + 3) {
            throw new cf("commands.tp.usage");
         } else if (snowmanx.o != null) {
            int var5 = snowman + 1;
            i.a snowmanxx = a(snowmanx.s, snowman[snowman], true);
            i.a snowmanxxx = a(snowmanx.t, snowman[var5++], 0, 0, false);
            i.a snowmanxxxx = a(snowmanx.u, snowman[var5++], true);
            i.a snowmanxxxxx = a(snowmanx.y, snowman.length > var5 ? snowman[var5++] : "~", false);
            i.a snowmanxxxxxx = a(snowmanx.z, snowman.length > var5 ? snowman[var5] : "~", false);
            if (snowmanx instanceof lf) {
               Set<fi.a> snowmanxxxxxxx = EnumSet.noneOf(fi.a.class);
               if (snowmanxx.c()) {
                  snowmanxxxxxxx.add(fi.a.a);
               }

               if (snowmanxxx.c()) {
                  snowmanxxxxxxx.add(fi.a.b);
               }

               if (snowmanxxxx.c()) {
                  snowmanxxxxxxx.add(fi.a.c);
               }

               if (snowmanxxxxxx.c()) {
                  snowmanxxxxxxx.add(fi.a.e);
               }

               if (snowmanxxxxx.c()) {
                  snowmanxxxxxxx.add(fi.a.d);
               }

               float snowmanxxxxxxxx = (float)snowmanxxxxx.b();
               if (!snowmanxxxxx.c()) {
                  snowmanxxxxxxxx = ns.g(snowmanxxxxxxxx);
               }

               float snowmanxxxxxxxxx = (float)snowmanxxxxxx.b();
               if (!snowmanxxxxxx.c()) {
                  snowmanxxxxxxxxx = ns.g(snowmanxxxxxxxxx);
               }

               if (snowmanxxxxxxxxx > 90.0F || snowmanxxxxxxxxx < -90.0F) {
                  snowmanxxxxxxxxx = ns.g(180.0F - snowmanxxxxxxxxx);
                  snowmanxxxxxxxx = ns.g(snowmanxxxxxxxx + 180.0F);
               }

               snowmanx.a(null);
               ((lf)snowmanx).a.a(snowmanxx.b(), snowmanxxx.b(), snowmanxxxx.b(), snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxx);
               snowmanx.f(snowmanxxxxxxxx);
            } else {
               float snowmanxxxxxxxxxx = (float)ns.g(snowmanxxxxx.a());
               float snowmanxxxxxxxxxxx = (float)ns.g(snowmanxxxxxx.a());
               if (snowmanxxxxxxxxxxx > 90.0F || snowmanxxxxxxxxxxx < -90.0F) {
                  snowmanxxxxxxxxxxx = ns.g(180.0F - snowmanxxxxxxxxxxx);
                  snowmanxxxxxxxxxx = ns.g(snowmanxxxxxxxxxx + 180.0F);
               }

               snowmanx.b(snowmanxx.a(), snowmanxxx.a(), snowmanxxxx.a(), snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
               snowmanx.f(snowmanxxxxxxxxxx);
            }

            a(snowman, this, "commands.tp.success.coordinates", new Object[]{snowmanx.e_(), snowmanxx.a(), snowmanxxx.a(), snowmanxxxx.a()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length != 1 && snowman.length != 2 ? null : a(snowman, MinecraftServer.N().K());
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
