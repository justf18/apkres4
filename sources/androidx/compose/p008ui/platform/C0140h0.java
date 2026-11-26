package androidx.compose.p008ui.platform;

import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.AbstractC0311i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import p010b0.C0416h;
import p011b1.AbstractC0422c0;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0418a0;
import p011b1.C0419b;
import p011b1.C0420b0;
import p011b1.C0453s;
import p011b1.C0455t;
import p011b1.C0463x;
import p011b1.C0465y;
import p012b2.C0482g0;
import p026d1.C0691d;
import p065i0.C0995p;
import p065i0.C0996q;
import p071i6.C1034f;
import p071i6.InterfaceC1031e;
import p081k0.AbstractC1173c;
import p093l5.C1386i;
import p101m5.AbstractC1445k;
import p104n0.C1493g;
import p104n0.EnumC1492f;
import p113o1.InterfaceC1544f;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p187z.C2236h0;
import p187z.C2239i0;
import p187z.C2240i1;
import p187z.C2284x0;
import p187z.EnumC2228e1;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.h0 */
/* loaded from: classes.dex */
public final class C0140h0 extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f785c;

    /* renamed from: d */
    public final /* synthetic */ Object f786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0140h0(int i7, Object obj) {
        super(0);
        this.f785c = i7;
        this.f786d = obj;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [y5.c, z5.i] */
    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        InterfaceC1031e interfaceC1031eM4907e;
        switch (this.f785c) {
            case 0:
                ((C0107a2) this.f786d).getClass();
                return C1386i.f6605a;
            case 1:
                return AbstractC0311i0.m1030d((ComponentActivity) this.f786d);
            case 2:
                C0418a0 c0418a0 = ((C0453s) this.f786d).f2498x;
                c0418a0.f2345n.f2552t = true;
                C0463x c0463x = c0418a0.f2346o;
                if (c0463x != null) {
                    c0463x.f2533s = true;
                }
                return C1386i.f6605a;
            case 3:
                C0465y c0465y = (C0465y) this.f786d;
                C0418a0 c0418a02 = c0465y.f2539B;
                C0453s c0453s = c0418a02.f2332a;
                c0418a02.f2341j = 0;
                C0416h c0416hM1570q = c0418a02.f2332a.m1570q();
                int i7 = c0416hM1570q.f2331e;
                if (i7 > 0) {
                    Object[] objArr = c0416hM1570q.f2329c;
                    int i8 = 0;
                    do {
                        C0465y c0465y2 = ((C0453s) objArr[i8]).f2498x.f2345n;
                        c0465y2.f2541i = c0465y2.f2542j;
                        c0465y2.f2542j = Integer.MAX_VALUE;
                        c0465y2.f2549q = false;
                        if (c0465y2.f2545m == 2) {
                            c0465y2.f2545m = 3;
                        }
                        i8++;
                    } while (i8 < i7);
                }
                C0416h c0416hM1570q2 = c0453s.m1570q();
                int i9 = c0416hM1570q2.f2331e;
                if (i9 > 0) {
                    Object[] objArr2 = c0416hM1570q2.f2329c;
                    int i10 = 0;
                    do {
                        ((C0453s) objArr2[i10]).f2498x.f2345n.f2550r.getClass();
                        i10++;
                    } while (i10 < i9);
                }
                C0420b0 c0420b0Mo1459D = c0465y.mo1437g().mo1459D();
                ((AbstractC2327i) c0420b0Mo1459D.f2352c).invoke(((AbstractC0422c0) c0420b0Mo1459D.f2353d).f2356j);
                C0416h c0416hM1570q3 = c0453s.m1570q();
                int i11 = c0416hM1570q3.f2331e;
                if (i11 > 0) {
                    Object[] objArr3 = c0416hM1570q3.f2329c;
                    int i12 = 0;
                    do {
                        C0453s c0453s2 = (C0453s) objArr3[i12];
                        if (c0453s2.f2498x.f2345n.f2541i != c0453s2.m1567n()) {
                            c0453s.m1552B();
                            c0453s.m1572s();
                            if (c0453s2.m1567n() == Integer.MAX_VALUE) {
                                c0453s2.f2498x.f2345n.m1620z();
                            }
                        }
                        i12++;
                    } while (i12 < i11);
                }
                C0416h c0416hM1570q4 = c0453s.m1570q();
                int i13 = c0416hM1570q4.f2331e;
                if (i13 > 0) {
                    Object[] objArr4 = c0416hM1570q4.f2329c;
                    int i14 = 0;
                    do {
                        C0455t c0455t = ((C0453s) objArr4[i14]).f2498x.f2345n.f2550r;
                        c0455t.getClass();
                        c0455t.f2503c = false;
                        i14++;
                    } while (i14 < i13);
                }
                return C1386i.f6605a;
            case 4:
                C0418a0 c0418a03 = (C0418a0) this.f786d;
                c0418a03.m1444a().mo1490a(c0418a03.f2347p);
                return C1386i.f6605a;
            case 5:
                AbstractC0446o0 abstractC0446o0 = ((AbstractC0446o0) this.f786d).f2448m;
                if (abstractC0446o0 != null) {
                    abstractC0446o0.m1527a0();
                }
                return C1386i.f6605a;
            case 6:
                ((InterfaceC2210c) this.f786d).invoke(AbstractC0446o0.f2441B);
                return C1386i.f6605a;
            case 7:
                return this.f786d;
            case 8:
                break;
            case 9:
                Object systemService = ((C0691d) this.f786d).f4328a.getContext().getSystemService("input_method");
                AbstractC2326h.m5097c("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager", systemService);
                return (InputMethodManager) systemService;
            case 10:
                return new BaseInputConnection(((C0691d) this.f786d).f4328a, false);
            case 11:
                C0482g0 c0482g0 = (C0482g0) this.f786d;
                LinkedHashSet linkedHashSet = (LinkedHashSet) c0482g0.f2677e;
                LinkedHashSet<C0419b> linkedHashSet2 = (LinkedHashSet) c0482g0.f2676d;
                LinkedHashSet<C1493g> linkedHashSet3 = (LinkedHashSet) c0482g0.f2675c;
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    boolean z6 = true;
                    if (!it.hasNext()) {
                        linkedHashSet.clear();
                        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                        for (C0419b c0419b : linkedHashSet2) {
                            AbstractC1173c abstractC1173c = c0419b.f6079c;
                            if (!abstractC1173c.f6090n) {
                                throw new IllegalStateException("onFocusEvent called on wrong node");
                            }
                            boolean z7 = z6;
                            C1493g c1493g = null;
                            AbstractC1173c abstractC1173c2 = abstractC1173c;
                            boolean z8 = false;
                            while (abstractC1173c2 != null) {
                                boolean z9 = z6;
                                if (abstractC1173c2 instanceof C1493g) {
                                    C1493g c1493g2 = (C1493g) abstractC1173c2;
                                    if (c1493g != null) {
                                        z8 = z9;
                                    }
                                    if (linkedHashSet3.contains(c1493g2)) {
                                        linkedHashSet4.add(c1493g2);
                                        z7 = false;
                                    }
                                    c1493g = c1493g2;
                                }
                                abstractC1173c2 = null;
                                z6 = z9;
                            }
                            boolean z10 = z6;
                            if (!abstractC1173c.f6090n) {
                                throw new IllegalStateException("visitChildren called on an unattached node");
                            }
                            C0416h c0416h = new C0416h(new AbstractC1173c[16]);
                            AbstractC1173c abstractC1173c3 = abstractC1173c.f6083g;
                            if (abstractC1173c3 == null) {
                                AbstractC0459v.m1594b(c0416h, abstractC1173c);
                            } else {
                                c0416h.m1427b(abstractC1173c3);
                            }
                            while (c0416h.m1434i()) {
                                AbstractC1173c abstractC1173c4 = (AbstractC1173c) c0416h.m1435j(c0416h.f2331e - 1);
                                if ((abstractC1173c4.f6081e & 1024) == 0) {
                                    AbstractC0459v.m1594b(c0416h, abstractC1173c4);
                                } else {
                                    while (true) {
                                        if (abstractC1173c4 == null) {
                                            break;
                                        }
                                        if ((abstractC1173c4.f6080d & 1024) != 0) {
                                            while (abstractC1173c4 != null) {
                                                if (abstractC1173c4 instanceof C1493g) {
                                                    C1493g c1493g3 = (C1493g) abstractC1173c4;
                                                    if (c1493g != null) {
                                                        z8 = z10;
                                                    }
                                                    if (linkedHashSet3.contains(c1493g3)) {
                                                        linkedHashSet4.add(c1493g3);
                                                        z7 = false;
                                                    }
                                                    c1493g = c1493g3;
                                                }
                                                abstractC1173c4 = null;
                                            }
                                        } else {
                                            abstractC1173c4 = abstractC1173c4.f6083g;
                                        }
                                    }
                                }
                            }
                            if (z7) {
                                if (z8) {
                                    AbstractC1445k.m3524w(c0419b);
                                } else if (c1493g != null) {
                                    c1493g.m3587m();
                                }
                                c0419b.getClass();
                                throw new IllegalStateException("onFocusEvent called on wrong node");
                            }
                            z6 = z10;
                        }
                        linkedHashSet2.clear();
                        for (C1493g c1493g4 : linkedHashSet3) {
                            if (c1493g4.f6090n) {
                                EnumC1492f enumC1492fM3587m = c1493g4.m3587m();
                                c1493g4.m3588n();
                                if (enumC1492fM3587m != c1493g4.m3587m() || linkedHashSet4.contains(c1493g4)) {
                                    AbstractC1445k.m3490I(c1493g4);
                                }
                            }
                        }
                        linkedHashSet3.clear();
                        linkedHashSet4.clear();
                        if (!linkedHashSet.isEmpty()) {
                            throw new IllegalStateException("Unprocessed FocusProperties nodes");
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            throw new IllegalStateException("Unprocessed FocusEvent nodes");
                        }
                        if (linkedHashSet3.isEmpty()) {
                            return C1386i.f6605a;
                        }
                        throw new IllegalStateException("Unprocessed FocusTarget nodes");
                    }
                    AbstractC1173c abstractC1173c5 = ((C0419b) it.next()).f6079c;
                    if (abstractC1173c5.f6090n) {
                        for (AbstractC1173c abstractC1173c6 = abstractC1173c5; abstractC1173c6 != null; abstractC1173c6 = null) {
                            if (abstractC1173c6 instanceof C1493g) {
                                linkedHashSet3.add((C1493g) abstractC1173c6);
                            }
                        }
                        if (!abstractC1173c5.f6090n) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C0416h c0416h2 = new C0416h(new AbstractC1173c[16]);
                        AbstractC1173c abstractC1173c7 = abstractC1173c5.f6083g;
                        if (abstractC1173c7 == null) {
                            AbstractC0459v.m1594b(c0416h2, abstractC1173c5);
                        } else {
                            c0416h2.m1427b(abstractC1173c7);
                        }
                        while (c0416h2.m1434i()) {
                            AbstractC1173c abstractC1173c8 = (AbstractC1173c) c0416h2.m1435j(c0416h2.f2331e - 1);
                            if ((abstractC1173c8.f6081e & 1024) == 0) {
                                AbstractC0459v.m1594b(c0416h2, abstractC1173c8);
                            } else {
                                while (true) {
                                    if (abstractC1173c8 == null) {
                                        break;
                                    }
                                    if ((abstractC1173c8.f6080d & 1024) != 0) {
                                        while (abstractC1173c8 != null) {
                                            if (abstractC1173c8 instanceof C1493g) {
                                                linkedHashSet3.add((C1493g) abstractC1173c8);
                                            }
                                            abstractC1173c8 = null;
                                        }
                                    } else {
                                        abstractC1173c8 = abstractC1173c8.f6083g;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 12:
                ((C1493g) this.f786d).m3585k();
                return C1386i.f6605a;
            case 13:
                return Float.valueOf(((InterfaceC1544f) this.f786d).mo3671c());
            case 14:
                HashMap map = new HashMap();
                ArrayList arrayList = ((C2284x0) this.f786d).f9349a;
                int size = arrayList.size();
                for (int i15 = 0; i15 < size; i15++) {
                    C2239i0 c2239i0 = (C2239i0) arrayList.get(i15);
                    Object obj = c2239i0.f9161b;
                    int i16 = c2239i0.f9160a;
                    Object c2236h0 = obj != null ? new C2236h0(Integer.valueOf(i16), c2239i0.f9161b) : Integer.valueOf(i16);
                    Object linkedHashSet5 = map.get(c2236h0);
                    if (linkedHashSet5 == null) {
                        linkedHashSet5 = new LinkedHashSet();
                        map.put(c2236h0, linkedHashSet5);
                    }
                    ((LinkedHashSet) linkedHashSet5).add(c2239i0);
                }
                return map;
            default:
                C2240i1 c2240i1 = (C2240i1) this.f786d;
                synchronized (c2240i1.f9167b) {
                    interfaceC1031eM4907e = c2240i1.m4907e();
                    if (((EnumC2228e1) c2240i1.f9183r.getValue()).compareTo(EnumC2228e1.f9114d) <= 0) {
                        Throwable th = c2240i1.f9169d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (interfaceC1031eM4907e != null) {
                    ((C1034f) interfaceC1031eM4907e).mo2562g(C1386i.f6605a);
                }
                return C1386i.f6605a;
        }
        do {
            C0996q c0996q = (C0996q) this.f786d;
            synchronized (c0996q.f5594f) {
                try {
                    if (!c0996q.f5591c) {
                        c0996q.f5591c = true;
                        try {
                            C0416h c0416h3 = c0996q.f5594f;
                            int i17 = c0416h3.f2331e;
                            if (i17 > 0) {
                                Object[] objArr5 = c0416h3.f2329c;
                                int i18 = 0;
                                do {
                                    ((C0995p) objArr5[i18]).m2786a();
                                    i18++;
                                } while (i18 < i17);
                            }
                            c0996q.f5591c = false;
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (C0996q.m2792a((C0996q) this.f786d));
        return C1386i.f6605a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0140h0(C0107a2 c0107a2, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        super(0);
        this.f785c = 0;
        this.f786d = c0107a2;
    }
}
