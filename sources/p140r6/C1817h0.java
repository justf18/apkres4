package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.h0 */
/* loaded from: classes.dex */
public class C1817h0 {
    public static final C1815g0 Companion = new C1815g0();
    public static final C1817h0 NONE = new C1813f0();
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    public final void awaitSignal(Condition condition) throws InterruptedException, InterruptedIOException {
        AbstractC2326h.m5099e("condition", condition);
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            long jNanoTime = 0;
            if (!zHasDeadline && jTimeoutNanos == 0) {
                condition.await();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime2);
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - jNanoTime2;
            }
            if (jTimeoutNanos > 0) {
                condition.await(jTimeoutNanos, TimeUnit.NANOSECONDS);
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jTimeoutNanos) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public C1817h0 clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    public C1817h0 clearTimeout() {
        this.timeoutNanos = 0L;
        return this;
    }

    public final C1817h0 deadline(long j7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("unit", timeUnit);
        if (j7 <= 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("duration <= 0: ", j7).toString());
        }
        return deadlineNanoTime(timeUnit.toNanos(j7) + System.nanoTime());
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(C1817h0 c1817h0, InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("other", c1817h0);
        AbstractC2326h.m5099e("block", interfaceC2208a);
        long jTimeoutNanos = timeoutNanos();
        C1815g0 c1815g0 = Companion;
        long jTimeoutNanos2 = c1817h0.timeoutNanos();
        long jTimeoutNanos3 = timeoutNanos();
        c1815g0.getClass();
        if (jTimeoutNanos2 == 0 || (jTimeoutNanos3 != 0 && jTimeoutNanos2 >= jTimeoutNanos3)) {
            jTimeoutNanos2 = jTimeoutNanos3;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(jTimeoutNanos2, timeUnit);
        if (!hasDeadline()) {
            if (c1817h0.hasDeadline()) {
                deadlineNanoTime(c1817h0.deadlineNanoTime());
            }
            try {
                T t6 = (T) interfaceC2208a.invoke();
                timeout(jTimeoutNanos, timeUnit);
                if (c1817h0.hasDeadline()) {
                    clearDeadline();
                }
                return t6;
            } catch (Throwable th) {
                timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (c1817h0.hasDeadline()) {
                    clearDeadline();
                }
                throw th;
            }
        }
        long jDeadlineNanoTime = deadlineNanoTime();
        if (c1817h0.hasDeadline()) {
            deadlineNanoTime(Math.min(deadlineNanoTime(), c1817h0.deadlineNanoTime()));
        }
        try {
            T t7 = (T) interfaceC2208a.invoke();
            timeout(jTimeoutNanos, timeUnit);
            if (c1817h0.hasDeadline()) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
            return t7;
        } catch (Throwable th2) {
            timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            if (c1817h0.hasDeadline()) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
            throw th2;
        }
    }

    public void throwIfReached() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public C1817h0 timeout(long j7, TimeUnit timeUnit) {
        AbstractC2326h.m5099e("unit", timeUnit);
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("timeout < 0: ", j7).toString());
        }
        this.timeoutNanos = timeUnit.toNanos(j7);
        return this;
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public final void waitUntilNotified(Object obj) throws InterruptedException, InterruptedIOException {
        AbstractC2326h.m5099e("monitor", obj);
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            long jNanoTime = 0;
            if (!zHasDeadline && jTimeoutNanos == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime2);
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - jNanoTime2;
            }
            if (jTimeoutNanos > 0) {
                long j7 = jTimeoutNanos / 1000000;
                obj.wait(j7, (int) (jTimeoutNanos - (1000000 * j7)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jTimeoutNanos) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public C1817h0 deadlineNanoTime(long j7) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j7;
        return this;
    }
}
