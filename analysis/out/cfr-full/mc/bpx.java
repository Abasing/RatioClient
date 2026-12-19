/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  io.netty.util.internal.ThreadLocalRandom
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
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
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
        if (this.f) {
            return;
        }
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
                    bpx.this.e = new a();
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

    private float a(bpg bpg2) {
        if (bpg2 == null || bpg2 == bpg.a) {
            return 1.0f;
        }
        return this.d.a(bpg2);
    }

    public void a(bpg bpg2, float f2) {
        if (!this.f) {
            return;
        }
        if (bpg2 == bpg.a) {
            this.e.setMasterVolume(f2);
            return;
        }
        for (String string : this.k.get((Object)bpg2)) {
            bpj bpj2 = this.h.get(string);
            float cfr_renamed_0 = this.a(bpj2, this.j.get(bpj2), bpg2);
            if (cfr_renamed_0 <= 0.0f) {
                this.b(bpj2);
                continue;
            }
            this.e.setVolume(string, cfr_renamed_0);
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
        Map.Entry<bpj, Integer> entry;
        ++this.g;
        for (bpk bpk2 : this.l) {
            bpk2.c();
            if (bpk2.k()) {
                this.b(bpk2);
                continue;
            }
            String cfr_renamed_0 = this.i.get(bpk2);
            this.e.setVolume(cfr_renamed_0, this.a(bpk2, this.j.get(bpk2), this.c.a(bpk2.a()).d()));
            this.e.setPitch(cfr_renamed_0, this.a((bpj)bpk2, this.j.get(bpk2)));
            this.e.setPosition(cfr_renamed_0, bpk2.g(), bpk2.h(), bpk2.i());
        }
        Iterator<Map.Entry<String, bpj>> iterator = this.h.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, bpj> entry2 = iterator.next();
            entry = entry2.getKey();
            bpj cfr_renamed_2 = entry2.getValue();
            if (this.e.playing((String)((Object)entry)) || (cfr_renamed_1 = this.n.get(entry).intValue()) > this.g) continue;
            int cfr_renamed_4 = cfr_renamed_2.d();
            if (cfr_renamed_2.b() && cfr_renamed_4 > 0) {
                this.m.put(cfr_renamed_2, this.g + cfr_renamed_4);
            }
            iterator.remove();
            b.debug(a, "Removed channel {} because it's not playing anymore", new Object[]{entry});
            this.e.removeSource((String)((Object)entry));
            this.n.remove(entry);
            this.j.remove(cfr_renamed_2);
            try {
                this.k.remove((Object)this.c.a(cfr_renamed_2.a()).d(), (Object)entry);
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            if (!(cfr_renamed_2 instanceof bpk)) continue;
            this.l.remove(cfr_renamed_2);
        }
        Iterator<Map.Entry<bpj, Integer>> iterator2 = this.m.entrySet().iterator();
        while (iterator2.hasNext()) {
            entry = iterator2.next();
            if (this.g < (Integer)entry.getValue()) continue;
            bpj cfr_renamed_5 = (bpj)entry.getKey();
            if (cfr_renamed_5 instanceof bpk) {
                ((bpk)cfr_renamed_5).c();
            }
            this.c(cfr_renamed_5);
            iterator2.remove();
        }
    }

    public boolean a(bpj bpj2) {
        if (!this.f) {
            return false;
        }
        String string = this.i.get(bpj2);
        if (string == null) {
            return false;
        }
        return this.e.playing(string) || this.n.containsKey(string) && this.n.get(string) <= this.g;
    }

    public void b(bpj bpj2) {
        if (!this.f) {
            return;
        }
        String string = this.i.get(bpj2);
        if (string != null) {
            this.e.stop(string);
        }
    }

    public void c(bpj bpj2) {
        if (!this.f) {
            return;
        }
        if (this.e.getMasterVolume() <= 0.0f) {
            b.debug(a, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{bpj2.a()});
            return;
        }
        bpy bpy2 = this.c.a(bpj2.a());
        if (bpy2 == null) {
            b.warn(a, "Unable to play unknown soundEvent: {}", new Object[]{bpj2.a()});
            return;
        }
        bpw cfr_renamed_0 = bpy2.b();
        if (cfr_renamed_0 == bpz.a) {
            b.warn(a, "Unable to play empty soundEvent: {}", new Object[]{bpy2.c()});
            return;
        }
        float cfr_renamed_2 = bpj2.e();
        float cfr_renamed_4 = 16.0f;
        if (cfr_renamed_2 > 1.0f) {
            cfr_renamed_4 *= cfr_renamed_2;
        }
        bpg cfr_renamed_5 = bpy2.d();
        float cfr_renamed_6 = this.a(bpj2, cfr_renamed_0, cfr_renamed_5);
        double cfr_renamed_7 = this.a(bpj2, cfr_renamed_0);
        jy cfr_renamed_8 = cfr_renamed_0.a();
        if (cfr_renamed_6 == 0.0f) {
            b.debug(a, "Skipped playing sound {}, volume was zero.", new Object[]{cfr_renamed_8});
            return;
        }
        boolean cfr_renamed_9 = bpj2.b() && bpj2.d() == 0;
        String cfr_renamed_10 = ns.a((Random)ThreadLocalRandom.current()).toString();
        if (cfr_renamed_0.d()) {
            this.e.newStreamingSource(false, cfr_renamed_10, bpx.a(cfr_renamed_8), cfr_renamed_8.toString(), cfr_renamed_9, bpj2.g(), bpj2.h(), bpj2.i(), bpj2.j().a(), cfr_renamed_4);
        } else {
            this.e.newSource(false, cfr_renamed_10, bpx.a(cfr_renamed_8), cfr_renamed_8.toString(), cfr_renamed_9, bpj2.g(), bpj2.h(), bpj2.i(), bpj2.j().a(), cfr_renamed_4);
        }
        b.debug(a, "Playing sound {} for event {} as channel {}", new Object[]{cfr_renamed_0.a(), bpy2.c(), cfr_renamed_10});
        this.e.setPitch(cfr_renamed_10, (float)cfr_renamed_7);
        this.e.setVolume(cfr_renamed_10, cfr_renamed_6);
        this.e.play(cfr_renamed_10);
        this.n.put(cfr_renamed_10, this.g + 20);
        this.h.put(cfr_renamed_10, bpj2);
        this.j.put(bpj2, cfr_renamed_0);
        if (cfr_renamed_5 != bpg.a) {
            this.k.put((Object)cfr_renamed_5, (Object)cfr_renamed_10);
        }
        if (bpj2 instanceof bpk) {
            this.l.add((bpk)bpj2);
        }
    }

    private float a(bpj bpj2, bpw bpw2) {
        return (float)ns.a((double)bpj2.f() * bpw2.b(), 0.5, 2.0);
    }

    private float a(bpj bpj2, bpw bpw2, bpg bpg2) {
        return (float)ns.a((double)bpj2.e() * bpw2.c(), 0.0, 1.0) * this.a(bpg2);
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
        URLStreamHandler cfr_renamed_0 = new URLStreamHandler(){

            @Override
            protected URLConnection openConnection(URL uRL) {
                return new URLConnection(uRL){

                    @Override
                    public void connect() throws IOException {
                    }

                    @Override
                    public InputStream getInputStream() throws IOException {
                        return ave.A().Q().a(jy2).b();
                    }
                };
            }
        };
        try {
            return new URL(null, string, cfr_renamed_0);
        }
        catch (MalformedURLException cfr_renamed_2) {
            throw new Error("TODO: Sanely handle url exception! :D");
        }
    }

    public void a(wn wn2, float f2) {
        if (!this.f || wn2 == null) {
            return;
        }
        cfr_renamed_1 = wn2.B + (wn2.z - wn2.B) * f2;
        cfr_renamed_1 = wn2.A + (wn2.y - wn2.A) * f2;
        double d2 = wn2.p + (wn2.s - wn2.p) * (double)f2;
        cfr_renamed_1 = wn2.q + (wn2.t - wn2.q) * (double)f2 + (double)wn2.aS();
        cfr_renamed_1 = wn2.r + (wn2.u - wn2.r) * (double)f2;
        float cfr_renamed_0 = ns.b((cfr_renamed_1 + 90.0f) * ((float)Math.PI / 180));
        float cfr_renamed_2 = ns.a((cfr_renamed_1 + 90.0f) * ((float)Math.PI / 180));
        float cfr_renamed_4 = ns.b(-cfr_renamed_1 * ((float)Math.PI / 180));
        float cfr_renamed_5 = ns.a(-cfr_renamed_1 * ((float)Math.PI / 180));
        float cfr_renamed_6 = ns.b((-cfr_renamed_1 + 90.0f) * ((float)Math.PI / 180));
        float cfr_renamed_7 = ns.a((-cfr_renamed_1 + 90.0f) * ((float)Math.PI / 180));
        float cfr_renamed_8 = cfr_renamed_0 * cfr_renamed_4;
        float cfr_renamed_9 = cfr_renamed_5;
        float cfr_renamed_10 = cfr_renamed_2 * cfr_renamed_4;
        float cfr_renamed_11 = cfr_renamed_0 * cfr_renamed_6;
        float cfr_renamed_12 = cfr_renamed_7;
        float cfr_renamed_3 = cfr_renamed_2 * cfr_renamed_6;
        this.e.setListenerPosition((float)d2, (float)cfr_renamed_1, (float)cfr_renamed_1);
        this.e.setListenerOrientation(cfr_renamed_8, cfr_renamed_9, cfr_renamed_10, cfr_renamed_11, cfr_renamed_12, cfr_renamed_3);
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
                if (source == null) {
                    return false;
                }
                return source.playing() || source.paused() || source.preLoad;
            }
        }
    }
}

