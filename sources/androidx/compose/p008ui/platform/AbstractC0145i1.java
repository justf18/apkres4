package androidx.compose.p008ui.platform;

import p011b1.InterfaceC0454s0;
import p074j1.InterfaceC1104d;
import p074j1.InterfaceC1105e;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2253n;
import p187z.C2219b1;
import p187z.C2225d1;
import p187z.C2250m;
import p187z.C2285x1;
import p187z.InterfaceC2247l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.i1 */
/* loaded from: classes.dex */
public abstract class AbstractC0145i1 {

    /* renamed from: a */
    public static final C2285x1 f791a = new C2285x1(C0168o0.f842k);

    /* renamed from: b */
    public static final C2285x1 f792b = new C2285x1(C0168o0.f843l);

    /* renamed from: c */
    public static final C2285x1 f793c = new C2285x1(C0168o0.f844m);

    /* renamed from: d */
    public static final C2285x1 f794d = new C2285x1(C0168o0.f845n);

    /* renamed from: e */
    public static final C2285x1 f795e = new C2285x1(C0168o0.f846o);

    /* renamed from: f */
    public static final C2285x1 f796f = new C2285x1(C0168o0.f847p);

    /* renamed from: g */
    public static final C2285x1 f797g = new C2285x1(C0168o0.f849r);

    /* renamed from: h */
    public static final C2285x1 f798h = new C2285x1(C0168o0.f848q);

    /* renamed from: i */
    public static final C2285x1 f799i = new C2285x1(C0168o0.f850s);

    /* renamed from: j */
    public static final C2285x1 f800j = new C2285x1(C0168o0.f851t);

    /* renamed from: k */
    public static final C2285x1 f801k = new C2285x1(C0168o0.f852u);

    /* renamed from: l */
    public static final C2285x1 f802l = new C2285x1(C0168o0.f855x);

    /* renamed from: m */
    public static final C2285x1 f803m = new C2285x1(C0168o0.f854w);

    /* renamed from: n */
    public static final C2285x1 f804n = new C2285x1(C0168o0.f856y);

    /* renamed from: o */
    public static final C2285x1 f805o = new C2285x1(C0168o0.f857z);

    /* renamed from: p */
    public static final C2285x1 f806p = new C2285x1(C0168o0.f833A);

    /* renamed from: q */
    public static final C2285x1 f807q = new C2285x1(C0168o0.f834B);

    /* renamed from: r */
    public static final C2285x1 f808r = new C2285x1(C0168o0.f853v);

    /* renamed from: a */
    public static final void m424a(InterfaceC0454s0 interfaceC0454s0, C0111b1 c0111b1, InterfaceC2212e interfaceC2212e, InterfaceC2247l interfaceC2247l, int i7) {
        int i8;
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(874662829);
        if (c2250m.m4948q() != interfaceC2212e) {
            c2250m.m4930M(interfaceC2212e);
            i8 = 256;
        } else {
            i8 = 128;
        }
        int i9 = i8 | i7;
        if ((i9 & 731) == 146 && c2250m.m4946o()) {
            c2250m.m4956z();
        } else {
            C2219b1 c2219b1M4885a = f791a.m4885a(interfaceC0454s0.getAccessibilityManager());
            C2219b1 c2219b1M4885a2 = f792b.m4885a(interfaceC0454s0.getAutofill());
            C2219b1 c2219b1M4885a3 = f793c.m4885a(interfaceC0454s0.getAutofillTree());
            C2219b1 c2219b1M4885a4 = f794d.m4885a(interfaceC0454s0.getClipboardManager());
            C2219b1 c2219b1M4885a5 = f795e.m4885a(interfaceC0454s0.getDensity());
            C2219b1 c2219b1M4885a6 = f796f.m4885a(interfaceC0454s0.getFocusOwner());
            InterfaceC1104d fontLoader = interfaceC0454s0.getFontLoader();
            C2285x1 c2285x1 = f797g;
            c2285x1.getClass();
            C2219b1 c2219b1 = new C2219b1(c2285x1, fontLoader, false);
            InterfaceC1105e fontFamilyResolver = interfaceC0454s0.getFontFamilyResolver();
            C2285x1 c2285x12 = f798h;
            c2285x12.getClass();
            AbstractC2253n.m4960b(new C2219b1[]{c2219b1M4885a, c2219b1M4885a2, c2219b1M4885a3, c2219b1M4885a4, c2219b1M4885a5, c2219b1M4885a6, c2219b1, new C2219b1(c2285x12, fontFamilyResolver, false), f799i.m4885a(interfaceC0454s0.getHapticFeedBack()), f800j.m4885a(interfaceC0454s0.getInputModeManager()), f801k.m4885a(interfaceC0454s0.getLayoutDirection()), f802l.m4885a(interfaceC0454s0.getTextInputService()), f803m.m4885a(interfaceC0454s0.getSoftwareKeyboardController()), f804n.m4885a(interfaceC0454s0.getTextToolbar()), f805o.m4885a(c0111b1), f806p.m4885a(interfaceC0454s0.getViewConfiguration()), f807q.m4885a(interfaceC0454s0.getWindowInfo()), f808r.m4885a(interfaceC0454s0.getPointerIconService())}, interfaceC2212e, c2250m, ((i9 >> 3) & 112) | 8);
        }
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C0180r0(interfaceC0454s0, c0111b1, interfaceC2212e, i7);
        }
    }

    /* renamed from: b */
    public static final void m425b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
