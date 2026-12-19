/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.function.Function;
import net.badlion.a.Ve;
import net.badlion.a.XW;
import net.badlion.a.XX;

public enum amx {
    PICKAXE(XW::akE, Ve::aah),
    AXE(XW::akF, Ve::aai),
    SHOVEL(XW::akG, Ve::aam);

    private final Function<XW, Boolean> isCorrectTool;
    private final Function<Ve, Boolean> isToolType;

    private amx(Function<XW, Boolean> function, Function<Ve, Boolean> function2) {
        this.isCorrectTool = function;
        this.isToolType = function2;
    }

    public static Optional<amx> of(Ve ve2) {
        for (amx amx2 : amx.values()) {
            if (!amx2.isToolType.apply(ve2).booleanValue()) continue;
            return Optional.of(amx2);
        }
        return Optional.empty();
    }

    public boolean isCorrectFor(XX xX2) {
        return this.isCorrectTool.apply(xX2.alW());
    }
}

