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
      if (☃.length < 1) {
         throw new cf("commands.tp.usage");
      } else {
         int ☃ = 0;
         pk ☃x;
         if (☃.length != 2 && ☃.length != 4 && ☃.length != 6) {
            ☃x = b(☃);
         } else {
            ☃x = b(☃, ☃[0]);
            ☃ = 1;
         }

         if (☃.length == 1 || ☃.length == 2) {
            pk ☃xx = b(☃, ☃[☃.length - 1]);
            if (☃xx.o != ☃x.o) {
               throw new bz("commands.tp.notSameDimension");
            } else {
               ☃x.a(null);
               if (☃x instanceof lf) {
                  ((lf)☃x).a.a(☃xx.s, ☃xx.t, ☃xx.u, ☃xx.y, ☃xx.z);
               } else {
                  ☃x.b(☃xx.s, ☃xx.t, ☃xx.u, ☃xx.y, ☃xx.z);
               }

               a(☃, this, "commands.tp.success", new Object[]{☃x.e_(), ☃xx.e_()});
            }
         } else if (☃.length < ☃ + 3) {
            throw new cf("commands.tp.usage");
         } else if (☃x.o != null) {
            int var5 = ☃ + 1;
            i.a ☃xx = a(☃x.s, ☃[☃], true);
            i.a ☃xxx = a(☃x.t, ☃[var5++], 0, 0, false);
            i.a ☃xxxx = a(☃x.u, ☃[var5++], true);
            i.a ☃xxxxx = a(☃x.y, ☃.length > var5 ? ☃[var5++] : "~", false);
            i.a ☃xxxxxx = a(☃x.z, ☃.length > var5 ? ☃[var5] : "~", false);
            if (☃x instanceof lf) {
               Set<fi.a> ☃xxxxxxx = EnumSet.noneOf(fi.a.class);
               if (☃xx.c()) {
                  ☃xxxxxxx.add(fi.a.a);
               }

               if (☃xxx.c()) {
                  ☃xxxxxxx.add(fi.a.b);
               }

               if (☃xxxx.c()) {
                  ☃xxxxxxx.add(fi.a.c);
               }

               if (☃xxxxxx.c()) {
                  ☃xxxxxxx.add(fi.a.e);
               }

               if (☃xxxxx.c()) {
                  ☃xxxxxxx.add(fi.a.d);
               }

               float ☃xxxxxxxx = (float)☃xxxxx.b();
               if (!☃xxxxx.c()) {
                  ☃xxxxxxxx = ns.g(☃xxxxxxxx);
               }

               float ☃xxxxxxxxx = (float)☃xxxxxx.b();
               if (!☃xxxxxx.c()) {
                  ☃xxxxxxxxx = ns.g(☃xxxxxxxxx);
               }

               if (☃xxxxxxxxx > 90.0F || ☃xxxxxxxxx < -90.0F) {
                  ☃xxxxxxxxx = ns.g(180.0F - ☃xxxxxxxxx);
                  ☃xxxxxxxx = ns.g(☃xxxxxxxx + 180.0F);
               }

               ☃x.a(null);
               ((lf)☃x).a.a(☃xx.b(), ☃xxx.b(), ☃xxxx.b(), ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxx);
               ☃x.f(☃xxxxxxxx);
            } else {
               float ☃xxxxxxxxxx = (float)ns.g(☃xxxxx.a());
               float ☃xxxxxxxxxxx = (float)ns.g(☃xxxxxx.a());
               if (☃xxxxxxxxxxx > 90.0F || ☃xxxxxxxxxxx < -90.0F) {
                  ☃xxxxxxxxxxx = ns.g(180.0F - ☃xxxxxxxxxxx);
                  ☃xxxxxxxxxx = ns.g(☃xxxxxxxxxx + 180.0F);
               }

               ☃x.b(☃xx.a(), ☃xxx.a(), ☃xxxx.a(), ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
               ☃x.f(☃xxxxxxxxxx);
            }

            a(☃, this, "commands.tp.success.coordinates", new Object[]{☃x.e_(), ☃xx.a(), ☃xxx.a(), ☃xxxx.a()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length != 1 && ☃.length != 2 ? null : a(☃, MinecraftServer.N().K());
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
