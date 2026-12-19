/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.DateUtils
 */
package net.badlion.clientcommon.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Period;
import java.util.Date;
import java.util.Locale;
import net.badlion.a.LC;
import org.apache.commons.lang3.time.DateUtils;

public class ct {
    private static final long cJq = 60000L;
    private static final long cJr = 3600000L;
    private static final long cJs = 86400000L;
    private static final long cJt = 604800000L;
    private static final long cJu = 2629670400L;
    private static final long cJv = 31556044800L;
    private static final SimpleDateFormat cJw = new SimpleDateFormat("HH:mm");
    private static final SimpleDateFormat cJx = new SimpleDateFormat("hh:mm a");
    private static final SimpleDateFormat aWj = new SimpleDateFormat();

    public static String aO(long l2) {
        if (l2 >= 31556044800L) {
            long l3 = l2 / 31556044800L;
            if (l3 > 1L) {
                return LC.b("{0} years", l3);
            }
            return LC.b("1 year", new Object[0]);
        }
        if (l2 >= 2629670400L) {
            long l4 = l2 / 2629670400L;
            if (l4 > 1L) {
                return LC.b("{0} months", l4);
            }
            return LC.b("1 month", new Object[0]);
        }
        if (l2 >= 604800000L) {
            long l5 = l2 / 604800000L;
            if (l5 != 1L) {
                return LC.b("{0} weeks", l5);
            }
            return LC.b("1 week", new Object[0]);
        }
        if (l2 >= 86400000L) {
            long l6 = l2 / 86400000L;
            if (l6 != 1L) {
                return LC.b("{0} days", l6);
            }
            return LC.b("1 day", new Object[0]);
        }
        if (l2 >= 3600000L) {
            long l7 = l2 / 3600000L;
            if (l7 != 1L) {
                return LC.b("{0} hours", l7);
            }
            return LC.b("1 hour", new Object[0]);
        }
        if (l2 >= 60000L) {
            long l8 = l2 / 60000L;
            if (l8 != 1L) {
                return LC.b("{0} minutes", l8);
            }
            return LC.b("1 minute", new Object[0]);
        }
        if (l2 >= 1000L) {
            long l9 = l2 / 1000L;
            if (l9 != 1L) {
                return LC.b("{0} seconds", l9);
            }
            return LC.b("1 second", new Object[0]);
        }
        return LC.b("1 second", new Object[0]);
    }

    public static String aP(long l2) {
        Cloneable cloneable;
        String string;
        Locale locale = new Locale(System.getProperty("user.language"), System.getProperty("user.country"));
        DateFormat dateFormat = DateFormat.getTimeInstance(1, locale);
        SimpleDateFormat simpleDateFormat = cJx;
        if (dateFormat instanceof SimpleDateFormat && (string = (cloneable = (SimpleDateFormat)dateFormat).toPattern()).indexOf(72) >= 0) {
            simpleDateFormat = cJw;
        }
        if (DateUtils.isSameDay((Date)(cloneable = new Date(l2)), (Date)new Date())) {
            return LC.b("Today at {0}", simpleDateFormat.format((Date)cloneable));
        }
        if (DateUtils.isSameDay((Date)cloneable, (Date)new Date(System.currentTimeMillis() - 86400000L))) {
            return LC.b("Yesterday at {0}", simpleDateFormat.format((Date)cloneable));
        }
        return aWj.format((Date)cloneable);
    }

    public static String formatTime(long l2) {
        return ct.a(l2, true);
    }

    public static String a(long l2, boolean bl2) {
        if (l2 == 0L) {
            return "N/A";
        }
        long l3 = (l2 /= 1000L) / 86400L;
        long l4 = l2 / 3600L % 24L;
        long l5 = l2 / 60L % 60L;
        long l6 = l2 % 60L;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl3 = true;
        if (l3 > 0L) {
            bl3 = false;
            stringBuilder.append(l3).append("d");
        }
        if (l4 > 0L) {
            if (!bl3 && bl2) {
                stringBuilder.append(' ');
            }
            bl3 = false;
            stringBuilder.append(l4).append("h");
        }
        if (l5 > 0L) {
            if (!bl3 && bl2) {
                stringBuilder.append(' ');
            }
            bl3 = false;
            stringBuilder.append(l5).append("m");
        }
        if (!bl3 && bl2) {
            stringBuilder.append(' ');
        }
        stringBuilder.append(l6).append("s");
        return stringBuilder.toString();
    }

    public static String a(Period period) {
        int n2 = period.getYears();
        int n3 = period.getMonths();
        int n4 = period.getDays();
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 > 0) {
            stringBuilder.append(n2 > 1 ? LC.b("{0} years", n2) : LC.b("{0} year", n2));
        }
        if (n3 > 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(n3 > 1 ? LC.b("{0} months", n3) : LC.b("{0} month", n3));
        }
        if (n4 > 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(n4 > 1 ? LC.b("{0} days", n4) : LC.b("{0} day", n4));
        }
        if (n2 == 0 && n3 == 0 && n4 == 0) {
            stringBuilder.append(LC.b("Less than a day", new Object[0]));
        }
        return stringBuilder.toString();
    }
}

