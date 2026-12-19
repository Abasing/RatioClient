/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.badlion.a.aaN;
import net.badlion.a.adN;
import net.badlion.a.db;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class adO {
    private static final Logger LOGGER = LogManager.getLogger(adO.class);
    private static final SimpleDateFormat aWp = new SimpleDateFormat("dd-MM-yyyy");
    private static final SimpleDateFormat aWX = new SimpleDateFormat("yyyy-MM-dd");
    private final Path aWY;
    private final Path aWZ;
    private Date aXa;

    public adO() {
        String string;
        try {
            string = db.minecraft.lT().getPlayerUUID().toString();
        }
        catch (NullPointerException | NumberFormatException runtimeException) {
            LOGGER.info("Failed to load player's AutoTip configuration.");
            if (!(runtimeException instanceof NullPointerException)) {
                LOGGER.catching((Throwable)runtimeException);
            }
            string = "generic";
        }
        this.aWY = this.fD(db.minecraft.UE().getAbsolutePath() + "/mods/autotip/" + string);
        this.aWZ = this.fC("stats");
    }

    public void auq() {
        if (!Files.exists(this.aWZ, new LinkOption[0])) {
            Files.createDirectories(this.aWZ, new FileAttribute[0]);
        }
    }

    public Path aur() {
        return this.aWZ;
    }

    public boolean exists(String string) {
        return Files.exists(this.fC(string), new LinkOption[0]);
    }

    public void delete(String string) {
        this.delete(this.fC(string));
    }

    public void delete(File file) {
        this.delete(file.toPath());
    }

    public void delete(Path path) {
        try {
            Files.delete(path);
        }
        catch (IOException iOException) {
            aaN.LOGGER.error("Could not delete file " + path);
        }
    }

    public File j(Date date) {
        return this.a(this.aWZ, aWp.format(date) + ".at");
    }

    public File k(Date date) {
        return this.a(this.aWZ, aWX.format(date) + ".at");
    }

    public Date aus() {
        if (this.aXa != null) {
            return this.aXa;
        }
        File[] fileArray = this.aur().toFile().listFiles();
        if (fileArray != null) {
            for (File file : fileArray) {
                Path path = file.toPath();
                Date date = this.a(path);
                if (date == null) continue;
                this.aXa = date;
                return this.aXa;
            }
        }
        this.aXa = adN.aup();
        return this.aXa;
    }

    private Date a(Path path) {
        String string = FilenameUtils.getBaseName((String)path.getFileName().toString());
        try {
            return new Date(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    public File fB(String string) {
        return this.fC(string).toFile();
    }

    public Path fC(String string) {
        return this.b(this.aWY, string);
    }

    private File a(Path path, String string) {
        return this.b(path, string).toFile();
    }

    private Path b(Path path, String string) {
        return path.resolve(this.fE(string));
    }

    private Path fD(String string) {
        return Paths.get(this.fE(string), new String[0]);
    }

    private String fE(String string) {
        return string.replaceAll("///", File.separator);
    }
}

