import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class na {
   protected static Map<String, mw> a = Maps.newHashMap();
   public static List<mw> b = Lists.newArrayList();
   public static List<mw> c = Lists.newArrayList();
   public static List<mu> d = Lists.newArrayList();
   public static List<mu> e = Lists.newArrayList();
   public static mw f = new mt("stat.leaveGame", new fb("stat.leaveGame")).i().h();
   public static mw g = new mt("stat.playOneMinute", new fb("stat.playOneMinute"), mw.h).i().h();
   public static mw h = new mt("stat.timeSinceDeath", new fb("stat.timeSinceDeath"), mw.h).i().h();
   public static mw i = new mt("stat.walkOneCm", new fb("stat.walkOneCm"), mw.i).i().h();
   public static mw j = new mt("stat.crouchOneCm", new fb("stat.crouchOneCm"), mw.i).i().h();
   public static mw k = new mt("stat.sprintOneCm", new fb("stat.sprintOneCm"), mw.i).i().h();
   public static mw l = new mt("stat.swimOneCm", new fb("stat.swimOneCm"), mw.i).i().h();
   public static mw m = new mt("stat.fallOneCm", new fb("stat.fallOneCm"), mw.i).i().h();
   public static mw n = new mt("stat.climbOneCm", new fb("stat.climbOneCm"), mw.i).i().h();
   public static mw o = new mt("stat.flyOneCm", new fb("stat.flyOneCm"), mw.i).i().h();
   public static mw p = new mt("stat.diveOneCm", new fb("stat.diveOneCm"), mw.i).i().h();
   public static mw q = new mt("stat.minecartOneCm", new fb("stat.minecartOneCm"), mw.i).i().h();
   public static mw r = new mt("stat.boatOneCm", new fb("stat.boatOneCm"), mw.i).i().h();
   public static mw s = new mt("stat.pigOneCm", new fb("stat.pigOneCm"), mw.i).i().h();
   public static mw t = new mt("stat.horseOneCm", new fb("stat.horseOneCm"), mw.i).i().h();
   public static mw u = new mt("stat.jump", new fb("stat.jump")).i().h();
   public static mw v = new mt("stat.drop", new fb("stat.drop")).i().h();
   public static mw w = new mt("stat.damageDealt", new fb("stat.damageDealt"), mw.j).h();
   public static mw x = new mt("stat.damageTaken", new fb("stat.damageTaken"), mw.j).h();
   public static mw y = new mt("stat.deaths", new fb("stat.deaths")).h();
   public static mw z = new mt("stat.mobKills", new fb("stat.mobKills")).h();
   public static mw A = new mt("stat.animalsBred", new fb("stat.animalsBred")).h();
   public static mw B = new mt("stat.playerKills", new fb("stat.playerKills")).h();
   public static mw C = new mt("stat.fishCaught", new fb("stat.fishCaught")).h();
   public static mw D = new mt("stat.junkFished", new fb("stat.junkFished")).h();
   public static mw E = new mt("stat.treasureFished", new fb("stat.treasureFished")).h();
   public static mw F = new mt("stat.talkedToVillager", new fb("stat.talkedToVillager")).h();
   public static mw G = new mt("stat.tradedWithVillager", new fb("stat.tradedWithVillager")).h();
   public static mw H = new mt("stat.cakeSlicesEaten", new fb("stat.cakeSlicesEaten")).h();
   public static mw I = new mt("stat.cauldronFilled", new fb("stat.cauldronFilled")).h();
   public static mw J = new mt("stat.cauldronUsed", new fb("stat.cauldronUsed")).h();
   public static mw K = new mt("stat.armorCleaned", new fb("stat.armorCleaned")).h();
   public static mw L = new mt("stat.bannerCleaned", new fb("stat.bannerCleaned")).h();
   public static mw M = new mt("stat.brewingstandInteraction", new fb("stat.brewingstandInteraction")).h();
   public static mw N = new mt("stat.beaconInteraction", new fb("stat.beaconInteraction")).h();
   public static mw O = new mt("stat.dropperInspected", new fb("stat.dropperInspected")).h();
   public static mw P = new mt("stat.hopperInspected", new fb("stat.hopperInspected")).h();
   public static mw Q = new mt("stat.dispenserInspected", new fb("stat.dispenserInspected")).h();
   public static mw R = new mt("stat.noteblockPlayed", new fb("stat.noteblockPlayed")).h();
   public static mw S = new mt("stat.noteblockTuned", new fb("stat.noteblockTuned")).h();
   public static mw T = new mt("stat.flowerPotted", new fb("stat.flowerPotted")).h();
   public static mw U = new mt("stat.trappedChestTriggered", new fb("stat.trappedChestTriggered")).h();
   public static mw V = new mt("stat.enderchestOpened", new fb("stat.enderchestOpened")).h();
   public static mw W = new mt("stat.itemEnchanted", new fb("stat.itemEnchanted")).h();
   public static mw X = new mt("stat.recordPlayed", new fb("stat.recordPlayed")).h();
   public static mw Y = new mt("stat.furnaceInteraction", new fb("stat.furnaceInteraction")).h();
   public static mw Z = new mt("stat.craftingTableInteraction", new fb("stat.workbenchInteraction")).h();
   public static mw aa = new mt("stat.chestOpened", new fb("stat.chestOpened")).h();
   public static final mw[] ab = new mw[4096];
   public static final mw[] ac = new mw[32000];
   public static final mw[] ad = new mw[32000];
   public static final mw[] ae = new mw[32000];

   public static void a() {
      c();
      d();
      e();
      b();
      mr.a();
      pm.a();
   }

   private static void b() {
      Set<zw> ☃ = Sets.newHashSet();

      for (abs ☃x : abt.a().b()) {
         if (☃x.b() != null) {
            ☃.add(☃x.b().b());
         }
      }

      for (zx ☃xx : abo.a().b().values()) {
         ☃.add(☃xx.b());
      }

      for (zw ☃xx : ☃) {
         if (☃xx != null) {
            int ☃xxx = zw.b(☃xx);
            String ☃xxxx = a(☃xx);
            if (☃xxxx != null) {
               ac[☃xxx] = new mu("stat.craftItem.", ☃xxxx, new fb("stat.craftItem", new zx(☃xx).C()), ☃xx).h();
            }
         }
      }

      a(ac);
   }

   private static void c() {
      for (afh ☃ : afh.c) {
         zw ☃x = zw.a(☃);
         if (☃x != null) {
            int ☃xx = afh.a(☃);
            String ☃xxx = a(☃x);
            if (☃xxx != null && ☃.J()) {
               ab[☃xx] = new mu("stat.mineBlock.", ☃xxx, new fb("stat.mineBlock", new zx(☃).C()), ☃x).h();
               e.add((mu)ab[☃xx]);
            }
         }
      }

      a(ab);
   }

   private static void d() {
      for (zw ☃ : zw.e) {
         if (☃ != null) {
            int ☃x = zw.b(☃);
            String ☃xx = a(☃);
            if (☃xx != null) {
               ad[☃x] = new mu("stat.useItem.", ☃xx, new fb("stat.useItem", new zx(☃).C()), ☃).h();
               if (!(☃ instanceof yo)) {
                  d.add((mu)ad[☃x]);
               }
            }
         }
      }

      a(ad);
   }

   private static void e() {
      for (zw ☃ : zw.e) {
         if (☃ != null) {
            int ☃x = zw.b(☃);
            String ☃xx = a(☃);
            if (☃xx != null && ☃.m()) {
               ae[☃x] = new mu("stat.breakItem.", ☃xx, new fb("stat.breakItem", new zx(☃).C()), ☃).h();
            }
         }
      }

      a(ae);
   }

   private static String a(zw var0) {
      jy ☃ = zw.e.c(☃);
      return ☃ != null ? ☃.toString().replace(':', '.') : null;
   }

   private static void a(mw[] var0) {
      a(☃, afi.j, afi.i);
      a(☃, afi.l, afi.k);
      a(☃, afi.aZ, afi.aU);
      a(☃, afi.am, afi.al);
      a(☃, afi.aD, afi.aC);
      a(☃, afi.bc, afi.bb);
      a(☃, afi.ck, afi.cj);
      a(☃, afi.aF, afi.aE);
      a(☃, afi.bK, afi.bJ);
      a(☃, afi.T, afi.U);
      a(☃, afi.bL, afi.bM);
      a(☃, afi.cO, afi.cP);
      a(☃, afi.c, afi.d);
      a(☃, afi.ak, afi.d);
   }

   private static void a(mw[] var0, afh var1, afh var2) {
      int ☃ = afh.a(☃);
      int ☃x = afh.a(☃);
      if (☃[☃] != null && ☃[☃x] == null) {
         ☃[☃x] = ☃[☃];
      } else {
         b.remove(☃[☃]);
         e.remove(☃[☃]);
         c.remove(☃[☃]);
         ☃[☃] = ☃[☃x];
      }
   }

   public static mw a(pm.a var0) {
      String ☃ = pm.b(☃.a);
      return ☃ == null ? null : new mw("stat.killEntity." + ☃, new fb("stat.entityKill", new fb("entity." + ☃ + ".name"))).h();
   }

   public static mw b(pm.a var0) {
      String ☃ = pm.b(☃.a);
      return ☃ == null ? null : new mw("stat.entityKilledBy." + ☃, new fb("stat.entityKilledBy", new fb("entity." + ☃ + ".name"))).h();
   }

   public static mw a(String var0) {
      return a.get(☃);
   }
}
