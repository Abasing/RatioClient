/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.badlion.a.agD;
import net.badlion.a.agO;
import net.badlion.a.agP;
import net.badlion.a.agW;
import net.badlion.a.ahH;
import net.badlion.a.ahc;
import net.badlion.a.aif;
import net.badlion.a.ain;
import net.badlion.a.aio;
import net.badlion.a.aip;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aha {
    private static final Logger LOGGER = LogManager.getLogger(aha.class);
    private final agW MX;
    private boolean beP;
    private boolean beQ = false;
    private final Set<String> beR = new HashSet<String>();
    private aio beS = null;
    private BufferedImage beT = null;
    private Map<Integer, String> beU = null;
    private final Map<String, byte[]> beV = new ConcurrentHashMap<String, byte[]>();
    private List<agO> beW = null;
    private Map<String, ahH> beX = null;
    private List<ahH> beY = null;
    private Set<UUID> beZ = null;
    private aif bfa = null;
    private FileSystem bfb;
    private OutputStream bfc;

    public aha(agW agW2, File file, boolean bl2) {
        this.MX = agW2;
        this.beP = bl2;
        this.bfb = FileSystems.newFileSystem(URI.create("jar:" + file.toURI()), Collections.singletonMap("create", "true"));
    }

    public void a(ain ain2) {
        try {
            aip.a(this.bfc, (int)ain2.getTime());
            aip.a(this.bfc, ain2.getPacketData().length);
            this.write(ain2.getPacketData());
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to write packet data {}", (Object)ain2, (Object)iOException);
        }
    }

    public void c(aio aio2) {
        if (this.beQ) {
            this.beS = aio2;
            return;
        }
        this.MX.a(aio2);
        this.beS = null;
        try {
            this.gj("metaData.json");
            String string = db.iR.toJson((Object)aio2);
            this.write(string.getBytes());
            this.beR.add("metaData.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void j(BufferedImage bufferedImage) {
        if (this.beQ) {
            this.beT = bufferedImage;
            return;
        }
        this.beT = null;
        try {
            this.gj("thumb.jpg");
            ImageIO.write((RenderedImage)bufferedImage, "jpg", this.bfc);
            this.beR.add("thumb.jpg");
        }
        catch (IOException iOException) {
            LOGGER.error("Error saving Replay thumbnail");
            LOGGER.catching((Throwable)iOException);
        }
    }

    public void k(Map<Integer, String> map) {
        if (this.beQ) {
            this.beU = map;
            return;
        }
        this.beU = null;
        try {
            this.gj("resourcepack/index.json");
            this.write(db.iR.toJson(map).getBytes());
            this.beR.add("resourcepack/index.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void c(String string, byte[] byArray) {
        if (this.beQ) {
            this.beV.put(string, byArray);
            return;
        }
        this.beV.remove(string);
        try {
            String string2 = String.format(Locale.ROOT, "resourcepack/%s.zip", string);
            this.gj(string2);
            this.write(byArray);
            this.beR.add(string2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void O(List<agO> list) {
        if (this.beQ) {
            this.beW = list;
            return;
        }
        this.MX.q(list);
        this.beW = null;
        try {
            this.gj("markers.json");
            this.write(agP.N(list).getBytes());
            this.beR.add("markers.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void l(Map<String, ahH> map) {
        if (this.beQ) {
            this.beX = map;
            return;
        }
        this.MX.j(map);
        this.beX = null;
        try {
            this.gj("timelines.json");
            agD agD2 = new agD();
            ahc ahc2 = new ahc(agD2);
            this.write(ahc2.m(map).getBytes());
            this.beR.add("timelines.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void e(Set<UUID> set) {
        if (this.beQ || this.beP) {
            this.beZ = set;
            return;
        }
        this.beZ = null;
        try {
            this.gj("visibility.json");
            JsonArray jsonArray = new JsonArray();
            for (UUID uUID : set) {
                jsonArray.add((JsonElement)new JsonPrimitive(uUID.toString()));
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("hidden", (JsonElement)jsonArray);
            this.write(db.iR.toJson((JsonElement)jsonObject).getBytes());
            this.beR.add("visibility.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void b(aif aif2) {
        if (this.beQ) {
            this.bfa = aif2;
            return;
        }
        this.MX.a(aif2);
        this.bfa = null;
        try {
            aif2.p(this.MX.azj());
            this.gj("badlion.json");
            this.write(db.iR.toJson((Object)aif2).getBytes(StandardCharsets.UTF_8));
            this.beR.add("badlion.json");
        }
        catch (IOException iOException) {
            LOGGER.catching((Throwable)iOException);
        }
    }

    public void eU(boolean bl2) {
        this.beQ = bl2;
        if (bl2) {
            this.gj("recording.tmcpr");
            this.beR.add("recording.tmcpr");
        } else {
            if (this.beS != null) {
                this.c(this.beS);
            }
            if (this.beT != null) {
                this.j(this.beT);
            }
            if (this.beU != null) {
                this.k(this.beU);
            }
            if (!this.beV.isEmpty()) {
                for (Map.Entry<String, byte[]> entry : this.beV.entrySet()) {
                    this.c(entry.getKey(), entry.getValue());
                }
            }
            if (this.beW != null) {
                this.O(this.beW);
            }
            if (this.beX != null) {
                this.l(this.beX);
            }
            if (this.beZ != null) {
                this.e(this.beZ);
            }
            if (this.bfa != null) {
                this.b(this.bfa);
            }
        }
    }

    public a aAS() {
        if (this.beP) {
            this.beP = false;
            if (this.beZ != null) {
                this.e(this.beZ);
            }
            this.beP = true;
            if (this.beR.isEmpty()) {
                return a.DELETE;
            }
            return a.MOVE;
        }
        return a.NOTHING;
    }

    public void gj(String string) {
        try {
            Path path;
            Path path2;
            if (this.bfc != null) {
                this.bfc.close();
                this.bfc = null;
            }
            if ((path2 = (path = this.bfb.getPath(string, new String[0])).getParent()) != null) {
                Files.createDirectories(path2, new FileAttribute[0]);
            }
            this.bfc = Files.newOutputStream(path, new OpenOption[0]);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to create new entry", throwable);
        }
    }

    public void write(byte[] byArray) {
        this.bfc.write(byArray);
    }

    public void close() {
        if (this.bfc != null) {
            this.bfc.close();
            this.bfc = null;
        }
        this.bfb.close();
    }

    public boolean isRecording() {
        return this.beQ;
    }

    public static enum a {
        DELETE,
        MOVE,
        NOTHING;

    }
}

