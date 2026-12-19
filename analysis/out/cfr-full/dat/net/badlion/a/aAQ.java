/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.Wa;
import net.badlion.a.aAC;
import net.badlion.a.aAt;
import net.badlion.a.aAw;
import net.badlion.a.aBo;
import org.joml.Vector2i;

public class aAQ
extends aAw {
    public aAQ() {
        super(Wa.a.PLAYER_RIGHT_ARMWEAR);
    }

    @Override
    public aAt a(aAC aAC2) {
        Vector2i vector2i;
        Vector2i vector2i2;
        int n2 = 3;
        int n3 = 12;
        int n4 = 4;
        switch (aAC2) {
            default: {
                vector2i2 = new Vector2i(44, 32);
                vector2i = new Vector2i(n2, n4);
                break;
            }
            case DOWN: {
                vector2i2 = new Vector2i(47, 32);
                vector2i = new Vector2i(n2, n4);
                break;
            }
            case WEST: {
                vector2i2 = new Vector2i(40, 36);
                vector2i = new Vector2i(n4, n3);
                break;
            }
            case NORTH: {
                vector2i2 = new Vector2i(44, 36);
                vector2i = new Vector2i(n2, n3);
                break;
            }
            case EAST: {
                vector2i2 = new Vector2i(47, 36);
                vector2i = new Vector2i(n4, n3);
                break;
            }
            case SOUTH: {
                vector2i2 = new Vector2i(51, 36);
                vector2i = new Vector2i(n2, n3);
            }
        }
        return new aAt(this, aAC2, vector2i2, vector2i.x, vector2i.y);
    }

    @Override
    public boolean a(aBo aBo2) {
        return aBo2.getHeight() == 64;
    }

    @Override
    public float bpo() {
        return -2.25f;
    }

    @Override
    public float bpp() {
        return -2.25f;
    }

    @Override
    public float bpq() {
        return -2.25f;
    }
}

