/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.acv;
import net.badlion.a.adQ;

@aBN
public class adR {
    private adQ version;
    private a severity;
    private List<String> changelog;

    public adR(adQ adQ2, a a2, String ... stringArray) {
        this(adQ2, a2, Arrays.asList(stringArray));
    }

    public adR(adQ adQ2, a a2, List<String> list) {
        this.version = adQ2;
        this.severity = a2;
        this.changelog = list;
    }

    public adQ auu() {
        return this.version;
    }

    public a auv() {
        return this.severity;
    }

    public List<String> auw() {
        return this.changelog;
    }

    @aBN
    public static enum a {
        OPTIONAL,
        ADVISED,
        CRITICAL;


        public String toColoredString() {
            acv acv2;
            switch (this) {
                default: {
                    acv2 = acv.GREEN;
                    break;
                }
                case ADVISED: {
                    acv2 = acv.YELLOW;
                    break;
                }
                case CRITICAL: {
                    acv2 = acv.RED;
                }
            }
            return (Object)((Object)acv2) + this.toString();
        }
    }
}

