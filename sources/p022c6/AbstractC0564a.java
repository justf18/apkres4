package p022c6;

import java.util.Random;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c6.a */
/* loaded from: classes.dex */
public abstract class AbstractC0564a extends AbstractC0567d {
    @Override // p022c6.AbstractC0567d
    /* renamed from: a */
    public final int mo1791a(int i7) {
        return ((-i7) >> 31) & (mo1793d().nextInt() >>> (32 - i7));
    }

    @Override // p022c6.AbstractC0567d
    /* renamed from: b */
    public final int mo1792b() {
        return mo1793d().nextInt();
    }

    /* renamed from: d */
    public abstract Random mo1793d();
}
