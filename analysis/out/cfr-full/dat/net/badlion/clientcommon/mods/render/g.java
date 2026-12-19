/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.FC;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xv;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHe;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fp;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.h;
import net.badlion.clientcommon.mods.render.i;
import net.badlion.clientcommon.mods.render.j;
import net.badlion.clientcommon.mods.render.m;
import net.badlion.clientcommon.mods.render.n;
import net.badlion.clientcommon.mods.render.o;
import net.badlion.clientcommon.mods.render.u;
import net.badlion.clientcommon.mods.render.v;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class g
extends Ys {
    @aBP
    private final List<c> entries = new ArrayList<c>();
    @aBP
    @aBX(bpW="3.15")
    private final List<b> actionEntries = new ArrayList<b>();
    private transient List<d> bZq = null;
    private final transient int bZr = 10;
    private final transient int bZs = 10;
    private final transient int bZt = 40;
    private transient int bZu;
    private transient String bZv;

    public g() {
        super(LC.cW("Auto Text"), LC.cW("Set small macros to execute commands quickly"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(58, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931360-AutoText-Mod");
        for (c c2 : this.entries) {
            c2.bdm();
        }
    }

    @Override
    public void reset() {
        this.entries.clear();
        this.actionEntries.clear();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        CharSequence charSequence;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<zu<?>, String> map = Ys.addOrSetCategory(linkedHashMap, LC.b("Macros", new Object[0]));
        if (this.bZq != null) {
            charSequence = new StringBuilder("\n").append((Object)WY.RED).append(LC.b("This server is using a message whitelist. You can only use the following messages:", new Object[0]));
            for (d object2 : this.bZq) {
                ((StringBuilder)charSequence).append("\n").append((Object)WY.RED).append(" - ").append(object2.command);
            }
            map.put((zu<?>)((Ah)((Ah)new Ah(((StringBuilder)charSequence).toString()).bT("mod-options-auto-text-info")).aa(f2)).a(zw.a.INLINE), "");
        }
        charSequence = LC.b("Create Macro", new Object[0]);
        map.put((zu<?>)((AO)((AO)new AO((String)charSequence).bT("mod-option-button")).q(f2 - 28.0f, f2 - 28.0f)).f(new h(this)), (String)charSequence);
        map.put(new FC(this, f2, this.entries, new i(this), new j(this)), "");
        Map<zu<?>, String> map2 = Ys.addOrSetCategory(linkedHashMap, LC.b("Actions", new Object[0]));
        String string = LC.b("Create Text Action", new Object[0]);
        map2.put((zu<?>)((AO)((AO)((AO)new AO(string).bT("mod-option-button")).q(f2 - 28.0f, f2 - 28.0f)).f(new m(this))).y((zu<?>)new II(LC.b("A Text Action allows you to do something when a specific chat message is received", new Object[0]), new String[0]).a(IJ.a.MOUSE_TOP)), string);
        map2.put(new FC(this, f2, this.actionEntries, new n(this), new o(this)), "");
        return linkedHashMap;
    }

    public void a(c c2) {
        this.entries.remove(c2);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fp) {
            if (db.minecraft.UP() != null && this.entries != null) {
                fp fp2 = (fp)event;
                ArrayList<c> arrayList = new ArrayList<c>();
                for (c c2 : this.entries) {
                    if (c2.toggleKeybind == null || !c2.toggleKeybind.a(fp2.kO(), fp2.lc(), fp2.ld(), fp2.le())) continue;
                    arrayList.add(c2);
                }
                for (c c2 : arrayList) {
                    if (!c2.isEnabled() || c2.toggleKeybind == null || !c2.toggleKeybind.matches() || !fp2.isPressed() || c2.command == null || c2.command.isEmpty()) continue;
                    boolean bl2 = true;
                    if (this.bZq != null) {
                        bl2 = false;
                        for (d d2 : this.bZq) {
                            if (!d2.matches(c2.command)) continue;
                            bl2 = true;
                            break;
                        }
                        if (!bl2) {
                            Xl xl2 = ab.a(LC.b("You can't use this command on that server. Check the mod settings for more information.", new Object[0]), WY.RED);
                            db.minecraft.UP().f(xl2);
                        }
                    }
                    if (!bl2) continue;
                    db.minecraft.UP().dP(c2.command);
                }
            }
        } else if (event instanceof eO) {
            String string = ((eO)event).kE().ajp();
            for (b b2 : this.actionEntries) {
                boolean bl3 = b2.matches(string);
                if (!bl3) continue;
                if (b2.action == a.HIDE || b2.action == a.HIDE_AND_SHOW_TITLE) {
                    event.setCancelled(true);
                }
                if (b2.action != a.SHOW_TITLE && b2.action != a.HIDE_AND_SHOW_TITLE) continue;
                if (b2.titleMessage == null || b2.titleMessage.trim().isEmpty()) {
                    return;
                }
                this.bZv = WY.getTextWithFormattingCodesFromAmpersand(b2.titleMessage);
                this.getClass();
                this.getClass();
                this.bZu = 10 + this.bZt + 10;
            }
        } else if (event instanceof fC) {
            this.bdk();
        } else if (event instanceof fT) {
            --this.bZu;
        }
        super.onEvent(event);
    }

    private void bdk() {
        if (this.bZu > 0 && this.bZv != null) {
            float f2 = (float)this.bZu - db.minecraft.UR().ake();
            int n2 = 255;
            this.getClass();
            if (this.bZu > 10 + this.bZt) {
                this.getClass();
                this.getClass();
                float f3 = (float)(10 + this.bZt + 10) - f2;
                this.getClass();
                n2 = (int)(f3 * 255.0f / 10.0f);
            }
            this.getClass();
            if (this.bZu <= 10) {
                this.getClass();
                n2 = (int)(f2 * 255.0f / 10.0f);
            }
            if ((n2 = Math.min(255, Math.max(n2, 0))) > 8) {
                db.minecraft.a(null, null, -1, -1, -1);
                db.iW.adZ();
                db.iW.n(770, 771, 1, 0);
                db.iW.aes();
                db.iW.s((float)db.minecraft.UJ() / 2.0f, (float)db.minecraft.UK() / 2.0f, 0.0f);
                db.iW.r(4.0f, 4.0f, 4.0f);
                db.minecraft.UO().c(this.bZv, -db.minecraft.UO().cq(this.bZv) / 2, -10.0f, 0xFFFFFF | n2 << 24 & 0xFF000000, true);
                db.iW.aet();
                db.iW.aea();
            }
        } else {
            this.bZv = null;
        }
    }

    public void sort() {
        Collections.sort(this.entries, new u(this));
    }

    public void b(c c2) {
        c c3 = new c(c2.name, c2.command, c2.toggleKeybind.mp());
        c3.setEnabled(c2.isEnabled());
    }

    @Override
    public void handleModServerSetting(String string, JsonElement jsonElement, boolean bl2) {
        if ("whitelistedCommands".equals(string)) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            ArrayList<d> arrayList = new ArrayList<d>();
            for (JsonElement jsonElement2 : jsonArray) {
                String string2 = jsonElement2.getAsString();
                arrayList.add(new d(string2, string2.split(" "), null));
            }
            this.bZq = arrayList;
            if (bl2) {
                try {
                    db.getInstance().fJ().a(new aHI().lM(LC.b("AutoText", new Object[0])).lN(LC.b("The AutoText mod is restricted on that server. Check the mod settings for more information.", new Object[0])).a(aHH.a.INFO).byS());
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    @Override
    public void resetModServerSettings() {
        this.bZq = null;
    }

    static /* synthetic */ List a(g g2) {
        return g2.entries;
    }

    static /* synthetic */ List b(g g2) {
        return g2.actionEntries;
    }

    @aBN
    private static enum a {
        HIDE(LC.cW("Hide From Chat")),
        SHOW_TITLE(LC.cW("Show Text")),
        HIDE_AND_SHOW_TITLE(LC.cW("Both"));

        private final String text;

        private a(String string2) {
            this.text = string2;
        }

        public String getText() {
            return LC.translate(this.text, new Object[0]);
        }
    }

    private static class b
    extends aHe {
        @aBP
        private String key;
        private transient Pattern pattern = null;
        @aBP
        private MutableBoolean useRegex = new MutableBoolean(false);
        @aBP
        private MutableBoolean containsMatching = new MutableBoolean(true);
        @aBP
        private MutableBoolean caseSensitive = new MutableBoolean(false);
        @aBP
        private a action = a.HIDE;
        @aBP
        private String titleMessage = "";

        private b() {
        }

        @Override
        public String apv() {
            if (this.key == null || this.key.trim().isEmpty()) {
                return LC.b("Empty", new Object[0]);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append(" (");
            if (this.useRegex.isTrue()) {
                stringBuilder.append("Regex");
            } else {
                if (this.containsMatching.isTrue()) {
                    stringBuilder.append(LC.b("Contains", new Object[0]));
                } else {
                    stringBuilder.append(LC.b("Literal", new Object[0]));
                }
                if (this.caseSensitive.isTrue()) {
                    stringBuilder.append(", ");
                    stringBuilder.append("Case Sensitive");
                }
            }
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public void kt(String string) {
            this.key = string;
            if (this.key == null || this.key.isEmpty()) {
                this.pattern = null;
            } else {
                try {
                    this.pattern = Pattern.compile(this.key);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }

        private boolean matches(String string) {
            boolean bl2;
            if (!this.isEnabled()) {
                return false;
            }
            String string2 = this.key;
            if (string2 == null || string2.trim().isEmpty()) {
                return false;
            }
            if (this.useRegex.isTrue()) {
                if (this.pattern == null) {
                    this.kt(string2);
                }
                if (this.pattern == null) {
                    return false;
                }
                Matcher matcher = this.pattern.matcher(string);
                return matcher.find();
            }
            if (this.caseSensitive.isFalse()) {
                string = string.toLowerCase(Locale.ROOT);
                string2 = string2.toLowerCase(Locale.ROOT);
            }
            return (bl2 = this.containsMatching.isFalse()) ? string.equals(string2) : string.contains(string2);
        }

        public boolean bdl() {
            try {
                Pattern.compile(this.key);
            }
            catch (Exception exception) {
                db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Text Action", new Object[0])).lN(LC.b("Invalid regex matching key '{0}'", this.key)).byS());
                return false;
            }
            return true;
        }

        /* synthetic */ b(h h2) {
            this();
        }

        static /* synthetic */ String a(b b2) {
            return b2.key;
        }

        static /* synthetic */ MutableBoolean b(b b2) {
            return b2.useRegex;
        }

        static /* synthetic */ MutableBoolean c(b b2) {
            return b2.containsMatching;
        }

        static /* synthetic */ MutableBoolean d(b b2) {
            return b2.caseSensitive;
        }

        static /* synthetic */ a a(b b2, a a2) {
            b2.action = a2;
            return b2.action;
        }

        static /* synthetic */ String a(b b2, String string) {
            b2.titleMessage = string;
            return b2.titleMessage;
        }
    }

    private static class d {
        private final String command;
        private final String[] bZC;

        private d(String string, String[] stringArray) {
            this.command = string;
            this.bZC = stringArray;
        }

        private boolean matches(String string) {
            if (string == null || this.command.length() > string.length()) {
                return false;
            }
            String[] stringArray = string.split(" ");
            if (this.bZC.length > stringArray.length) {
                return false;
            }
            for (int i2 = 0; i2 < this.bZC.length; ++i2) {
                String string2 = this.bZC[i2];
                if (string2.equalsIgnoreCase(stringArray[i2])) continue;
                return false;
            }
            return true;
        }

        /* synthetic */ d(String string, String[] stringArray, h h2) {
            this(string, stringArray);
        }
    }

    public static class c
    extends aHe {
        @aBP
        private Xv.a toggleKey;
        @aBP
        private boolean migratedKeys = false;
        @aBP
        private gm toggleKeybind;
        @aBP
        private String command;
        @aBP
        private String name;

        c(String string, String string2, gm gm2) {
            super(string, false);
            this.command = string2;
            this.name = string;
            this.toggleKeybind = gm2;
            this.bdm();
        }

        @Override
        public void setEnabled(boolean bl2) {
            super.setEnabled(bl2);
        }

        @Override
        public String apv() {
            return this.name;
        }

        @Override
        public String aqI() {
            List list = db.getInstance().getWrapper().getActiveModProfile().getAutoText().bZq;
            if (list != null) {
                boolean bl2 = false;
                for (d d2 : list) {
                    if (!d2.matches(this.command)) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) {
                    return (Object)((Object)WY.RED) + this.name;
                }
            }
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }

        public gm aoU() {
            this.bdm();
            return this.toggleKeybind;
        }

        private void bdm() {
            if (this.toggleKeybind == null) {
                this.toggleKeybind = new gm();
                db.jI.a(new gn(LC.b("Auto Text", new Object[0]), this.name, this.toggleKeybind, new v(this)));
            }
            if (!this.migratedKeys && this.toggleKey != null) {
                this.toggleKeybind.b(this.toggleKey);
                this.migratedKeys = true;
            }
        }

        static /* synthetic */ String a(c c2, String string) {
            c2.name = string;
            return c2.name;
        }

        static /* synthetic */ String b(c c2, String string) {
            c2.command = string;
            return c2.command;
        }
    }
}

