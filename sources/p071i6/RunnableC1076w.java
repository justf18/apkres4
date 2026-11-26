package p071i6;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.w */
/* loaded from: classes.dex */
public final class RunnableC1076w extends AbstractC1044i0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: l */
    public static final RunnableC1076w f5766l;

    /* renamed from: m */
    public static final long f5767m;

    static {
        Long l7;
        RunnableC1076w runnableC1076w = new RunnableC1076w();
        f5766l = runnableC1076w;
        runnableC1076w.m2894M(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l7 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l7 = 1000L;
        }
        f5767m = timeUnit.toNanos(l7.longValue());
    }

    @Override // p071i6.AbstractC1047j0
    /* renamed from: L */
    public final Thread mo2859L() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p071i6.AbstractC1047j0
    /* renamed from: P */
    public final void mo2896P(long j7, AbstractRunnableC1038g0 abstractRunnableC1038g0) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p071i6.AbstractC1044i0
    /* renamed from: Q */
    public final void mo2887Q(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo2887Q(runnable);
    }

    /* renamed from: U */
    public final synchronized void m2925U() {
        int i7 = debugStatus;
        if (i7 == 2 || i7 == 3) {
            debugStatus = 3;
            AbstractC1044i0.f5716i.set(this, null);
            AbstractC1044i0.f5717j.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zM2889S;
        AbstractC1042h1.f5715a.set(this);
        try {
            synchronized (this) {
                int i7 = debugStatus;
                if (i7 == 2 || i7 == 3) {
                    if (zM2889S) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j7 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo2886N = mo2886N();
                    if (jMo2886N == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j7 == Long.MAX_VALUE) {
                            j7 = f5767m + jNanoTime;
                        }
                        long j8 = j7 - jNanoTime;
                        if (j8 <= 0) {
                            _thread = null;
                            m2925U();
                            if (m2889S()) {
                                return;
                            }
                            mo2859L();
                            return;
                        }
                        if (jMo2886N > j8) {
                            jMo2886N = j8;
                        }
                    } else {
                        j7 = Long.MAX_VALUE;
                    }
                    if (jMo2886N > 0) {
                        int i8 = debugStatus;
                        if (i8 == 2 || i8 == 3) {
                            _thread = null;
                            m2925U();
                            if (m2889S()) {
                                return;
                            }
                            mo2859L();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo2886N);
                    }
                }
            }
        } finally {
            _thread = null;
            m2925U();
            if (!m2889S()) {
                mo2859L();
            }
        }
    }

    @Override // p071i6.AbstractC1044i0, p071i6.AbstractC1047j0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
