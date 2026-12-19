import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.SoundSystemLogger;
import paulscode.sound.Source;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class bpx {
   private static final Marker a = MarkerManager.getMarker("SOUNDS");
   private static final Logger b = LogManager.getLogger();
   private final bpz c;
   private final avh d;
   private bpx.a e;
   private boolean f;
   private int g = 0;
   private final Map<String, bpj> h = HashBiMap.create();
   private final Map<bpj, String> i = ((BiMap)this.h).inverse();
   private Map<bpj, bpw> j = Maps.newHashMap();
   private final Multimap<bpg, String> k = HashMultimap.create();
   private final List<bpk> l = Lists.newArrayList();
   private final Map<bpj, Integer> m = Maps.newHashMap();
   private final Map<String, Integer> n = Maps.newHashMap();

   public bpx(bpz var1, avh var2) {
      this.c = ☃;
      this.d = ☃;

      try {
         SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
         SoundSystemConfig.setCodec("ogg", CodecJOrbis.class);
      } catch (SoundSystemException var4) {
         b.error(a, "Error linking with the LibraryJavaSound plug-in", var4);
      }
   }

   public void a() {
      this.b();
      this.i();
   }

   private synchronized void i() {
      if (!this.f) {
         try {
            new Thread(new Runnable() {
               @Override
               public void run() {
                  SoundSystemConfig.setLogger(new SoundSystemLogger() {
                     public void message(String var1, int var2x) {
                        if (!☃.isEmpty()) {
                           bpx.b.info(☃);
                        }
                     }

                     public void importantMessage(String var1, int var2x) {
                        if (!☃.isEmpty()) {
                           bpx.b.warn(☃);
                        }
                     }

                     public void errorMessage(String var1, String var2x, int var3) {
                        if (!var2x.isEmpty()) {
                           bpx.b.error("Error in class '" + ☃ + "'");
                           bpx.b.error(var2x);
                        }
                     }
                  });
                  bpx.this.e = bpx.this.new a();
                  bpx.this.f = true;
                  bpx.this.e.setMasterVolume(bpx.this.d.a(bpg.a));
                  bpx.b.info(bpx.a, "Sound engine started");
               }
            }, "Sound Library Loader").start();
         } catch (RuntimeException var2) {
            b.error(a, "Error starting SoundSystem. Turning off sounds & music", var2);
            this.d.a(bpg.a, 0.0F);
            this.d.b();
         }
      }
   }

   private float a(bpg var1) {
      return ☃ != null && ☃ != bpg.a ? this.d.a(☃) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      if (this.f) {
         if (☃ == bpg.a) {
            this.e.setMasterVolume(☃);
         } else {
            for (String ☃ : this.k.get(☃)) {
               bpj ☃x = this.h.get(☃);
               float ☃xx = this.a(☃x, this.j.get(☃x), ☃);
               if (☃xx <= 0.0F) {
                  this.b(☃x);
               } else {
                  this.e.setVolume(☃, ☃xx);
               }
            }
         }
      }
   }

   public void b() {
      if (this.f) {
         this.c();
         this.e.cleanup();
         this.f = false;
      }
   }

   public void c() {
      if (this.f) {
         for (String ☃ : this.h.keySet()) {
            this.e.stop(☃);
         }

         this.h.clear();
         this.m.clear();
         this.l.clear();
         this.k.clear();
         this.j.clear();
         this.n.clear();
      }
   }

   public void d() {
      this.g++;

      for (bpk ☃ : this.l) {
         ☃.c();
         if (☃.k()) {
            this.b(☃);
         } else {
            String ☃x = this.i.get(☃);
            this.e.setVolume(☃x, this.a(☃, this.j.get(☃), this.c.a(☃.a()).d()));
            this.e.setPitch(☃x, this.a(☃, this.j.get(☃)));
            this.e.setPosition(☃x, ☃.g(), ☃.h(), ☃.i());
         }
      }

      Iterator<Entry<String, bpj>> ☃x = this.h.entrySet().iterator();

      while (☃x.hasNext()) {
         Entry<String, bpj> ☃xx = ☃x.next();
         String ☃xxx = ☃xx.getKey();
         bpj ☃xxxx = ☃xx.getValue();
         if (!this.e.playing(☃xxx)) {
            int ☃xxxxx = this.n.get(☃xxx);
            if (☃xxxxx <= this.g) {
               int ☃xxxxxx = ☃xxxx.d();
               if (☃xxxx.b() && ☃xxxxxx > 0) {
                  this.m.put(☃xxxx, this.g + ☃xxxxxx);
               }

               ☃x.remove();
               b.debug(a, "Removed channel {} because it's not playing anymore", new Object[]{☃xxx});
               this.e.removeSource(☃xxx);
               this.n.remove(☃xxx);
               this.j.remove(☃xxxx);

               try {
                  this.k.remove(this.c.a(☃xxxx.a()).d(), ☃xxx);
               } catch (RuntimeException var8) {
               }

               if (☃xxxx instanceof bpk) {
                  this.l.remove(☃xxxx);
               }
            }
         }
      }

      Iterator<Entry<bpj, Integer>> ☃xx = this.m.entrySet().iterator();

      while (☃xx.hasNext()) {
         Entry<bpj, Integer> ☃xxx = ☃xx.next();
         if (this.g >= ☃xxx.getValue()) {
            bpj ☃xxxx = ☃xxx.getKey();
            if (☃xxxx instanceof bpk) {
               ((bpk)☃xxxx).c();
            }

            this.c(☃xxxx);
            ☃xx.remove();
         }
      }
   }

   public boolean a(bpj var1) {
      if (!this.f) {
         return false;
      } else {
         String ☃ = this.i.get(☃);
         return ☃ == null ? false : this.e.playing(☃) || this.n.containsKey(☃) && this.n.get(☃) <= this.g;
      }
   }

   public void b(bpj var1) {
      if (this.f) {
         String ☃ = this.i.get(☃);
         if (☃ != null) {
            this.e.stop(☃);
         }
      }
   }

   public void c(bpj var1) {
      if (this.f) {
         if (this.e.getMasterVolume() <= 0.0F) {
            b.debug(a, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{☃.a()});
         } else {
            bpy ☃ = this.c.a(☃.a());
            if (☃ == null) {
               b.warn(a, "Unable to play unknown soundEvent: {}", new Object[]{☃.a()});
            } else {
               bpw ☃x = ☃.b();
               if (☃x == bpz.a) {
                  b.warn(a, "Unable to play empty soundEvent: {}", new Object[]{☃.c()});
               } else {
                  float ☃xx = ☃.e();
                  float ☃xxx = 16.0F;
                  if (☃xx > 1.0F) {
                     ☃xxx *= ☃xx;
                  }

                  bpg ☃xxxx = ☃.d();
                  float ☃xxxxx = this.a(☃, ☃x, ☃xxxx);
                  double ☃xxxxxx = this.a(☃, ☃x);
                  jy ☃xxxxxxx = ☃x.a();
                  if (☃xxxxx == 0.0F) {
                     b.debug(a, "Skipped playing sound {}, volume was zero.", new Object[]{☃xxxxxxx});
                  } else {
                     boolean ☃xxxxxxxx = ☃.b() && ☃.d() == 0;
                     String ☃xxxxxxxxx = ns.a(ThreadLocalRandom.current()).toString();
                     if (☃x.d()) {
                        this.e.newStreamingSource(false, ☃xxxxxxxxx, a(☃xxxxxxx), ☃xxxxxxx.toString(), ☃xxxxxxxx, ☃.g(), ☃.h(), ☃.i(), ☃.j().a(), ☃xxx);
                     } else {
                        this.e.newSource(false, ☃xxxxxxxxx, a(☃xxxxxxx), ☃xxxxxxx.toString(), ☃xxxxxxxx, ☃.g(), ☃.h(), ☃.i(), ☃.j().a(), ☃xxx);
                     }

                     b.debug(a, "Playing sound {} for event {} as channel {}", new Object[]{☃x.a(), ☃.c(), ☃xxxxxxxxx});
                     this.e.setPitch(☃xxxxxxxxx, (float)☃xxxxxx);
                     this.e.setVolume(☃xxxxxxxxx, ☃xxxxx);
                     this.e.play(☃xxxxxxxxx);
                     this.n.put(☃xxxxxxxxx, this.g + 20);
                     this.h.put(☃xxxxxxxxx, ☃);
                     this.j.put(☃, ☃x);
                     if (☃xxxx != bpg.a) {
                        this.k.put(☃xxxx, ☃xxxxxxxxx);
                     }

                     if (☃ instanceof bpk) {
                        this.l.add((bpk)☃);
                     }
                  }
               }
            }
         }
      }
   }

   private float a(bpj var1, bpw var2) {
      return (float)ns.a(☃.f() * ☃.b(), 0.5, 2.0);
   }

   private float a(bpj var1, bpw var2, bpg var3) {
      return (float)ns.a(☃.e() * ☃.c(), 0.0, 1.0) * this.a(☃);
   }

   public void e() {
      for (String ☃ : this.h.keySet()) {
         b.debug(a, "Pausing channel {}", new Object[]{☃});
         this.e.pause(☃);
      }
   }

   public void f() {
      for (String ☃ : this.h.keySet()) {
         b.debug(a, "Resuming channel {}", new Object[]{☃});
         this.e.play(☃);
      }
   }

   public void a(bpj var1, int var2) {
      this.m.put(☃, this.g + ☃);
   }

   private static URL a(final jy var0) {
      String ☃ = String.format("%s:%s:%s", "mcsounddomain", ☃.b(), ☃.a());
      URLStreamHandler ☃x = new URLStreamHandler() {
         @Override
         protected URLConnection openConnection(URL var1) {
            return new URLConnection(☃) {
               @Override
               public void connect() throws IOException {
               }

               @Override
               public InputStream getInputStream() throws IOException {
                  return ave.A().Q().a(☃).b();
               }
            };
         }
      };

      try {
         return new URL(null, ☃, ☃x);
      } catch (MalformedURLException var4) {
         throw new Error("TODO: Sanely handle url exception! :D");
      }
   }

   public void a(wn var1, float var2) {
      if (this.f && ☃ != null) {
         float ☃ = ☃.B + (☃.z - ☃.B) * ☃;
         float ☃x = ☃.A + (☃.y - ☃.A) * ☃;
         double ☃xx = ☃.p + (☃.s - ☃.p) * ☃;
         double ☃xxx = ☃.q + (☃.t - ☃.q) * ☃ + ☃.aS();
         double ☃xxxx = ☃.r + (☃.u - ☃.r) * ☃;
         float ☃xxxxx = ns.b((☃x + 90.0F) * (float) (Math.PI / 180.0));
         float ☃xxxxxx = ns.a((☃x + 90.0F) * (float) (Math.PI / 180.0));
         float ☃xxxxxxx = ns.b(-☃ * (float) (Math.PI / 180.0));
         float ☃xxxxxxxx = ns.a(-☃ * (float) (Math.PI / 180.0));
         float ☃xxxxxxxxx = ns.b((-☃ + 90.0F) * (float) (Math.PI / 180.0));
         float ☃xxxxxxxxxx = ns.a((-☃ + 90.0F) * (float) (Math.PI / 180.0));
         float ☃xxxxxxxxxxx = ☃xxxxx * ☃xxxxxxx;
         float ☃xxxxxxxxxxxx = ☃xxxxxx * ☃xxxxxxx;
         float ☃xxxxxxxxxxxxx = ☃xxxxx * ☃xxxxxxxxx;
         float ☃xxxxxxxxxxxxxx = ☃xxxxxx * ☃xxxxxxxxx;
         this.e.setListenerPosition((float)☃xx, (float)☃xxx, (float)☃xxxx);
         this.e.setListenerOrientation(☃xxxxxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxxxxx);
      }
   }

   class a extends SoundSystem {
      private a() {
      }

      public boolean playing(String var1) {
         synchronized (SoundSystemConfig.THREAD_SYNC) {
            if (this.soundLibrary == null) {
               return false;
            } else {
               Source ☃ = (Source)this.soundLibrary.getSources().get(☃);
               return ☃ == null ? false : ☃.playing() || ☃.paused() || ☃.preLoad;
            }
         }
      }
   }
}
