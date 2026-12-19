/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bny
 *  com.google.common.collect.Lists
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnb
implements bni {
    private static final Logger b = LogManager.getLogger();
    protected final List<bnk> a = Lists.newArrayList();
    private final bny c;

    public bnb(bny bny2) {
        this.c = bny2;
    }

    public void a(bnk bnk2) {
        this.a.add(bnk2);
    }

    @Override
    public Set<String> a() {
        return null;
    }

    @Override
    public bnh getResourceIfExists(jy jy2) {
        jy jy3 = bnb.c(jy2);
        InputStream inputStream = null;
        for (int i2 = this.a.size() - 1; i2 >= 0; --i2) {
            InputStream inputStream2;
            bnk bnk2 = this.a.get(i2);
            if (inputStream == null) {
                inputStream = bnk2.getInputStreamIfExists(jy3);
            }
            if ((inputStream2 = bnk2.getInputStreamIfExists(jy2)) == null) continue;
            bno bno2 = new bno(bnk2.b(), jy2, inputStream2, inputStream, this.c);
            bno2.packPos = i2;
            bno2.resourcePack = bnk2;
            return bno2;
        }
        return null;
    }

    @Override
    public bnh a(jy jy2) {
        bnh bnh2 = this.getResourceIfExists(jy2);
        if (bnh2 == null) {
            throw new FileNotFoundException(jy2.toString());
        }
        return bnh2;
    }

    @Override
    public bnh getResourceImage(jy jy2) {
        jy jy3 = bnb.c(jy2);
        InputStream inputStream = null;
        for (int i2 = this.a.size() - 1; i2 >= 0; --i2) {
            bnk bnk2 = this.a.get(i2);
            if (inputStream == null) {
                inputStream = bnk2.getInputStreamIfExists(jy3);
            }
            if (!bnk2.b(jy2)) continue;
            bno bno2 = new bno(bnk2.b(), jy2, null, inputStream, this.c);
            bno2.packPos = i2;
            bno2.resourcePack = bnk2;
            return bno2;
        }
        throw new FileNotFoundException(jy2.toString());
    }

    @Override
    public InputStream openStreamIfExists(jy jy2) {
        List<bnk> list = this.a;
        for (int i2 = list.size() - 1; i2 >= 0; --i2) {
            bnk bnk2 = list.get(i2);
            InputStream inputStream = bnk2.getInputStreamIfExists(jy2);
            if (inputStream == null) continue;
            return inputStream;
        }
        return null;
    }

    @Override
    public List<InputStream> getAllStreams(jy jy2) {
        ArrayList<InputStream> arrayList = new ArrayList<InputStream>(this.a.size());
        int n2 = this.a.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            bnk bnk2 = this.a.get(i2);
            InputStream inputStream = bnk2.getInputStreamIfExists(jy2);
            if (inputStream == null) continue;
            arrayList.add(inputStream);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(jy2.toString());
        }
        return arrayList;
    }

    @Override
    public List<bgm> getAllBlockDefinitions(jy jy2) {
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bnk bnk2 = this.a.get(i2);
            bgm bgm2 = bnk2.getBlockDefinitionIfExists(jy2);
            if (bgm2 == null) continue;
            arrayList.add(bgm2);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(jy2.toString());
        }
        return arrayList;
    }

    @Override
    public bgl getModelBlock(jy jy2) {
        List<bnk> list = this.a;
        for (int i2 = list.size() - 1; i2 >= 0; --i2) {
            bnk bnk2 = list.get(i2);
            bgl bgl2 = bnk2.getModelBlockIfExists(jy2);
            if (bgl2 == null) continue;
            return bgl2;
        }
        throw new FileNotFoundException(jy2.toString());
    }

    protected InputStream a(jy jy2, bnk bnk2) {
        InputStream inputStream = bnk2.a(jy2);
        return b.isDebugEnabled() ? new a(inputStream, jy2, bnk2.b()) : inputStream;
    }

    @Override
    public List<bnh> b(jy jy2) {
        ArrayList arrayList = Lists.newArrayList();
        jy jy3 = bnb.c(jy2);
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bnk bnk2 = this.a.get(i2);
            InputStream inputStream = bnk2.getInputStreamIfExists(jy2);
            if (inputStream == null) continue;
            InputStream inputStream2 = bnk2.getInputStreamIfExists(jy3);
            bno bno2 = new bno(bnk2.b(), jy2, inputStream, inputStream2, this.c);
            bno2.packPos = i2;
            bno2.resourcePack = bnk2;
            arrayList.add(bno2);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(jy2.toString());
        }
        return arrayList;
    }

    static jy c(jy jy2) {
        return new jy(jy2.b(), jy2.a() + ".mcmeta");
    }

    static class a
    extends InputStream {
        private final InputStream a;
        private final String b;
        private boolean c = false;

        public a(InputStream inputStream, jy jy2, String string) {
            this.a = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new Exception().printStackTrace(new PrintStream(byteArrayOutputStream));
            this.b = "Leaked resource: '" + jy2 + "' loaded from pack: '" + string + "'\n" + byteArrayOutputStream.toString();
        }

        @Override
        public void close() {
            this.a.close();
            this.c = true;
        }

        protected void finalize() {
            if (!this.c) {
                b.warn(this.b);
            }
            super.finalize();
        }

        @Override
        public int read() {
            return this.a.read();
        }
    }
}

