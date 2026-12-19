/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.ayn;

public class ayt
extends ayn {
    public ayt(Collection<axS> collection) {
        super(collection);
    }

    @Override
    public String bmM() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("groupName,waypointName,x,y,z\n");
        for (axS axS2 : this.cnz) {
            String string = Base64.getEncoder().encodeToString(axS2.getName().getBytes(StandardCharsets.UTF_8));
            for (axR axR2 : axS2.bmu()) {
                String string2 = Base64.getEncoder().encodeToString(axR2.getName().getBytes(StandardCharsets.UTF_8));
                stringBuilder.append(string).append(',').append(string2).append(',').append(axR2.getX()).append(',').append(axR2.getY()).append(',').append(axR2.lg()).append('\n');
            }
        }
        return stringBuilder.toString();
    }
}

