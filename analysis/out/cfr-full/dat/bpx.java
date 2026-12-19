/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bpg
 *  bpj
 *  bpk
 *  bpw
 *  bpy
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  io.netty.util.internal.ThreadLocalRandom
 *  jy
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 *  paulscode.sound.SoundSystem
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.SoundSystemException
 *  paulscode.sound.SoundSystemLogger
 *  paulscode.sound.Source
 *  paulscode.sound.codecs.CodecJOrbis
 *  paulscode.sound.libraries.LibraryLWJGLOpenAL
 */
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.badlion.a.Yl;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.fR;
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
    private static final Marker a = MarkerManager.getMarker((String)"SOUNDS");
    private static final Logger b = LogManager.getLogger();
    private final bpz c;
    private final avh d;
    private a e;
    private boolean f;
    private int g = 0;
    private final Map<String, bpj> h = HashBiMap.create();
    private final Map<bpj, String> i = ((BiMap)this.h).inverse();
    private Map<bpj, bpw> j = Maps.newHashMap();
    private final Multimap<bpg, String> k = HashMultimap.create();
    private final List<bpk> l = Lists.newArrayList();
    private final Map<bpj, Integer> m = Maps.newHashMap();
    private final Map<String, Integer> n = Maps.newHashMap();

    public bpx(bpz bpz2, avh avh2) {
        this.c = bpz2;
        this.d = avh2;
        try {
            SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
            SoundSystemConfig.setCodec((String)"ogg", CodecJOrbis.class);
        }
        catch (SoundSystemException soundSystemException) {
            b.error(a, "Error linking with the LibraryJavaSound plug-in", (Throwable)soundSystemException);
        }
    }

    public void a() {
        this.b();
        this.i();
    }

    private synchronized void i() {
        if (!this.f) {
            try {
                new Thread(new Runnable(){

                    @Override
                    public void run() {
                        SoundSystemConfig.setLogger((SoundSystemLogger)new SoundSystemLogger(){

                            public void message(String string, int n2) {
                                if (!string.isEmpty()) {
                                    b.info(string);
                                }
                            }

                            public void importantMessage(String string, int n2) {
                                if (!string.isEmpty()) {
                                    b.warn(string);
                                }
                            }

                            public void errorMessage(String string, String string2, int n2) {
                                if (!string2.isEmpty()) {
                                    b.error("Error in class '" + string + "'");
                                    b.error(string2);
                                }
                            }
                        });
                        bpx bpx2 = bpx.this;
                        bpx2.getClass();
                        bpx.this.e = bpx2.new a();
                        bpx.this.f = true;
                        bpx.this.e.setMasterVolume(bpx.this.d.a(bpg.a));
                        b.info(a, "Sound engine started");
                    }
                }, "Sound Library Loader").start();
            }
            catch (RuntimeException runtimeException) {
                b.error(a, "Error starting SoundSystem. Turning off sounds & music", (Throwable)runtimeException);
                this.d.a(bpg.a, 0.0f);
                this.d.b();
            }
        }
    }

    private float a(bpg bpg2) {
        return bpg2 != null && bpg2 != bpg.a ? this.d.a(bpg2) : 1.0f;
    }

    public void a(bpg bpg2, float f2) {
        if (this.f) {
            if (bpg2 == bpg.a) {
                this.e.setMasterVolume(f2);
            } else {
                for (String string : this.k.get((Object)bpg2)) {
                    bpj bpj2 = this.h.get(string);
                    float f3 = this.a(bpj2, this.j.get(bpj2), bpg2);
                    if (f3 <= 0.0f) {
                        this.b(bpj2);
                        continue;
                    }
                    this.e.setVolume(string, f3);
                }
            }
        }
    }

    public void b() {
        if (this.f) {
            this.c();
            boolean bl2 = false;
            if (ave.A().B) {
                try {
                    bl2 = this.e.switchLibrary(LibraryLWJGLOpenAL.class);
                    if (bl2) {
                        this.e.setMasterVolume(this.d.a(bpg.a));
                    }
                }
                catch (SoundSystemException soundSystemException) {
                    b.error("Unable to re-initialize sound library", (Throwable)soundSystemException);
                }
            }
            if (!bl2) {
                this.f = false;
                this.e.cleanup();
            }
        }
    }

    public void c() {
        if (this.f) {
            for (String string : this.h.keySet()) {
                this.e.stop(string);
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
        bpj bpj2;
        Map.Entry<bpj, Integer> entry;
        ++this.g;
        for (bpk object22 : this.l) {
            object22.c();
            if (object22.k()) {
                this.b((bpj)object22);
                continue;
            }
            entry = this.i.get(object22);
            this.e.setVolume((String)((Object)entry), this.a((bpj)object22, this.j.get(object22), this.c.a(object22.a()).d()));
            this.e.setPitch((String)((Object)entry), this.a((bpj)object22, this.j.get(object22)));
            this.e.setPosition((String)((Object)entry), object22.g(), object22.h(), object22.i());
        }
        Iterator<Object> iterator = this.h.entrySet().iterator();
        while (iterator.hasNext()) {
            int n2;
            Map.Entry entry2 = (Map.Entry)iterator.next();
            entry = (String)entry2.getKey();
            bpj2 = (bpj)entry2.getValue();
            if (this.e.playing((String)((Object)entry)) || (n2 = this.n.get(entry).intValue()) > this.g) continue;
            int n3 = bpj2.d();
            if (bpj2.b() && n3 > 0) {
                this.m.put(bpj2, this.g + n3);
            }
            iterator.remove();
            b.debug(a, "Removed channel {} because it's not playing anymore", new Object[]{entry});
            this.e.removeSource((String)((Object)entry));
            this.n.remove(entry);
            this.j.remove(bpj2);
            try {
                this.k.remove((Object)this.c.a(bpj2.a()).d(), (Object)entry);
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            if (!(bpj2 instanceof bpk)) continue;
            this.l.remove(bpj2);
        }
        Iterator<Map.Entry<bpj, Integer>> iterator2 = this.m.entrySet().iterator();
        while (iterator2.hasNext()) {
            entry = iterator2.next();
            if (this.g < (Integer)entry.getValue()) continue;
            bpj2 = (bpj)entry.getKey();
            if (bpj2 instanceof bpk) {
                ((bpk)bpj2).c();
            }
            this.c(bpj2);
            iterator2.remove();
        }
    }

    public boolean a(bpj bpj2) {
        if (!this.f) {
            return false;
        }
        String string = this.i.get(bpj2);
        return string == null ? false : this.e.playing(string) || this.n.containsKey(string) && this.n.get(string) <= this.g;
    }

    public void b(bpj bpj2) {
        String string;
        if (this.f && (string = this.i.get(bpj2)) != null) {
            this.e.stop(string);
        }
    }

    public void c(bpj bpj2) {
        if (this.f) {
            if (this.e.getMasterVolume() <= 0.0f) {
                b.debug(a, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{bpj2.a()});
            } else {
                bpy bpy2 = this.c.a(bpj2.a());
                if (bpy2 == null) {
                    b.warn(a, "Unable to play unknown soundEvent: {}", new Object[]{bpj2.a()});
                } else {
                    bpw bpw2 = bpy2.b();
                    if (bpw2 == bpz.a) {
                        b.warn(a, "Unable to play empty soundEvent: {}", new Object[]{bpy2.c()});
                    } else {
                        boolean bl2;
                        Yl yl2 = db.getInstance().getActiveModProfile();
                        fR fR2 = new fR(bpj2.a().a(), bpj2.g(), bpj2.h(), bpj2.i(), bpj2.e(), bpj2.f());
                        yl2.passEvent(fR2);
                        boolean bl3 = bl2 = fR2.lR() != 1.0f && yl2.getSoundsMod().isEnabled();
                        if (ais.bhy.hd(bpj2.a().a())) {
                            return;
                        }
                        if (!ais.bhC.a(bpj2.a().a(), (double)bpj2.g(), (double)bpj2.h(), (double)bpj2.i())) {
                            return;
                        }
                        float f2 = bpj2.e();
                        float f3 = 16.0f;
                        if (f2 > 1.0f) {
                            f3 *= f2;
                        }
                        bpg bpg2 = bpy2.d();
                        float f4 = !bl2 ? this.a(bpj2, bpw2, bpg2) : fR2.lR();
                        double d2 = this.a(bpj2, bpw2);
                        jy jy2 = bpw2.a();
                        if (f4 == 0.0f) {
                            b.debug(a, "Skipped playing sound {}, volume was zero.", new Object[]{jy2});
                        } else {
                            boolean bl4 = bpj2.b() && bpj2.d() == 0;
                            String string = ns.a((Random)ThreadLocalRandom.current()).toString();
                            if (bpw2.d()) {
                                this.e.newStreamingSource(false, string, bpx.a(jy2), jy2.toString(), bl4, bpj2.g(), bpj2.h(), bpj2.i(), bpj2.j().a(), f3);
                            } else {
                                this.e.newSource(false, string, bpx.a(jy2), jy2.toString(), bl4, bpj2.g(), bpj2.h(), bpj2.i(), bpj2.j().a(), f3);
                            }
                            b.debug(a, "Playing sound {} for event {} as channel {}", new Object[]{bpw2.a(), bpy2.c(), string});
                            this.e.setPitch(string, (float)d2);
                            this.e.setVolume(string, f4);
                            this.e.play(string);
                            this.n.put(string, this.g + 20);
                            this.h.put(string, bpj2);
                            this.j.put(bpj2, bpw2);
                            if (bpg2 != bpg.a) {
                                this.k.put((Object)bpg2, (Object)string);
                            }
                            if (bpj2 instanceof bpk) {
                                this.l.add((bpk)bpj2);
                            }
                        }
                    }
                }
            }
        }
    }

    private float a(bpj bpj2, bpw bpw2) {
        return (float)ns.a((double)((double)bpj2.f() * bpw2.b()), (double)0.5, (double)2.0);
    }

    private float a(bpj bpj2, bpw bpw2, bpg bpg2) {
        return (float)ns.a((double)((double)bpj2.e() * bpw2.c()), (double)0.0, (double)1.0) * this.a(bpg2);
    }

    public void e() {
        for (String string : this.h.keySet()) {
            b.debug(a, "Pausing channel {}", new Object[]{string});
            this.e.pause(string);
        }
    }

    public void f() {
        for (String string : this.h.keySet()) {
            b.debug(a, "Resuming channel {}", new Object[]{string});
            this.e.play(string);
        }
    }

    public void a(bpj bpj2, int n2) {
        this.m.put(bpj2, this.g + n2);
    }

    private static URL a(final jy jy2) {
        String string = String.format("%s:%s:%s", "mcsounddomain", jy2.b(), jy2.a());
        URLStreamHandler uRLStreamHandler = new URLStreamHandler(){

            @Override
            protected URLConnection openConnection(URL uRL) {
                return new URLConnection(uRL){

                    @Override
                    public void connect() {
                    }

                    @Override
                    public InputStream getInputStream() {
                        return ave.A().Q().a(jy2).b();
                    }
                };
            }
        };
        try {
            return new URL((URL)null, string, uRLStreamHandler);
        }
        catch (MalformedURLException malformedURLException) {
            throw new Error("TODO: Sanely handle url exception! :D");
        }
    }

    public void a(wn wn2, float f2) {
        if (this.f && wn2 != null) {
            float f3 = wn2.B + (wn2.z - wn2.B) * f2;
            float f4 = wn2.A + (wn2.y - wn2.A) * f2;
            double d2 = wn2.p + (wn2.s - wn2.p) * (double)f2;
            double d3 = wn2.q + (wn2.t - wn2.q) * (double)f2 + (double)wn2.aS();
            double d4 = wn2.r + (wn2.u - wn2.r) * (double)f2;
            float f5 = ns.b((float)((f4 + 90.0f) * ((float)Math.PI / 180)));
            float f6 = ns.a((float)((f4 + 90.0f) * ((float)Math.PI / 180)));
            float f7 = ns.b((float)(-f3 * ((float)Math.PI / 180)));
            float f8 = ns.a((float)(-f3 * ((float)Math.PI / 180)));
            float f9 = ns.b((float)((-f3 + 90.0f) * ((float)Math.PI / 180)));
            float f10 = ns.a((float)((-f3 + 90.0f) * ((float)Math.PI / 180)));
            float f11 = f5 * f7;
            float f12 = f6 * f7;
            float f13 = f5 * f9;
            float f14 = f6 * f9;
            this.e.setListenerPosition((float)d2, (float)d3, (float)d4);
            this.e.setListenerOrientation(f11, f8, f12, f13, f10, f14);
        }
    }

    class a
    extends SoundSystem {
        private a() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean playing(String string) {
            Object object = SoundSystemConfig.THREAD_SYNC;
            synchronized (object) {
                if (this.soundLibrary == null) {
                    return false;
                }
                Source source = (Source)this.soundLibrary.getSources().get(string);
                boolean bl2 = source == null ? false : source.playing() || source.paused() || source.preLoad;
                return bl2;
            }
        }
    }
}

