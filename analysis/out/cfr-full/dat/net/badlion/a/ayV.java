/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import java.util.function.Function;
import net.badlion.a.Dg;
import net.badlion.a.EI;
import net.badlion.a.JC;
import net.badlion.a.LC;
import net.badlion.a.XT;
import net.badlion.a.YN;
import net.badlion.a.aKv;
import net.badlion.a.ais;
import net.badlion.a.akB;
import net.badlion.a.akH;
import net.badlion.a.akI;
import net.badlion.a.aqL;
import net.badlion.a.asw;
import net.badlion.a.axP;
import net.badlion.a.axU;
import net.badlion.a.ayH;
import net.badlion.a.ayo;
import net.badlion.a.ayw;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum ayv {
    TYPE(LC.cW("Type"), new f(true, LC.cW("Singleplayer"), LC.cW("Multiplayer")), axP2 -> db.minecraft.Vt() ? "Singleplayer" : "Multiplayer", null, null, (ayo2, object) -> ayo2.writeString((String)object), (axU2, n2) -> axU2.readString()),
    WORLD(LC.cW("World"), (e)new g(null), axP2 -> db.minecraft.VK(), "", TYPE, object -> object.equals("Singleplayer"), (ayo2, object) -> ayo2.writeString((String)object), (axU2, n2) -> axU2.readString()),
    SERVER(LC.cW("Server"), new g(null), axP2 -> db.minecraft.Vy(), "", TYPE, object -> object.equals("Multiplayer"), object -> object.equals(db.minecraft.Vy()) || db.iS.bEi().matcher((String)object).matches() && db.iS.atA(), (ayo2, object) -> ayo2.writeString((String)object), (axU2, n2) -> axU2.readString()),
    WORLD_DIMENSION(LC.cW("Dimension"), new d<XT>(XT.class, XT::getDisplay), axP2 -> db.minecraft.kA().ani(), WORLD, object -> true, (ayo2, object) -> ayo2.writeByte(((XT)((Object)((Object)object))).getId()), (axU2, n2) -> XT.fromMinecraftId(axU2.readByte())),
    SERVER_DIMENSION(LC.cW("Dimension"), new d<XT>(XT.class, XT::getDisplay), axP2 -> db.minecraft.kA().ani(), SERVER, object -> !db.iS.bEi().matcher((String)object).matches(), (ayo2, object) -> ayo2.writeByte(((XT)((Object)((Object)object))).getId()), (axU2, n2) -> XT.fromMinecraftId(axU2.readByte())),
    HYPIXEL_MINIGAME(LC.cW("Hypixel Minigame"), (e)new g(null), axP2 -> {
        aKv.b b2 = db.iS.bEb();
        if (b2 == null) {
            return null;
        }
        return b2.bEk();
    }, "", SERVER, object -> db.iS.bEi().matcher((String)object).matches(), (ayo2, object) -> ayo2.writeString((String)object), (axU2, n2) -> axU2.readString()),
    SKYBLOCK_ISLAND(LC.cW("Skyblock Island"), new d<asw.b>(asw.b.class, asw.b::getTablistName), axP2 -> asw.getCurrentIsland(), (Object)((Object)asw.b.HUB), HYPIXEL_MINIGAME, object -> object.equals("SKYBLOCK"), (ayo2, object) -> ayo2.ar(((asw.b)((Object)((Object)object))).ordinal()), (axU2, n2) -> asw.b.values()[(int)axU2.bmE()]),
    DUNGEON_FLOOR(LC.cW("Dungeon Floor"), new d<akB>(akB.class, akB::getNameTranslated), axP2 -> ais.bhD.aJe(), (Object)((Object)akB.FLOOR_VII), SKYBLOCK_ISLAND, object -> object == asw.b.DUNGEON, (ayo2, object) -> ayo2.ar(((akB)((Object)((Object)object))).ordinal()), (axU2, n2) -> akB.values()[(int)axU2.bmE()]),
    KUUDRA_PHASE(LC.cW("Kuudra Phase"), (e)new f(true, LC.cW("Supplies"), LC.cW("Build Ballista"), LC.cW("Fuel Ballista"), LC.cW("Killed"), LC.cW("P5")), axP2 -> db.getInstance().getActiveModProfile().getSkyblockAddons().aCS().aVH(), "Supplies", SKYBLOCK_ISLAND, object -> object == asw.b.KUUDRA, (ayo2, object) -> ayo2.writeString((String)object), (axU2, n2) -> axU2.readString()),
    FLOOR_TIMER(LC.cW("Floor Running Timer"), new d<akI>(akI.class, axP2 -> akI.getTimers((akB)((Object)((Object)axP2.a(DUNGEON_FLOOR)))).toArray(new akI[0]), akI::getName), axP2 -> {
        if (ais.bhD.aJe() != axP2.a(DUNGEON_FLOOR)) {
            return null;
        }
        for (Map.Entry<akI, akH> entry : aqL.bQm.entrySet()) {
            if (!entry.getValue().isActive()) continue;
            return entry.getKey();
        }
        return null;
    }, (Object)((Object)akI.BLOOD_OPEN), DUNGEON_FLOOR, object -> true, object -> {
        akH akH2 = aqL.bQm.get(object);
        return akH2 != null && akH2.isActive();
    }, (ayo2, object) -> ayo2.writeString(((akI)((Object)((Object)object))).name()), (axU2, n2) -> akI.valueOf(axU2.readString()));

    private static final Logger LOGGER;
    private final String optionName;
    private final e conditionType;
    private final Function<axP, Object> defaul;
    private final Object forcedDefault;
    private final ayv dependancy;
    private final Function<Object, Boolean> shouldShowSetting;
    private final Function<Object, Boolean> shouldShowWaypoint;
    private final c encoder;
    private final a decoder;

    private ayv(String string2, e e2, Function<axP, Object> function, ayv ayv2, Function<Object, Boolean> function2, c c2, a a2) {
        this(string2, e2, function, null, ayv2, function2, object -> object.equals(function.apply(null)), c2, a2);
    }

    private ayv(String string2, e e2, Function<axP, Object> function, ayv ayv2, Function<Object, Boolean> function2, Function<Object, Boolean> function3, c c2, a a2) {
        this(string2, e2, function, null, ayv2, function2, function3, c2, a2);
    }

    private ayv(String string2, e e2, Function<axP, Object> function, Object object2, ayv ayv2, Function<Object, Boolean> function2, c c2, a a2) {
        this(string2, e2, function, object2, ayv2, function2, object -> object.equals(function.apply(null)), c2, a2);
    }

    private ayv(String string2, e e2, Function<axP, Object> function, Object object, ayv ayv2, Function<Object, Boolean> function2, Function<Object, Boolean> function3, c c2, a a2) {
        this.optionName = string2;
        this.conditionType = e2;
        this.defaul = function;
        this.forcedDefault = object;
        this.dependancy = ayv2;
        this.shouldShowSetting = function2;
        this.shouldShowWaypoint = function3;
        this.encoder = c2;
        this.decoder = a2;
    }

    public Object getDefault(axP axP2) {
        try {
            return this.defaul.apply(axP2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public boolean shouldShowSetting(axP axP2) {
        if (this.dependancy == null) {
            return true;
        }
        return this.dependancy.shouldShowSetting(axP2) && axP2.b(this.dependancy).isTrue() && this.shouldShowSetting.apply(axP2.a(this.dependancy)) != false;
    }

    public boolean shouldShowWaypoint(axP axP2) {
        Boolean bl2 = axP2.d(this);
        if (bl2 != null) {
            return bl2;
        }
        return this.shouldShowWaypoint.apply(axP2.a(this));
    }

    public Object ensureCorrectType(Object object) {
        return this.conditionType.ensureCorrectType(object);
    }

    public void writeVal(ayo ayo2, Object object) {
        this.encoder.encode(ayo2, object);
    }

    public Object readVal(axU axU2, int n2) {
        return this.decoder.decode(axU2, n2);
    }

    public YN<?, ?> buildOption(axP axP2, Runnable runnable) {
        return new ayH(LC.translate(this.optionName, new Object[0]), axP2.b(this), axP2.b(this).isFalse() ? null : this.conditionType.a(axP2, axP2.a(this), object -> {
            axP2.a(this, object);
            db.jp.b(runnable, 50L);
        }), () -> {
            if (axP2.a(this) == null) {
                Object object = this.getDefault(axP2);
                if (object == null) {
                    object = this.forcedDefault;
                }
                if (object == null) {
                    LOGGER.warn("No forced default value for " + (Object)((Object)this));
                }
                axP2.a(this, object);
                axP2.b(this).setValue(true);
            }
            runnable.run();
        }, () -> {
            axP2.a(this, this.getDefault(axP2));
            runnable.run();
        });
    }

    static {
        LOGGER = LogManager.getLogger(ayv.class);
    }

    private static class d<T extends Enum<T>>
    extends b<T> {
        private final Class<T> type;
        private final Function<axP, T[]> cnI;
        private final Function<T, String> cnJ;

        public d(Class<T> clazz) {
            this(clazz, axP2 -> (Enum[])clazz.getEnumConstants(), null);
        }

        public d(Class<T> clazz, Function<T, String> function) {
            this(clazz, axP2 -> (Enum[])clazz.getEnumConstants(), function);
        }

        public d(Class<T> clazz, Function<axP, T[]> function, Function<T, String> function2) {
            super(null);
            this.type = clazz;
            this.cnI = function;
            if (function2 == null) {
                function2 = Enum::name;
            }
            this.cnJ = function2;
        }

        @Override
        public Object ensureCorrectType(Object object) {
            if (object instanceof String) {
                try {
                    return Enum.valueOf(this.type, (String)object);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    return null;
                }
            }
            return super.ensureCorrectType(object);
        }

        protected T[] c(axP axP2) {
            return (Enum[])this.cnI.apply(axP2);
        }

        protected String f(T t2) {
            return this.cnJ.apply(t2);
        }

        @Override
        protected /* synthetic */ String format(Object object) {
            return this.f((Enum)object);
        }

        @Override
        protected /* synthetic */ Object[] b(axP axP2) {
            return this.c(axP2);
        }
    }

    private static class f
    extends b<String> {
        private final boolean cnK;
        private final String[] cnL;

        public f(boolean bl2, String ... stringArray) {
            super(null);
            this.cnK = bl2;
            this.cnL = stringArray;
        }

        protected String[] d(axP axP2) {
            return this.cnL;
        }

        @Override
        protected String format(String string) {
            return this.cnK ? LC.translate(string, new Object[0]) : string;
        }

        @Override
        protected /* synthetic */ Object[] b(axP axP2) {
            return this.d(axP2);
        }
    }

    private static abstract class b<T>
    implements e {
        private b() {
        }

        @Override
        public zu<?> a(axP axP2, Object object, cx<Object> cx2) {
            Dg<Object> dg2 = new Dg<Object>(object, this.b(axP2), cx2, this::format);
            JC.b(dg2, 0.0f);
            dg2.bT("waypoint-group-list-rendermode");
            return dg2;
        }

        protected abstract T[] b(axP var1);

        protected abstract String format(T var1);

        /* synthetic */ b(ayw ayw2) {
            this();
        }
    }

    private static class g
    implements e {
        private g() {
        }

        @Override
        public zu<?> a(axP axP2, Object object, cx<Object> cx2) {
            EI eI2 = new EI("", (String)object);
            JC.b(eI2, 0.0f);
            eI2.Eg().t(cx2::update);
            eI2.Eg().r(cx2::update);
            return eI2;
        }

        /* synthetic */ g(ayw ayw2) {
            this();
        }
    }

    private static interface e {
        public zu<?> a(axP var1, Object var2, cx<Object> var3);

        default public Object ensureCorrectType(Object object) {
            return object;
        }
    }

    private static interface a {
        public Object decode(axU var1, int var2);
    }

    private static interface c {
        public void encode(ayo var1, Object var2);
    }
}

