package p140r6;

import java.util.concurrent.TimeUnit;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.f0 */
/* loaded from: classes.dex */
public final class C1813f0 extends C1817h0 {
    @Override // p140r6.C1817h0
    public final C1817h0 timeout(long j7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("unit", timeUnit);
        return this;
    }

    @Override // p140r6.C1817h0
    public final void throwIfReached() {
    }

    @Override // p140r6.C1817h0
    public final C1817h0 deadlineNanoTime(long j7) {
        return this;
    }
}
