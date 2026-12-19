import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class pm {
   private static final Logger b = LogManager.getLogger();
   private static final Map<String, Class<? extends pk>> c = Maps.newHashMap();
   private static final Map<Class<? extends pk>, String> d = Maps.newHashMap();
   private static final Map<Integer, Class<? extends pk>> e = Maps.newHashMap();
   private static final Map<Class<? extends pk>, Integer> f = Maps.newHashMap();
   private static final Map<String, Integer> g = Maps.newHashMap();
   public static final Map<Integer, pm.a> a = Maps.newLinkedHashMap();

   private static void a(Class<? extends pk> var0, String var1, int var2) {
      if (c.containsKey(snowman)) {
         throw new IllegalArgumentException("ID is already registered: " + snowman);
      } else if (e.containsKey(snowman)) {
         throw new IllegalArgumentException("ID is already registered: " + snowman);
      } else if (snowman == 0) {
         throw new IllegalArgumentException("Cannot register to reserved id: " + snowman);
      } else if (snowman == null) {
         throw new IllegalArgumentException("Cannot register null clazz for id: " + snowman);
      } else {
         c.put(snowman, snowman);
         d.put(snowman, snowman);
         e.put(snowman, snowman);
         f.put(snowman, snowman);
         g.put(snowman, snowman);
      }
   }

   private static void a(Class<? extends pk> var0, String var1, int var2, int var3, int var4) {
      a(snowman, snowman, snowman);
      a.put(snowman, new pm.a(snowman, snowman, snowman));
   }

   public static pk a(String var0, adm var1) {
      pk snowman = null;

      try {
         Class<? extends pk> snowmanx = c.get(snowman);
         if (snowmanx != null) {
            snowman = snowmanx.getConstructor(adm.class).newInstance(snowman);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      return snowman;
   }

   public static pk a(dn var0, adm var1) {
      pk snowman = null;
      if ("Minecart".equals(snowman.j("id"))) {
         snowman.a("id", va.a.a(snowman.f("Type")).b());
         snowman.o("Type");
      }

      try {
         Class<? extends pk> snowmanx = c.get(snowman.j("id"));
         if (snowmanx != null) {
            snowman = snowmanx.getConstructor(adm.class).newInstance(snowman);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      if (snowman != null) {
         snowman.f(snowman);
      } else {
         b.warn("Skipping Entity with id " + snowman.j("id"));
      }

      return snowman;
   }

   public static pk a(int var0, adm var1) {
      pk snowman = null;

      try {
         Class<? extends pk> snowmanx = a(snowman);
         if (snowmanx != null) {
            snowman = snowmanx.getConstructor(adm.class).newInstance(snowman);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      if (snowman == null) {
         b.warn("Skipping Entity with id " + snowman);
      }

      return snowman;
   }

   public static int a(pk var0) {
      Integer snowman = f.get(snowman.getClass());
      return snowman == null ? 0 : snowman;
   }

   public static Class<? extends pk> a(int var0) {
      return e.get(snowman);
   }

   public static String b(pk var0) {
      return d.get(snowman.getClass());
   }

   public static int a(String var0) {
      Integer snowman = g.get(snowman);
      return snowman == null ? 90 : snowman;
   }

   public static String b(int var0) {
      return d.get(a(snowman));
   }

   public static void a() {
   }

   public static List<String> b() {
      Set<String> snowman = c.keySet();
      List<String> snowmanx = Lists.newArrayList();

      for (String snowmanxx : snowman) {
         Class<? extends pk> snowmanxxx = c.get(snowmanxx);
         if ((snowmanxxx.getModifiers() & 1024) != 1024) {
            snowmanx.add(snowmanxx);
         }
      }

      snowmanx.add("LightningBolt");
      return snowmanx;
   }

   public static boolean a(pk var0, String var1) {
      String snowman = b(snowman);
      if (snowman == null && snowman instanceof wn) {
         snowman = "Player";
      } else if (snowman == null && snowman instanceof uv) {
         snowman = "LightningBolt";
      }

      return snowman.equals(snowman);
   }

   public static boolean b(String var0) {
      return "Player".equals(snowman) || b().contains(snowman);
   }

   static {
      a(uz.class, "Item", 1);
      a(pp.class, "XPOrb", 2);
      a(wz.class, "ThrownEgg", 7);
      a(up.class, "LeashKnot", 8);
      a(uq.class, "Painting", 9);
      a(wq.class, "Arrow", 10);
      a(wx.class, "Snowball", 11);
      a(wu.class, "Fireball", 12);
      a(ww.class, "SmallFireball", 13);
      a(xa.class, "ThrownEnderpearl", 14);
      a(wr.class, "EyeOfEnderSignal", 15);
      a(xc.class, "ThrownPotion", 16);
      a(xb.class, "ThrownExpBottle", 17);
      a(uo.class, "ItemFrame", 18);
      a(xd.class, "WitherSkull", 19);
      a(vj.class, "PrimedTnt", 20);
      a(uy.class, "FallingSand", 21);
      a(wt.class, "FireworksRocketEntity", 22);
      a(um.class, "ArmorStand", 30);
      a(ux.class, "Boat", 41);
      a(vg.class, va.a.a.b(), 42);
      a(vb.class, va.a.b.b(), 43);
      a(ve.class, va.a.c.b(), 44);
      a(vi.class, va.a.d.b(), 45);
      a(vf.class, va.a.f.b(), 46);
      a(vh.class, va.a.e.b(), 47);
      a(vc.class, va.a.g.b(), 40);
      a(ps.class, "Mob", 48);
      a(vv.class, "Monster", 49);
      a(vn.class, "Creeper", 50, 894731, 0);
      a(wa.class, "Skeleton", 51, 12698049, 4802889);
      a(wc.class, "Spider", 52, 3419431, 11013646);
      a(vs.class, "Giant", 53);
      a(we.class, "Zombie", 54, 44975, 7969893);
      a(wb.class, "Slime", 55, 5349438, 8306542);
      a(vr.class, "Ghast", 56, 16382457, 12369084);
      a(vw.class, "PigZombie", 57, 15373203, 5009705);
      a(vo.class, "Enderman", 58, 1447446, 0);
      a(vm.class, "CaveSpider", 59, 803406, 11013646);
      a(vz.class, "Silverfish", 60, 7237230, 3158064);
      a(vl.class, "Blaze", 61, 16167425, 16775294);
      a(vu.class, "LavaSlime", 62, 3407872, 16579584);
      a(ug.class, "EnderDragon", 63);
      a(uk.class, "WitherBoss", 64);
      a(tk.class, "Bat", 65, 4996656, 986895);
      a(wd.class, "Witch", 66, 3407872, 5349438);
      a(vp.class, "Endermite", 67, 1447446, 7237230);
      a(vt.class, "Guardian", 68, 5931634, 15826224);
      a(tt.class, "Pig", 90, 15771042, 14377823);
      a(tv.class, "Sheep", 91, 15198183, 16758197);
      a(to.class, "Cow", 92, 4470310, 10592673);
      a(tn.class, "Chicken", 93, 10592673, 16711680);
      a(tx.class, "Squid", 94, 2243405, 7375001);
      a(ua.class, "Wolf", 95, 14144467, 13545366);
      a(tr.class, "MushroomCow", 96, 10489616, 12040119);
      a(tw.class, "SnowMan", 97);
      a(ts.class, "Ozelot", 98, 15720061, 5653556);
      a(ty.class, "VillagerGolem", 99);
      a(tp.class, "EntityHorse", 100, 12623485, 15656192);
      a(tu.class, "Rabbit", 101, 10051392, 7555121);
      a(wi.class, "Villager", 120, 5651507, 12422002);
      a(uf.class, "EnderCrystal", 200);
   }

   public static class a {
      public final int a;
      public final int b;
      public final int c;
      public final mw d;
      public final mw e;

      public a(int var1, int var2, int var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = na.a(this);
         this.e = na.b(this);
      }
   }
}
