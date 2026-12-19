/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Maps
 *  org.joml.Vector3i
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import net.badlion.a.LC;
import net.badlion.a.XG;
import org.joml.Vector3i;

public enum Xe {
    DOWN(1, -1, "Down", b.NEGATIVE, a.Y, new Vector3i(0, -1, 0)),
    UP(0, -1, "Up", b.POSITIVE, a.Y, new Vector3i(0, 1, 0)),
    NORTH(3, 2, "North", b.NEGATIVE, a.Z, new Vector3i(0, 0, -1)),
    SOUTH(2, 0, "South", b.POSITIVE, a.Z, new Vector3i(0, 0, 1)),
    WEST(5, 1, "West", b.NEGATIVE, a.X, new Vector3i(-1, 0, 0)),
    EAST(4, 3, "East", b.POSITIVE, a.X, new Vector3i(1, 0, 0));

    private static final Xe[] HORIZONTALS;
    public static final Xe[] VALUES;
    private final String displayName;
    private final a axis;
    private final b axisDirection;
    private final Vector3i vector;
    private final int oppositeDirection;
    private final int horizontalIndex;

    private Xe(int n3, int n4, String string2, b b2, a a2, Vector3i vector3i) {
        this.oppositeDirection = n3;
        this.horizontalIndex = n4;
        this.displayName = string2;
        this.axis = a2;
        this.axisDirection = b2;
        this.vector = vector3i;
    }

    public static Xe getHorizontal(int n2) {
        return HORIZONTALS[(int)XG.abs(n2 % HORIZONTALS.length)];
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public a getAxis() {
        return this.axis;
    }

    public b getAxisDirection() {
        return this.axisDirection;
    }

    public Vector3i getVector() {
        return this.vector;
    }

    public Xe getClockWise() {
        switch (this) {
            case NORTH: {
                return EAST;
            }
            case EAST: {
                return SOUTH;
            }
            case SOUTH: {
                return WEST;
            }
            case WEST: {
                return NORTH;
            }
        }
        throw new IllegalStateException("Unable to get Y-rotated facing of " + (Object)((Object)this));
    }

    public Xe getOpposite() {
        return VALUES[this.oppositeDirection];
    }

    public static Xe fromMinecraftFacing(Enum<?> enum_) {
        if (enum_ == null) {
            return null;
        }
        return Xe.fromMinecraftFacing(enum_.ordinal());
    }

    public static Xe fromMinecraftFacing(int n2) {
        return VALUES[n2];
    }

    static {
        HORIZONTALS = new Xe[4];
        for (Xe xe2 : VALUES = Xe.values()) {
            if (!xe2.getAxis().isHorizontal()) continue;
            Xe.HORIZONTALS[xe2.horizontalIndex] = xe2;
        }
    }

    public static enum c implements Predicate<Xe>,
    Iterable<Xe>
    {
        HORIZONTAL,
        VERTICAL;


        public Xe[] facings() {
            switch (this) {
                case HORIZONTAL: {
                    return new Xe[]{NORTH, EAST, SOUTH, WEST};
                }
                case VERTICAL: {
                    return new Xe[]{UP, DOWN};
                }
            }
            throw new Error("Someone's been tampering with the universe!");
        }

        public Xe random(Random random) {
            Xe[] xeArray = this.facings();
            return xeArray[random.nextInt(xeArray.length)];
        }

        public boolean apply(Xe xe2) {
            return xe2 != null && xe2.getAxis().getPlane() == this;
        }

        @Override
        public Iterator<Xe> iterator() {
            return Iterators.forArray((Object[])this.facings());
        }
    }

    public static enum b {
        POSITIVE(1, LC.cW("Towards positive")),
        NEGATIVE(-1, LC.cW("Towards negative"));

        private final int offset;
        private final String description;

        private b(int n3, String string2) {
            this.offset = n3;
            this.description = string2;
        }

        public int getOffset() {
            return this.offset;
        }

        public String toString() {
            return LC.translate(this.description, new Object[0]);
        }
    }

    public static enum a implements Predicate<Xe>
    {
        X("x", c.HORIZONTAL),
        Y("y", c.VERTICAL),
        Z("z", c.HORIZONTAL);

        private static final Map<String, a> NAME_LOOKUP;
        private final String name;
        private final c plane;

        private a(String string2, c c2) {
            this.name = string2;
            this.plane = c2;
        }

        public static a byName(String string) {
            return string == null ? null : NAME_LOOKUP.get(string.toLowerCase(Locale.ROOT));
        }

        public String getName2() {
            return this.name;
        }

        public boolean isVertical() {
            return this.plane == c.VERTICAL;
        }

        public boolean isHorizontal() {
            return this.plane == c.HORIZONTAL;
        }

        public String toString() {
            return this.name;
        }

        public boolean apply(Xe xe2) {
            return xe2 != null && xe2.getAxis() == this;
        }

        public c getPlane() {
            return this.plane;
        }

        public String getName() {
            return this.name;
        }

        static {
            NAME_LOOKUP = Maps.newHashMap();
            for (a a2 : a.values()) {
                NAME_LOOKUP.put(a2.getName2().toLowerCase(Locale.ROOT), a2);
            }
        }
    }
}

