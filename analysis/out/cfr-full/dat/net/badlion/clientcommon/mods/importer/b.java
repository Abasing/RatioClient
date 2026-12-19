/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.importer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.YC;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.importer.MappingFile;
import net.badlion.clientcommon.mods.importer.c;
import net.badlion.clientcommon.util.x;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class b {
    private static final Logger LOGGER = LogManager.getLogger(b.class);
    private final Path aSK;
    private final String aSL;
    private final String aSM;
    protected final YC aSN;

    protected b(YC yC2, Path path, String string, String string2) {
        this.aSN = yC2;
        this.aSK = path;
        this.aSL = string;
        this.aSM = string2;
    }

    public abstract void aoY();

    protected List<Path> aoZ() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        if (!Files.exists(this.aSK, new LinkOption[0])) {
            LOGGER.debug("Failed to find profile directory {}", (Object)this.aSK);
            return arrayList;
        }
        try {
            Files.walkFileTree(this.aSK, new c(this, arrayList));
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to walk profile directory {}", (Object)this.aSK);
        }
        arrayList.sort((path, path2) -> {
            try {
                return Files.getLastModifiedTime(path, new LinkOption[0]).compareTo(Files.getLastModifiedTime(path2, new LinkOption[0]));
            }
            catch (IOException iOException) {
                return -1;
            }
        });
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    protected MappingFile apa() {
        Object object;
        Object object2;
        LOGGER.info("Loading mapping files from asset {}", (Object)this.aSM);
        try {
            object2 = x.bAs().execute((HttpUriRequest)new HttpGet("https://assets.badlion.net/mappings/" + this.aSM));
            object = null;
            try {
                int n2 = object2.getStatusLine().getStatusCode();
                if (n2 == 200 && object2.getEntity().getContentType() != null) {
                    MappingFile mappingFile2 = (MappingFile)db.iR.fromJson(EntityUtils.toString((HttpEntity)object2.getEntity()), MappingFile.class);
                    return mappingFile2;
                }
            }
            catch (Throwable throwable4) {
                object = throwable4;
                throw throwable4;
            }
            finally {
                if (object2 != null) {
                    if (object != null) {
                        try {
                            object2.close();
                        }
                        catch (Throwable throwable2) {
                            ((Throwable)object).addSuppressed(throwable2);
                        }
                    } else {
                        object2.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to download mapping for {}", (Object)this.aSM, (Object)iOException);
        }
        LOGGER.info("Falling back to local mapping file");
        object2 = x.getResourceAsStream("blc/mapping/" + this.aSM);
        if (object2 == null) return null;
        try {
            object = x.j((InputStream)object2);
            Throwable throwable = null;
            try {
                MappingFile mappingFile = (MappingFile)db.iR.fromJson((Reader)object, MappingFile.class);
                return mappingFile;
            }
            catch (Throwable throwable8) {
                throwable = throwable8;
                throw throwable8;
            }
            finally {
                if (object != null) {
                    if (throwable != null) {
                        try {
                            ((BufferedReader)object).close();
                        }
                        catch (Throwable throwable7) {
                            throwable.addSuppressed(throwable7);
                        }
                    } else {
                        ((BufferedReader)object).close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to load local mappings", (Throwable)iOException);
        }
        return null;
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ String a(b b2) {
        return b2.aSL;
    }
}

