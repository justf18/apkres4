package p157u1;

import androidx.activity.AbstractC0068h;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u1.g */
/* loaded from: classes.dex */
public abstract class AbstractFutureC1979g implements Future {

    /* renamed from: f */
    public static final boolean f7965f = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: g */
    public static final Logger f7966g = Logger.getLogger(AbstractFutureC1979g.class.getName());

    /* renamed from: h */
    public static final AbstractC1593j f7967h;

    /* renamed from: i */
    public static final Object f7968i;

    /* renamed from: c */
    public volatile Object f7969c;

    /* renamed from: d */
    public volatile C1975c f7970d;

    /* renamed from: e */
    public volatile C1978f f7971e;

    static {
        AbstractC1593j c1977e;
        try {
            c1977e = new C1976d(AtomicReferenceFieldUpdater.newUpdater(C1978f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1978f.class, C1978f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1979g.class, C1978f.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1979g.class, C1975c.class, "d"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC1979g.class, Object.class, "c"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1977e = new C1977e();
        }
        f7967h = c1977e;
        if (th != null) {
            f7966g.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7968i = new Object();
    }

    /* renamed from: b */
    public static void m4488b(AbstractFutureC1979g abstractFutureC1979g) {
        C1978f c1978f;
        C1975c c1975c;
        do {
            c1978f = abstractFutureC1979g.f7971e;
        } while (!f7967h.mo3809h(abstractFutureC1979g, c1978f, C1978f.f7962c));
        while (c1978f != null) {
            Thread thread = c1978f.f7963a;
            if (thread != null) {
                c1978f.f7963a = null;
                LockSupport.unpark(thread);
            }
            c1978f = c1978f.f7964b;
        }
        do {
            c1975c = abstractFutureC1979g.f7970d;
        } while (!f7967h.mo3807f(abstractFutureC1979g, c1975c));
        C1975c c1975c2 = null;
        while (c1975c != null) {
            C1975c c1975c3 = c1975c.f7956a;
            c1975c.f7956a = c1975c2;
            c1975c2 = c1975c;
            c1975c = c1975c3;
        }
        while (c1975c2 != null) {
            c1975c2 = c1975c2.f7956a;
            try {
                throw null;
            } catch (RuntimeException e7) {
                f7966g.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e7);
            }
        }
    }

    /* renamed from: c */
    public static Object m4489c(Object obj) throws ExecutionException {
        if (obj instanceof C1973a) {
            Throwable th = ((C1973a) obj).f7954a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof AbstractC1974b) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f7968i) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public static Object m4490d(AbstractFutureC1979g abstractFutureC1979g) {
        Object obj;
        boolean z6 = false;
        while (true) {
            try {
                obj = abstractFutureC1979g.get();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: a */
    public final void m4491a(StringBuilder sb) {
        try {
            Object objM4490d = m4490d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objM4490d == this ? "this future" : String.valueOf(objM4490d));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e7) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e7.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e8) {
            sb.append("FAILURE, cause=[");
            sb.append(e8.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        Object obj = this.f7969c;
        if (obj != null) {
            return false;
        }
        if (!f7967h.mo3808g(this, obj, f7965f ? new C1973a(new CancellationException("Future.cancel() was called."), z6) : z6 ? C1973a.f7952b : C1973a.f7953c)) {
            return false;
        }
        m4488b(this);
        return true;
    }

    /* renamed from: e */
    public final void m4492e(C1978f c1978f) {
        c1978f.f7963a = null;
        while (true) {
            C1978f c1978f2 = this.f7971e;
            if (c1978f2 == C1978f.f7962c) {
                return;
            }
            C1978f c1978f3 = null;
            while (c1978f2 != null) {
                C1978f c1978f4 = c1978f2.f7964b;
                if (c1978f2.f7963a != null) {
                    c1978f3 = c1978f2;
                } else if (c1978f3 != null) {
                    c1978f3.f7964b = c1978f4;
                    if (c1978f3.f7963a == null) {
                        break;
                    }
                } else if (!f7967h.mo3809h(this, c1978f2, c1978f4)) {
                    break;
                }
                c1978f2 = c1978f4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C1978f c1978f = C1978f.f7962c;
        long nanos = timeUnit.toNanos(j7);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f7969c;
        if (obj != null) {
            return m4489c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1978f c1978f2 = this.f7971e;
            if (c1978f2 != c1978f) {
                C1978f c1978f3 = new C1978f();
                do {
                    AbstractC1593j abstractC1593j = f7967h;
                    abstractC1593j.mo3805a0(c1978f3, c1978f2);
                    if (abstractC1593j.mo3809h(this, c1978f2, c1978f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m4492e(c1978f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f7969c;
                            if (obj2 != null) {
                                return m4489c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m4492e(c1978f3);
                    } else {
                        c1978f2 = this.f7971e;
                    }
                } while (c1978f2 != c1978f);
            }
            return m4489c(this.f7969c);
        }
        while (nanos > 0) {
            Object obj3 = this.f7969c;
            if (obj3 != null) {
                return m4489c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strM150j = "Waited " + j7 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strM150j2 = AbstractC0068h.m150j(strM150j, " (plus ");
            long j8 = -nanos;
            long jConvert = timeUnit.convert(j8, TimeUnit.NANOSECONDS);
            long nanos2 = j8 - timeUnit.toNanos(jConvert);
            boolean z6 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strM150j3 = strM150j2 + jConvert + " " + lowerCase;
                if (z6) {
                    strM150j3 = AbstractC0068h.m150j(strM150j3, ",");
                }
                strM150j2 = AbstractC0068h.m150j(strM150j3, " ");
            }
            if (z6) {
                strM150j2 = strM150j2 + nanos2 + " nanoseconds ";
            }
            strM150j = AbstractC0068h.m150j(strM150j2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC0068h.m150j(strM150j, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strM150j + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7969c instanceof C1973a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7969c != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f7969c instanceof C1973a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m4491a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e7) {
                str = "Exception thrown from implementation: " + e7.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m4491a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C1978f c1978f = C1978f.f7962c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7969c;
            if (obj2 != null) {
                return m4489c(obj2);
            }
            C1978f c1978f2 = this.f7971e;
            if (c1978f2 != c1978f) {
                C1978f c1978f3 = new C1978f();
                do {
                    AbstractC1593j abstractC1593j = f7967h;
                    abstractC1593j.mo3805a0(c1978f3, c1978f2);
                    if (abstractC1593j.mo3809h(this, c1978f2, c1978f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7969c;
                            } else {
                                m4492e(c1978f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m4489c(obj);
                    }
                    c1978f2 = this.f7971e;
                } while (c1978f2 != c1978f);
            }
            return m4489c(this.f7969c);
        }
        throw new InterruptedException();
    }
}
