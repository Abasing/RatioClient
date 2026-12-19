/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.concurrent.Phaser;
import net.badlion.a.WJ;
import net.badlion.a.Z;
import net.badlion.a.aBO;
import net.badlion.a.aQl;
import net.badlion.a.aaR;
import net.badlion.a.cy;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bA;

@aBO
public class Y {
    public static void generateMipmap(Phaser phaser, bmi bmi2, int n2) {
        phaser.register();
        db.jp.l(new Z(bmi2, n2, phaser));
    }

    public static void processTexture(jy jy2, jy jy3, BufferedImage[] bufferedImageArray) {
        aQl aQl2 = new aQl(jy3);
        bA.process((WJ)aQl2, bufferedImageArray);
        aaR.processGlassTextureStatic((WJ)aQl2, bufferedImageArray[0]);
        cy.processTexture(bufferedImageArray, jy2);
    }
}

