/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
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
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpz
implements bnj,
km {
    private static final Logger b = LogManager.getLogger();
    private static final Gson c = new GsonBuilder().registerTypeAdapter(bph.class, (Object)new bpi()).create();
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
    private final bqa e = new bqa();
    private final bpx f;
    private final bni g;

    public bpz(bni bni2, avh avh2) {
        this.g = bni2;
        this.f = new bpx(this, avh2);
    }

    @Override
    public void a(bni bni2) {
        this.f.a();
        this.e.a();
        for (String string : bni2.a()) {
            try {
                List<bnh> list = bni2.b(new jy(string, "sounds.json"));
                for (bnh bnh2 : list) {
                    try {
                        Map<String, bph> map = this.a(bnh2.b());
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected Map<String, bph> a(InputStream inputStream) {
        try {
            Map map = (Map)c.fromJson((Reader)new InputStreamReader(inputStream), (Type)d);
            return map;
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private void a(jy jy22, bph bph2) {
        bpy cfr_renamed_0;
        boolean bl2 = bl2 = !this.e.d(jy22);
        if (bl2 || bph2.b()) {
            if (!bl2) {
                b.debug("Replaced sound event location {}", new Object[]{jy22});
            }
            cfr_renamed_0 = new bpy(jy22, 1.0, 1.0, bph2.c());
            this.e.a(cfr_renamed_0);
        } else {
            jy jy22;
            cfr_renamed_0 = (bpy)this.e.a(jy22);
        }
        block10: for (final bph.a cfr_renamed_2 : bph2.a()) {
            bqb<bpw> cfr_renamed_8;
            String string = cfr_renamed_2.a();
            jy cfr_renamed_4 = new jy(string);
            string2 = string.contains(":") ? cfr_renamed_4.b() : jy22.b();
            switch (cfr_renamed_2.e()) {
                case a: {
                    jy jy3 = new jy(string2, "sounds/" + cfr_renamed_4.a() + ".ogg");
                    InputStream cfr_renamed_5 = null;
                    try {
                        cfr_renamed_5 = this.g.a(jy3).b();
                    }
                    catch (FileNotFoundException cfr_renamed_6) {
                        b.warn("File {} does not exist, cannot add it to event {}", new Object[]{jy3, jy22});
                        IOUtils.closeQuietly((InputStream)cfr_renamed_5);
                        continue block10;
                    }
                    catch (IOException cfr_renamed_7) {
                        b.warn("Could not load sound file " + jy3 + ", cannot add it to event " + jy22, (Throwable)cfr_renamed_7);
                        {
                            catch (Throwable throwable) {
                                IOUtils.closeQuietly(cfr_renamed_5);
                                throw throwable;
                            }
                        }
                        IOUtils.closeQuietly((InputStream)cfr_renamed_5);
                        continue block10;
                    }
                    IOUtils.closeQuietly((InputStream)cfr_renamed_5);
                    cfr_renamed_8 = new bqc(new bpw(jy3, cfr_renamed_2.c(), cfr_renamed_2.b(), cfr_renamed_2.f()), cfr_renamed_2.d());
                    break;
                }
                case b: {
                    cfr_renamed_8 = new bqb<bpw>(){
                        final jy a;
                        {
                            this.a = new jy(string2, cfr_renamed_2.a());
                        }

                        @Override
                        public int a() {
                            bpy bpy2 = (bpy)bpz.this.e.a(this.a);
                            return bpy2 == null ? 0 : bpy2.a();
                        }

                        public bpw b() {
                            bpy bpy2 = (bpy)bpz.this.e.a(this.a);
                            return bpy2 == null ? a : bpy2.b();
                        }

                        @Override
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
            cfr_renamed_0.a(cfr_renamed_8);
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

    @Override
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
            if (!ArrayUtils.contains((Object[])bpgArray, (Object)((Object)bpy2.d()))) continue;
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

