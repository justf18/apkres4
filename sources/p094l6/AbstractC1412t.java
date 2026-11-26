package p094l6;

import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0239s;
import p001a0.C0001a;
import p071i6.AbstractC1019a;
import p071i6.AbstractC1023b0;
import p071i6.AbstractC1074v;
import p071i6.C1033e1;
import p071i6.C1083z0;
import p086k6.C1206e;
import p086k6.InterfaceC1207f;
import p110n6.C1510d;
import p124p5.C1635e;
import p124p5.C1640j;
import p124p5.InterfaceC1639i;
import p125p6.C1644d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.t */
/* loaded from: classes.dex */
public abstract class AbstractC1412t {

    /* renamed from: a */
    public static final C0239s f6679a = new C0239s("NO_VALUE", 1);

    /* renamed from: b */
    public static final C0239s f6680b = new C0239s("NONE", 1);

    /* renamed from: c */
    public static final C0239s f6681c = new C0239s("PENDING", 1);

    /* renamed from: a */
    public static final void m3399a(Object[] objArr, long j7, Object obj) {
        objArr[((int) j7) & (objArr.length - 1)] = obj;
    }

    /* renamed from: b */
    public static final InterfaceC1396e m3400b(InterfaceC1396e interfaceC1396e) {
        return ((interfaceC1396e instanceof InterfaceC1391b0) || (interfaceC1396e instanceof C1394d)) ? interfaceC1396e : new C1394d(interfaceC1396e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r2.mo662b(r10, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x0059, B:28:0x006d, B:30:0x0075, B:20:0x0048, B:23:0x004f), top: B:49:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [k6.p] */
    /* JADX WARN: Type inference failed for: r8v7, types: [k6.p] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0087 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m3401c(p094l6.InterfaceC1398f r7, p086k6.C1215n r8, boolean r9, p139r5.AbstractC1797c r10) {
        /*
            boolean r0 = r10 instanceof p094l6.C1399g
            if (r0 == 0) goto L13
            r0 = r10
            l6.g r0 = (p094l6.C1399g) r0
            int r1 = r0.f6635k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6635k = r1
            goto L18
        L13:
            l6.g r0 = new l6.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f6634j
            q5.a r1 = p132q5.EnumC1729a.f7419c
            int r2 = r0.f6635k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            boolean r9 = r0.f6633i
            k6.a r7 = r0.f6632h
            k6.p r8 = r0.f6631g
            l6.f r2 = r0.f6630f
            p048g.AbstractC0836a.m2485d0(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r6 = r2
            r2 = r7
            r7 = r6
            goto L59
        L36:
            r7 = move-exception
            goto L92
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            boolean r9 = r0.f6633i
            k6.a r7 = r0.f6632h
            k6.p r8 = r0.f6631g
            l6.f r2 = r0.f6630f
            p048g.AbstractC0836a.m2485d0(r10)     // Catch: java.lang.Throwable -> L36
            goto L6d
        L4c:
            p048g.AbstractC0836a.m2485d0(r10)
            k6.b r10 = r8.f6199f     // Catch: java.lang.Throwable -> L36
            r10.getClass()     // Catch: java.lang.Throwable -> L36
            k6.a r2 = new k6.a     // Catch: java.lang.Throwable -> L36
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L36
        L59:
            r0.f6630f = r7     // Catch: java.lang.Throwable -> L36
            r0.f6631g = r8     // Catch: java.lang.Throwable -> L36
            r0.f6632h = r2     // Catch: java.lang.Throwable -> L36
            r0.f6633i = r9     // Catch: java.lang.Throwable -> L36
            r0.f6635k = r5     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.m3090a(r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L6a
            goto L89
        L6a:
            r6 = r2
            r2 = r7
            r7 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L36
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.m3091c()     // Catch: java.lang.Throwable -> L36
            r0.f6630f = r2     // Catch: java.lang.Throwable -> L36
            r0.f6631g = r8     // Catch: java.lang.Throwable -> L36
            r0.f6632h = r7     // Catch: java.lang.Throwable -> L36
            r0.f6633i = r9     // Catch: java.lang.Throwable -> L36
            r0.f6635k = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.mo662b(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L32
        L89:
            return r1
        L8a:
            if (r9 == 0) goto L8f
            r8.mo3098c(r3)
        L8f:
            l5.i r7 = p093l5.C1386i.f6605a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9d:
            if (r3 != 0) goto La9
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La9:
            r8.mo3098c(r3)
        Lac:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p094l6.AbstractC1412t.m3401c(l6.f, k6.n, boolean, r5.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m3402d(p094l6.InterfaceC1396e r6, p186y5.InterfaceC2212e r7, p139r5.AbstractC1797c r8) {
        /*
            androidx.emoji2.text.s r0 = p102m6.AbstractC1460c.f6728b
            boolean r1 = r8 instanceof p094l6.C1405m
            if (r1 == 0) goto L15
            r1 = r8
            l6.m r1 = (p094l6.C1405m) r1
            int r2 = r1.f6659j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f6659j = r2
            goto L1a
        L15:
            l6.m r1 = new l6.m
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.f6658i
            q5.a r2 = p132q5.EnumC1729a.f7419c
            int r3 = r1.f6659j
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            l6.c r6 = r1.f6657h
            z5.m r7 = r1.f6656g
            r5.g r1 = r1.f6655f
            y5.e r1 = (p186y5.InterfaceC2212e) r1
            p048g.AbstractC0836a.m2485d0(r8)     // Catch: p102m6.C1458a -> L31
            goto L68
        L31:
            r8 = move-exception
            goto L64
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            p048g.AbstractC0836a.m2485d0(r8)
            z5.m r8 = new z5.m
            r8.<init>()
            r8.f9483c = r0
            l6.c r3 = new l6.c
            r3.<init>(r7, r8)
            r5 = r7
            r5.g r5 = (p139r5.AbstractC1801g) r5     // Catch: p102m6.C1458a -> L5f
            r1.f6655f = r5     // Catch: p102m6.C1458a -> L5f
            r1.f6656g = r8     // Catch: p102m6.C1458a -> L5f
            r1.f6657h = r3     // Catch: p102m6.C1458a -> L5f
            r1.f6659j = r4     // Catch: p102m6.C1458a -> L5f
            java.lang.Object r6 = r6.mo81i(r3, r1)     // Catch: p102m6.C1458a -> L5f
            if (r6 != r2) goto L5c
            return r2
        L5c:
            r1 = r7
            r7 = r8
            goto L68
        L5f:
            r6 = move-exception
            r1 = r7
            r7 = r8
            r8 = r6
            r6 = r3
        L64:
            l6.f r2 = r8.f6722c
            if (r2 != r6) goto L81
        L68:
            java.lang.Object r6 = r7.f9483c
            if (r6 == r0) goto L6d
            return r6
        L6d:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Expected at least one element matching the predicate "
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L81:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p094l6.AbstractC1412t.m3402d(l6.e, y5.e, r5.c):java.lang.Object");
    }

    /* renamed from: e */
    public static final C1409q m3403e(C0001a c0001a, C1510d c1510d, C1389a0 c1389a0, Float f7) {
        InterfaceC1207f.f6193a.getClass();
        C1206e c1206e = C1206e.f6191a;
        C0170o2 c0170o2 = new C0170o2(19, c0001a, C1640j.f7131c);
        C1395d0 c1395d0 = new C1395d0(f7);
        InterfaceC1639i interfaceC1639i = (InterfaceC1639i) c0170o2.f863e;
        InterfaceC1396e interfaceC1396e = (InterfaceC1396e) c0170o2.f862d;
        int i7 = c1389a0.equals(C1415w.f6688a) ? 1 : 4;
        C1407o c1407o = new C1407o(c1389a0, interfaceC1396e, c1395d0, f7, null);
        InterfaceC1639i interfaceC1639iM2912e = AbstractC1074v.m2912e(c1510d.mo1014f(), interfaceC1639i, true);
        C1644d c1644d = AbstractC1023b0.f5694a;
        if (interfaceC1639iM2912e != c1644d && interfaceC1639iM2912e.mo358l(C1635e.f7130c) == null) {
            interfaceC1639iM2912e = interfaceC1639iM2912e.mo360q(c1644d);
        }
        AbstractC1019a c1083z0 = i7 == 2 ? new C1083z0(interfaceC1639iM2912e, c1407o) : new C1033e1(interfaceC1639iM2912e, true);
        c1083z0.m2845V(i7, c1083z0, c1407o);
        return new C1409q(c1395d0);
    }
}
