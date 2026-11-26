package p140r6;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.g */
/* loaded from: classes.dex */
public class C1814g extends C1817h0 {
    public static final C1806c Companion = new C1806c();
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static final Condition condition;
    private static C1814g head;
    private static final ReentrantLock lock;
    private boolean inQueue;
    private C1814g next;
    private long timeoutAt;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        AbstractC2326h.m5098d("newCondition(...)", conditionNewCondition);
        condition = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static final long access$remainingNanos(C1814g c1814g, long j7) {
        return c1814g.timeoutAt - j7;
    }

    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            C1806c c1806c = Companion;
            c1806c.getClass();
            c1806c.getClass();
            ReentrantLock reentrantLock = lock;
            reentrantLock.lock();
            try {
                if (this.inQueue) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.inQueue = true;
                if (head == null) {
                    head = new C1814g();
                    C1808d c1808d = new C1808d("Okio Watchdog");
                    c1808d.setDaemon(true);
                    c1808d.start();
                }
                long jNanoTime = System.nanoTime();
                if (jTimeoutNanos != 0 && zHasDeadline) {
                    this.timeoutAt = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime) + jNanoTime;
                } else if (jTimeoutNanos != 0) {
                    this.timeoutAt = jTimeoutNanos + jNanoTime;
                } else {
                    if (!zHasDeadline) {
                        throw new AssertionError();
                    }
                    this.timeoutAt = deadlineNanoTime();
                }
                long jAccess$remainingNanos = access$remainingNanos(this, jNanoTime);
                C1814g c1814g = head;
                AbstractC2326h.m5096b(c1814g);
                while (c1814g.next != null) {
                    C1814g c1814g2 = c1814g.next;
                    AbstractC2326h.m5096b(c1814g2);
                    if (jAccess$remainingNanos < access$remainingNanos(c1814g2, jNanoTime)) {
                        break;
                    }
                    c1814g = c1814g.next;
                    AbstractC2326h.m5096b(c1814g);
                }
                this.next = c1814g.next;
                c1814g.next = this;
                if (c1814g == head) {
                    Companion.getClass();
                    condition.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean exit() {
        C1806c c1806c = Companion;
        c1806c.getClass();
        c1806c.getClass();
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (!this.inQueue) {
                return false;
            }
            this.inQueue = false;
            for (C1814g c1814g = head; c1814g != null; c1814g = c1814g.next) {
                if (c1814g.next == this) {
                    c1814g.next = this.next;
                    this.next = null;
                    return false;
                }
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final InterfaceC1807c0 sink(InterfaceC1807c0 interfaceC1807c0) {
        AbstractC2326h.m5099e("sink", interfaceC1807c0);
        return new C1810e(0, this, interfaceC1807c0);
    }

    public final InterfaceC1811e0 source(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("source", interfaceC1811e0);
        return new C1812f(this, interfaceC1811e0);
    }

    public final <T> T withTimeout(InterfaceC2208a interfaceC2208a) throws IOException {
        AbstractC2326h.m5099e("block", interfaceC2208a);
        enter();
        try {
            T t6 = (T) interfaceC2208a.invoke();
            if (exit()) {
                throw access$newTimeoutException(null);
            }
            return t6;
        } catch (IOException e7) {
            if (exit()) {
                throw access$newTimeoutException(e7);
            }
            throw e7;
        } finally {
            exit();
        }
    }

    public void timedOut() {
    }
}
