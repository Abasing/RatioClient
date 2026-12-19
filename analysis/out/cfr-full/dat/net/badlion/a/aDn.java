/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.adF;
import net.badlion.a.adK;
import net.badlion.a.adk;
import net.badlion.a.ado;
import net.badlion.a.adp;
import net.badlion.a.adq;
import net.badlion.a.adr;
import net.badlion.a.ads;
import net.badlion.a.adt;
import net.badlion.a.adu;
import net.badlion.a.adv;
import net.badlion.a.adw;
import net.badlion.a.adx;

@aBN
public enum adn {
    NONE(new ado()),
    ONE_TIP_SENT(new adq()),
    TIPS_SENT(new adr()),
    TIPS_RECEIVED(new ads()),
    XP_SENT(new adt()),
    XP_TIPS_SENT(new adu()),
    XP_RECEIVED(new adv()),
    XP_TIPS_RECEIVED(new adw()),
    COINS_SENT(new adx()),
    COINS_RECEIVED(new adp());

    private final adK<adF, adk> consumer;

    private adn(adK<adF, adk> adK2) {
        this.consumer = adK2;
    }

    public adK<adF, adk> getConsumer() {
        return this.consumer;
    }
}

