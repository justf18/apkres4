package p031d6;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p022c6.AbstractC0564a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d6.a */
/* loaded from: classes.dex */
public final class C0734a extends AbstractC0564a {
    @Override // p022c6.AbstractC0567d
    /* renamed from: c */
    public final int mo1794c(int i7, int i8) {
        return ThreadLocalRandom.current().nextInt(i7, i8);
    }

    @Override // p022c6.AbstractC0564a
    /* renamed from: d */
    public final Random mo1793d() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        AbstractC2326h.m5098d("current(...)", threadLocalRandomCurrent);
        return threadLocalRandomCurrent;
    }
}
