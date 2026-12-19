import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmh extends bly implements bmn {
   private static final Logger h = LogManager.getLogger();
   public static final jy f = new jy("missingno");
   public static final jy g = new jy("textures/atlas/blocks.png");
   private final List<bmi> i = Lists.newArrayList();
   private final Map<String, bmi> j = Maps.newHashMap();
   private final Map<String, bmi> k = Maps.newHashMap();
   private final String l;
   private final bmb m;
   private int n;
   private final bmi o = new bmi("missingno");

   public bmh(String var1) {
      this(snowman, null);
   }

   public bmh(String var1, bmb var2) {
      this.l = snowman;
      this.m = snowman;
   }

   private void g() {
      int[] snowman = bml.b;
      this.o.b(16);
      this.o.c(16);
      int[][] snowmanx = new int[this.n + 1][];
      snowmanx[0] = snowman;
      this.o.a(Lists.newArrayList(new int[][][]{snowmanx}));
   }

   @Override
   public void a(bni var1) throws IOException {
      if (this.m != null) {
         this.a(snowman, this.m);
      }
   }

   public void a(bni var1, bmb var2) {
      this.j.clear();
      snowman.a(this);
      this.g();
      this.c();
      this.b(snowman);
   }

   public void b(bni var1) {
      int snowman = ave.C();
      bmf snowmanx = new bmf(snowman, snowman, true, 0, this.n);
      this.k.clear();
      this.i.clear();
      int snowmanxx = Integer.MAX_VALUE;
      int snowmanxxx = 1 << this.n;

      for (Entry<String, bmi> snowmanxxxx : this.j.entrySet()) {
         bmi snowmanxxxxx = snowmanxxxx.getValue();
         jy snowmanxxxxxx = new jy(snowmanxxxxx.i());
         jy snowmanxxxxxxx = this.a(snowmanxxxxxx, 0);

         try {
            bnh snowmanxxxxxxxx = snowman.a(snowmanxxxxxxx);
            BufferedImage[] snowmanxxxxxxxxx = new BufferedImage[1 + this.n];
            snowmanxxxxxxxxx[0] = bml.a(snowmanxxxxxxxx.b());
            bon snowmanxxxxxxxxxx = snowmanxxxxxxxx.a("texture");
            if (snowmanxxxxxxxxxx != null) {
               List<Integer> snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.c();
               if (!snowmanxxxxxxxxxxx.isEmpty()) {
                  int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx[0].getWidth();
                  int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx[0].getHeight();
                  if (ns.b(snowmanxxxxxxxxxxxx) != snowmanxxxxxxxxxxxx || ns.b(snowmanxxxxxxxxxxxxx) != snowmanxxxxxxxxxxxxx) {
                     throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                  }
               }

               for (int snowmanxxxxxxxxxxxx : snowmanxxxxxxxxxxx) {
                  if (snowmanxxxxxxxxxxxx > 0 && snowmanxxxxxxxxxxxx < snowmanxxxxxxxxx.length - 1 && snowmanxxxxxxxxx[snowmanxxxxxxxxxxxx] == null) {
                     jy snowmanxxxxxxxxxxxxx = this.a(snowmanxxxxxx, snowmanxxxxxxxxxxxx);

                     try {
                        snowmanxxxxxxxxx[snowmanxxxxxxxxxxxx] = bml.a(snowman.a(snowmanxxxxxxxxxxxxx).b());
                     } catch (IOException var22) {
                        h.error("Unable to load miplevel {} from: {}", new Object[]{snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, var22});
                     }
                  }
               }
            }

            boa snowmanxxxxxxxxxxx = snowmanxxxxxxxx.a("animation");
            snowmanxxxxx.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxxx);
         } catch (RuntimeException var23) {
            h.error("Unable to parse metadata from " + snowmanxxxxxxx, var23);
            continue;
         } catch (IOException var24) {
            h.error("Using missing texture, unable to load " + snowmanxxxxxxx, var24);
            continue;
         }

         snowmanxx = Math.min(snowmanxx, Math.min(snowmanxxxxx.c(), snowmanxxxxx.d()));
         int snowmanxxxxxxxx = Math.min(Integer.lowestOneBit(snowmanxxxxx.c()), Integer.lowestOneBit(snowmanxxxxx.d()));
         if (snowmanxxxxxxxx < snowmanxxx) {
            h.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{snowmanxxxxxxx, snowmanxxxxx.c(), snowmanxxxxx.d(), ns.c(snowmanxxx), ns.c(snowmanxxxxxxxx)});
            snowmanxxx = snowmanxxxxxxxx;
         }

         snowmanx.a(snowmanxxxxx);
      }

      int snowmanxxxx = Math.min(snowmanxx, snowmanxxx);
      int snowmanxxxxx = ns.c(snowmanxxxx);
      if (snowmanxxxxx < this.n) {
         h.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.l, this.n, snowmanxxxxx, snowmanxxxx});
         this.n = snowmanxxxxx;
      }

      for (final bmi snowmanxxxxxx : this.j.values()) {
         try {
            snowmanxxxxxx.d(this.n);
         } catch (Throwable var21) {
            b snowmanxxxxxxx = b.a(var21, "Applying mipmap");
            c snowmanxxxxxxxx = snowmanxxxxxxx.a("Sprite being mipmapped");
            snowmanxxxxxxxx.a("Sprite name", new Callable<String>() {
               public String a() throws Exception {
                  return snowman.i();
               }
            });
            snowmanxxxxxxxx.a("Sprite size", new Callable<String>() {
               public String a() throws Exception {
                  return snowman.c() + " x " + snowman.d();
               }
            });
            snowmanxxxxxxxx.a("Sprite frames", new Callable<String>() {
               public String a() throws Exception {
                  return snowman.k() + " frames";
               }
            });
            snowmanxxxxxxxx.a("Mipmap levels", this.n);
            throw new e(snowmanxxxxxxx);
         }
      }

      this.o.d(this.n);
      snowmanx.a(this.o);

      try {
         snowmanx.c();
      } catch (bmg var20) {
         throw var20;
      }

      h.info("Created: {}x{} {}-atlas", new Object[]{snowmanx.a(), snowmanx.b(), this.l});
      bml.a(this.b(), this.n, snowmanx.a(), snowmanx.b());
      Map<String, bmi> snowmanxxxxxx = Maps.newHashMap(this.j);

      for (bmi snowmanxxxxxxx : snowmanx.d()) {
         String snowmanxxxxxxxx = snowmanxxxxxxx.i();
         snowmanxxxxxx.remove(snowmanxxxxxxxx);
         this.k.put(snowmanxxxxxxxx, snowmanxxxxxxx);

         try {
            bml.a(snowmanxxxxxxx.a(0), snowmanxxxxxxx.c(), snowmanxxxxxxx.d(), snowmanxxxxxxx.a(), snowmanxxxxxxx.b(), false, false);
         } catch (Throwable var19) {
            b snowmanxxxxxxxxx = b.a(var19, "Stitching texture atlas");
            c snowmanxxxxxxxxxx = snowmanxxxxxxxxx.a("Texture being stitched together");
            snowmanxxxxxxxxxx.a("Atlas path", this.l);
            snowmanxxxxxxxxxx.a("Sprite", snowmanxxxxxxx);
            throw new e(snowmanxxxxxxxxx);
         }

         if (snowmanxxxxxxx.m()) {
            this.i.add(snowmanxxxxxxx);
         }
      }

      for (bmi snowmanxxxxxxx : snowmanxxxxxx.values()) {
         snowmanxxxxxxx.a(this.o);
      }
   }

   private jy a(jy var1, int var2) {
      return snowman == 0
         ? new jy(snowman.b(), String.format("%s/%s%s", this.l, snowman.a(), ".png"))
         : new jy(snowman.b(), String.format("%s/mipmaps/%s.%d%s", this.l, snowman.a(), snowman, ".png"));
   }

   public bmi a(String var1) {
      bmi snowman = this.k.get(snowman);
      if (snowman == null) {
         snowman = this.o;
      }

      return snowman;
   }

   public void d() {
      bml.b(this.b());

      for (bmi snowman : this.i) {
         snowman.j();
      }
   }

   public bmi a(jy var1) {
      if (snowman == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         bmi snowman = this.j.get(snowman);
         if (snowman == null) {
            snowman = bmi.a(snowman);
            this.j.put(snowman.toString(), snowman);
         }

         return snowman;
      }
   }

   @Override
   public void e() {
      this.d();
   }

   public void a(int var1) {
      this.n = snowman;
   }

   public bmi f() {
      return this.o;
   }
}
