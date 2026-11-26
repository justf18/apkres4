package p110n6;

import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0239s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p048g.AbstractC0836a;
import p071i6.InterfaceC1039g1;
import p071i6.InterfaceC1068s;
import p086k6.C1204c;
import p086k6.C1211j;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.a */
/* loaded from: classes.dex */
public abstract class AbstractC1507a {

    /* renamed from: a */
    public static final C0239s f6844a = new C0239s("NO_DECISION", 1);

    /* renamed from: b */
    public static final C0239s f6845b = new C0239s("CLOSED", 1);

    /* renamed from: c */
    public static final C0239s f6846c = new C0239s("UNDEFINED", 1);

    /* renamed from: d */
    public static final C0239s f6847d = new C0239s("REUSABLE_CLAIMED", 1);

    /* renamed from: e */
    public static final C0239s f6848e = new C0239s("CONDITION_FALSE", 1);

    /* renamed from: f */
    public static final C0239s f6849f = new C0239s("NO_THREAD_ELEMENTS", 1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, n6.t] */
    /* JADX WARN: Type inference failed for: r4v2, types: [n6.t] */
    /* renamed from: a */
    public static final Object m3612a(long j7, C1211j c1211j) {
        C1204c c1204c = C1204c.f6171k;
        while (true) {
            long j8 = c1211j.f6884e;
            if (j8 >= j7 && !c1211j.mo3627c()) {
                return c1211j;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC1509c.f6851c;
            Object obj = atomicReferenceFieldUpdater.get(c1211j);
            C0239s c0239s = f6845b;
            if (obj == c0239s) {
                return c0239s;
            }
            ?? r42 = (AbstractC1526t) ((AbstractC1509c) obj);
            if (r42 != 0) {
                c1211j = r42;
            } else {
                ?? r1 = (AbstractC1526t) c1204c.invoke(Long.valueOf(j8 + 1), c1211j);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(c1211j, null, r1)) {
                        if (c1211j.mo3627c()) {
                            c1211j.m3628d();
                        }
                        c1211j = r1;
                    } else if (atomicReferenceFieldUpdater.get(c1211j) != null) {
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static final AbstractC1526t m3613b(Object obj) {
        if (obj != f6845b) {
            return (AbstractC1526t) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* renamed from: c */
    public static final void m3614c(Throwable th, InterfaceC1639i interfaceC1639i) {
        Throwable runtimeException;
        Iterator it = AbstractC1511e.f6854a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1068s) it.next()).mo2904D(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0836a.m2488f(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC0836a.m2488f(th, new C1512f(interfaceC1639i));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* renamed from: d */
    public static final boolean m3615d(Object obj) {
        return obj == f6845b;
    }

    /* renamed from: e */
    public static final Object m3616e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* renamed from: f */
    public static final void m3617f(InterfaceC1639i interfaceC1639i, Object obj) {
        if (obj == f6849f) {
            return;
        }
        if (!(obj instanceof C1531y)) {
            Object objMo359p = interfaceC1639i.mo359p(null, C1529w.f6888e);
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>", objMo359p);
            AbstractC0068h.m155o(objMo359p);
            throw null;
        }
        C1531y c1531y = (C1531y) obj;
        InterfaceC1039g1[] interfaceC1039g1Arr = c1531y.f6894b;
        int length = interfaceC1039g1Arr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC1039g1 interfaceC1039g1 = interfaceC1039g1Arr[length];
        AbstractC2326h.m5096b(null);
        Object obj2 = c1531y.f6893a[length];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[Catch: all -> 0x006e, DONT_GENERATE, TryCatch #2 {all -> 0x006e, blocks: (B:16:0x0049, B:18:0x0057, B:20:0x005d, B:33:0x0092, B:23:0x0070, B:25:0x007e, B:30:0x0089, B:32:0x008f, B:38:0x009f, B:41:0x00a8, B:40:0x00a5, B:28:0x0084), top: B:54:0x0049, inners: #0 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m3618g(java.lang.Object r9, p124p5.InterfaceC1634d r10) {
        /*
            boolean r0 = r10 instanceof p110n6.C1513g
            if (r0 == 0) goto Lb3
            n6.g r10 = (p110n6.C1513g) r10
            i6.q r0 = r10.f6857f
            r5.c r1 = r10.f6858g
            java.lang.Throwable r2 = p093l5.AbstractC1383f.m3392a(r9)
            if (r2 != 0) goto L12
            r3 = r9
            goto L18
        L12:
            i6.l r3 = new i6.l
            r4 = 0
            r3.<init>(r2, r4)
        L18:
            r1.mo2561d()
            boolean r2 = r0.mo2901I()
            r4 = 1
            if (r2 == 0) goto L2e
            r10.f6859h = r3
            r10.f5692e = r4
            p5.i r9 = r1.mo2561d()
            r0.mo665H(r9, r10)
            return
        L2e:
            i6.j0 r0 = p071i6.AbstractC1042h1.m2885a()
            long r5 = r0.f5721e
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L45
            r10.f6859h = r3
            r10.f5692e = r4
            r0.m2893K(r10)
            goto Lad
        L45:
            r0.m2894M(r4)
            r2 = 0
            p5.i r5 = r1.mo2561d()     // Catch: java.lang.Throwable -> L6e
            i6.r r6 = p071i6.C1066r.f5748d     // Catch: java.lang.Throwable -> L6e
            p5.g r5 = r5.mo358l(r6)     // Catch: java.lang.Throwable -> L6e
            i6.q0 r5 = (p071i6.InterfaceC1065q0) r5     // Catch: java.lang.Throwable -> L6e
            if (r5 == 0) goto L70
            boolean r6 = r5.mo2902b()     // Catch: java.lang.Throwable -> L6e
            if (r6 != 0) goto L70
            i6.y0 r5 = (p071i6.C1081y0) r5     // Catch: java.lang.Throwable -> L6e
            java.util.concurrent.CancellationException r9 = r5.m2953x()     // Catch: java.lang.Throwable -> L6e
            r10.mo2847c(r3, r9)     // Catch: java.lang.Throwable -> L6e
            l5.e r9 = p048g.AbstractC0836a.m2506t(r9)     // Catch: java.lang.Throwable -> L6e
            r10.mo2562g(r9)     // Catch: java.lang.Throwable -> L6e
            goto L92
        L6e:
            r9 = move-exception
            goto La9
        L70:
            java.lang.Object r3 = r10.f6860i     // Catch: java.lang.Throwable -> L6e
            p5.i r5 = r1.mo2561d()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r3 = m3623l(r5, r3)     // Catch: java.lang.Throwable -> L6e
            androidx.emoji2.text.s r6 = p110n6.AbstractC1507a.f6849f     // Catch: java.lang.Throwable -> L6e
            if (r3 == r6) goto L83
            i6.k1 r6 = p071i6.AbstractC1074v.m2923p(r1, r5, r3)     // Catch: java.lang.Throwable -> L6e
            goto L84
        L83:
            r6 = r2
        L84:
            r1.mo2562g(r9)     // Catch: java.lang.Throwable -> L9c
            if (r6 == 0) goto L8f
            boolean r9 = r6.m2898W()     // Catch: java.lang.Throwable -> L6e
            if (r9 == 0) goto L92
        L8f:
            m3617f(r5, r3)     // Catch: java.lang.Throwable -> L6e
        L92:
            boolean r9 = r0.m2895O()     // Catch: java.lang.Throwable -> L6e
            if (r9 != 0) goto L92
        L98:
            r0.m2892J(r4)
            goto Lad
        L9c:
            r9 = move-exception
            if (r6 == 0) goto La5
            boolean r1 = r6.m2898W()     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto La8
        La5:
            m3617f(r5, r3)     // Catch: java.lang.Throwable -> L6e
        La8:
            throw r9     // Catch: java.lang.Throwable -> L6e
        La9:
            r10.m2851i(r9, r2)     // Catch: java.lang.Throwable -> Lae
            goto L98
        Lad:
            return
        Lae:
            r9 = move-exception
            r0.m2892J(r4)
            throw r9
        Lb3:
            r10.mo2562g(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p110n6.AbstractC1507a.m3618g(java.lang.Object, p5.d):void");
    }

    /* renamed from: i */
    public static final long m3620i(String str, long j7, long j8, long j9) {
        String property;
        boolean z6;
        String str2;
        Long lValueOf;
        int i7 = AbstractC1528v.f6886a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j7;
        }
        AbstractC0836a.m2496j(10);
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
            break;
        }
        int i8 = 0;
        char cCharAt = property.charAt(0);
        long j10 = -9223372036854775807L;
        if (AbstractC2326h.m5100f(cCharAt, 48) < 0) {
            z6 = true;
            if (length != 1) {
                if (cCharAt == '-') {
                    j10 = Long.MIN_VALUE;
                    i8 = 1;
                } else if (cCharAt == '+') {
                    z6 = false;
                    i8 = 1;
                }
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        z6 = false;
        long j11 = 0;
        long j12 = -256204778801521550L;
        while (i8 < length) {
            int iDigit = Character.digit((int) property.charAt(i8), 10);
            if (iDigit >= 0) {
                if (j11 >= j12) {
                    str2 = property;
                } else if (j12 == -256204778801521550L) {
                    str2 = property;
                    j12 = j10 / 10;
                    if (j11 < j12) {
                    }
                    lValueOf = null;
                    break;
                }
                long j13 = j11 * 10;
                long j14 = iDigit;
                if (j13 < j10 + j14) {
                    lValueOf = null;
                    break;
                }
                j11 = j13 - j14;
                i8++;
                property = str2;
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        str2 = property;
        lValueOf = z6 ? Long.valueOf(j11) : Long.valueOf(-j11);
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j8 <= jLongValue && jLongValue <= j9) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j8 + ".." + j9 + ", but is '" + jLongValue + '\'').toString());
    }

    /* renamed from: j */
    public static int m3621j(int i7, int i8, String str) {
        return (int) m3620i(str, i7, 1, (i8 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* renamed from: k */
    public static final Object m3622k(InterfaceC1639i interfaceC1639i) {
        Object objMo359p = interfaceC1639i.mo359p(0, C1529w.f6887d);
        AbstractC2326h.m5096b(objMo359p);
        return objMo359p;
    }

    /* renamed from: l */
    public static final Object m3623l(InterfaceC1639i interfaceC1639i, Object obj) {
        if (obj == null) {
            obj = m3622k(interfaceC1639i);
        }
        if (obj == 0) {
            return f6849f;
        }
        if (obj instanceof Integer) {
            return interfaceC1639i.mo359p(new C1531y(((Number) obj).intValue(), interfaceC1639i), C1529w.f6889f);
        }
        AbstractC0068h.m155o(obj);
        throw null;
    }
}
