/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class al
extends aiP {
    @aBP
    @aiM
    private MutableBoolean showBankBalance = new MutableBoolean(false);
    private transient String bKo;

    public al() {
        super(aiO.OTHER_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Show Bank Balance In Sidebar", new Object[0]), this.showBankBalance);
    }

    @aiK(aDT=5)
    public void aUG() {
        ais.bhA.iA("Profile").flatMap(apl2 -> apl2.iF("Bank")).ifPresent(string -> {
            this.bKo = "Bank: " + (Object)((Object)WY.GOLD) + string;
        });
    }

    public Optional<String> aUH() {
        if (!this.isEnabled()) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.bKo);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.showBankBalance.isTrue();
    }
}

