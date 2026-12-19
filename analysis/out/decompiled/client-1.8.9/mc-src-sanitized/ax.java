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
      if (snowman.length < 1) {
         throw new cf("commands.replaceitem.usage");
      } else {
         boolean snowman;
         if (snowman[0].equals("entity")) {
            snowman = false;
         } else {
            if (!snowman[0].equals("block")) {
               throw new cf("commands.replaceitem.usage");
            }

            snowman = true;
         }

         int snowmanx;
         if (snowman) {
            if (snowman.length < 6) {
               throw new cf("commands.replaceitem.block.usage");
            }

            snowmanx = 4;
         } else {
            if (snowman.length < 4) {
               throw new cf("commands.replaceitem.entity.usage");
            }

            snowmanx = 2;
         }

         int snowmanxx = this.e(snowman[snowmanx++]);

         zw snowmanxxx;
         try {
            snowmanxxx = f(snowman, snowman[snowmanx]);
         } catch (cb var15) {
            if (afh.b(snowman[snowmanx]) != afi.a) {
               throw var15;
            }

            snowmanxxx = null;
         }

         snowmanx++;
         int snowmanxxxx = snowman.length > snowmanx ? a(snowman[snowmanx++], 1, 64) : 1;
         int snowmanxxxxx = snowman.length > snowmanx ? a(snowman[snowmanx++]) : 0;
         zx snowmanxxxxxx = new zx(snowmanxxx, snowmanxxxx, snowmanxxxxx);
         if (snowman.length > snowmanx) {
            String snowmanxxxxxxx = a(snowman, snowman, snowmanx).c();

            try {
               snowmanxxxxxx.d(ed.a(snowmanxxxxxxx));
            } catch (ec var14) {
               throw new bz("commands.replaceitem.tagError", var14.getMessage());
            }
         }

         if (snowmanxxxxxx.b() == null) {
            snowmanxxxxxx = null;
         }

         if (snowman) {
            snowman.a(n.a.d, 0);
            cj snowmanxxxxxxx = a(snowman, snowman, 1, false);
            adm snowmanxxxxxxxx = snowman.e();
            akw snowmanxxxxxxxxx = snowmanxxxxxxxx.s(snowmanxxxxxxx);
            if (snowmanxxxxxxxxx == null || !(snowmanxxxxxxxxx instanceof og)) {
               throw new bz("commands.replaceitem.noContainer", snowmanxxxxxxx.n(), snowmanxxxxxxx.o(), snowmanxxxxxxx.p());
            }

            og snowmanxxxxxxxxxx = (og)snowmanxxxxxxxxx;
            if (snowmanxx >= 0 && snowmanxx < snowmanxxxxxxxxxx.o_()) {
               snowmanxxxxxxxxxx.a(snowmanxx, snowmanxxxxxx);
            }
         } else {
            pk snowmanxxxxxxxxxx = b(snowman, snowman[1]);
            snowman.a(n.a.d, 0);
            if (snowmanxxxxxxxxxx instanceof wn) {
               ((wn)snowmanxxxxxxxxxx).bj.b();
            }

            if (!snowmanxxxxxxxxxx.d(snowmanxx, snowmanxxxxxx)) {
               throw new bz("commands.replaceitem.failed", snowmanxx, snowmanxxxx, snowmanxxxxxx == null ? "Air" : snowmanxxxxxx.C());
            }

            if (snowmanxxxxxxxxxx instanceof wn) {
               ((wn)snowmanxxxxxxxxxx).bj.b();
            }
         }

         snowman.a(n.a.d, snowmanxxxx);
         a(snowman, this, "commands.replaceitem.success", new Object[]{snowmanxx, snowmanxxxx, snowmanxxxxxx == null ? "Air" : snowmanxxxxxx.C()});
      }
   }

   private int e(String var1) throws bz {
      if (!a.containsKey(snowman)) {
         throw new bz("commands.generic.parameter.invalid", snowman);
      } else {
         return a.get(snowman);
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"entity", "block"});
      } else if (snowman.length == 2 && snowman[0].equals("entity")) {
         return a(snowman, this.d());
      } else if (snowman.length >= 2 && snowman.length <= 4 && snowman[0].equals("block")) {
         return a(snowman, 1, snowman);
      } else if ((snowman.length != 3 || !snowman[0].equals("entity")) && (snowman.length != 5 || !snowman[0].equals("block"))) {
         return (snowman.length != 4 || !snowman[0].equals("entity")) && (snowman.length != 6 || !snowman[0].equals("block")) ? null : a(snowman, zw.e.c());
      } else {
         return a(snowman, a.keySet());
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman.length > 0 && snowman[0].equals("entity") && snowman == 1;
   }

   static {
      for (int snowman = 0; snowman < 54; snowman++) {
         a.put("slot.container." + snowman, snowman);
      }

      for (int snowman = 0; snowman < 9; snowman++) {
         a.put("slot.hotbar." + snowman, snowman);
      }

      for (int snowman = 0; snowman < 27; snowman++) {
         a.put("slot.inventory." + snowman, 9 + snowman);
      }

      for (int snowman = 0; snowman < 27; snowman++) {
         a.put("slot.enderchest." + snowman, 200 + snowman);
      }

      for (int snowman = 0; snowman < 8; snowman++) {
         a.put("slot.villager." + snowman, 300 + snowman);
      }

      for (int snowman = 0; snowman < 15; snowman++) {
         a.put("slot.horse." + snowman, 500 + snowman);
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
