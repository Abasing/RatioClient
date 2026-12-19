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
public enum MonthlyPackageRank {
    NONE(1),
    SUPERSTAR(2);

    private static final Collection<MonthlyPackageRank> VALUES;
    private static final Map<Integer, MonthlyPackageRank> BY_ID;
    private final int id;

    public static Collection<MonthlyPackageRank> getValues() {
        return VALUES;
    }

    public static Optional<MonthlyPackageRank> getById(int n2) {
        return Optional.ofNullable(BY_ID.get(n2));
    }

    private MonthlyPackageRank(int n3) {
        this.id = n3;
    }

    public int getId() {
        return this.id;
    }

    static {
        VALUES = Arrays.asList(MonthlyPackageRank.values());
        BY_ID = VALUES.stream().collect(Collectors.toMap(MonthlyPackageRank::getId, Function.identity()));
    }
}

