import java.util.List;

public class bm extends i {
   @Override
   public String c() {
      return "summon";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.summon.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 1) {
         throw new cf("commands.summon.usage");
      } else {
         String snowman = snowman[0];
         cj snowmanx = snowman.c();
         aui snowmanxx = snowman.d();
         double snowmanxxx = snowmanxx.a;
         double snowmanxxxx = snowmanxx.b;
         double snowmanxxxxx = snowmanxx.c;
         if (snowman.length >= 4) {
            snowmanxxx = b(snowmanxxx, snowman[1], true);
            snowmanxxxx = b(snowmanxxxx, snowman[2], false);
            snowmanxxxxx = b(snowmanxxxxx, snowman[3], true);
            snowmanx = new cj(snowmanxxx, snowmanxxxx, snowmanxxxxx);
         }

         adm snowmanxxxxxx = snowman.e();
         if (!snowmanxxxxxx.e(snowmanx)) {
            throw new bz("commands.summon.outOfWorld");
         } else if ("LightningBolt".equals(snowman)) {
            snowmanxxxxxx.c(new uv(snowmanxxxxxx, snowmanxxx, snowmanxxxx, snowmanxxxxx));
            a(snowman, this, "commands.summon.success", new Object[0]);
         } else {
            dn snowmanxxxxxxx = new dn();
            boolean snowmanxxxxxxxx = false;
            if (snowman.length >= 5) {
               eu snowmanxxxxxxxxx = a(snowman, snowman, 4);

               try {
                  snowmanxxxxxxx = ed.a(snowmanxxxxxxxxx.c());
                  snowmanxxxxxxxx = true;
               } catch (ec var20) {
                  throw new bz("commands.summon.tagError", var20.getMessage());
               }
            }

            snowmanxxxxxxx.a("id", snowman);

            pk snowmanxxxxxxxxx;
            try {
               snowmanxxxxxxxxx = pm.a(snowmanxxxxxxx, snowmanxxxxxx);
            } catch (RuntimeException var19) {
               throw new bz("commands.summon.failed");
            }

            if (snowmanxxxxxxxxx == null) {
               throw new bz("commands.summon.failed");
            } else {
               snowmanxxxxxxxxx.b(snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxxxxx.y, snowmanxxxxxxxxx.z);
               if (!snowmanxxxxxxxx && snowmanxxxxxxxxx instanceof ps) {
                  ((ps)snowmanxxxxxxxxx).a(snowmanxxxxxx.E(new cj(snowmanxxxxxxxxx)), null);
               }

               snowmanxxxxxx.d(snowmanxxxxxxxxx);
               pk snowmanxxxxxxxxxx = snowmanxxxxxxxxx;

               for (dn snowmanxxxxxxxxxxx = snowmanxxxxxxx; snowmanxxxxxxxxxx != null && snowmanxxxxxxxxxxx.b("Riding", 10); snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx.m("Riding")) {
                  pk snowmanxxxxxxxxxxxx = pm.a(snowmanxxxxxxxxxxx.m("Riding"), snowmanxxxxxx);
                  if (snowmanxxxxxxxxxxxx != null) {
                     snowmanxxxxxxxxxxxx.b(snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxxxxxxxx.y, snowmanxxxxxxxxxxxx.z);
                     snowmanxxxxxx.d(snowmanxxxxxxxxxxxx);
                     snowmanxxxxxxxxxx.a(snowmanxxxxxxxxxxxx);
                  }

                  snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxx;
               }

               a(snowman, this, "commands.summon.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, pm.b());
      } else {
         return snowman.length > 1 && snowman.length <= 4 ? a(snowman, 1, snowman) : null;
      }
   }
}
