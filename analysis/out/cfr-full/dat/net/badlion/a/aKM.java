/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.InflaterInputStream;
import net.badlion.a.ais;
import net.badlion.a.akN;
import net.badlion.a.akO;
import net.badlion.a.akQ;
import net.badlion.a.alB;
import net.badlion.a.alH;
import net.badlion.a.alK;
import net.badlion.a.alL;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class akM {
    public static boolean bty = false;
    public static Lock btz = new ReentrantLock();
    private static final Logger LOGGER = LogManager.getLogger(akM.class);
    private static final Cache<alK, Map<String, long[]>> btA = Caffeine.newBuilder().expireAfterWrite(12L, TimeUnit.MINUTES).build();
    private static final String btB = "blc/skyblock/catacombs/";
    private final akQ btC = new akQ();
    private final akO btD = new akO();

    public static Map<alK, Map<String, long[]>> aKe() {
        return btA.asMap();
    }

    public void a(boolean bl2, alH alH2, alB alB2) {
        if (bty || this.b(alH2)) {
            if (bl2) {
                bty = false;
                this.btC.a(alB2, alH2, bl2);
            } else if (ais.bhD.aJA().isPresent()) {
                this.btD.a(ais.bhD.aJA().get(), alL.NORMAL);
            }
        }
    }

    public void a(alH alH2) {
        if (alH2.aLA() == alL.PUZZLE) {
            this.btC.a(alH2);
        }
    }

    private boolean b(alH alH2) {
        return alH2 != null && !alH2.aLS() && this.btC.btJ < System.currentTimeMillis();
    }

    public Map<alK, Map<String, long[]>> aKf() {
        long l2 = System.currentTimeMillis();
        List<Path> list = this.aKg();
        for (alK alK2 : alK.values()) {
            btA.put((Object)alK2, this.c(alK2.name, list));
        }
        LOGGER.info("Loading dungeon room detection data took " + (System.currentTimeMillis() - l2) + " ms");
        return btA.asMap();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<Path> aKg() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        btz.lock();
        try {
            Enumeration<URL> enumeration = this.getClass().getClassLoader().getResources(btB);
            while (enumeration.hasMoreElements()) {
                Object object;
                URL uRL = enumeration.nextElement();
                if (uRL == null) {
                    object = arrayList;
                    return object;
                }
                object = null;
                try {
                    Path path;
                    URI uRI = uRL.toURI();
                    if (uRI.getScheme().equals("jar")) {
                        object = FileSystems.newFileSystem(uRI, Collections.emptyMap());
                        path = ((FileSystem)object).getPath(btB, new String[0]);
                    } else {
                        path = Paths.get(uRI);
                    }
                    Files.walkFileTree(path, new akN(this, arrayList));
                }
                catch (Throwable throwable) {
                    try {
                        LOGGER.throwing(throwable);
                        continue;
                    }
                    catch (Throwable throwable2) {
                        throw throwable2;
                    }
                    finally {
                        IOUtils.closeQuietly(object);
                        continue;
                    }
                }
                IOUtils.closeQuietly((Closeable)object);
            }
        }
        catch (IOException iOException) {
            LOGGER.throwing((Throwable)iOException);
        }
        finally {
            btz.unlock();
        }
        return arrayList;
    }

    private HashMap<String, long[]> c(String string, List<Path> list) {
        HashMap<String, long[]> hashMap = new HashMap<String, long[]>();
        try {
            for (Path path : list) {
                long[] lArray;
                if (!path.getParent().getFileName().toString().equals(string)) continue;
                String string2 = path.getFileName().toString();
                try (InputStream inputStream = x.getResourceAsStream(btB + string + "/" + path.getFileName());){
                    ObjectInputStream objectInputStream = new ObjectInputStream(new InflaterInputStream(inputStream));
                    lArray = (long[])objectInputStream.readObject();
                }
                hashMap.put(string2.substring(0, string2.length() - 5), lArray);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load dungeon rooms data: " + exception.getMessage(), (Throwable)exception);
        }
        return hashMap;
    }

    public akQ aKh() {
        return this.btC;
    }

    public akO aKi() {
        return this.btD;
    }
}

