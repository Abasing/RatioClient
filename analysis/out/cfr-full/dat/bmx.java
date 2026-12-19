/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnw
 *  bny
 *  com.google.common.base.Charsets
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  jy
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class bmx
implements bnk {
    private static final Logger b = LogManager.getLogger();
    public final File a;

    public bmx(File file) {
        this.a = file;
    }

    private static String c(jy jy2) {
        return "assets/" + jy2.b() + '/' + jy2.a();
    }

    protected static String a(File file, File file2) {
        return file.toURI().relativize(file2.toURI()).getPath();
    }

    @Override
    public InputStream getInputStreamIfExists(jy jy2) {
        return this.getInputStreamByNameIfExists(bmx.c(jy2));
    }

    /*
     * Loose catch block
     */
    @Override
    public bgm getBlockDefinitionIfExists(jy jy2) {
        InputStream inputStream = this.getInputStreamIfExists(jy2);
        if (inputStream != null) {
            try {
                try (BufferedReader bufferedReader = x.j(inputStream);){
                    bgm bgm2 = bgm.a(bufferedReader);
                    return bgm2;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                inputStream.close();
            }
        }
        return null;
    }

    /*
     * Loose catch block
     */
    @Override
    public bgl getModelBlockIfExists(jy jy2) {
        InputStream inputStream = this.getInputStreamIfExists(jy2);
        if (inputStream != null) {
            try {
                try (BufferedReader bufferedReader = x.j(inputStream);){
                    bgl bgl2 = bgl.a(bufferedReader);
                    return bgl2;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                inputStream.close();
            }
        }
        return null;
    }

    @Override
    public aT getImageDataIfExists(jy jy2) {
        BufferedImage bufferedImage;
        InputStream inputStream = this.getInputStreamIfExists(jy2);
        if (inputStream != null && (bufferedImage = o.readBufferedImage(inputStream)) != null) {
            return new aT(bufferedImage);
        }
        return null;
    }

    @Override
    public InputStream a(jy jy2) {
        InputStream inputStream = this.getInputStreamIfExists(jy2);
        if (inputStream == null) {
            throw new FileNotFoundException(jy2.toString());
        }
        return inputStream;
    }

    @Override
    public boolean b(jy jy2) {
        return this.b(bmx.c(jy2));
    }

    protected abstract InputStream getInputStreamByNameIfExists(String var1);

    protected abstract InputStream a(String var1);

    protected abstract boolean b(String var1);

    protected void c(String string) {
        b.warn("ResourcePack: ignored non-lowercase namespace: %s in %s", new Object[]{string, this.a});
    }

    @Override
    public <T extends bnw> T a(bny bny2, String string) {
        return bmx.a(bny2, this.a("pack.mcmeta"), string);
    }

    static <T extends bnw> T a(bny bny2, InputStream inputStream, String string) {
        JsonObject jsonObject = null;
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8));
            jsonObject = new JsonParser().parse((Reader)bufferedReader).getAsJsonObject();
        }
        catch (RuntimeException runtimeException) {
            try {
                throw new JsonParseException((Throwable)runtimeException);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(bufferedReader);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((Reader)bufferedReader);
        return (T)bny2.a(string, jsonObject);
    }

    @Override
    public BufferedImage a() {
        try (InputStream inputStream = this.a("pack.png");){
            BufferedImage bufferedImage = m.g(bml.a(inputStream));
            return bufferedImage;
        }
    }

    @Override
    public String b() {
        return this.a.getName();
    }
}

