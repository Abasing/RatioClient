import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bot {
   private static final Set<jy> b = Sets.newHashSet(
      new jy[]{
         new jy("blocks/water_flow"),
         new jy("blocks/water_still"),
         new jy("blocks/lava_flow"),
         new jy("blocks/lava_still"),
         new jy("blocks/destroy_stage_0"),
         new jy("blocks/destroy_stage_1"),
         new jy("blocks/destroy_stage_2"),
         new jy("blocks/destroy_stage_3"),
         new jy("blocks/destroy_stage_4"),
         new jy("blocks/destroy_stage_5"),
         new jy("blocks/destroy_stage_6"),
         new jy("blocks/destroy_stage_7"),
         new jy("blocks/destroy_stage_8"),
         new jy("blocks/destroy_stage_9"),
         new jy("items/empty_armor_slot_helmet"),
         new jy("items/empty_armor_slot_chestplate"),
         new jy("items/empty_armor_slot_leggings"),
         new jy("items/empty_armor_slot_boots")
      }
   );
   private static final Logger c = LogManager.getLogger();
   protected static final bov a = new bov("builtin/missing", "missing");
   private static final Map<String, String> d = Maps.newHashMap();
   private static final Joiner e = Joiner.on(" -> ");
   private final bni f;
   private final Map<jy, bmi> g = Maps.newHashMap();
   private final Map<jy, bgl> h = Maps.newLinkedHashMap();
   private final Map<bov, bgm.d> i = Maps.newLinkedHashMap();
   private final bmh j;
   private final bgc k;
   private final bgo l = new bgo();
   private final bgp m = new bgp();
   private dd<bov, boq> n = new dd<>();
   private static final bgl o = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final bgl p = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final bgl q = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final bgl r = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private Map<String, jy> s = Maps.newLinkedHashMap();
   private final Map<jy, bgm> t = Maps.newHashMap();
   private Map<zw, List<String>> u = Maps.newIdentityHashMap();

   public bot(bni var1, bmh var2, bgc var3) {
      this.f = snowman;
      this.j = snowman;
      this.k = snowman;
   }

   public db<bov, boq> a() {
      this.b();
      this.h();
      this.j();
      this.l();
      this.f();
      return this.n;
   }

   private void b() {
      this.a(this.k.a().a().values());
      this.i.put(a, new bgm.d(a.c(), Lists.newArrayList(new bgm.c[]{new bgm.c(new jy(a.a()), bor.a, false, 1)})));
      jy snowman = new jy("item_frame");
      bgm snowmanx = this.a(snowman);
      this.a(snowmanx, new bov(snowman, "normal"));
      this.a(snowmanx, new bov(snowman, "map"));
      this.c();
      this.d();
   }

   private void a(Collection<bov> var1) {
      for (bov snowman : snowman) {
         try {
            bgm snowmanx = this.a(snowman);

            try {
               this.a(snowmanx, snowman);
            } catch (Exception var6) {
               c.warn("Unable to load variant: " + snowman.c() + " from " + snowman);
            }
         } catch (Exception var7) {
            c.warn("Unable to load definition " + snowman, var7);
         }
      }
   }

   private void a(bgm var1, bov var2) {
      this.i.put(snowman, snowman.b(snowman.c()));
   }

   private bgm a(jy var1) {
      jy snowman = this.b(snowman);
      bgm snowmanx = this.t.get(snowman);
      if (snowmanx == null) {
         List<bgm> snowmanxx = Lists.newArrayList();

         try {
            for (bnh snowmanxxx : this.f.b(snowman)) {
               InputStream snowmanxxxx = null;

               try {
                  snowmanxxxx = snowmanxxx.b();
                  bgm snowmanxxxxx = bgm.a(new InputStreamReader(snowmanxxxx, Charsets.UTF_8));
                  snowmanxx.add(snowmanxxxxx);
               } catch (Exception var13) {
                  throw new RuntimeException(
                     "Encountered an exception when loading model definition of '" + snowman + "' from: '" + snowmanxxx.a() + "' in resourcepack: '" + snowmanxxx.d() + "'",
                     var13
                  );
               } finally {
                  IOUtils.closeQuietly(snowmanxxxx);
               }
            }
         } catch (IOException var15) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + snowman.toString(), var15);
         }

         snowmanx = new bgm(snowmanxx);
         this.t.put(snowman, snowmanx);
      }

      return snowmanx;
   }

   private jy b(jy var1) {
      return new jy(snowman.b(), "blockstates/" + snowman.a() + ".json");
   }

   private void c() {
      for (bov snowman : this.i.keySet()) {
         for (bgm.c snowmanx : this.i.get(snowman).b()) {
            jy snowmanxx = snowmanx.a();
            if (this.h.get(snowmanxx) == null) {
               try {
                  bgl snowmanxxx = this.c(snowmanxx);
                  this.h.put(snowmanxx, snowmanxxx);
               } catch (Exception var7) {
                  c.warn("Unable to load block model: '" + snowmanxx + "' for variant: '" + snowman + "'", var7);
               }
            }
         }
      }
   }

   private bgl c(jy var1) throws IOException {
      String snowman = snowman.a();
      if ("builtin/generated".equals(snowman)) {
         return o;
      } else if ("builtin/compass".equals(snowman)) {
         return p;
      } else if ("builtin/clock".equals(snowman)) {
         return q;
      } else if ("builtin/entity".equals(snowman)) {
         return r;
      } else {
         Reader snowmanx;
         if (snowman.startsWith("builtin/")) {
            String snowmanxx = snowman.substring("builtin/".length());
            String snowmanxxx = d.get(snowmanxx);
            if (snowmanxxx == null) {
               throw new FileNotFoundException(snowman.toString());
            }

            snowmanx = new StringReader(snowmanxxx);
         } else {
            bnh snowmanxx = this.f.a(this.d(snowman));
            snowmanx = new InputStreamReader(snowmanxx.b(), Charsets.UTF_8);
         }

         bgl var11;
         try {
            bgl snowmanxx = bgl.a(snowmanx);
            snowmanxx.b = snowman.toString();
            var11 = snowmanxx;
         } finally {
            snowmanx.close();
         }

         return var11;
      }
   }

   private jy d(jy var1) {
      return new jy(snowman.b(), "models/" + snowman.a() + ".json");
   }

   private void d() {
      this.e();

      for (zw snowman : zw.e) {
         for (String snowmanx : this.a(snowman)) {
            jy snowmanxx = this.a(snowmanx);
            this.s.put(snowmanx, snowmanxx);
            if (this.h.get(snowmanxx) == null) {
               try {
                  bgl snowmanxxx = this.c(snowmanxx);
                  this.h.put(snowmanxx, snowmanxxx);
               } catch (Exception var8) {
                  c.warn("Unable to load item model: '" + snowmanxx + "' for item: '" + zw.e.c(snowman) + "'", var8);
               }
            }
         }
      }
   }

   private void e() {
      this.u
         .put(zw.a(afi.b), Lists.newArrayList(new String[]{"stone", "granite", "granite_smooth", "diorite", "diorite_smooth", "andesite", "andesite_smooth"}));
      this.u.put(zw.a(afi.d), Lists.newArrayList(new String[]{"dirt", "coarse_dirt", "podzol"}));
      this.u
         .put(zw.a(afi.f), Lists.newArrayList(new String[]{"oak_planks", "spruce_planks", "birch_planks", "jungle_planks", "acacia_planks", "dark_oak_planks"}));
      this.u
         .put(
            zw.a(afi.g),
            Lists.newArrayList(new String[]{"oak_sapling", "spruce_sapling", "birch_sapling", "jungle_sapling", "acacia_sapling", "dark_oak_sapling"})
         );
      this.u.put(zw.a(afi.m), Lists.newArrayList(new String[]{"sand", "red_sand"}));
      this.u.put(zw.a(afi.r), Lists.newArrayList(new String[]{"oak_log", "spruce_log", "birch_log", "jungle_log"}));
      this.u.put(zw.a(afi.t), Lists.newArrayList(new String[]{"oak_leaves", "spruce_leaves", "birch_leaves", "jungle_leaves"}));
      this.u.put(zw.a(afi.v), Lists.newArrayList(new String[]{"sponge", "sponge_wet"}));
      this.u.put(zw.a(afi.A), Lists.newArrayList(new String[]{"sandstone", "chiseled_sandstone", "smooth_sandstone"}));
      this.u.put(zw.a(afi.cM), Lists.newArrayList(new String[]{"red_sandstone", "chiseled_red_sandstone", "smooth_red_sandstone"}));
      this.u.put(zw.a(afi.H), Lists.newArrayList(new String[]{"dead_bush", "tall_grass", "fern"}));
      this.u.put(zw.a(afi.I), Lists.newArrayList(new String[]{"dead_bush"}));
      this.u
         .put(
            zw.a(afi.L),
            Lists.newArrayList(
               new String[]{
                  "black_wool",
                  "red_wool",
                  "green_wool",
                  "brown_wool",
                  "blue_wool",
                  "purple_wool",
                  "cyan_wool",
                  "silver_wool",
                  "gray_wool",
                  "pink_wool",
                  "lime_wool",
                  "yellow_wool",
                  "light_blue_wool",
                  "magenta_wool",
                  "orange_wool",
                  "white_wool"
               }
            )
         );
      this.u.put(zw.a(afi.N), Lists.newArrayList(new String[]{"dandelion"}));
      this.u
         .put(
            zw.a(afi.O),
            Lists.newArrayList(
               new String[]{"poppy", "blue_orchid", "allium", "houstonia", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"}
            )
         );
      this.u
         .put(
            zw.a(afi.U),
            Lists.newArrayList(
               new String[]{"stone_slab", "sandstone_slab", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab"}
            )
         );
      this.u.put(zw.a(afi.cP), Lists.newArrayList(new String[]{"red_sandstone_slab"}));
      this.u
         .put(
            zw.a(afi.cG),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass",
                  "red_stained_glass",
                  "green_stained_glass",
                  "brown_stained_glass",
                  "blue_stained_glass",
                  "purple_stained_glass",
                  "cyan_stained_glass",
                  "silver_stained_glass",
                  "gray_stained_glass",
                  "pink_stained_glass",
                  "lime_stained_glass",
                  "yellow_stained_glass",
                  "light_blue_stained_glass",
                  "magenta_stained_glass",
                  "orange_stained_glass",
                  "white_stained_glass"
               }
            )
         );
      this.u
         .put(
            zw.a(afi.be),
            Lists.newArrayList(
               new String[]{
                  "stone_monster_egg",
                  "cobblestone_monster_egg",
                  "stone_brick_monster_egg",
                  "mossy_brick_monster_egg",
                  "cracked_brick_monster_egg",
                  "chiseled_brick_monster_egg"
               }
            )
         );
      this.u.put(zw.a(afi.bf), Lists.newArrayList(new String[]{"stonebrick", "mossy_stonebrick", "cracked_stonebrick", "chiseled_stonebrick"}));
      this.u.put(zw.a(afi.bM), Lists.newArrayList(new String[]{"oak_slab", "spruce_slab", "birch_slab", "jungle_slab", "acacia_slab", "dark_oak_slab"}));
      this.u.put(zw.a(afi.bZ), Lists.newArrayList(new String[]{"cobblestone_wall", "mossy_cobblestone_wall"}));
      this.u.put(zw.a(afi.cf), Lists.newArrayList(new String[]{"anvil_intact", "anvil_slightly_damaged", "anvil_very_damaged"}));
      this.u.put(zw.a(afi.cq), Lists.newArrayList(new String[]{"quartz_block", "chiseled_quartz_block", "quartz_column"}));
      this.u
         .put(
            zw.a(afi.cu),
            Lists.newArrayList(
               new String[]{
                  "black_stained_hardened_clay",
                  "red_stained_hardened_clay",
                  "green_stained_hardened_clay",
                  "brown_stained_hardened_clay",
                  "blue_stained_hardened_clay",
                  "purple_stained_hardened_clay",
                  "cyan_stained_hardened_clay",
                  "silver_stained_hardened_clay",
                  "gray_stained_hardened_clay",
                  "pink_stained_hardened_clay",
                  "lime_stained_hardened_clay",
                  "yellow_stained_hardened_clay",
                  "light_blue_stained_hardened_clay",
                  "magenta_stained_hardened_clay",
                  "orange_stained_hardened_clay",
                  "white_stained_hardened_clay"
               }
            )
         );
      this.u
         .put(
            zw.a(afi.cH),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass_pane",
                  "red_stained_glass_pane",
                  "green_stained_glass_pane",
                  "brown_stained_glass_pane",
                  "blue_stained_glass_pane",
                  "purple_stained_glass_pane",
                  "cyan_stained_glass_pane",
                  "silver_stained_glass_pane",
                  "gray_stained_glass_pane",
                  "pink_stained_glass_pane",
                  "lime_stained_glass_pane",
                  "yellow_stained_glass_pane",
                  "light_blue_stained_glass_pane",
                  "magenta_stained_glass_pane",
                  "orange_stained_glass_pane",
                  "white_stained_glass_pane"
               }
            )
         );
      this.u.put(zw.a(afi.u), Lists.newArrayList(new String[]{"acacia_leaves", "dark_oak_leaves"}));
      this.u.put(zw.a(afi.s), Lists.newArrayList(new String[]{"acacia_log", "dark_oak_log"}));
      this.u.put(zw.a(afi.cI), Lists.newArrayList(new String[]{"prismarine", "prismarine_bricks", "dark_prismarine"}));
      this.u
         .put(
            zw.a(afi.cy),
            Lists.newArrayList(
               new String[]{
                  "black_carpet",
                  "red_carpet",
                  "green_carpet",
                  "brown_carpet",
                  "blue_carpet",
                  "purple_carpet",
                  "cyan_carpet",
                  "silver_carpet",
                  "gray_carpet",
                  "pink_carpet",
                  "lime_carpet",
                  "yellow_carpet",
                  "light_blue_carpet",
                  "magenta_carpet",
                  "orange_carpet",
                  "white_carpet"
               }
            )
         );
      this.u.put(zw.a(afi.cF), Lists.newArrayList(new String[]{"sunflower", "syringa", "double_grass", "double_fern", "double_rose", "paeonia"}));
      this.u.put(zy.f, Lists.newArrayList(new String[]{"bow", "bow_pulling_0", "bow_pulling_1", "bow_pulling_2"}));
      this.u.put(zy.h, Lists.newArrayList(new String[]{"coal", "charcoal"}));
      this.u.put(zy.aR, Lists.newArrayList(new String[]{"fishing_rod", "fishing_rod_cast"}));
      this.u.put(zy.aU, Lists.newArrayList(new String[]{"cod", "salmon", "clownfish", "pufferfish"}));
      this.u.put(zy.aV, Lists.newArrayList(new String[]{"cooked_cod", "cooked_salmon"}));
      this.u
         .put(
            zy.aW,
            Lists.newArrayList(
               new String[]{
                  "dye_black",
                  "dye_red",
                  "dye_green",
                  "dye_brown",
                  "dye_blue",
                  "dye_purple",
                  "dye_cyan",
                  "dye_silver",
                  "dye_gray",
                  "dye_pink",
                  "dye_lime",
                  "dye_yellow",
                  "dye_light_blue",
                  "dye_magenta",
                  "dye_orange",
                  "dye_white"
               }
            )
         );
      this.u.put(zy.bz, Lists.newArrayList(new String[]{"bottle_drinkable", "bottle_splash"}));
      this.u.put(zy.bX, Lists.newArrayList(new String[]{"skull_skeleton", "skull_wither", "skull_zombie", "skull_char", "skull_creeper"}));
      this.u.put(zw.a(afi.bo), Lists.newArrayList(new String[]{"oak_fence_gate"}));
      this.u.put(zw.a(afi.aO), Lists.newArrayList(new String[]{"oak_fence"}));
      this.u.put(zy.aq, Lists.newArrayList(new String[]{"oak_door"}));
   }

   private List<String> a(zw var1) {
      List<String> snowman = this.u.get(snowman);
      if (snowman == null) {
         snowman = Collections.singletonList(zw.e.c(snowman).toString());
      }

      return snowman;
   }

   private jy a(String var1) {
      jy snowman = new jy(snowman);
      return new jy(snowman.b(), "item/" + snowman.a());
   }

   private void f() {
      for (bov snowman : this.i.keySet()) {
         box.a snowmanx = new box.a();
         int snowmanxx = 0;

         for (bgm.c snowmanxxx : this.i.get(snowman).b()) {
            bgl snowmanxxxx = this.h.get(snowmanxxx.a());
            if (snowmanxxxx != null && snowmanxxxx.d()) {
               snowmanxx++;
               snowmanx.a(this.a(snowmanxxxx, snowmanxxx.b(), snowmanxxx.c()), snowmanxxx.d());
            } else {
               c.warn("Missing model for: " + snowman);
            }
         }

         if (snowmanxx == 0) {
            c.warn("No weighted models for: " + snowman);
         } else if (snowmanxx == 1) {
            this.n.a(snowman, snowmanx.b());
         } else {
            this.n.a(snowman, snowmanx.a());
         }
      }

      for (Entry<String, jy> snowman : this.s.entrySet()) {
         jy snowmanx = snowman.getValue();
         bov snowmanxx = new bov(snowman.getKey(), "inventory");
         bgl snowmanxxxx = this.h.get(snowmanx);
         if (snowmanxxxx == null || !snowmanxxxx.d()) {
            c.warn("Missing model for: " + snowmanx);
         } else if (this.c(snowmanxxxx)) {
            this.n.a(snowmanxx, new bos(snowmanxxxx.g()));
         } else {
            this.n.a(snowmanxx, this.a(snowmanxxxx, bor.a, false));
         }
      }
   }

   private Set<jy> g() {
      Set<jy> snowman = Sets.newHashSet();
      List<bov> snowmanx = Lists.newArrayList(this.i.keySet());
      Collections.sort(snowmanx, new Comparator<bov>() {
         public int a(bov var1, bov var2) {
            return snowman.toString().compareTo(snowman.toString());
         }
      });

      for (bov snowmanxx : snowmanx) {
         bgm.d snowmanxxx = this.i.get(snowmanxx);

         for (bgm.c snowmanxxxx : snowmanxxx.b()) {
            bgl snowmanxxxxx = this.h.get(snowmanxxxx.a());
            if (snowmanxxxxx == null) {
               c.warn("Missing model for: " + snowmanxx);
            } else {
               snowman.addAll(this.a(snowmanxxxxx));
            }
         }
      }

      snowman.addAll(b);
      return snowman;
   }

   private boq a(bgl var1, bor var2, boolean var3) {
      bmi snowman = this.g.get(new jy(snowman.c("particle")));
      bow.a snowmanx = new bow.a(snowman).a(snowman);

      for (bgh snowmanxx : snowman.a()) {
         for (cq snowmanxxx : snowmanxx.c.keySet()) {
            bgi snowmanxxxx = snowmanxx.c.get(snowmanxxx);
            bmi snowmanxxxxx = this.g.get(new jy(snowman.c(snowmanxxxx.d)));
            if (snowmanxxxx.b == null) {
               snowmanx.a(this.a(snowmanxx, snowmanxxxx, snowmanxxxxx, snowmanxxx, snowman, snowman));
            } else {
               snowmanx.a(snowman.a(snowmanxxxx.b), this.a(snowmanxx, snowmanxxxx, snowmanxxxxx, snowmanxxx, snowman, snowman));
            }
         }
      }

      return snowmanx.b();
   }

   private bgg a(bgh var1, bgi var2, bmi var3, cq var4, bor var5, boolean var6) {
      return this.l.a(snowman.a, snowman.b, snowman, snowman, snowman, snowman, snowman.d, snowman, snowman.e);
   }

   private void h() {
      this.i();

      for (bgl snowman : this.h.values()) {
         snowman.a(this.h);
      }

      bgl.b(this.h);
   }

   private void i() {
      Deque<jy> snowman = Queues.newArrayDeque();
      Set<jy> snowmanx = Sets.newHashSet();

      for (jy snowmanxx : this.h.keySet()) {
         snowmanx.add(snowmanxx);
         jy snowmanxxx = this.h.get(snowmanxx).e();
         if (snowmanxxx != null) {
            snowman.add(snowmanxxx);
         }
      }

      while (!snowman.isEmpty()) {
         jy snowmanxxx = snowman.pop();

         try {
            if (this.h.get(snowmanxxx) != null) {
               continue;
            }

            bgl snowmanxxxx = this.c(snowmanxxx);
            this.h.put(snowmanxxx, snowmanxxxx);
            jy snowmanxxxxx = snowmanxxxx.e();
            if (snowmanxxxxx != null && !snowmanx.contains(snowmanxxxxx)) {
               snowman.add(snowmanxxxxx);
            }
         } catch (Exception var6) {
            c.warn("In parent chain: " + e.join(this.e(snowmanxxx)) + "; unable to load model: '" + snowmanxxx + "'", var6);
         }

         snowmanx.add(snowmanxxx);
      }
   }

   private List<jy> e(jy var1) {
      List<jy> snowman = Lists.newArrayList(new jy[]{snowman});
      jy snowmanx = snowman;

      while ((snowmanx = this.f(snowmanx)) != null) {
         snowman.add(0, snowmanx);
      }

      return snowman;
   }

   private jy f(jy var1) {
      for (Entry<jy, bgl> snowman : this.h.entrySet()) {
         bgl snowmanx = snowman.getValue();
         if (snowmanx != null && snowman.equals(snowmanx.e())) {
            return snowman.getKey();
         }
      }

      return null;
   }

   private Set<jy> a(bgl var1) {
      Set<jy> snowman = Sets.newHashSet();

      for (bgh snowmanx : snowman.a()) {
         for (bgi snowmanxx : snowmanx.c.values()) {
            jy snowmanxxx = new jy(snowman.c(snowmanxx.d));
            snowman.add(snowmanxxx);
         }
      }

      snowman.add(new jy(snowman.c("particle")));
      return snowman;
   }

   private void j() {
      final Set<jy> snowman = this.g();
      snowman.addAll(this.k());
      snowman.remove(bmh.f);
      bmb snowmanx = new bmb() {
         @Override
         public void a(bmh var1x) {
            for (jy snowmanxx : snowman) {
               bmi snowmanx = snowman.a(snowmanxx);
               bot.this.g.put(snowmanxx, snowmanx);
            }
         }
      };
      this.j.a(this.f, snowmanx);
      this.g.put(new jy("missingno"), this.j.f());
   }

   private Set<jy> k() {
      Set<jy> snowman = Sets.newHashSet();

      for (jy snowmanx : this.s.values()) {
         bgl snowmanxx = this.h.get(snowmanx);
         if (snowmanxx != null) {
            snowman.add(new jy(snowmanxx.c("particle")));
            if (this.b(snowmanxx)) {
               for (String snowmanxxx : bgp.a) {
                  jy snowmanxxxx = new jy(snowmanxx.c(snowmanxxx));
                  if (snowmanxx.f() == p && !bmh.f.equals(snowmanxxxx)) {
                     bmi.b(snowmanxxxx.toString());
                  } else if (snowmanxx.f() == q && !bmh.f.equals(snowmanxxxx)) {
                     bmi.a(snowmanxxxx.toString());
                  }

                  snowman.add(snowmanxxxx);
               }
            } else if (!this.c(snowmanxx)) {
               for (bgh snowmanxxx : snowmanxx.a()) {
                  for (bgi snowmanxxxx : snowmanxxx.c.values()) {
                     jy snowmanxxxxx = new jy(snowmanxx.c(snowmanxxxx.d));
                     snowman.add(snowmanxxxxx);
                  }
               }
            }
         }
      }

      return snowman;
   }

   private boolean b(bgl var1) {
      if (snowman == null) {
         return false;
      } else {
         bgl snowman = snowman.f();
         return snowman == o || snowman == p || snowman == q;
      }
   }

   private boolean c(bgl var1) {
      if (snowman == null) {
         return false;
      } else {
         bgl snowman = snowman.f();
         return snowman == r;
      }
   }

   private void l() {
      for (jy snowman : this.s.values()) {
         bgl snowmanx = this.h.get(snowman);
         if (this.b(snowmanx)) {
            bgl snowmanxx = this.d(snowmanx);
            if (snowmanxx != null) {
               snowmanxx.b = snowman.toString();
            }

            this.h.put(snowman, snowmanxx);
         } else if (this.c(snowmanx)) {
            this.h.put(snowman, snowmanx);
         }
      }

      for (bmi snowmanx : this.g.values()) {
         if (!snowmanx.m()) {
            snowmanx.l();
         }
      }
   }

   private bgl d(bgl var1) {
      return this.m.a(this.j, snowman);
   }

   static {
      d.put(
         "missing",
         "{ \"textures\": {   \"particle\": \"missingno\",   \"missingno\": \"missingno\"}, \"elements\": [ {     \"from\": [ 0, 0, 0 ],     \"to\": [ 16, 16, 16 ],     \"faces\": {         \"down\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"down\", \"texture\": \"#missingno\" },         \"up\":    { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"up\", \"texture\": \"#missingno\" },         \"north\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"north\", \"texture\": \"#missingno\" },         \"south\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"south\", \"texture\": \"#missingno\" },         \"west\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"west\", \"texture\": \"#missingno\" },         \"east\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"east\", \"texture\": \"#missingno\" }    }}]}"
      );
      o.b = "generation marker";
      p.b = "compass generation marker";
      q.b = "class generation marker";
      r.b = "block entity marker";
   }
}
