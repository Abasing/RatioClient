/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eH;
import net.badlion.a.eq;
import net.badlion.clientcommon.emotes.emotes.Emote;

@aBP
public class PropEmote
extends Emote {
    @aBP
    public List<String> props = new ArrayList<String>();

    public PropEmote() {
    }

    public PropEmote props(String ... stringArray) {
        this.props.addAll(Arrays.asList(stringArray));
        return this;
    }

    public PropEmote(String string, String string2, List<String> list) {
        this.title = string;
        this.id = string2;
        this.props.addAll(list);
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        this.setVisible(eH2, true);
    }

    @Override
    public void stopAnimation(eH eH2) {
        super.stopAnimation(eH2);
        this.setVisible(eH2, false);
    }

    public void setVisible(eH eH2, boolean bl2) {
        for (String string : this.props) {
            db.getInstance().fk().ah(string);
            eq eq2 = eH2.q(string);
            if (eq2 == null) continue;
            eq2.visible = bl2;
        }
    }
}

