/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.VH;
import net.badlion.a.VL;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.Xl;
import net.badlion.a.Yl;
import net.badlion.a.aBP;
import net.badlion.a.afm;
import net.badlion.a.afn;
import net.badlion.a.afp;
import net.badlion.a.afq;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afo {
    private static final Logger LOGGER = LogManager.getLogger(afo.class);
    private static final Pattern bbm = Pattern.compile("We've generated a random username for you: \\s*(?<nick>\\S+)");
    private final List<afm> bbn = new ArrayList<afm>();
    private final Cache<String, String> bbo = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
    private final Cache<Xl, Xl> bbp = Caffeine.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).maximumSize(5000L).build();
    private final Set<String> bbq = new HashSet<String>();
    private final List<Integer> bbr = new ArrayList<Integer>(128);
    private int bbs;

    void a(afn afn2) {
        Object object;
        Object object2;
        Object object3;
        Wr wr2 = db.minecraft.US();
        if (wr2 != null && wr2.afK()) {
            object3 = wr2.afL();
            int n2 = wr2.afM();
            if (object3 != null && n2 < object3.adA()) {
                try {
                    object2 = object3.cZ(n2);
                    if (object2 == null || ((String)object2).trim().isEmpty()) {
                        return;
                    }
                    try {
                        object2 = db.jd.dW((String)object2).ajo();
                    }
                    catch (JsonSyntaxException | NullPointerException throwable) {
                        // empty catch block
                    }
                    object2 = WY.getTextWithoutFormattingCodes(((String)object2).replace("\n", " "));
                    object = bbm.matcher((CharSequence)object2);
                    if (((Matcher)object).find()) {
                        String string = ((Matcher)object).group("nick");
                        this.z(string, db.minecraft.lT().getUsername());
                    }
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to replace nick in book : " + exception.getMessage(), (Throwable)exception);
                }
            }
        }
        if ((object3 = db.minecraft.UY()) != null) {
            VL vL2 = db.minecraft.lT();
            object2 = vL2.getPlayerUUID();
            object = vL2.getUsername();
            for (VH vH2 : object3.acT()) {
                boolean bl2;
                UUID uUID = vH2.getId();
                String string = vH2.getName();
                boolean bl3 = bl2 = uUID != null && uUID.equals(object2);
                if (afn2.hideOwnName.isTrue() && bl2 && !afn2.selfName.isEmpty()) {
                    this.z(string, afn2.selfName);
                    continue;
                }
                if (afn2.hideOwnName.isFalse() && bl2) {
                    if (string.equalsIgnoreCase((String)object)) continue;
                    this.z(string, (String)object);
                    continue;
                }
                if (!afn2.hideOtherNames.isTrue()) continue;
                this.z(string, afn.wordManager.a(afn2, string));
            }
        }
    }

    public String[] a(String[] stringArray, String string) {
        afn afn2 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        if (!afn2.isEnabled() || afn2.hideNames.isFalse()) {
            return stringArray;
        }
        String[] stringArray2 = string.split(" ");
        String string2 = stringArray2[stringArray2.length - 1];
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = this.apply(stringArray[i2]);
        }
        for (afm afm2 : this.bbn) {
            if (!afm2.axn().toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(afm2.axn());
        }
        HashSet hashSet = Sets.newHashSet((Object[])stringArray);
        hashSet.addAll(arrayList);
        return hashSet.toArray(new String[0]);
    }

    public String fS(String string) {
        afn afn2 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        if (!afn2.isEnabled() || afn2.hideNames.isFalse()) {
            return string;
        }
        for (afm afm2 : this.bbn) {
            string = afm2.axm().matcher(string).replaceAll(Matcher.quoteReplacement(afm2.axl()));
        }
        return string;
    }

    @aBP
    public String apply(String string) {
        if (string == null) {
            return null;
        }
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (yl2 == null) {
            return string;
        }
        afn afn2 = yl2.getNickHider();
        if (!afn2.isEnabled() || afn2.hideNames.isFalse()) {
            return string;
        }
        String string2 = (String)this.bbo.getIfPresent((Object)string);
        if (string2 == null) {
            string2 = this.fT(string);
            this.bbo.put((Object)string, (Object)string2);
        }
        return string2;
    }

    @aBP
    public Xl apply(Xl xl2) {
        if (xl2 == null) {
            return null;
        }
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (yl2 == null) {
            return xl2;
        }
        afn afn2 = yl2.getNickHider();
        if (!afn2.isEnabled() || afn2.hideNames.isFalse()) {
            return xl2;
        }
        Xl xl3 = (Xl)this.bbp.getIfPresent((Object)xl2);
        if (xl3 == null) {
            xl3 = xl2.aju().b(new afp(this));
            this.bbp.put((Object)xl2, (Object)xl3);
        }
        return xl3;
    }

    private String fT(String string) {
        int n2 = 0;
        int n3 = 0;
        for (afm afm2 : this.bbn) {
            if (afm2.axk().matcher(string).find()) {
                if (n3 >= this.bbr.size()) {
                    this.bbr.add(n2);
                } else {
                    this.bbr.set(n3, n2);
                }
                ++n3;
            }
            ++n2;
        }
        n2 = 0;
        Iterator<Object> iterator = this.bbr.iterator();
        while (iterator.hasNext()) {
            int n4 = (Integer)iterator.next();
            if (++n2 > n3) break;
            afm afm3 = this.bbn.get(n4);
            string = afm3.axk().matcher(string).replaceAll(Matcher.quoteReplacement(afm3.axn()));
        }
        return string;
    }

    void reset() {
        this.bbn.clear();
        this.bbo.invalidateAll();
        this.bbp.invalidateAll();
        this.bbq.clear();
        this.bbr.clear();
        this.axp();
    }

    private void z(String string, String string2) {
        String string3 = string.toLowerCase(Locale.ROOT);
        if (this.bbq.contains(string3)) {
            return;
        }
        if (string.isEmpty() || string.contains(" ")) {
            return;
        }
        this.bbq.add(string3);
        int n2 = 66;
        String string4 = "\\b" + Pattern.quote(string2) + "\\b";
        afm afm2 = new afm(Pattern.compile(Pattern.quote(string), n2), string, Pattern.compile(string4, n2), string2);
        this.bbn.add(afm2);
        Collections.sort(this.bbn, new afq(this));
        this.bbo.invalidateAll();
        this.bbp.invalidateAll();
        this.axp();
    }

    public int axo() {
        return this.bbs;
    }

    public void axp() {
        ++this.bbs;
    }

    public boolean isActive() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (yl2 == null) {
            return false;
        }
        afn afn2 = yl2.getNickHider();
        return afn2.isEnabled() && !afn2.hideNames.isFalse();
    }

    static /* synthetic */ String a(afo afo2, String string) {
        return afo2.fT(string);
    }
}

