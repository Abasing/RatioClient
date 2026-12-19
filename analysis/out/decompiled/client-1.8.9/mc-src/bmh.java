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
      this(☃, null);
   }

   public bmh(String var1, bmb var2) {
      this.l = ☃;
      this.m = ☃;
   }

   private void g() {
      int[] ☃ = bml.b;
      this.o.b(16);
      this.o.c(16);
      int[][] ☃x = new int[this.n + 1][];
      ☃x[0] = ☃;
      this.o.a(Lists.newArrayList(new int[][][]{☃x}));
   }

   @Override
   public void a(bni var1) throws IOException {
      if (this.m != null) {
         this.a(☃, this.m);
      }
   }

   public void a(bni var1, bmb var2) {
      this.j.clear();
      ☃.a(this);
      this.g();
      this.c();
      this.b(☃);
   }

   public void b(bni var1) {
      int ☃ = ave.C();
      bmf ☃x = new bmf(☃, ☃, true, 0, this.n);
      this.k.clear();
      this.i.clear();
      int ☃xx = Integer.MAX_VALUE;
      int ☃xxx = 1 << this.n;

      for (Entry<String, bmi> ☃xxxx : this.j.entrySet()) {
         bmi ☃xxxxx = ☃xxxx.getValue();
         jy ☃xxxxxx = new jy(☃xxxxx.i());
         jy ☃xxxxxxx = this.a(☃xxxxxx, 0);

         try {
            bnh ☃xxxxxxxx = ☃.a(☃xxxxxxx);
            BufferedImage[] ☃xxxxxxxxx = new BufferedImage[1 + this.n];
            ☃xxxxxxxxx[0] = bml.a(☃xxxxxxxx.b());
            bon ☃xxxxxxxxxx = ☃xxxxxxxx.a("texture");
            if (☃xxxxxxxxxx != null) {
               List<Integer> ☃xxxxxxxxxxx = ☃xxxxxxxxxx.c();
               if (!☃xxxxxxxxxxx.isEmpty()) {
                  int ☃xxxxxxxxxxxx = ☃xxxxxxxxx[0].getWidth();
                  int ☃xxxxxxxxxxxxx = ☃xxxxxxxxx[0].getHeight();
                  if (ns.b(☃xxxxxxxxxxxx) != ☃xxxxxxxxxxxx || ns.b(☃xxxxxxxxxxxxx) != ☃xxxxxxxxxxxxx) {
                     throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                  }
               }

               for (int ☃xxxxxxxxxxxx : ☃xxxxxxxxxxx) {
                  if (☃xxxxxxxxxxxx > 0 && ☃xxxxxxxxxxxx < ☃xxxxxxxxx.length - 1 && ☃xxxxxxxxx[☃xxxxxxxxxxxx] == null) {
                     jy ☃xxxxxxxxxxxxx = this.a(☃xxxxxx, ☃xxxxxxxxxxxx);

                     try {
                        ☃xxxxxxxxx[☃xxxxxxxxxxxx] = bml.a(☃.a(☃xxxxxxxxxxxxx).b());
                     } catch (IOException var22) {
                        h.error("Unable to load miplevel {} from: {}", new Object[]{☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, var22});
                     }
                  }
               }
            }

            boa ☃xxxxxxxxxxx = ☃xxxxxxxx.a("animation");
            ☃xxxxx.a(☃xxxxxxxxx, ☃xxxxxxxxxxx);
         } catch (RuntimeException var23) {
            h.error("Unable to parse metadata from " + ☃xxxxxxx, var23);
            continue;
         } catch (IOException var24) {
            h.error("Using missing texture, unable to load " + ☃xxxxxxx, var24);
            continue;
         }

         ☃xx = Math.min(☃xx, Math.min(☃xxxxx.c(), ☃xxxxx.d()));
         int ☃xxxxxxxx = Math.min(Integer.lowestOneBit(☃xxxxx.c()), Integer.lowestOneBit(☃xxxxx.d()));
         if (☃xxxxxxxx < ☃xxx) {
            h.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{☃xxxxxxx, ☃xxxxx.c(), ☃xxxxx.d(), ns.c(☃xxx), ns.c(☃xxxxxxxx)});
            ☃xxx = ☃xxxxxxxx;
         }

         ☃x.a(☃xxxxx);
      }

      int ☃xxxx = Math.min(☃xx, ☃xxx);
      int ☃xxxxx = ns.c(☃xxxx);
      if (☃xxxxx < this.n) {
         h.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.l, this.n, ☃xxxxx, ☃xxxx});
         this.n = ☃xxxxx;
      }

      for (final bmi ☃xxxxxx : this.j.values()) {
         try {
            ☃xxxxxx.d(this.n);
         } catch (Throwable var21) {
            b ☃xxxxxxx = b.a(var21, "Applying mipmap");
            c ☃xxxxxxxx = ☃xxxxxxx.a("Sprite being mipmapped");
            ☃xxxxxxxx.a("Sprite name", new Callable<String>() {
               public String a() throws Exception {
                  return ☃.i();
               }
            });
            ☃xxxxxxxx.a("Sprite size", new Callable<String>() {
               public String a() throws Exception {
                  return ☃.c() + " x " + ☃.d();
               }
            });
            ☃xxxxxxxx.a("Sprite frames", new Callable<String>() {
               public String a() throws Exception {
                  return ☃.k() + " frames";
               }
            });
            ☃xxxxxxxx.a("Mipmap levels", this.n);
            throw new e(☃xxxxxxx);
         }
      }

      this.o.d(this.n);
      ☃x.a(this.o);

      try {
         ☃x.c();
      } catch (bmg var20) {
         throw var20;
      }

      h.info("Created: {}x{} {}-atlas", new Object[]{☃x.a(), ☃x.b(), this.l});
      bml.a(this.b(), this.n, ☃x.a(), ☃x.b());
      Map<String, bmi> ☃xxxxxx = Maps.newHashMap(this.j);

      for (bmi ☃xxxxxxx : ☃x.d()) {
         String ☃xxxxxxxx = ☃xxxxxxx.i();
         ☃xxxxxx.remove(☃xxxxxxxx);
         this.k.put(☃xxxxxxxx, ☃xxxxxxx);

         try {
            bml.a(☃xxxxxxx.a(0), ☃xxxxxxx.c(), ☃xxxxxxx.d(), ☃xxxxxxx.a(), ☃xxxxxxx.b(), false, false);
         } catch (Throwable var19) {
            b ☃xxxxxxxxx = b.a(var19, "Stitching texture atlas");
            c ☃xxxxxxxxxx = ☃xxxxxxxxx.a("Texture being stitched together");
            ☃xxxxxxxxxx.a("Atlas path", this.l);
            ☃xxxxxxxxxx.a("Sprite", ☃xxxxxxx);
            throw new e(☃xxxxxxxxx);
         }

         if (☃xxxxxxx.m()) {
            this.i.add(☃xxxxxxx);
         }
      }

      for (bmi ☃xxxxxxx : ☃xxxxxx.values()) {
         ☃xxxxxxx.a(this.o);
      }
   }

   private jy a(jy var1, int var2) {
      return ☃ == 0
         ? new jy(☃.b(), String.format("%s/%s%s", this.l, ☃.a(), ".png"))
         : new jy(☃.b(), String.format("%s/mipmaps/%s.%d%s", this.l, ☃.a(), ☃, ".png"));
   }

   public bmi a(String var1) {
      bmi ☃ = this.k.get(☃);
      if (☃ == null) {
         ☃ = this.o;
      }

      return ☃;
   }

   public void d() {
      bml.b(this.b());

      for (bmi ☃ : this.i) {
         ☃.j();
      }
   }

   public bmi a(jy var1) {
      if (☃ == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         bmi ☃ = this.j.get(☃);
         if (☃ == null) {
            ☃ = bmi.a(☃);
            this.j.put(☃.toString(), ☃);
         }

         return ☃;
      }
   }

   @Override
   public void e() {
      this.d();
   }

   public void a(int var1) {
      this.n = ☃;
   }

   public bmi f() {
      return this.o;
   }
}
