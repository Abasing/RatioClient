import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Maps;
import java.util.Map;
import org.apache.logging.log4j.LogManager;

public enum el {
   a(-1) {
      {
         this.a(fg.a, jc.class);
      }
   },
   b(0) {
      {
         this.a(fg.b, gn.class);
         this.a(fg.b, gt.class);
         this.a(fg.b, fy.class);
         this.a(fg.b, hu.class);
         this.a(fg.b, hn.class);
         this.a(fg.b, ht.class);
         this.a(fg.b, hp.class);
         this.a(fg.b, he.class);
         this.a(fg.b, fi.class);
         this.a(fg.b, hi.class);
         this.a(fg.b, ha.class);
         this.a(fg.b, fq.class);
         this.a(fg.b, fp.class);
         this.a(fg.b, hy.class);
         this.a(fg.b, fk.class);
         this.a(fg.b, fn.class);
         this.a(fg.b, fo.class);
         this.a(fg.b, fl.class);
         this.a(fg.b, hm.class);
         this.a(fg.b, hb.class);
         this.a(fg.b, gv.class);
         this.a(fg.b, gv.a.class);
         this.a(fg.b, gv.c.class);
         this.a(fg.b, gv.b.class);
         this.a(fg.b, hz.class);
         this.a(fg.b, hf.class);
         this.a(fg.b, gi.class);
         this.a(fg.b, hl.class);
         this.a(fg.b, hk.class);
         this.a(fg.b, ib.class);
         this.a(fg.b, hc.class);
         this.a(fg.b, ho.class);
         this.a(fg.b, ia.class);
         this.a(fg.b, go.class);
         this.a(fg.b, fz.class);
         this.a(fg.b, fv.class);
         this.a(fg.b, fu.class);
         this.a(fg.b, fs.class);
         this.a(fg.b, gp.class);
         this.a(fg.b, gk.class);
         this.a(fg.b, gq.class);
         this.a(fg.b, gs.class);
         this.a(fg.b, gr.class);
         this.a(fg.b, gm.class);
         this.a(fg.b, fm.class);
         this.a(fg.b, gc.class);
         this.a(fg.b, gb.class);
         this.a(fg.b, gf.class);
         this.a(fg.b, gd.class);
         this.a(fg.b, ge.class);
         this.a(fg.b, ga.class);
         this.a(fg.b, hw.class);
         this.a(fg.b, gu.class);
         this.a(fg.b, ft.class);
         this.a(fg.b, gw.class);
         this.a(fg.b, fr.class);
         this.a(fg.b, gz.class);
         this.a(fg.b, gx.class);
         this.a(fg.b, fx.class);
         this.a(fg.b, hq.class);
         this.a(fg.b, hs.class);
         this.a(fg.b, hj.class);
         this.a(fg.b, hr.class);
         this.a(fg.b, gg.class);
         this.a(fg.b, gh.class);
         this.a(fg.b, fw.class);
         this.a(fg.b, gy.class);
         this.a(fg.b, hh.class);
         this.a(fg.b, hg.class);
         this.a(fg.b, hv.class);
         this.a(fg.b, gl.class);
         this.a(fg.b, hx.class);
         this.a(fg.b, hd.class);
         this.a(fg.b, gj.class);
         this.a(fg.a, io.class);
         this.a(fg.a, ie.class);
         this.a(fg.a, in.class);
         this.a(fg.a, ip.class);
         this.a(fg.a, ip.a.class);
         this.a(fg.a, ip.c.class);
         this.a(fg.a, ip.b.class);
         this.a(fg.a, ir.class);
         this.a(fg.a, ja.class);
         this.a(fg.a, iv.class);
         this.a(fg.a, iy.class);
         this.a(fg.a, is.class);
         this.a(fg.a, it.class);
         this.a(fg.a, il.class);
         this.a(fg.a, ik.class);
         this.a(fg.a, ii.class);
         this.a(fg.a, iw.class);
         this.a(fg.a, ij.class);
         this.a(fg.a, ix.class);
         this.a(fg.a, iq.class);
         this.a(fg.a, id.class);
         this.a(fg.a, ih.class);
         this.a(fg.a, ig.class);
         this.a(fg.a, im.class);
         this.a(fg.a, iz.class);
         this.a(fg.a, iu.class);
      }
   },
   c(1) {
      {
         this.a(fg.a, jv.class);
         this.a(fg.b, jr.class);
         this.a(fg.a, ju.class);
         this.a(fg.b, jq.class);
      }
   },
   d(2) {
      {
         this.a(fg.b, jj.class);
         this.a(fg.b, jh.class);
         this.a(fg.b, jg.class);
         this.a(fg.b, ji.class);
         this.a(fg.a, jl.class);
         this.a(fg.a, jm.class);
      }
   };

   private static int e = -1;
   private static int f = 2;
   private static final el[] g = new el[f - e + 1];
   private static final Map<Class<? extends ff>, el> h = Maps.newHashMap();
   private final int i;
   private final Map<fg, BiMap<Integer, Class<? extends ff>>> j = Maps.newEnumMap(fg.class);

   private el(int var3) {
      this.i = snowman;
   }

   protected el a(fg var1, Class<? extends ff> var2) {
      BiMap<Integer, Class<? extends ff>> snowman = this.j.get(snowman);
      if (snowman == null) {
         snowman = HashBiMap.create();
         this.j.put(snowman, snowman);
      }

      if (snowman.containsValue(snowman)) {
         String snowmanx = snowman + " packet " + snowman + " is already known to ID " + snowman.inverse().get(snowman);
         LogManager.getLogger().fatal(snowmanx);
         throw new IllegalArgumentException(snowmanx);
      } else {
         snowman.put(snowman.size(), snowman);
         return this;
      }
   }

   public Integer a(fg var1, ff var2) {
      return (Integer)this.j.get(snowman).inverse().get(snowman.getClass());
   }

   public ff a(fg var1, int var2) throws IllegalAccessException, InstantiationException {
      Class<? extends ff> snowman = (Class<? extends ff>)this.j.get(snowman).get(snowman);
      return snowman == null ? null : snowman.newInstance();
   }

   public int a() {
      return this.i;
   }

   public static el a(int var0) {
      return snowman >= e && snowman <= f ? g[snowman - e] : null;
   }

   public static el a(ff var0) {
      return h.get(snowman.getClass());
   }

   static {
      for (el snowman : values()) {
         int snowmanx = snowman.a();
         if (snowmanx < e || snowmanx > f) {
            throw new Error("Invalid protocol ID " + Integer.toString(snowmanx));
         }

         g[snowmanx - e] = snowman;

         for (fg snowmanxx : snowman.j.keySet()) {
            for (Class<? extends ff> snowmanxxx : snowman.j.get(snowmanxx).values()) {
               if (h.containsKey(snowmanxxx) && h.get(snowmanxxx) != snowman) {
                  throw new Error("Packet " + snowmanxxx + " is already assigned to protocol " + h.get(snowmanxxx) + " - can't reassign to " + snowman);
               }

               try {
                  snowmanxxx.newInstance();
               } catch (Throwable var10) {
                  throw new Error("Packet " + snowmanxxx + " fails instantiation checks! " + snowmanxxx);
               }

               h.put(snowmanxxx, snowman);
            }
         }
      }
   }
}
