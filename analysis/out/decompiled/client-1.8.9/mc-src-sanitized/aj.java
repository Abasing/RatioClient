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
      if (snowman.length < 2) {
         throw new cf("commands.give.usage");
      } else {
         wn snowman = a(snowman, snowman[0]);
         zw snowmanx = f(snowman, snowman[1]);
         int snowmanxx = snowman.length >= 3 ? a(snowman[2], 1, 64) : 1;
         int snowmanxxx = snowman.length >= 4 ? a(snowman[3]) : 0;
         zx snowmanxxxx = new zx(snowmanx, snowmanxx, snowmanxxx);
         if (snowman.length >= 5) {
            String snowmanxxxxx = a(snowman, snowman, 4).c();

            try {
               snowmanxxxx.d(ed.a(snowmanxxxxx));
            } catch (ec var10) {
               throw new bz("commands.give.tagError", var10.getMessage());
            }
         }

         boolean snowmanxxxxx = snowman.bi.a(snowmanxxxx);
         if (snowmanxxxxx) {
            snowman.o.a((pk)snowman, "random.pop", 0.2F, ((snowman.bc().nextFloat() - snowman.bc().nextFloat()) * 0.7F + 1.0F) * 2.0F);
            snowman.bj.b();
         }

         if (snowmanxxxxx && snowmanxxxx.b <= 0) {
            snowmanxxxx.b = 1;
            snowman.a(n.a.d, snowmanxx);
            uz snowmanxxxxxx = snowman.a(snowmanxxxx, false);
            if (snowmanxxxxxx != null) {
               snowmanxxxxxx.v();
            }
         } else {
            snowman.a(n.a.d, snowmanxx - snowmanxxxx.b);
            uz snowmanxxxxxx = snowman.a(snowmanxxxx, false);
            if (snowmanxxxxxx != null) {
               snowmanxxxxxx.q();
               snowmanxxxxxx.b(snowman.e_());
            }
         }

         a(snowman, this, "commands.give.success", new Object[]{snowmanxxxx.C(), snowmanxx, snowman.e_()});
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, this.d());
      } else {
         return snowman.length == 2 ? a(snowman, zw.e.c()) : null;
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
