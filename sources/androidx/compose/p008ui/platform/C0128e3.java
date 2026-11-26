package androidx.compose.p008ui.platform;

import android.content.Context;
import android.view.Choreographer;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0320n;
import java.util.ArrayList;
import p049g0.C0838b;
import p065i0.AbstractC0986g;
import p065i0.AbstractC0992m;
import p065i0.C0982c;
import p074j1.C1106f;
import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2260p0;
import p187z.C2240i1;
import p187z.C2265r;
import p187z.EnumC2228e1;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.e3 */
/* loaded from: classes.dex */
public final class C0128e3 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f761c;

    /* renamed from: d */
    public final /* synthetic */ Object f762d;

    /* renamed from: e */
    public final /* synthetic */ Object f763e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0128e3(int i7, Object obj, Object obj2) {
        super(1);
        this.f761c = i7;
        this.f762d = obj;
        this.f763e = obj2;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        C0982c c0982cMo2732A;
        switch (this.f761c) {
            case 0:
                C0167o c0167o = (C0167o) obj;
                InterfaceC2212e interfaceC2212e = (InterfaceC2212e) this.f763e;
                WrappedComposition wrappedComposition = (WrappedComposition) this.f762d;
                if (!wrappedComposition.f712e) {
                    AbstractC0322o lifecycle = c0167o.f831a.getLifecycle();
                    wrappedComposition.f714g = interfaceC2212e;
                    if (wrappedComposition.f713f == null) {
                        wrappedComposition.f713f = lifecycle;
                        lifecycle.mo1038a(wrappedComposition);
                    } else if (((C0335v) lifecycle).f1794c.compareTo(EnumC0320n.f1773e) >= 0) {
                        C2265r c2265r = wrappedComposition.f711d;
                        C0838b c0838b = new C0838b(-2000640158, true, new C0123d3(wrappedComposition, interfaceC2212e, 1));
                        if (c2265r.f9297s) {
                            throw new IllegalStateException("The composition is disposed");
                        }
                        C2240i1 c2240i1 = (C2240i1) c2265r.f9281c;
                        boolean z6 = c2265r.f9296r.f9201B;
                        try {
                            C0172p0 c0172p0 = new C0172p0(19, c2265r);
                            C1106f c1106f = new C1106f(6, c2265r, null);
                            AbstractC0986g abstractC0986gM2773j = AbstractC0992m.m2773j();
                            C0982c c0982c = abstractC0986gM2773j instanceof C0982c ? (C0982c) abstractC0986gM2773j : null;
                            if (c0982c == null || (c0982cMo2732A = c0982c.mo2732A(c0172p0, c1106f)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                            }
                            try {
                                AbstractC0986g abstractC0986gM2756j = c0982cMo2732A.m2756j();
                                try {
                                    c2265r.m5009j(c0838b);
                                    if (!z6) {
                                        AbstractC0992m.m2773j().mo2736m();
                                    }
                                    synchronized (c2240i1.f9167b) {
                                        if (((EnumC2228e1) c2240i1.f9183r.getValue()).compareTo(EnumC2228e1.f9114d) > 0 && !c2240i1.m4910h().contains(c2265r)) {
                                            c2240i1.f9170e.add(c2265r);
                                            c2240i1.f9171f = null;
                                        }
                                    }
                                    try {
                                        synchronized (c2240i1.f9167b) {
                                            ArrayList arrayList = c2240i1.f9175j;
                                            if (arrayList.size() > 0) {
                                                ((AbstractC2260p0) arrayList.get(0)).getClass();
                                                throw null;
                                            }
                                        }
                                        try {
                                            c2265r.m5004e();
                                            c2265r.m5006g();
                                            if (!z6) {
                                                AbstractC0992m.m2773j().mo2736m();
                                            }
                                        } catch (Exception e7) {
                                            c2240i1.m4912k(e7, null);
                                        }
                                    } catch (Exception e8) {
                                        c2240i1.m4912k(e8, c2265r);
                                    }
                                } finally {
                                    AbstractC0986g.m2752p(abstractC0986gM2756j);
                                }
                            } finally {
                                C2240i1.m4904c(c0982cMo2732A);
                            }
                        } catch (Exception e9) {
                            c2240i1.m4912k(e9, c2265r);
                        }
                    }
                }
                return C1386i.f6605a;
            case 1:
                Context context = (Context) this.f762d;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C0188t0 componentCallbacks2C0188t0 = (ComponentCallbacks2C0188t0) this.f763e;
                applicationContext.registerComponentCallbacks(componentCallbacks2C0188t0);
                return new C0184s0(context, componentCallbacks2C0188t0);
            case 2:
                C0208y0 c0208y0 = (C0208y0) this.f762d;
                ChoreographerFrameCallbackC0212z0 choreographerFrameCallbackC0212z0 = (ChoreographerFrameCallbackC0212z0) this.f763e;
                synchronized (c0208y0.f962g) {
                    c0208y0.f964i.remove(choreographerFrameCallbackC0212z0);
                }
                return C1386i.f6605a;
            default:
                ((Choreographer) ((C0106a1) this.f762d).f722d).removeFrameCallback((ChoreographerFrameCallbackC0212z0) this.f763e);
                return C1386i.f6605a;
        }
    }
}
