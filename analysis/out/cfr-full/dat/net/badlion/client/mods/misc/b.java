/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afq
 *  aiq
 *  alz
 *  amo
 *  cj
 */
package net.badlion.client.mods.misc;

import net.badlion.a.db;

public class b {
    private static final double[] eZ = new double[]{0.125, 0.1875, 0.25, 0.3125, 0.375, 0.4375, 0.5, 0.5725};
    private static final double[] fa = new double[]{0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0};
    private static final double[] fb = new double[]{0.3125, 0.5, 0.6875, 0.875};

    public static void a(adm adm2, cj cj2, afh afh2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue().booleanValue() || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue().booleanValue() && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            alz alz2 = adm2.p(cj2);
            Integer n2 = (Integer)alz2.b((amo)afz.a);
            afh2.F = alz2.c() instanceof afq || alz2.c() instanceof aiq ? eZ[n2] : fa[n2];
        } else {
            afh2.F = 0.25;
        }
    }

    public static void b(adm adm2, cj cj2, afh afh2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxesInOtherGames.getValue().booleanValue() || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().updatedCropHitboxes.getValue().booleanValue() && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            alz alz2 = adm2.p(cj2);
            Integer n2 = (Integer)alz2.b((amo)aid.a);
            afh2.F = fb[n2];
        } else {
            afh2.F = 0.25;
        }
    }
}

