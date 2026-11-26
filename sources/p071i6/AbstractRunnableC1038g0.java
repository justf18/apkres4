package p071i6;

import androidx.emoji2.text.C0239s;
import p110n6.C1530x;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.g0 */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1038g0 implements Runnable, Comparable, InterfaceC1026c0 {
    private volatile Object _heap;

    /* renamed from: c */
    public long f5711c;

    /* renamed from: d */
    public int f5712d;

    @Override // p071i6.InterfaceC1026c0
    /* renamed from: a */
    public final void mo2856a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C0239s c0239s = AbstractC1074v.f5753b;
                if (obj == c0239s) {
                    return;
                }
                C1041h0 c1041h0 = obj instanceof C1041h0 ? (C1041h0) obj : null;
                if (c1041h0 != null) {
                    synchronized (c1041h0) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C1530x ? (C1530x) obj2 : null) != null) {
                            c1041h0.m3651b(this.f5712d);
                        }
                    }
                }
                this._heap = c0239s;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final int m2882b(long j7, C1041h0 c1041h0, AbstractC1044i0 abstractC1044i0) {
        synchronized (this) {
            if (this._heap == AbstractC1074v.f5753b) {
                return 2;
            }
            synchronized (c1041h0) {
                try {
                    AbstractRunnableC1038g0[] abstractRunnableC1038g0Arr = c1041h0.f6892a;
                    AbstractRunnableC1038g0 abstractRunnableC1038g0 = abstractRunnableC1038g0Arr != null ? abstractRunnableC1038g0Arr[0] : null;
                    if (AbstractC1044i0.f5718k.get(abstractC1044i0) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC1038g0 == null) {
                        c1041h0.f5714c = j7;
                    } else {
                        long j8 = abstractRunnableC1038g0.f5711c;
                        if (j8 - j7 < 0) {
                            j7 = j8;
                        }
                        if (j7 - c1041h0.f5714c > 0) {
                            c1041h0.f5714c = j7;
                        }
                    }
                    long j9 = this.f5711c;
                    long j10 = c1041h0.f5714c;
                    if (j9 - j10 < 0) {
                        this.f5711c = j10;
                    }
                    c1041h0.m3650a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public final void m2883c(C1041h0 c1041h0) {
        if (this._heap == AbstractC1074v.f5753b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c1041h0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j7 = this.f5711c - ((AbstractRunnableC1038g0) obj).f5711c;
        if (j7 > 0) {
            return 1;
        }
        return j7 < 0 ? -1 : 0;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f5711c + ']';
    }
}
