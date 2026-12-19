/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.data.rank;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.aBN;

@aBN
public enum PackageRank {
    NONE(1),
    VIP(2),
    VIP_PLUS(3),
    MVP(4),
    MVP_PLUS(5);

    private static final Collection<PackageRank> VALUES;
    private static final Map<Integer, PackageRank> BY_ID;
    private final int id;

    public static Collection<PackageRank> getValues() {
        return VALUES;
    }

    public static Optional<PackageRank> getById(int n2) {
        return Optional.ofNullable(BY_ID.get(n2));
    }

    private PackageRank(int n3) {
        this.id = n3;
    }

    public int getId() {
        return this.id;
    }

    static {
        VALUES = Arrays.asList(PackageRank.values());
        BY_ID = VALUES.stream().collect(Collectors.toMap(PackageRank::getId, Function.identity()));
    }
}

