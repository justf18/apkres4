package androidx.compose.p008ui.platform;

import p010b0.C0413e;
import p010b0.C0416h;
import p011b1.AbstractC0422c0;
import p011b1.AbstractC0424d0;
import p011b1.C0418a0;
import p011b1.C0420b0;
import p011b1.C0431h;
import p011b1.C0453s;
import p011b1.C0455t;
import p011b1.C0463x;
import p093l5.C1386i;
import p179x4.AbstractC2167e;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.f2 */
/* loaded from: classes.dex */
public final class C0132f2 extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f770c;

    /* renamed from: d */
    public final /* synthetic */ Object f771d;

    /* renamed from: e */
    public final /* synthetic */ Object f772e;

    /* renamed from: f */
    public final /* synthetic */ Object f773f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0132f2(Object obj, Object obj2, Object obj3, int i7) {
        super(0);
        this.f770c = i7;
        this.f771d = obj;
        this.f772e = obj2;
        this.f773f = obj3;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [y5.c, z5.i] */
    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        switch (this.f770c) {
            case 0:
                AbstractComposeView abstractComposeView = (AbstractComposeView) this.f771d;
                abstractComposeView.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0137g2) this.f772e);
                C0127e2 c0127e2 = (C0127e2) this.f773f;
                AbstractC2326h.m5099e("listener", c0127e2);
                AbstractC2167e.m4827d(abstractComposeView).f9373a.remove(c0127e2);
                break;
            default:
                C0418a0 c0418a0 = (C0418a0) this.f773f;
                C0463x c0463x = (C0463x) this.f771d;
                C0418a0 c0418a02 = c0463x.f2536v;
                c0418a02.f2340i = 0;
                C0416h c0416hM1570q = c0418a02.f2332a.m1570q();
                int i7 = c0416hM1570q.f2331e;
                if (i7 > 0) {
                    Object[] objArr = c0416hM1570q.f2329c;
                    int i8 = 0;
                    do {
                        C0463x c0463x2 = ((C0453s) objArr[i8]).f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x2);
                        c0463x2.f2523i = c0463x2.f2524j;
                        c0463x2.f2524j = Integer.MAX_VALUE;
                        if (c0463x2.f2525k == 2) {
                            c0463x2.f2525k = 3;
                        }
                        i8++;
                    } while (i8 < i7);
                }
                C0453s c0453s = c0418a02.f2332a;
                C0453s c0453s2 = c0418a02.f2332a;
                C0416h c0416hM1570q2 = c0453s.m1570q();
                int i9 = c0416hM1570q2.f2331e;
                if (i9 > 0) {
                    Object[] objArr2 = c0416hM1570q2.f2329c;
                    int i10 = 0;
                    do {
                        C0463x c0463x3 = ((C0453s) objArr2[i10]).f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x3);
                        c0463x3.f2531q.getClass();
                        i10++;
                    } while (i10 < i9);
                }
                C0431h c0431h = c0463x.mo1437g().f2395G;
                if (c0431h != null) {
                    boolean z6 = c0431h.f2355i;
                    C0413e c0413e = (C0413e) c0418a0.f2332a.m1563j();
                    int i11 = c0413e.f2323c.f2331e;
                    for (int i12 = 0; i12 < i11; i12++) {
                        AbstractC0424d0 abstractC0424d0Mo1493S = ((C0453s) c0413e.get(i12)).f2497w.f2398c.mo1493S();
                        if (abstractC0424d0Mo1493S != null) {
                            abstractC0424d0Mo1493S.f2355i = z6;
                        }
                    }
                }
                C0420b0 c0420b0Mo1459D = ((AbstractC0424d0) this.f772e).mo1459D();
                ((AbstractC2327i) c0420b0Mo1459D.f2352c).invoke(((AbstractC0422c0) c0420b0Mo1459D.f2353d).f2356j);
                if (c0463x.mo1437g().f2395G != null) {
                    C0413e c0413e2 = (C0413e) c0418a0.f2332a.m1563j();
                    int i13 = c0413e2.f2323c.f2331e;
                    for (int i14 = 0; i14 < i13; i14++) {
                        AbstractC0424d0 abstractC0424d0Mo1493S2 = ((C0453s) c0413e2.get(i14)).f2497w.f2398c.mo1493S();
                        if (abstractC0424d0Mo1493S2 != null) {
                            abstractC0424d0Mo1493S2.f2355i = false;
                        }
                    }
                }
                C0416h c0416hM1570q3 = c0453s2.m1570q();
                int i15 = c0416hM1570q3.f2331e;
                if (i15 > 0) {
                    Object[] objArr3 = c0416hM1570q3.f2329c;
                    int i16 = 0;
                    do {
                        C0463x c0463x4 = ((C0453s) objArr3[i16]).f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x4);
                        int i17 = c0463x4.f2523i;
                        int i18 = c0463x4.f2524j;
                        if (i17 != i18 && i18 == Integer.MAX_VALUE) {
                            c0463x4.m1614z();
                        }
                        i16++;
                    } while (i16 < i15);
                }
                C0416h c0416hM1570q4 = c0453s2.m1570q();
                int i19 = c0416hM1570q4.f2331e;
                if (i19 > 0) {
                    Object[] objArr4 = c0416hM1570q4.f2329c;
                    int i20 = 0;
                    do {
                        C0463x c0463x5 = ((C0453s) objArr4[i20]).f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x5);
                        C0455t c0455t = c0463x5.f2531q;
                        c0455t.getClass();
                        c0455t.f2503c = false;
                        i20++;
                    } while (i20 < i19);
                }
                break;
        }
        return C1386i.f6605a;
    }
}
