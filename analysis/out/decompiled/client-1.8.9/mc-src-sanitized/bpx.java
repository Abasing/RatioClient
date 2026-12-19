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
      this.c = snowman;
      this.d = snowman;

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
                        if (!snowman.isEmpty()) {
                           bpx.b.info(snowman);
                        }
                     }

                     public void importantMessage(String var1, int var2x) {
                        if (!snowman.isEmpty()) {
                           bpx.b.warn(snowman);
                        }
                     }

                     public void errorMessage(String var1, String var2x, int var3) {
                        if (!var2x.isEmpty()) {
                           bpx.b.error("Error in class '" + snowman + "'");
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
      return snowman != null && snowman != bpg.a ? this.d.a(snowman) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      if (this.f) {
         if (snowman == bpg.a) {
            this.e.setMasterVolume(snowman);
         } else {
            for (String snowman : this.k.get(snowman)) {
               bpj snowmanx = this.h.get(snowman);
               float snowmanxx = this.a(snowmanx, this.j.get(snowmanx), snowman);
               if (snowmanxx <= 0.0F) {
                  this.b(snowmanx);
               } else {
                  this.e.setVolume(snowman, snowmanxx);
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
         for (String snowman : this.h.keySet()) {
            this.e.stop(snowman);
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

      for (bpk snowman : this.l) {
         snowman.c();
         if (snowman.k()) {
            this.b(snowman);
         } else {
            String snowmanx = this.i.get(snowman);
            this.e.setVolume(snowmanx, this.a(snowman, this.j.get(snowman), this.c.a(snowman.a()).d()));
            this.e.setPitch(snowmanx, this.a(snowman, this.j.get(snowman)));
            this.e.setPosition(snowmanx, snowman.g(), snowman.h(), snowman.i());
         }
      }

      Iterator<Entry<String, bpj>> snowmanx = this.h.entrySet().iterator();

      while (snowmanx.hasNext()) {
         Entry<String, bpj> snowmanxx = snowmanx.next();
         String snowmanxxx = snowmanxx.getKey();
         bpj snowmanxxxx = snowmanxx.getValue();
         if (!this.e.playing(snowmanxxx)) {
            int snowmanxxxxx = this.n.get(snowmanxxx);
            if (snowmanxxxxx <= this.g) {
               int snowmanxxxxxx = snowmanxxxx.d();
               if (snowmanxxxx.b() && snowmanxxxxxx > 0) {
                  this.m.put(snowmanxxxx, this.g + snowmanxxxxxx);
               }

               snowmanx.remove();
               b.debug(a, "Removed channel {} because it's not playing anymore", new Object[]{snowmanxxx});
               this.e.removeSource(snowmanxxx);
               this.n.remove(snowmanxxx);
               this.j.remove(snowmanxxxx);

               try {
                  this.k.remove(this.c.a(snowmanxxxx.a()).d(), snowmanxxx);
               } catch (RuntimeException var8) {
               }

               if (snowmanxxxx instanceof bpk) {
                  this.l.remove(snowmanxxxx);
               }
            }
         }
      }

      Iterator<Entry<bpj, Integer>> snowmanxx = this.m.entrySet().iterator();

      while (snowmanxx.hasNext()) {
         Entry<bpj, Integer> snowmanxxx = snowmanxx.next();
         if (this.g >= snowmanxxx.getValue()) {
            bpj snowmanxxxx = snowmanxxx.getKey();
            if (snowmanxxxx instanceof bpk) {
               ((bpk)snowmanxxxx).c();
            }

            this.c(snowmanxxxx);
            snowmanxx.remove();
         }
      }
   }

   public boolean a(bpj var1) {
      if (!this.f) {
         return false;
      } else {
         String snowman = this.i.get(snowman);
         return snowman == null ? false : this.e.playing(snowman) || this.n.containsKey(snowman) && this.n.get(snowman) <= this.g;
      }
   }

   public void b(bpj var1) {
      if (this.f) {
         String snowman = this.i.get(snowman);
         if (snowman != null) {
            this.e.stop(snowman);
         }
      }
   }

   public void c(bpj var1) {
      if (this.f) {
         if (this.e.getMasterVolume() <= 0.0F) {
            b.debug(a, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{snowman.a()});
         } else {
            bpy snowman = this.c.a(snowman.a());
            if (snowman == null) {
               b.warn(a, "Unable to play unknown soundEvent: {}", new Object[]{snowman.a()});
            } else {
               bpw snowmanx = snowman.b();
               if (snowmanx == bpz.a) {
                  b.warn(a, "Unable to play empty soundEvent: {}", new Object[]{snowman.c()});
               } else {
                  float snowmanxx = snowman.e();
                  float snowmanxxx = 16.0F;
                  if (snowmanxx > 1.0F) {
                     snowmanxxx *= snowmanxx;
                  }

                  bpg snowmanxxxx = snowman.d();
                  float snowmanxxxxx = this.a(snowman, snowmanx, snowmanxxxx);
                  double snowmanxxxxxx = this.a(snowman, snowmanx);
                  jy snowmanxxxxxxx = snowmanx.a();
                  if (snowmanxxxxx == 0.0F) {
                     b.debug(a, "Skipped playing sound {}, volume was zero.", new Object[]{snowmanxxxxxxx});
                  } else {
                     boolean snowmanxxxxxxxx = snowman.b() && snowman.d() == 0;
                     String snowmanxxxxxxxxx = ns.a(ThreadLocalRandom.current()).toString();
                     if (snowmanx.d()) {
                        this.e.newStreamingSource(false, snowmanxxxxxxxxx, a(snowmanxxxxxxx), snowmanxxxxxxx.toString(), snowmanxxxxxxxx, snowman.g(), snowman.h(), snowman.i(), snowman.j().a(), snowmanxxx);
                     } else {
                        this.e.newSource(false, snowmanxxxxxxxxx, a(snowmanxxxxxxx), snowmanxxxxxxx.toString(), snowmanxxxxxxxx, snowman.g(), snowman.h(), snowman.i(), snowman.j().a(), snowmanxxx);
                     }

                     b.debug(a, "Playing sound {} for event {} as channel {}", new Object[]{snowmanx.a(), snowman.c(), snowmanxxxxxxxxx});
                     this.e.setPitch(snowmanxxxxxxxxx, (float)snowmanxxxxxx);
                     this.e.setVolume(snowmanxxxxxxxxx, snowmanxxxxx);
                     this.e.play(snowmanxxxxxxxxx);
                     this.n.put(snowmanxxxxxxxxx, this.g + 20);
                     this.h.put(snowmanxxxxxxxxx, snowman);
                     this.j.put(snowman, snowmanx);
                     if (snowmanxxxx != bpg.a) {
                        this.k.put(snowmanxxxx, snowmanxxxxxxxxx);
                     }

                     if (snowman instanceof bpk) {
                        this.l.add((bpk)snowman);
                     }
                  }
               }
            }
         }
      }
   }

   private float a(bpj var1, bpw var2) {
      return (float)ns.a(snowman.f() * snowman.b(), 0.5, 2.0);
   }

   private float a(bpj var1, bpw var2, bpg var3) {
      return (float)ns.a(snowman.e() * snowman.c(), 0.0, 1.0) * this.a(snowman);
   }

   public void e() {
      for (String snowman : this.h.keySet()) {
         b.debug(a, "Pausing channel {}", new Object[]{snowman});
         this.e.pause(snowman);
      }
   }

   public void f() {
      for (String snowman : this.h.keySet()) {
         b.debug(a, "Resuming channel {}", new Object[]{snowman});
         this.e.play(snowman);
      }
   }

   public void a(bpj var1, int var2) {
      this.m.put(snowman, this.g + snowman);
   }

   private static URL a(final jy var0) {
      String snowman = String.format("%s:%s:%s", "mcsounddomain", snowman.b(), snowman.a());
      URLStreamHandler snowmanx = new URLStreamHandler() {
         @Override
         protected URLConnection openConnection(URL var1) {
            return new URLConnection(snowman) {
               @Override
               public void connect() throws IOException {
               }

               @Override
               public InputStream getInputStream() throws IOException {
                  return ave.A().Q().a(snowman).b();
               }
            };
         }
      };

      try {
         return new URL(null, snowman, snowmanx);
      } catch (MalformedURLException var4) {
         throw new Error("TODO: Sanely handle url exception! :D");
      }
   }

   public void a(wn var1, float var2) {
      if (this.f && snowman != null) {
         float snowman = snowman.B + (snowman.z - snowman.B) * snowman;
         float snowmanx = snowman.A + (snowman.y - snowman.A) * snowman;
         double snowmanxx = snowman.p + (snowman.s - snowman.p) * snowman;
         double snowmanxxx = snowman.q + (snowman.t - snowman.q) * snowman + snowman.aS();
         double snowmanxxxx = snowman.r + (snowman.u - snowman.r) * snowman;
         float snowmanxxxxx = ns.b((snowmanx + 90.0F) * (float) (Math.PI / 180.0));
         float snowmanxxxxxx = ns.a((snowmanx + 90.0F) * (float) (Math.PI / 180.0));
         float snowmanxxxxxxx = ns.b(-snowman * (float) (Math.PI / 180.0));
         float snowmanxxxxxxxx = ns.a(-snowman * (float) (Math.PI / 180.0));
         float snowmanxxxxxxxxx = ns.b((-snowman + 90.0F) * (float) (Math.PI / 180.0));
         float snowmanxxxxxxxxxx = ns.a((-snowman + 90.0F) * (float) (Math.PI / 180.0));
         float snowmanxxxxxxxxxxx = snowmanxxxxx * snowmanxxxxxxx;
         float snowmanxxxxxxxxxxxx = snowmanxxxxxx * snowmanxxxxxxx;
         float snowmanxxxxxxxxxxxxx = snowmanxxxxx * snowmanxxxxxxxxx;
         float snowmanxxxxxxxxxxxxxx = snowmanxxxxxx * snowmanxxxxxxxxx;
         this.e.setListenerPosition((float)snowmanxx, (float)snowmanxxx, (float)snowmanxxxx);
         this.e.setListenerOrientation(snowmanxxxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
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
               Source snowman = (Source)this.soundLibrary.getSources().get(snowman);
               return snowman == null ? false : snowman.playing() || snowman.paused() || snowman.preLoad;
            }
         }
      }
   }
}
