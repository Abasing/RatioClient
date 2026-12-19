/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.DecimalFormat;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ay {
    private static final Logger LOGGER = LogManager.getLogger(ay.class);
    private static final DecimalFormat bJk = new DecimalFormat("#,##0.#");
    private static final String[] cFi = new String[]{"B", "KB", "MB", "GB", "TB"};

    public static long mu(String string) {
        File file;
        File file2 = new File(db.minecraft.UE(), "saves");
        if (file2.exists() && (file = new File(file2, string + "/level.dat")).exists()) {
            try {
                BasicFileAttributes basicFileAttributes = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]);
                return basicFileAttributes.creationTime().toMillis();
            }
            catch (IOException iOException) {
                LOGGER.error("Failed to read save file creation time!");
                LOGGER.catching((Throwable)iOException);
            }
        }
        return 0L;
    }

    public static String aF(long l2) {
        int n2 = (int)(Math.log10(l2) / 3.0);
        double d2 = 1 << n2 * 10;
        if (n2 > cFi.length || n2 < 0) {
            return null;
        }
        return bJk.format((double)l2 / d2) + " " + cFi[n2];
    }
}

