package androidx.compose.p008ui.platform;

import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p001a0.C0001a;
import p010b0.C0416h;
import p011b1.AbstractC0430g0;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0440l0;
import p011b1.C0451r;
import p011b1.C0453s;
import p011b1.C0455t;
import p011b1.C0458u0;
import p011b1.InterfaceC0417a;
import p039e6.C0758d;
import p042f1.AbstractC0815o;
import p042f1.C0801a;
import p042f1.C0806f;
import p042f1.C0813m;
import p042f1.C0816p;
import p063h6.AbstractC0970d;
import p065i0.AbstractC0986g;
import p065i0.AbstractC0992m;
import p065i0.C0985f;
import p065i0.C0990k;
import p065i0.C0995p;
import p065i0.C0996q;
import p071i6.C1081y0;
import p071i6.InterfaceC1065q0;
import p074j1.C1106f;
import p086k6.C1203b;
import p093l5.C1386i;
import p093l5.InterfaceC1378a;
import p094l6.C1395d0;
import p096m0.C1424d;
import p101m5.AbstractC1435a;
import p101m5.AbstractC1439e;
import p101m5.AbstractC1445k;
import p120p0.C1581n;
import p120p0.InterfaceC1571d;
import p126q.C1667n;
import p126q.C1669p;
import p186y5.InterfaceC2210c;
import p187z.C2240i1;
import p187z.C2265r;
import p187z.C2274u;
import p187z.EnumC2228e1;
import p187z.InterfaceC2263q0;
import p188z0.AbstractC2292a;
import p188z0.AbstractC2297f;
import p188z0.AbstractC2298g;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.p0 */
/* loaded from: classes.dex */
public final class C0172p0 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f867c;

    /* renamed from: d */
    public final /* synthetic */ Object f868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0172p0(int i7, Object obj) {
        super(1);
        this.f867c = i7;
        this.f868d = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m614a(java.lang.Object r8) {
        /*
            r7 = this;
            j1.p r8 = (p074j1.C1116p) r8
            java.lang.Object r0 = r7.f868d
            j1.g r0 = (p074j1.C1107g) r0
            j1.k r3 = r8.f5866b
            int r4 = r8.f5867c
            int r5 = r8.f5868d
            java.lang.Object r6 = r8.f5869e
            j1.p r1 = new j1.p
            r2 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.ui.platform.o2 r8 = r0.f5853a
            j1.f r2 = new j1.f
            r3 = 0
            r2.<init>(r3, r0, r1)
            java.lang.Object r0 = r8.f862d
            r3 = r0
            l3.i r3 = (p091l3.C1372i) r3
            monitor-enter(r3)
            java.lang.Object r0 = r8.f863e     // Catch: java.lang.Throwable -> L3f
            androidx.emoji2.text.t r0 = (androidx.emoji2.text.C0240t) r0     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r0.m838a(r1)     // Catch: java.lang.Throwable -> L3f
            j1.q r0 = (p074j1.C1117q) r0     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L42
            boolean r4 = r0.f5871d     // Catch: java.lang.Throwable -> L3f
            if (r4 == 0) goto L34
            monitor-exit(r3)
            goto L6e
        L34:
            java.lang.Object r0 = r8.f863e     // Catch: java.lang.Throwable -> L3f
            androidx.emoji2.text.t r0 = (androidx.emoji2.text.C0240t) r0     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r0.m840c(r1)     // Catch: java.lang.Throwable -> L3f
            j1.q r0 = (p074j1.C1117q) r0     // Catch: java.lang.Throwable -> L3f
            goto L42
        L3f:
            r0 = move-exception
            r8 = r0
            goto L7d
        L42:
            monitor-exit(r3)
            j1.f r0 = new j1.f     // Catch: java.lang.Exception -> L73
            r3 = 1
            r0.<init>(r3, r8, r1)     // Catch: java.lang.Exception -> L73
            java.lang.Object r0 = r2.invoke(r0)     // Catch: java.lang.Exception -> L73
            j1.q r0 = (p074j1.C1117q) r0     // Catch: java.lang.Exception -> L73
            java.lang.Object r2 = r8.f862d
            l3.i r2 = (p091l3.C1372i) r2
            monitor-enter(r2)
            java.lang.Object r3 = r8.f863e     // Catch: java.lang.Throwable -> L6a
            androidx.emoji2.text.t r3 = (androidx.emoji2.text.C0240t) r3     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r3 = r3.m838a(r1)     // Catch: java.lang.Throwable -> L6a
            if (r3 != 0) goto L6d
            boolean r3 = r0.f5871d     // Catch: java.lang.Throwable -> L6a
            if (r3 == 0) goto L6d
            java.lang.Object r8 = r8.f863e     // Catch: java.lang.Throwable -> L6a
            androidx.emoji2.text.t r8 = (androidx.emoji2.text.C0240t) r8     // Catch: java.lang.Throwable -> L6a
            r8.m839b(r1, r0)     // Catch: java.lang.Throwable -> L6a
            goto L6d
        L6a:
            r0 = move-exception
            r8 = r0
            goto L71
        L6d:
            monitor-exit(r2)
        L6e:
            java.lang.Object r8 = r0.f5870c
            return r8
        L71:
            monitor-exit(r2)
            throw r8
        L73:
            r0 = move-exception
            r8 = r0
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r8)
            throw r0
        L7d:
            monitor-exit(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0172p0.m614a(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [y5.c, z5.i] */
    /* JADX WARN: Type inference failed for: r1v9, types: [b1.a, z0.g] */
    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        int i7;
        int i8 = 0;
        switch (this.f867c) {
            case 0:
                ((InterfaceC2263q0) this.f868d).setValue(new Configuration((Configuration) obj));
                return C1386i.f6605a;
            case 1:
                return new C0176q0((C0153k1) this.f868d);
            case 2:
                C1386i c1386i = C1386i.f6605a;
                if (AbstractC0169o1.f860b.compareAndSet(false, true)) {
                    ((C1203b) this.f868d).mo3103i(c1386i);
                }
                return c1386i;
            case 3:
                InterfaceC0417a interfaceC0417a = (InterfaceC0417a) obj;
                C0455t c0455t = (C0455t) this.f868d;
                if (interfaceC0417a.mo1440k()) {
                    if (interfaceC0417a.mo1442q().f2502b) {
                        interfaceC0417a.mo1439j();
                    }
                    for (Map.Entry entry : interfaceC0417a.mo1442q().f2507g.entrySet()) {
                        C0455t.m1580a(c0455t, (AbstractC2292a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC0417a.mo1437g());
                    }
                    AbstractC0446o0 abstractC0446o0 = interfaceC0417a.mo1437g().f2448m;
                    AbstractC2326h.m5096b(abstractC0446o0);
                    while (!abstractC0446o0.equals(c0455t.f2501a.mo1437g())) {
                        for (AbstractC2292a abstractC2292a : c0455t.m1581b(abstractC0446o0).keySet()) {
                            C0455t.m1580a(c0455t, abstractC2292a, c0455t.m1582c(abstractC0446o0, abstractC2292a), abstractC0446o0);
                        }
                        abstractC0446o0 = abstractC0446o0.f2448m;
                        AbstractC2326h.m5096b(abstractC0446o0);
                    }
                }
                return C1386i.f6605a;
            case 4:
                ((C0416h) this.f868d).m1427b((AbstractC0430g0) obj);
                return Boolean.TRUE;
            case 5:
                InterfaceC1571d interfaceC1571d = (InterfaceC1571d) obj;
                AbstractC0446o0 abstractC0446o02 = (AbstractC0446o0) this.f868d;
                C0453s c0453s = abstractC0446o02.f2446k;
                if (c0453s.m1578y()) {
                    C0458u0 snapshotObserver = AbstractC0459v.m1608q(c0453s).getSnapshotObserver();
                    C1581n c1581n = AbstractC0446o0.f2441B;
                    snapshotObserver.m1592a(abstractC0446o02, C0440l0.f2410d, new C0451r(2, abstractC0446o02, interfaceC1571d));
                    abstractC0446o02.f2461z = false;
                } else {
                    abstractC0446o02.f2461z = true;
                }
                return C1386i.f6605a;
            case 6:
                String str = (String) this.f868d;
                int i9 = AbstractC0815o.f5131a;
                C0816p c0816p = C0813m.f5104a;
                Object objM3484C = AbstractC1445k.m3484C(str);
                LinkedHashMap linkedHashMap = ((C0806f) obj).f5080c;
                if ((objM3484C instanceof C0801a) && linkedHashMap.containsKey(c0816p)) {
                    Object obj2 = linkedHashMap.get(c0816p);
                    AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", obj2);
                    C0801a c0801a = (C0801a) obj2;
                    C0801a c0801a2 = (C0801a) objM3484C;
                    String str2 = c0801a2.f5053a;
                    if (str2 == null) {
                        str2 = c0801a.f5053a;
                    }
                    InterfaceC1378a interfaceC1378a = c0801a2.f5054b;
                    if (interfaceC1378a == null) {
                        interfaceC1378a = c0801a.f5054b;
                    }
                    linkedHashMap.put(c0816p, new C0801a(str2, interfaceC1378a));
                } else {
                    linkedHashMap.put(c0816p, objM3484C);
                }
                return C1386i.f6605a;
            case 7:
                C0758d c0758d = (C0758d) obj;
                AbstractC2326h.m5099e("it", c0758d);
                return AbstractC0970d.m2711J0((CharSequence) this.f868d, c0758d);
            case 8:
                List list = (List) this.f868d;
                int size = list.size();
                while (i8 < size) {
                    ((InterfaceC2210c) list.get(i8)).invoke(obj);
                    i8++;
                }
                return C1386i.f6605a;
            case 9:
                C0990k c0990k = (C0990k) obj;
                synchronized (AbstractC0992m.f5565b) {
                    i7 = AbstractC0992m.f5567d;
                    AbstractC0992m.f5567d = i7 + 1;
                }
                return new C0985f(i7, c0990k, (InterfaceC2210c) this.f868d);
            case 10:
                AbstractC0986g abstractC0986g = (AbstractC0986g) ((AbstractC2327i) this.f868d).invoke((C0990k) obj);
                synchronized (AbstractC0992m.f5565b) {
                    AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2763e(abstractC0986g.mo2754d());
                }
                return abstractC0986g;
            case 11:
                C0996q c0996q = (C0996q) this.f868d;
                synchronized (c0996q.f5594f) {
                    C0995p c0995p = c0996q.f5596h;
                    AbstractC2326h.m5096b(c0995p);
                    Object obj3 = c0995p.f5578b;
                    AbstractC2326h.m5096b(obj3);
                    int i10 = c0995p.f5580d;
                    C1667n c1667n = c0995p.f5579c;
                    if (c1667n == null) {
                        c1667n = new C1667n();
                        c0995p.f5579c = c1667n;
                        c0995p.f5582f.m3919j(obj3, c1667n);
                    }
                    c0995p.m2789d(obj, i10, obj3, c1667n);
                }
                return C1386i.f6605a;
            case 12:
                return m614a(obj);
            case 13:
                ((C1424d) obj).m3407m((C0001a) this.f868d);
                return Boolean.TRUE;
            case 14:
                return obj == ((AbstractC1435a) this.f868d) ? "(this Collection)" : String.valueOf(obj);
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC2326h.m5099e("it", entry2);
                AbstractC1439e abstractC1439e = (AbstractC1439e) this.f868d;
                StringBuilder sb = new StringBuilder();
                Object key = entry2.getKey();
                sb.append(key == abstractC1439e ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry2.getValue();
                sb.append(value != abstractC1439e ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return obj == ((C1669p) this.f868d) ? "(this)" : String.valueOf(obj);
            case 17:
                C2274u.f9327d.removeFrameCallback((ChoreographerFrameCallbackC0212z0) this.f868d);
                return C1386i.f6605a;
            case 18:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                C2240i1 c2240i1 = (C2240i1) this.f868d;
                synchronized (c2240i1.f9167b) {
                    try {
                        InterfaceC1065q0 interfaceC1065q0 = c2240i1.f9168c;
                        if (interfaceC1065q0 != null) {
                            C1395d0 c1395d0 = c2240i1.f9183r;
                            EnumC2228e1 enumC2228e1 = EnumC2228e1.f9114d;
                            c1395d0.getClass();
                            c1395d0.m3396h(null, enumC2228e1);
                            C1395d0 c1395d02 = C2240i1.f9164v;
                            interfaceC1065q0.mo2903c(cancellationException);
                            c2240i1.f9180o = null;
                            ((C1081y0) interfaceC1065q0).m2938I(false, true, new C1106f(5, c2240i1, th));
                        } else {
                            c2240i1.f9169d = cancellationException;
                            C1395d0 c1395d03 = c2240i1.f9183r;
                            EnumC2228e1 enumC2228e12 = EnumC2228e1.f9113c;
                            c1395d03.getClass();
                            c1395d03.m3396h(null, enumC2228e12);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C1386i.f6605a;
            case 19:
                ((C2265r) this.f868d).m5020u(obj);
                return C1386i.f6605a;
            case 20:
                AbstractC2297f.m5068d((AbstractC2297f) obj, (AbstractC2298g) this.f868d);
                return C1386i.f6605a;
            default:
                AbstractC2297f abstractC2297f = (AbstractC2297f) obj;
                ArrayList arrayList = (ArrayList) this.f868d;
                int size2 = arrayList.size();
                while (i8 < size2) {
                    AbstractC2297f.m5068d(abstractC2297f, (AbstractC2298g) arrayList.get(i8));
                    i8++;
                }
                return C1386i.f6605a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0172p0(InterfaceC2210c interfaceC2210c) {
        super(1);
        this.f867c = 10;
        this.f868d = (AbstractC2327i) interfaceC2210c;
    }
}
