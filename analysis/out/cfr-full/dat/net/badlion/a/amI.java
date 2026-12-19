/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.compress.utils.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.Reader;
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
import net.badlion.a.akM;
import net.badlion.a.amb;
import net.badlion.a.amd;
import net.badlion.a.amj;
import net.badlion.a.amk;
import net.badlion.a.amn;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ami {
    private static final Logger LOGGER = LogManager.getLogger(amd.class);
    private static final String bxn = "blc/skyblock/dungeon-routes/";
    private final File bxo = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator);

    public Map<String, List<amb>> aMY() {
        HashMap<String, List<amb>> hashMap = new HashMap<String, List<amb>>();
        try {
            List<Path> list = this.aMZ();
            for (Path path : list) {
                List list2 = hashMap.computeIfAbsent(path.getParent().getFileName().toString(), string -> new ArrayList());
                String string2 = path.getFileName().toString().replaceFirst("\\.blcroute$", "");
                InputStream inputStream = x.getResourceAsStream(bxn + path.getParent().getFileName() + "/" + path.getFileName());
                Throwable throwable = null;
                try {
                    amb amb2 = this.a(inputStream, string2);
                    if (amb2 == null) continue;
                    list2.add(amb2);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStream == null) continue;
                    if (throwable != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStream.close();
                }
            }
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
        return hashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<Path> aMZ() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        akM.btz.lock();
        try {
            Enumeration<URL> enumeration = this.getClass().getClassLoader().getResources(bxn);
            while (enumeration.hasMoreElements()) {
                URL uRL = enumeration.nextElement();
                FileSystem fileSystem = null;
                try {
                    Path path;
                    URI uRI = uRL.toURI();
                    if (uRI.getScheme().equals("jar")) {
                        fileSystem = FileSystems.newFileSystem(uRI, Collections.emptyMap());
                        path = fileSystem.getPath(bxn, new String[0]);
                    } else {
                        path = Paths.get(uRI);
                    }
                    Files.walkFileTree(path, new amj(this, arrayList));
                    IOUtils.closeQuietly((Closeable)fileSystem);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    IOUtils.closeQuietly(fileSystem);
                }
            }
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
        finally {
            akM.btz.unlock();
        }
        return arrayList;
    }

    public Map<String, List<amb>> aNa() {
        HashMap<String, List<amb>> hashMap = new HashMap<String, List<amb>>();
        String[] stringArray = this.bxo.list();
        if (stringArray == null) {
            return hashMap;
        }
        for (String string : stringArray) {
            File file = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string + File.separator);
            String[] stringArray2 = file.list();
            if (stringArray2 == null) continue;
            ArrayList<amb> arrayList = new ArrayList<amb>();
            for (String string2 : stringArray2) {
                File file2 = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string + File.separator + string2);
                String string3 = string2.replaceFirst("\\.blcroute$", "");
                try (FileInputStream fileInputStream = new FileInputStream(file2);){
                    amb amb2 = this.a(fileInputStream, string3);
                    if (amb2 == null) continue;
                    arrayList.add(amb2);
                }
                catch (Exception exception) {
                    LOGGER.error("An error occurred while trying to load the route file: " + string3, (Throwable)exception);
                }
            }
            hashMap.put(string, arrayList);
        }
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private amb a(InputStream inputStream, String string) {
        try (BufferedReader bufferedReader = x.j(inputStream);){
            amn amn2 = (amn)db.iQ.fromJson((Reader)bufferedReader, new amk(this).getType());
            amb amb2 = amn2.hM(string);
            return amb2;
        }
        catch (Exception exception) {
            LOGGER.error("An error occurred while trying to load the route file: " + string, (Throwable)exception);
            return null;
        }
    }
}

