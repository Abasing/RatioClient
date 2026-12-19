/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bfm
 *  boq
 *  dd
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.ae;
import net.badlion.a.af;
import net.badlion.a.ag;
import net.badlion.a.ah;
import net.badlion.a.ai;
import net.badlion.a.aj;
import net.badlion.a.ak;
import net.badlion.a.al;
import net.badlion.a.am;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ad {
    private static final Logger LOGGER = LogManager.getLogger(ad.class);

    public static void a(bmh bmh2, bni bni2, Map.Entry<String, bmi> entry, bmf bmf2, CountDownLatch countDownLatch) {
        db.jp.l(new ae(entry, bmh2, bni2, bmf2, countDownLatch));
    }

    public static void a(Map<jy, bgl> map, bot bot2, jy jy2, bov bov2, Phaser phaser) {
        phaser.register();
        db.jp.l(new af(map, jy2, bot2, bov2, phaser));
    }

    public static void a(bot bot2, bov bov2, CountDownLatch countDownLatch) {
        db.jp.l(new ag(bot2, bov2, countDownLatch));
    }

    public static void a(bot bot2, jy jy2, bgl bgl2, Phaser phaser) {
        phaser.register();
        db.jp.l(new ah(bot2, bgl2, jy2, phaser));
    }

    public static void a(bot bot2, Map.Entry<bov, bgm.d> entry, dd<bov, boq> dd2, CountDownLatch countDownLatch) {
        db.jp.l(new ai(entry, bot2, dd2, countDownLatch));
    }

    public static void b(bot bot2, Map.Entry<String, jy> entry, dd<bov, boq> dd2, CountDownLatch countDownLatch) {
        db.jp.l(new aj(entry, bot2, dd2, countDownLatch));
    }

    public static void a(bou bou2) {
        db.jp.l(new ak(bou2));
    }

    public static jy a(String string, jy jy2, int n2) {
        if (n2 == 0) {
            return new jy(jy2.b(), string + '/' + jy2.a() + ".png");
        }
        return new jy(jy2.b(), string + "/mipmaps/" + jy2.a() + '.' + n2 + ".png");
    }

    public static void a(bfm bfm2) {
        if (bfm2 != null) {
            db.jp.m(new al(bfm2));
        }
    }

    public static void a(bot bot2, zw zw2, Phaser phaser) {
        phaser.register();
        db.jp.l(new am(bot2, zw2, phaser));
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

