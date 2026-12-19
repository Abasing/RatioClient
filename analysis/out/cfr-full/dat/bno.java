/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnw
 *  bny
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  jy
 *  org.apache.commons.io.IOUtils
 */
import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.util.aT;
import org.apache.commons.io.IOUtils;

public class bno
implements bnh {
    private final Map<String, bnw> a = Maps.newHashMap();
    private final String b;
    private final jy c;
    private final InputStream d;
    private final InputStream e;
    private final bny f;
    private boolean g;
    private JsonObject h;
    public int packPos;
    public bnk resourcePack;

    public bno(String string, jy jy2, InputStream inputStream, InputStream inputStream2, bny bny2) {
        this.b = string;
        this.c = jy2;
        this.d = inputStream;
        this.e = inputStream2;
        this.f = bny2;
    }

    @Override
    public jy a() {
        return this.c;
    }

    @Override
    public InputStream b() {
        return this.d;
    }

    @Override
    public boolean c() {
        return this.e != null;
    }

    @Override
    public <T extends bnw> T a(String string) {
        Object object;
        if (!this.c()) {
            return (T)((bnw)null);
        }
        if (this.h == null && !this.g) {
            this.g = true;
            object = null;
            try {
                object = new BufferedReader(new InputStreamReader(this.e));
                this.h = new JsonParser().parse((Reader)object).getAsJsonObject();
            }
            finally {
                IOUtils.closeQuietly((Reader)object);
            }
        }
        if ((object = this.a.get(string)) == null) {
            object = this.f.a(string, this.h);
        }
        return (T)object;
    }

    @Override
    public String d() {
        return this.b;
    }

    @Override
    @aBP
    public int getResourcePackPosition() {
        return this.packPos;
    }

    @Override
    public bnk getResourcePack() {
        return this.resourcePack;
    }

    @Override
    public aT readImageData() {
        bnk bnk2 = this.resourcePack;
        if (bnk2 != null) {
            aT aT2 = bnk2.getImageDataIfExists(this.c);
            if (aT2 == null) {
                throw new FileNotFoundException(this.c.toString());
            }
            IOUtils.closeQuietly((InputStream)this.d);
            return aT2;
        }
        BufferedImage bufferedImage = o.readBufferedImage(this.d);
        if (bufferedImage == null) {
            throw new FileNotFoundException(this.c.toString());
        }
        return new aT(bufferedImage);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof bno)) {
            return false;
        }
        bno bno2 = (bno)object;
        if (this.c != null ? !this.c.equals((Object)bno2.c) : bno2.c != null) {
            return false;
        }
        return !(this.b != null ? !this.b.equals(bno2.b) : bno2.b != null);
    }

    public int hashCode() {
        int n2 = this.b != null ? this.b.hashCode() : 0;
        n2 = 31 * n2 + (this.c != null ? this.c.hashCode() : 0);
        return n2;
    }
}

