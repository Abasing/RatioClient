/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnw
 *  bny
 *  com.google.common.collect.ImmutableSet
 *  jy
 *  org.apache.logging.log4j.LogManager
 */
import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.a.cm;
import net.badlion.a.cn;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;

public class bna
implements bnk {
    public static final Set<String> a = ImmutableSet.of((Object)"minecraft", (Object)"realms", (Object)"skyblockaddons");
    private final Map<String, File> b;
    private final ZipFile assetsRoot;
    private final cm componentCache;

    public bna(Map<String, File> map, ZipFile zipFile) {
        this.b = map;
        this.assetsRoot = zipFile;
        this.componentCache = new cm(new cn(this));
    }

    @Override
    public InputStream getInputStreamIfExists(jy jy2) {
        InputStream inputStream = this.d(jy2);
        if (inputStream != null) {
            return inputStream;
        }
        return this.c(jy2);
    }

    @Override
    public bgm getBlockDefinitionIfExists(jy jy2) {
        return (bgm)this.componentCache.b(jy2);
    }

    @Override
    public bgl getModelBlockIfExists(jy jy2) {
        return (bgl)this.componentCache.c(jy2);
    }

    @Override
    public aT getImageDataIfExists(jy jy2) {
        return this.componentCache.d(jy2);
    }

    @Override
    public InputStream a(jy jy2) {
        InputStream inputStream = this.getInputStreamIfExists(jy2);
        if (inputStream == null) {
            throw new FileNotFoundException(jy2.a());
        }
        return inputStream;
    }

    public InputStream c(jy jy2) {
        File file = this.b.get(jy2.toString());
        return file != null && file.isFile() ? new FileInputStream(file) : null;
    }

    private InputStream d(jy jy2) {
        ZipEntry zipEntry;
        String string = bna.resourceLocationToPath(jy2);
        ZipFile zipFile = this.assetsRoot;
        if (zipFile != null && (zipEntry = zipFile.getEntry(string)) != null) {
            try {
                return zipFile.getInputStream(zipEntry);
            }
            catch (IOException iOException) {
                LogManager.getLogger().error("Could not read resource from zip file: {}", (Object)string, (Object)iOException);
            }
        }
        return x.getResourceAsStream(string);
    }

    @Override
    public boolean b(jy jy2) {
        String string = bna.resourceLocationToPath(jy2);
        ZipFile zipFile = this.assetsRoot;
        if (zipFile != null && zipFile.getEntry(string) != null) {
            return true;
        }
        URL uRL = x.getResource(string);
        if (uRL != null) {
            return true;
        }
        return this.b.containsKey(jy2.toString());
    }

    @Override
    public Set<String> c() {
        return a;
    }

    @Override
    public <T extends bnw> T a(bny bny2, String string) {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.b.get("pack.mcmeta"));
            return bmx.a(bny2, fileInputStream, string);
        }
        catch (RuntimeException runtimeException) {
            return (T)((bnw)null);
        }
        catch (FileNotFoundException fileNotFoundException) {
            return (T)((bnw)null);
        }
    }

    @Override
    public BufferedImage a() {
        return bml.a(bna.class.getResourceAsStream("/" + new jy("pack.png").a()));
    }

    @Override
    public String b() {
        return "Default";
    }

    private static String resourceLocationToPath(jy jy2) {
        return "assets/" + jy2.b() + '/' + jy2.a();
    }
}

