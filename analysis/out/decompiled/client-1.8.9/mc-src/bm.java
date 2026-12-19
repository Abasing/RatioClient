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
      if (☃.length < 1) {
         throw new cf("commands.summon.usage");
      } else {
         String ☃ = ☃[0];
         cj ☃x = ☃.c();
         aui ☃xx = ☃.d();
         double ☃xxx = ☃xx.a;
         double ☃xxxx = ☃xx.b;
         double ☃xxxxx = ☃xx.c;
         if (☃.length >= 4) {
            ☃xxx = b(☃xxx, ☃[1], true);
            ☃xxxx = b(☃xxxx, ☃[2], false);
            ☃xxxxx = b(☃xxxxx, ☃[3], true);
            ☃x = new cj(☃xxx, ☃xxxx, ☃xxxxx);
         }

         adm ☃xxxxxx = ☃.e();
         if (!☃xxxxxx.e(☃x)) {
            throw new bz("commands.summon.outOfWorld");
         } else if ("LightningBolt".equals(☃)) {
            ☃xxxxxx.c(new uv(☃xxxxxx, ☃xxx, ☃xxxx, ☃xxxxx));
            a(☃, this, "commands.summon.success", new Object[0]);
         } else {
            dn ☃xxxxxxx = new dn();
            boolean ☃xxxxxxxx = false;
            if (☃.length >= 5) {
               eu ☃xxxxxxxxx = a(☃, ☃, 4);

               try {
                  ☃xxxxxxx = ed.a(☃xxxxxxxxx.c());
                  ☃xxxxxxxx = true;
               } catch (ec var20) {
                  throw new bz("commands.summon.tagError", var20.getMessage());
               }
            }

            ☃xxxxxxx.a("id", ☃);

            pk ☃xxxxxxxxx;
            try {
               ☃xxxxxxxxx = pm.a(☃xxxxxxx, ☃xxxxxx);
            } catch (RuntimeException var19) {
               throw new bz("commands.summon.failed");
            }

            if (☃xxxxxxxxx == null) {
               throw new bz("commands.summon.failed");
            } else {
               ☃xxxxxxxxx.b(☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxxxxx.y, ☃xxxxxxxxx.z);
               if (!☃xxxxxxxx && ☃xxxxxxxxx instanceof ps) {
                  ((ps)☃xxxxxxxxx).a(☃xxxxxx.E(new cj(☃xxxxxxxxx)), null);
               }

               ☃xxxxxx.d(☃xxxxxxxxx);
               pk ☃xxxxxxxxxx = ☃xxxxxxxxx;

               for (dn ☃xxxxxxxxxxx = ☃xxxxxxx; ☃xxxxxxxxxx != null && ☃xxxxxxxxxxx.b("Riding", 10); ☃xxxxxxxxxxx = ☃xxxxxxxxxxx.m("Riding")) {
                  pk ☃xxxxxxxxxxxx = pm.a(☃xxxxxxxxxxx.m("Riding"), ☃xxxxxx);
                  if (☃xxxxxxxxxxxx != null) {
                     ☃xxxxxxxxxxxx.b(☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxxxxxxxx.y, ☃xxxxxxxxxxxx.z);
                     ☃xxxxxx.d(☃xxxxxxxxxxxx);
                     ☃xxxxxxxxxx.a(☃xxxxxxxxxxxx);
                  }

                  ☃xxxxxxxxxx = ☃xxxxxxxxxxxx;
               }

               a(☃, this, "commands.summon.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, pm.b());
      } else {
         return ☃.length > 1 && ☃.length <= 4 ? a(☃, 1, ☃) : null;
      }
   }
}
