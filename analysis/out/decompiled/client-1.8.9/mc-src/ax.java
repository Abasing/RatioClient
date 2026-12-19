import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.server.MinecraftServer;

public class ax extends i {
   private static final Map<String, Integer> a = Maps.newHashMap();

   @Override
   public String c() {
      return "replaceitem";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.replaceitem.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 1) {
         throw new cf("commands.replaceitem.usage");
      } else {
         boolean ☃;
         if (☃[0].equals("entity")) {
            ☃ = false;
         } else {
            if (!☃[0].equals("block")) {
               throw new cf("commands.replaceitem.usage");
            }

            ☃ = true;
         }

         int ☃x;
         if (☃) {
            if (☃.length < 6) {
               throw new cf("commands.replaceitem.block.usage");
            }

            ☃x = 4;
         } else {
            if (☃.length < 4) {
               throw new cf("commands.replaceitem.entity.usage");
            }

            ☃x = 2;
         }

         int ☃xx = this.e(☃[☃x++]);

         zw ☃xxx;
         try {
            ☃xxx = f(☃, ☃[☃x]);
         } catch (cb var15) {
            if (afh.b(☃[☃x]) != afi.a) {
               throw var15;
            }

            ☃xxx = null;
         }

         ☃x++;
         int ☃xxxx = ☃.length > ☃x ? a(☃[☃x++], 1, 64) : 1;
         int ☃xxxxx = ☃.length > ☃x ? a(☃[☃x++]) : 0;
         zx ☃xxxxxx = new zx(☃xxx, ☃xxxx, ☃xxxxx);
         if (☃.length > ☃x) {
            String ☃xxxxxxx = a(☃, ☃, ☃x).c();

            try {
               ☃xxxxxx.d(ed.a(☃xxxxxxx));
            } catch (ec var14) {
               throw new bz("commands.replaceitem.tagError", var14.getMessage());
            }
         }

         if (☃xxxxxx.b() == null) {
            ☃xxxxxx = null;
         }

         if (☃) {
            ☃.a(n.a.d, 0);
            cj ☃xxxxxxx = a(☃, ☃, 1, false);
            adm ☃xxxxxxxx = ☃.e();
            akw ☃xxxxxxxxx = ☃xxxxxxxx.s(☃xxxxxxx);
            if (☃xxxxxxxxx == null || !(☃xxxxxxxxx instanceof og)) {
               throw new bz("commands.replaceitem.noContainer", ☃xxxxxxx.n(), ☃xxxxxxx.o(), ☃xxxxxxx.p());
            }

            og ☃xxxxxxxxxx = (og)☃xxxxxxxxx;
            if (☃xx >= 0 && ☃xx < ☃xxxxxxxxxx.o_()) {
               ☃xxxxxxxxxx.a(☃xx, ☃xxxxxx);
            }
         } else {
            pk ☃xxxxxxxxxx = b(☃, ☃[1]);
            ☃.a(n.a.d, 0);
            if (☃xxxxxxxxxx instanceof wn) {
               ((wn)☃xxxxxxxxxx).bj.b();
            }

            if (!☃xxxxxxxxxx.d(☃xx, ☃xxxxxx)) {
               throw new bz("commands.replaceitem.failed", ☃xx, ☃xxxx, ☃xxxxxx == null ? "Air" : ☃xxxxxx.C());
            }

            if (☃xxxxxxxxxx instanceof wn) {
               ((wn)☃xxxxxxxxxx).bj.b();
            }
         }

         ☃.a(n.a.d, ☃xxxx);
         a(☃, this, "commands.replaceitem.success", new Object[]{☃xx, ☃xxxx, ☃xxxxxx == null ? "Air" : ☃xxxxxx.C()});
      }
   }

   private int e(String var1) throws bz {
      if (!a.containsKey(☃)) {
         throw new bz("commands.generic.parameter.invalid", ☃);
      } else {
         return a.get(☃);
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"entity", "block"});
      } else if (☃.length == 2 && ☃[0].equals("entity")) {
         return a(☃, this.d());
      } else if (☃.length >= 2 && ☃.length <= 4 && ☃[0].equals("block")) {
         return a(☃, 1, ☃);
      } else if ((☃.length != 3 || !☃[0].equals("entity")) && (☃.length != 5 || !☃[0].equals("block"))) {
         return (☃.length != 4 || !☃[0].equals("entity")) && (☃.length != 6 || !☃[0].equals("block")) ? null : a(☃, zw.e.c());
      } else {
         return a(☃, a.keySet());
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃.length > 0 && ☃[0].equals("entity") && ☃ == 1;
   }

   static {
      for (int ☃ = 0; ☃ < 54; ☃++) {
         a.put("slot.container." + ☃, ☃);
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         a.put("slot.hotbar." + ☃, ☃);
      }

      for (int ☃ = 0; ☃ < 27; ☃++) {
         a.put("slot.inventory." + ☃, 9 + ☃);
      }

      for (int ☃ = 0; ☃ < 27; ☃++) {
         a.put("slot.enderchest." + ☃, 200 + ☃);
      }

      for (int ☃ = 0; ☃ < 8; ☃++) {
         a.put("slot.villager." + ☃, 300 + ☃);
      }

      for (int ☃ = 0; ☃ < 15; ☃++) {
         a.put("slot.horse." + ☃, 500 + ☃);
      }

      a.put("slot.weapon", 99);
      a.put("slot.armor.head", 103);
      a.put("slot.armor.chest", 102);
      a.put("slot.armor.legs", 101);
      a.put("slot.armor.feet", 100);
      a.put("slot.horse.saddle", 400);
      a.put("slot.horse.armor", 401);
      a.put("slot.horse.chest", 499);
   }
}
