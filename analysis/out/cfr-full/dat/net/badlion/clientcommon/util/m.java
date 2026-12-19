/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public final class m {
    public static boolean l(Date date) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int n2 = calendar.get(1);
        int n3 = calendar.get(2);
        int n4 = calendar.get(5);
        calendar.clear();
        calendar.set(n2, n3, n4);
        return date.after(calendar.getTime());
    }

    public static boolean bAi() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int n2 = calendar.get(1);
        calendar.clear();
        calendar.set(n2, 11, 1);
        Date date = calendar.getTime();
        calendar.clear();
        calendar.set(n2, 11, 25);
        Date date2 = calendar.getTime();
        Date date3 = new Date();
        return date3.after(date) && date3.before(date2);
    }
}

