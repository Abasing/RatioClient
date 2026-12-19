/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.a.ye;
import net.badlion.a.yl;
import net.badlion.clientcommon.util.ag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

@aBN
public class yk {
    private static final Logger LOGGER = LogManager.getLogger(yk.class);
    @Nullable
    public static yk imagePanels;
    public static ag<yk> future;
    public final List<ye> mainImagePanels = new ArrayList<ye>();
    public final List<ye> subImagePanels = new ArrayList<ye>();
    public final List<ye> bottomRightPanels = new ArrayList<ye>();

    public static void yZ() {
        future = db.jp.b(new yl());
    }

    public static Optional<ye> za() {
        yk yk2 = imagePanels;
        if (yk2 != null && yk2.mainImagePanels.size() > 0) {
            return Optional.of(yk2.mainImagePanels.get(0));
        }
        return Optional.empty();
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

