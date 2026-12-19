import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class aai extends zw {
   private Map<Integer, List<pf>> a = Maps.newHashMap();
   private static final Map<List<pf>, Integer> b = Maps.newLinkedHashMap();

   public aai() {
      this.c(1);
      this.a(true);
      this.d(0);
      this.a(yz.k);
   }

   public List<pf> h(zx var1) {
      if (snowman.n() && snowman.o().b("CustomPotionEffects", 9)) {
         List<pf> snowman = Lists.newArrayList();
         du snowmanx = snowman.o().c("CustomPotionEffects", 10);

         for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
            dn snowmanxxx = snowmanx.b(snowmanxx);
            pf snowmanxxxx = pf.b(snowmanxxx);
            if (snowmanxxxx != null) {
               snowman.add(snowmanxxxx);
            }
         }

         return snowman;
      } else {
         List<pf> snowman = this.a.get(snowman.i());
         if (snowman == null) {
            snowman = abe.b(snowman.i(), false);
            this.a.put(snowman.i(), snowman);
         }

         return snowman;
      }
   }

   public List<pf> e(int var1) {
      List<pf> snowman = this.a.get(snowman);
      if (snowman == null) {
         snowman = abe.b(snowman, false);
         this.a.put(snowman, snowman);
      }

      return snowman;
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      if (!snowman.bA.d) {
         snowman.b--;
      }

      if (!snowman.D) {
         List<pf> snowman = this.h(snowman);
         if (snowman != null) {
            for (pf snowmanx : snowman) {
               snowman.c(new pf(snowmanx));
            }
         }
      }

      snowman.b(na.ad[zw.b(this)]);
      if (!snowman.bA.d) {
         if (snowman.b <= 0) {
            return new zx(zy.bA);
         }

         snowman.bi.a(new zx(zy.bA));
      }

      return snowman;
   }

   @Override
   public int d(zx var1) {
      return 32;
   }

   @Override
   public aba e(zx var1) {
      return aba.c;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (f(snowman.i())) {
         if (!snowman.bA.d) {
            snowman.b--;
         }

         snowman.a((pk)snowman, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
         if (!snowman.D) {
            snowman.d(new xc(snowman, snowman, snowman));
         }

         snowman.b(na.ad[zw.b(this)]);
         return snowman;
      } else {
         snowman.a(snowman, this.d(snowman));
         return snowman;
      }
   }

   public static boolean f(int var0) {
      return (snowman & 16384) != 0;
   }

   public int g(int var1) {
      return abe.a(snowman, false);
   }

   @Override
   public int a(zx var1, int var2) {
      return snowman > 0 ? 16777215 : this.g(snowman.i());
   }

   public boolean h(int var1) {
      List<pf> snowman = this.e(snowman);
      if (snowman != null && !snowman.isEmpty()) {
         for (pf snowmanx : snowman) {
            if (pe.a[snowmanx.a()].b()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public String a(zx var1) {
      if (snowman.i() == 0) {
         return di.a("item.emptyPotion.name").trim();
      } else {
         String snowman = "";
         if (f(snowman.i())) {
            snowman = di.a("potion.prefix.grenade").trim() + " ";
         }

         List<pf> snowmanx = zy.bz.h(snowman);
         if (snowmanx != null && !snowmanx.isEmpty()) {
            String snowmanxx = snowmanx.get(0).g();
            snowmanxx = snowmanxx + ".postfix";
            return snowman + di.a(snowmanxx).trim();
         } else {
            String snowmanxx = abe.c(snowman.i());
            return di.a(snowmanxx).trim() + " " + super.a(snowman);
         }
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (snowman.i() != 0) {
         List<pf> snowman = zy.bz.h(snowman);
         Multimap<String, qd> snowmanx = HashMultimap.create();
         if (snowman != null && !snowman.isEmpty()) {
            for (pf snowmanxx : snowman) {
               String snowmanxxx = di.a(snowmanxx.g()).trim();
               pe snowmanxxxx = pe.a[snowmanxx.a()];
               Map<qb, qd> snowmanxxxxx = snowmanxxxx.l();
               if (snowmanxxxxx != null && snowmanxxxxx.size() > 0) {
                  for (Entry<qb, qd> snowmanxxxxxx : snowmanxxxxx.entrySet()) {
                     qd snowmanxxxxxxx = snowmanxxxxxx.getValue();
                     qd snowmanxxxxxxxx = new qd(snowmanxxxxxxx.b(), snowmanxxxx.a(snowmanxx.c(), snowmanxxxxxxx), snowmanxxxxxxx.c());
                     snowmanx.put(snowmanxxxxxx.getKey().a(), snowmanxxxxxxxx);
                  }
               }

               if (snowmanxx.c() > 0) {
                  snowmanxxx = snowmanxxx + " " + di.a("potion.potency." + snowmanxx.c()).trim();
               }

               if (snowmanxx.b() > 20) {
                  snowmanxxx = snowmanxxx + " (" + pe.a(snowmanxx) + ")";
               }

               if (snowmanxxxx.g()) {
                  snowman.add(a.m + snowmanxxx);
               } else {
                  snowman.add(a.h + snowmanxxx);
               }
            }
         } else {
            String snowmanxx = di.a("potion.empty").trim();
            snowman.add(a.h + snowmanxx);
         }

         if (!snowmanx.isEmpty()) {
            snowman.add("");
            snowman.add(a.f + di.a("potion.effects.whenDrank"));

            for (Entry<String, qd> snowmanxx : snowmanx.entries()) {
               qd snowmanxxxxxx = snowmanxx.getValue();
               double snowmanxxxxxxx = snowmanxxxxxx.d();
               double snowmanxxxxxxxx;
               if (snowmanxxxxxx.c() != 1 && snowmanxxxxxx.c() != 2) {
                  snowmanxxxxxxxx = snowmanxxxxxx.d();
               } else {
                  snowmanxxxxxxxx = snowmanxxxxxx.d() * 100.0;
               }

               if (snowmanxxxxxxx > 0.0) {
                  snowman.add(a.j + di.a("attribute.modifier.plus." + snowmanxxxxxx.c(), zx.a.format(snowmanxxxxxxxx), di.a("attribute.name." + snowmanxx.getKey())));
               } else if (snowmanxxxxxxx < 0.0) {
                  snowmanxxxxxxxx *= -1.0;
                  snowman.add(a.m + di.a("attribute.modifier.take." + snowmanxxxxxx.c(), zx.a.format(snowmanxxxxxxxx), di.a("attribute.name." + snowmanxx.getKey())));
               }
            }
         }
      }
   }

   @Override
   public boolean f(zx var1) {
      List<pf> snowman = this.h(snowman);
      return snowman != null && !snowman.isEmpty();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      super.a(snowman, snowman, snowman);
      if (b.isEmpty()) {
         for (int snowman = 0; snowman <= 15; snowman++) {
            for (int snowmanx = 0; snowmanx <= 1; snowmanx++) {
               int var6;
               if (snowmanx == 0) {
                  var6 = snowman | 8192;
               } else {
                  var6 = snowman | 16384;
               }

               for (int snowmanxx = 0; snowmanxx <= 2; snowmanxx++) {
                  int snowmanxxx = var6;
                  if (snowmanxx != 0) {
                     if (snowmanxx == 1) {
                        snowmanxxx = var6 | 32;
                     } else if (snowmanxx == 2) {
                        snowmanxxx = var6 | 64;
                     }
                  }

                  List<pf> snowmanxxxx = abe.b(snowmanxxx, false);
                  if (snowmanxxxx != null && !snowmanxxxx.isEmpty()) {
                     b.put(snowmanxxxx, snowmanxxx);
                  }
               }
            }
         }
      }

      for (int snowman : b.values()) {
         snowman.add(new zx(snowman, 1, snowman));
      }
   }
}
