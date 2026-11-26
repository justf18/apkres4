package p140r6;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.r */
/* loaded from: classes.dex */
public final class C1827r extends C1817h0 {

    /* renamed from: a */
    public C1817h0 f7731a;

    public C1827r(C1817h0 c1817h0) {
        AbstractC2326h.m5099e("delegate", c1817h0);
        this.f7731a = c1817h0;
    }

    @Override // p140r6.C1817h0
    public final C1817h0 clearDeadline() {
        return this.f7731a.clearDeadline();
    }

    @Override // p140r6.C1817h0
    public final C1817h0 clearTimeout() {
        return this.f7731a.clearTimeout();
    }

    @Override // p140r6.C1817h0
    public final long deadlineNanoTime() {
        return this.f7731a.deadlineNanoTime();
    }

    @Override // p140r6.C1817h0
    public final boolean hasDeadline() {
        return this.f7731a.hasDeadline();
    }

    @Override // p140r6.C1817h0
    public final void throwIfReached() throws InterruptedIOException {
        this.f7731a.throwIfReached();
    }

    @Override // p140r6.C1817h0
    public final C1817h0 timeout(long j7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("unit", timeUnit);
        return this.f7731a.timeout(j7, timeUnit);
    }

    @Override // p140r6.C1817h0
    public final long timeoutNanos() {
        return this.f7731a.timeoutNanos();
    }

    @Override // p140r6.C1817h0
    public final C1817h0 deadlineNanoTime(long j7) {
        return this.f7731a.deadlineNanoTime(j7);
    }
}
