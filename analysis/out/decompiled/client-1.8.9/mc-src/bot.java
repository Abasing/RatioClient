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
      this.f = ☃;
      this.j = ☃;
      this.k = ☃;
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
      jy ☃ = new jy("item_frame");
      bgm ☃x = this.a(☃);
      this.a(☃x, new bov(☃, "normal"));
      this.a(☃x, new bov(☃, "map"));
      this.c();
      this.d();
   }

   private void a(Collection<bov> var1) {
      for (bov ☃ : ☃) {
         try {
            bgm ☃x = this.a(☃);

            try {
               this.a(☃x, ☃);
            } catch (Exception var6) {
               c.warn("Unable to load variant: " + ☃.c() + " from " + ☃);
            }
         } catch (Exception var7) {
            c.warn("Unable to load definition " + ☃, var7);
         }
      }
   }

   private void a(bgm var1, bov var2) {
      this.i.put(☃, ☃.b(☃.c()));
   }

   private bgm a(jy var1) {
      jy ☃ = this.b(☃);
      bgm ☃x = this.t.get(☃);
      if (☃x == null) {
         List<bgm> ☃xx = Lists.newArrayList();

         try {
            for (bnh ☃xxx : this.f.b(☃)) {
               InputStream ☃xxxx = null;

               try {
                  ☃xxxx = ☃xxx.b();
                  bgm ☃xxxxx = bgm.a(new InputStreamReader(☃xxxx, Charsets.UTF_8));
                  ☃xx.add(☃xxxxx);
               } catch (Exception var13) {
                  throw new RuntimeException(
                     "Encountered an exception when loading model definition of '" + ☃ + "' from: '" + ☃xxx.a() + "' in resourcepack: '" + ☃xxx.d() + "'",
                     var13
                  );
               } finally {
                  IOUtils.closeQuietly(☃xxxx);
               }
            }
         } catch (IOException var15) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + ☃.toString(), var15);
         }

         ☃x = new bgm(☃xx);
         this.t.put(☃, ☃x);
      }

      return ☃x;
   }

   private jy b(jy var1) {
      return new jy(☃.b(), "blockstates/" + ☃.a() + ".json");
   }

   private void c() {
      for (bov ☃ : this.i.keySet()) {
         for (bgm.c ☃x : this.i.get(☃).b()) {
            jy ☃xx = ☃x.a();
            if (this.h.get(☃xx) == null) {
               try {
                  bgl ☃xxx = this.c(☃xx);
                  this.h.put(☃xx, ☃xxx);
               } catch (Exception var7) {
                  c.warn("Unable to load block model: '" + ☃xx + "' for variant: '" + ☃ + "'", var7);
               }
            }
         }
      }
   }

   private bgl c(jy var1) throws IOException {
      String ☃ = ☃.a();
      if ("builtin/generated".equals(☃)) {
         return o;
      } else if ("builtin/compass".equals(☃)) {
         return p;
      } else if ("builtin/clock".equals(☃)) {
         return q;
      } else if ("builtin/entity".equals(☃)) {
         return r;
      } else {
         Reader ☃x;
         if (☃.startsWith("builtin/")) {
            String ☃xx = ☃.substring("builtin/".length());
            String ☃xxx = d.get(☃xx);
            if (☃xxx == null) {
               throw new FileNotFoundException(☃.toString());
            }

            ☃x = new StringReader(☃xxx);
         } else {
            bnh ☃xx = this.f.a(this.d(☃));
            ☃x = new InputStreamReader(☃xx.b(), Charsets.UTF_8);
         }

         bgl var11;
         try {
            bgl ☃xx = bgl.a(☃x);
            ☃xx.b = ☃.toString();
            var11 = ☃xx;
         } finally {
            ☃x.close();
         }

         return var11;
      }
   }

   private jy d(jy var1) {
      return new jy(☃.b(), "models/" + ☃.a() + ".json");
   }

   private void d() {
      this.e();

      for (zw ☃ : zw.e) {
         for (String ☃x : this.a(☃)) {
            jy ☃xx = this.a(☃x);
            this.s.put(☃x, ☃xx);
            if (this.h.get(☃xx) == null) {
               try {
                  bgl ☃xxx = this.c(☃xx);
                  this.h.put(☃xx, ☃xxx);
               } catch (Exception var8) {
                  c.warn("Unable to load item model: '" + ☃xx + "' for item: '" + zw.e.c(☃) + "'", var8);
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
      List<String> ☃ = this.u.get(☃);
      if (☃ == null) {
         ☃ = Collections.singletonList(zw.e.c(☃).toString());
      }

      return ☃;
   }

   private jy a(String var1) {
      jy ☃ = new jy(☃);
      return new jy(☃.b(), "item/" + ☃.a());
   }

   private void f() {
      for (bov ☃ : this.i.keySet()) {
         box.a ☃x = new box.a();
         int ☃xx = 0;

         for (bgm.c ☃xxx : this.i.get(☃).b()) {
            bgl ☃xxxx = this.h.get(☃xxx.a());
            if (☃xxxx != null && ☃xxxx.d()) {
               ☃xx++;
               ☃x.a(this.a(☃xxxx, ☃xxx.b(), ☃xxx.c()), ☃xxx.d());
            } else {
               c.warn("Missing model for: " + ☃);
            }
         }

         if (☃xx == 0) {
            c.warn("No weighted models for: " + ☃);
         } else if (☃xx == 1) {
            this.n.a(☃, ☃x.b());
         } else {
            this.n.a(☃, ☃x.a());
         }
      }

      for (Entry<String, jy> ☃ : this.s.entrySet()) {
         jy ☃x = ☃.getValue();
         bov ☃xx = new bov(☃.getKey(), "inventory");
         bgl ☃xxxx = this.h.get(☃x);
         if (☃xxxx == null || !☃xxxx.d()) {
            c.warn("Missing model for: " + ☃x);
         } else if (this.c(☃xxxx)) {
            this.n.a(☃xx, new bos(☃xxxx.g()));
         } else {
            this.n.a(☃xx, this.a(☃xxxx, bor.a, false));
         }
      }
   }

   private Set<jy> g() {
      Set<jy> ☃ = Sets.newHashSet();
      List<bov> ☃x = Lists.newArrayList(this.i.keySet());
      Collections.sort(☃x, new Comparator<bov>() {
         public int a(bov var1, bov var2) {
            return ☃.toString().compareTo(☃.toString());
         }
      });

      for (bov ☃xx : ☃x) {
         bgm.d ☃xxx = this.i.get(☃xx);

         for (bgm.c ☃xxxx : ☃xxx.b()) {
            bgl ☃xxxxx = this.h.get(☃xxxx.a());
            if (☃xxxxx == null) {
               c.warn("Missing model for: " + ☃xx);
            } else {
               ☃.addAll(this.a(☃xxxxx));
            }
         }
      }

      ☃.addAll(b);
      return ☃;
   }

   private boq a(bgl var1, bor var2, boolean var3) {
      bmi ☃ = this.g.get(new jy(☃.c("particle")));
      bow.a ☃x = new bow.a(☃).a(☃);

      for (bgh ☃xx : ☃.a()) {
         for (cq ☃xxx : ☃xx.c.keySet()) {
            bgi ☃xxxx = ☃xx.c.get(☃xxx);
            bmi ☃xxxxx = this.g.get(new jy(☃.c(☃xxxx.d)));
            if (☃xxxx.b == null) {
               ☃x.a(this.a(☃xx, ☃xxxx, ☃xxxxx, ☃xxx, ☃, ☃));
            } else {
               ☃x.a(☃.a(☃xxxx.b), this.a(☃xx, ☃xxxx, ☃xxxxx, ☃xxx, ☃, ☃));
            }
         }
      }

      return ☃x.b();
   }

   private bgg a(bgh var1, bgi var2, bmi var3, cq var4, bor var5, boolean var6) {
      return this.l.a(☃.a, ☃.b, ☃, ☃, ☃, ☃, ☃.d, ☃, ☃.e);
   }

   private void h() {
      this.i();

      for (bgl ☃ : this.h.values()) {
         ☃.a(this.h);
      }

      bgl.b(this.h);
   }

   private void i() {
      Deque<jy> ☃ = Queues.newArrayDeque();
      Set<jy> ☃x = Sets.newHashSet();

      for (jy ☃xx : this.h.keySet()) {
         ☃x.add(☃xx);
         jy ☃xxx = this.h.get(☃xx).e();
         if (☃xxx != null) {
            ☃.add(☃xxx);
         }
      }

      while (!☃.isEmpty()) {
         jy ☃xxx = ☃.pop();

         try {
            if (this.h.get(☃xxx) != null) {
               continue;
            }

            bgl ☃xxxx = this.c(☃xxx);
            this.h.put(☃xxx, ☃xxxx);
            jy ☃xxxxx = ☃xxxx.e();
            if (☃xxxxx != null && !☃x.contains(☃xxxxx)) {
               ☃.add(☃xxxxx);
            }
         } catch (Exception var6) {
            c.warn("In parent chain: " + e.join(this.e(☃xxx)) + "; unable to load model: '" + ☃xxx + "'", var6);
         }

         ☃x.add(☃xxx);
      }
   }

   private List<jy> e(jy var1) {
      List<jy> ☃ = Lists.newArrayList(new jy[]{☃});
      jy ☃x = ☃;

      while ((☃x = this.f(☃x)) != null) {
         ☃.add(0, ☃x);
      }

      return ☃;
   }

   private jy f(jy var1) {
      for (Entry<jy, bgl> ☃ : this.h.entrySet()) {
         bgl ☃x = ☃.getValue();
         if (☃x != null && ☃.equals(☃x.e())) {
            return ☃.getKey();
         }
      }

      return null;
   }

   private Set<jy> a(bgl var1) {
      Set<jy> ☃ = Sets.newHashSet();

      for (bgh ☃x : ☃.a()) {
         for (bgi ☃xx : ☃x.c.values()) {
            jy ☃xxx = new jy(☃.c(☃xx.d));
            ☃.add(☃xxx);
         }
      }

      ☃.add(new jy(☃.c("particle")));
      return ☃;
   }

   private void j() {
      final Set<jy> ☃ = this.g();
      ☃.addAll(this.k());
      ☃.remove(bmh.f);
      bmb ☃x = new bmb() {
         @Override
         public void a(bmh var1x) {
            for (jy ☃xx : ☃) {
               bmi ☃x = ☃.a(☃xx);
               bot.this.g.put(☃xx, ☃x);
            }
         }
      };
      this.j.a(this.f, ☃x);
      this.g.put(new jy("missingno"), this.j.f());
   }

   private Set<jy> k() {
      Set<jy> ☃ = Sets.newHashSet();

      for (jy ☃x : this.s.values()) {
         bgl ☃xx = this.h.get(☃x);
         if (☃xx != null) {
            ☃.add(new jy(☃xx.c("particle")));
            if (this.b(☃xx)) {
               for (String ☃xxx : bgp.a) {
                  jy ☃xxxx = new jy(☃xx.c(☃xxx));
                  if (☃xx.f() == p && !bmh.f.equals(☃xxxx)) {
                     bmi.b(☃xxxx.toString());
                  } else if (☃xx.f() == q && !bmh.f.equals(☃xxxx)) {
                     bmi.a(☃xxxx.toString());
                  }

                  ☃.add(☃xxxx);
               }
            } else if (!this.c(☃xx)) {
               for (bgh ☃xxx : ☃xx.a()) {
                  for (bgi ☃xxxx : ☃xxx.c.values()) {
                     jy ☃xxxxx = new jy(☃xx.c(☃xxxx.d));
                     ☃.add(☃xxxxx);
                  }
               }
            }
         }
      }

      return ☃;
   }

   private boolean b(bgl var1) {
      if (☃ == null) {
         return false;
      } else {
         bgl ☃ = ☃.f();
         return ☃ == o || ☃ == p || ☃ == q;
      }
   }

   private boolean c(bgl var1) {
      if (☃ == null) {
         return false;
      } else {
         bgl ☃ = ☃.f();
         return ☃ == r;
      }
   }

   private void l() {
      for (jy ☃ : this.s.values()) {
         bgl ☃x = this.h.get(☃);
         if (this.b(☃x)) {
            bgl ☃xx = this.d(☃x);
            if (☃xx != null) {
               ☃xx.b = ☃.toString();
            }

            this.h.put(☃, ☃xx);
         } else if (this.c(☃x)) {
            this.h.put(☃, ☃x);
         }
      }

      for (bmi ☃x : this.g.values()) {
         if (!☃x.m()) {
            ☃x.l();
         }
      }
   }

   private bgl d(bgl var1) {
      return this.m.a(this.j, ☃);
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
