/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.Yl;
import net.badlion.a.aBN;
import net.badlion.a.aBS;
import net.badlion.a.dB;
import net.badlion.a.dE;
import net.badlion.clientcommon.cef.o;
import net.badlion.clientcommon.manager.survey.Tutorial;

@aBN
public class dy
implements dB {
    Yl profileData;
    dE badlionSettings;
    aBS version;
    List<Tutorial> tutorialsData;

    public dy(Yl yl2, dE dE2, aBS aBS2, List<Tutorial> list) {
        this.profileData = yl2;
        this.badlionSettings = dE2;
        this.version = aBS2;
        this.tutorialsData = list;
    }

    @Override
    public o gN() {
        return o.INITIALIZATION;
    }
}

