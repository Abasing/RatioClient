/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnj
 *  bpg
 *  bph
 *  bph$a
 *  bpj
 *  bpw
 *  bpy
 *  bqb
 *  bqc
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  jy
 *  km
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import net.badlion.a.cp;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpz
implements bnj,
km {
    private static final Logger b = LogManager.getLogger();
    private static final Gson c = new GsonBuilder().registerTypeAdapter(bph.class, (Object)new cp()).create();
    private static final ParameterizedType d = new ParameterizedType(){

        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{String.class, bph.class};
        }

        @Override
        public Type getRawType() {
            return Map.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };
    public static final bpw a = new bpw(new jy("meta:missing_sound"), 0.0, 0.0, false);
    public final bqa e = new bqa();
    private final bpx f;
    private final bni g;

    public bpz(bni bni2, avh avh2) {
        this.g = bni2;
        this.f = new bpx(this, avh2);
    }

    public void a(bni bni2) {
        this.f.a();
        this.e.a();
        for (String string : bni2.a()) {
            try {
                for (InputStream inputStream : bni2.getAllStreams(new jy(string, "sounds.json"))) {
                    try {
                        Map<String, bph> map = this.a(inputStream);
                        for (Map.Entry<String, bph> entry : map.entrySet()) {
                            this.a(new jy(string, entry.getKey()), entry.getValue());
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        b.warn("Invalid sounds.json", (Throwable)runtimeException);
                    }
                }
            }
            catch (IOException iOException) {
            }
        }
    }

    protected Map<String, bph> a(InputStream inputStream) {
        Map map;
        try {
            map = (Map)c.fromJson((Reader)new InputStreamReader(inputStream), (Type)d);
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
        return map;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private void a(jy jy2, bph bph2) {
        bpy bpy2;
        boolean bl2;
        boolean bl3 = bl2 = !this.e.d(jy2);
        if (!bl2 && !bph2.b()) {
            bpy2 = (bpy)this.e.a(jy2);
        } else {
            if (!bl2) {
                b.debug("Replaced sound event location {}", new Object[]{jy2});
            }
            bpy2 = new bpy(jy2, 1.0, 1.0, bph2.c());
            this.e.a(bpy2);
        }
        block10: for (final bph.a a2 : bph2.a()) {
            bqb<bpw> bqb2;
            String string = a2.a();
            jy jy3 = new jy(string);
            final String string2 = string.contains(":") ? jy3.b() : jy2.b();
            switch (a2.e()) {
                case a: {
                    jy jy4 = new jy(string2, "sounds/" + jy3.a() + ".ogg");
                    InputStream inputStream = null;
                    try {
                        inputStream = this.g.a(jy4).b();
                    }
                    catch (FileNotFoundException fileNotFoundException) {
                        b.warn("File {} does not exist, cannot add it to event {}", new Object[]{jy4, jy2});
                        IOUtils.closeQuietly((InputStream)inputStream);
                        continue block10;
                    }
                    catch (IOException iOException) {
                        b.warn("Could not load sound file " + jy4 + ", cannot add it to event " + jy2, (Throwable)iOException);
                        {
                            catch (Throwable throwable) {
                                IOUtils.closeQuietly(inputStream);
                                throw throwable;
                            }
                        }
                        IOUtils.closeQuietly((InputStream)inputStream);
                        continue block10;
                    }
                    IOUtils.closeQuietly((InputStream)inputStream);
                    bqb2 = new bqc(new bpw(jy4, (double)a2.c(), (double)a2.b(), a2.f()), a2.d());
                    break;
                }
                case b: {
                    bqb2 = new bqb<bpw>(){
                        final jy a;
                        {
                            this.a = new jy(string2, a2.a());
                        }

                        public int a() {
                            bpy bpy2 = (bpy)bpz.this.e.a(this.a);
                            return bpy2 == null ? 0 : bpy2.a();
                        }

                        public bpw b() {
                            bpy bpy2 = (bpy)bpz.this.e.a(this.a);
                            return bpy2 == null ? a : bpy2.b();
                        }

                        public /* synthetic */ Object g() {
                            return this.b();
                        }
                    };
                    break;
                }
                default: {
                    throw new IllegalStateException("IN YOU FACE");
                }
            }
            bpy2.a((bqb)bqb2);
        }
    }

    public bpy a(jy jy2) {
        return (bpy)this.e.a(jy2);
    }

    public void a(bpj bpj2) {
        this.f.c(bpj2);
    }

    public void a(bpj bpj2, int n2) {
        this.f.a(bpj2, n2);
    }

    public void a(wn wn2, float f2) {
        this.f.a(wn2, f2);
    }

    public void a() {
        this.f.e();
    }

    public void b() {
        this.f.c();
    }

    public void d() {
        this.f.b();
    }

    public void c() {
        this.f.d();
    }

    public void e() {
        this.f.f();
    }

    public void a(bpg bpg2, float f2) {
        if (bpg2 == bpg.a && f2 <= 0.0f) {
            this.b();
        }
        this.f.a(bpg2, f2);
    }

    public void b(bpj bpj2) {
        this.f.b(bpj2);
    }

    public bpy a(bpg ... bpgArray) {
        ArrayList arrayList = Lists.newArrayList();
        for (jy jy2 : this.e.c()) {
            bpy bpy2 = (bpy)this.e.a(jy2);
            if (!ArrayUtils.contains((Object[])bpgArray, (Object)bpy2.d())) continue;
            arrayList.add(bpy2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (bpy)arrayList.get(new Random().nextInt(arrayList.size()));
    }

    public boolean c(bpj bpj2) {
        return this.f.a(bpj2);
    }
}

