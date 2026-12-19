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
      if (☃.n() && ☃.o().b("CustomPotionEffects", 9)) {
         List<pf> ☃ = Lists.newArrayList();
         du ☃x = ☃.o().c("CustomPotionEffects", 10);

         for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
            dn ☃xxx = ☃x.b(☃xx);
            pf ☃xxxx = pf.b(☃xxx);
            if (☃xxxx != null) {
               ☃.add(☃xxxx);
            }
         }

         return ☃;
      } else {
         List<pf> ☃ = this.a.get(☃.i());
         if (☃ == null) {
            ☃ = abe.b(☃.i(), false);
            this.a.put(☃.i(), ☃);
         }

         return ☃;
      }
   }

   public List<pf> e(int var1) {
      List<pf> ☃ = this.a.get(☃);
      if (☃ == null) {
         ☃ = abe.b(☃, false);
         this.a.put(☃, ☃);
      }

      return ☃;
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      if (!☃.bA.d) {
         ☃.b--;
      }

      if (!☃.D) {
         List<pf> ☃ = this.h(☃);
         if (☃ != null) {
            for (pf ☃x : ☃) {
               ☃.c(new pf(☃x));
            }
         }
      }

      ☃.b(na.ad[zw.b(this)]);
      if (!☃.bA.d) {
         if (☃.b <= 0) {
            return new zx(zy.bA);
         }

         ☃.bi.a(new zx(zy.bA));
      }

      return ☃;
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
      if (f(☃.i())) {
         if (!☃.bA.d) {
            ☃.b--;
         }

         ☃.a((pk)☃, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
         if (!☃.D) {
            ☃.d(new xc(☃, ☃, ☃));
         }

         ☃.b(na.ad[zw.b(this)]);
         return ☃;
      } else {
         ☃.a(☃, this.d(☃));
         return ☃;
      }
   }

   public static boolean f(int var0) {
      return (☃ & 16384) != 0;
   }

   public int g(int var1) {
      return abe.a(☃, false);
   }

   @Override
   public int a(zx var1, int var2) {
      return ☃ > 0 ? 16777215 : this.g(☃.i());
   }

   public boolean h(int var1) {
      List<pf> ☃ = this.e(☃);
      if (☃ != null && !☃.isEmpty()) {
         for (pf ☃x : ☃) {
            if (pe.a[☃x.a()].b()) {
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
      if (☃.i() == 0) {
         return di.a("item.emptyPotion.name").trim();
      } else {
         String ☃ = "";
         if (f(☃.i())) {
            ☃ = di.a("potion.prefix.grenade").trim() + " ";
         }

         List<pf> ☃x = zy.bz.h(☃);
         if (☃x != null && !☃x.isEmpty()) {
            String ☃xx = ☃x.get(0).g();
            ☃xx = ☃xx + ".postfix";
            return ☃ + di.a(☃xx).trim();
         } else {
            String ☃xx = abe.c(☃.i());
            return di.a(☃xx).trim() + " " + super.a(☃);
         }
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (☃.i() != 0) {
         List<pf> ☃ = zy.bz.h(☃);
         Multimap<String, qd> ☃x = HashMultimap.create();
         if (☃ != null && !☃.isEmpty()) {
            for (pf ☃xx : ☃) {
               String ☃xxx = di.a(☃xx.g()).trim();
               pe ☃xxxx = pe.a[☃xx.a()];
               Map<qb, qd> ☃xxxxx = ☃xxxx.l();
               if (☃xxxxx != null && ☃xxxxx.size() > 0) {
                  for (Entry<qb, qd> ☃xxxxxx : ☃xxxxx.entrySet()) {
                     qd ☃xxxxxxx = ☃xxxxxx.getValue();
                     qd ☃xxxxxxxx = new qd(☃xxxxxxx.b(), ☃xxxx.a(☃xx.c(), ☃xxxxxxx), ☃xxxxxxx.c());
                     ☃x.put(☃xxxxxx.getKey().a(), ☃xxxxxxxx);
                  }
               }

               if (☃xx.c() > 0) {
                  ☃xxx = ☃xxx + " " + di.a("potion.potency." + ☃xx.c()).trim();
               }

               if (☃xx.b() > 20) {
                  ☃xxx = ☃xxx + " (" + pe.a(☃xx) + ")";
               }

               if (☃xxxx.g()) {
                  ☃.add(a.m + ☃xxx);
               } else {
                  ☃.add(a.h + ☃xxx);
               }
            }
         } else {
            String ☃xx = di.a("potion.empty").trim();
            ☃.add(a.h + ☃xx);
         }

         if (!☃x.isEmpty()) {
            ☃.add("");
            ☃.add(a.f + di.a("potion.effects.whenDrank"));

            for (Entry<String, qd> ☃xx : ☃x.entries()) {
               qd ☃xxxxxx = ☃xx.getValue();
               double ☃xxxxxxx = ☃xxxxxx.d();
               double ☃xxxxxxxx;
               if (☃xxxxxx.c() != 1 && ☃xxxxxx.c() != 2) {
                  ☃xxxxxxxx = ☃xxxxxx.d();
               } else {
                  ☃xxxxxxxx = ☃xxxxxx.d() * 100.0;
               }

               if (☃xxxxxxx > 0.0) {
                  ☃.add(a.j + di.a("attribute.modifier.plus." + ☃xxxxxx.c(), zx.a.format(☃xxxxxxxx), di.a("attribute.name." + ☃xx.getKey())));
               } else if (☃xxxxxxx < 0.0) {
                  ☃xxxxxxxx *= -1.0;
                  ☃.add(a.m + di.a("attribute.modifier.take." + ☃xxxxxx.c(), zx.a.format(☃xxxxxxxx), di.a("attribute.name." + ☃xx.getKey())));
               }
            }
         }
      }
   }

   @Override
   public boolean f(zx var1) {
      List<pf> ☃ = this.h(☃);
      return ☃ != null && !☃.isEmpty();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      super.a(☃, ☃, ☃);
      if (b.isEmpty()) {
         for (int ☃ = 0; ☃ <= 15; ☃++) {
            for (int ☃x = 0; ☃x <= 1; ☃x++) {
               int var6;
               if (☃x == 0) {
                  var6 = ☃ | 8192;
               } else {
                  var6 = ☃ | 16384;
               }

               for (int ☃xx = 0; ☃xx <= 2; ☃xx++) {
                  int ☃xxx = var6;
                  if (☃xx != 0) {
                     if (☃xx == 1) {
                        ☃xxx = var6 | 32;
                     } else if (☃xx == 2) {
                        ☃xxx = var6 | 64;
                     }
                  }

                  List<pf> ☃xxxx = abe.b(☃xxx, false);
                  if (☃xxxx != null && !☃xxxx.isEmpty()) {
                     b.put(☃xxxx, ☃xxx);
                  }
               }
            }
         }
      }

      for (int ☃ : b.values()) {
         ☃.add(new zx(☃, 1, ☃));
      }
   }
}
