package p049g0;

import p048g.AbstractC0836a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.c */
/* loaded from: classes.dex */
public final class C0839c {

    /* renamed from: a */
    public int f5199a = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f5199a);
        sb.append(")@");
        int iHashCode = hashCode();
        AbstractC0836a.m2496j(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC2326h.m5098d("toString(this, checkRadix(radix))", string);
        sb.append(string);
        return sb.toString();
    }
}
