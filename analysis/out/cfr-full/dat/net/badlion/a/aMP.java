/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import net.badlion.a.aBN;
import net.badlion.a.amr;
import org.jetbrains.annotations.Nullable;

@aBN
public class amp {
    public boolean hidden = false;
    public String swapOnComplete;
    private transient String swapOnCompleteCache;
    private transient List<amr> swapOnCompleteCacheList;

    public amp() {
    }

    public amp(amp amp2) {
        this.hidden = amp2.hidden;
        this.swapOnComplete = amp2.swapOnComplete;
    }

    @Nullable
    public List<amr> aNb() {
        if (!Objects.equals(this.swapOnCompleteCache, this.swapOnComplete)) {
            this.swapOnCompleteCacheList = amr.hN(this.swapOnComplete);
            this.swapOnCompleteCache = this.swapOnComplete;
        }
        return this.swapOnCompleteCacheList;
    }
}

