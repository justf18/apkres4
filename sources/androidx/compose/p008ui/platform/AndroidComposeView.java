package androidx.compose.p008ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.activity.RunnableC0064d;
import androidx.compose.p008ui.focus.FocusOwnerImpl$modifier$1;
import androidx.compose.p008ui.input.key.AbstractC0101a;
import androidx.compose.p008ui.input.rotary.AbstractC0102a;
import androidx.compose.p008ui.semantics.EmptySemanticsElement;
import androidx.emoji2.text.C0241u;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0333t0;
import androidx.lifecycle.InterfaceC0302e;
import androidx.lifecycle.InterfaceC0332t;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import okhttp3.internal.http2.Http2;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p002a1.C0026b;
import p010b0.C0416h;
import p011b1.AbstractC0430g0;
import p011b1.AbstractC0438k0;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0419b;
import p011b1.C0428f0;
import p011b1.C0434i0;
import p011b1.C0436j0;
import p011b1.C0437k;
import p011b1.C0443n;
import p011b1.C0453s;
import p011b1.C0457u;
import p011b1.C0458u0;
import p011b1.C0464x0;
import p011b1.InterfaceC0452r0;
import p011b1.InterfaceC0454s0;
import p011b1.InterfaceC0460v0;
import p026d1.C0691d;
import p029d4.C0727d;
import p033e0.C0738c;
import p042f1.AbstractC0807g;
import p042f1.C0811k;
import p055g6.AbstractC0884i;
import p055g6.C0880e;
import p055g6.C0881f;
import p065i0.AbstractC0992m;
import p065i0.C0991l;
import p065i0.C0995p;
import p065i0.C0996q;
import p071i6.C1072u;
import p074j1.AbstractC1102b;
import p074j1.C1107g;
import p074j1.InterfaceC1104d;
import p074j1.InterfaceC1105e;
import p081k0.AbstractC1173c;
import p081k0.C1171a;
import p081k0.C1172b;
import p081k0.InterfaceC1174d;
import p082k1.C1178c;
import p087l.C1318u;
import p088l0.AbstractC1343b;
import p088l0.C1342a;
import p088l0.C1345d;
import p088l0.C1346e;
import p088l0.C1347f;
import p088l0.C1348g;
import p088l0.InterfaceC1344c;
import p091l3.C1372i;
import p093l5.C1386i;
import p096m0.InterfaceC1421a;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1446l;
import p104n0.C1493g;
import p104n0.C1494h;
import p104n0.EnumC1492f;
import p104n0.InterfaceC1488b;
import p107n3.C1504g;
import p107n3.InterfaceC1503f;
import p112o0.C1535c;
import p112o0.C1536d;
import p120p0.AbstractC1579l;
import p121p1.AbstractC1591h;
import p121p1.C1584a;
import p121p1.C1587d;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p124p5.InterfaceC1639i;
import p126q.C1668o;
import p142s0.InterfaceC1838a;
import p149t0.C1854a;
import p149t0.InterfaceC1855b;
import p151t2.AbstractC1862a1;
import p151t2.AbstractC1870c1;
import p151t2.AbstractC1945z0;
import p170w0.C2052b;
import p170w0.C2061k;
import p170w0.C2062l;
import p170w0.C2063m;
import p170w0.C2064n;
import p170w0.InterfaceC2057g;
import p170w0.InterfaceC2058h;
import p181y0.C2177a;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2217b;
import p187z.AbstractC2253n;
import p187z.AbstractC2279v1;
import p187z.C2251m0;
import p187z.C2278v0;
import p187z.C2283x;
import p188z0.AbstractC2297f;
import p188z0.AbstractC2300i;
import p188z0.C2294c;
import p188z0.C2301j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements InterfaceC0454s0, InterfaceC0460v0, InterfaceC0302e {

    /* renamed from: A0 */
    public static Class f566A0;

    /* renamed from: B0 */
    public static Method f567B0;

    /* renamed from: A */
    public final C1342a f568A;

    /* renamed from: B */
    public boolean f569B;

    /* renamed from: C */
    public final C0143i f570C;

    /* renamed from: D */
    public final C0139h f571D;

    /* renamed from: E */
    public final C0458u0 f572E;

    /* renamed from: F */
    public boolean f573F;

    /* renamed from: G */
    public AndroidViewsHandler f574G;

    /* renamed from: H */
    public DrawChildContainer f575H;

    /* renamed from: I */
    public C1584a f576I;

    /* renamed from: J */
    public boolean f577J;

    /* renamed from: K */
    public final C0428f0 f578K;

    /* renamed from: L */
    public final C0186s2 f579L;

    /* renamed from: M */
    public long f580M;

    /* renamed from: N */
    public final int[] f581N;

    /* renamed from: O */
    public final float[] f582O;

    /* renamed from: P */
    public final float[] f583P;

    /* renamed from: Q */
    public long f584Q;

    /* renamed from: R */
    public boolean f585R;

    /* renamed from: S */
    public long f586S;

    /* renamed from: T */
    public boolean f587T;

    /* renamed from: U */
    public final C2278v0 f588U;

    /* renamed from: V */
    public final C2283x f589V;

    /* renamed from: W */
    public InterfaceC2210c f590W;

    /* renamed from: a0 */
    public final ViewTreeObserverOnGlobalLayoutListenerC0151k f591a0;

    /* renamed from: b0 */
    public final ViewTreeObserverOnScrollChangedListenerC0155l f592b0;

    /* renamed from: c */
    public final InterfaceC1639i f593c;

    /* renamed from: c0 */
    public final ViewTreeObserverOnTouchModeChangeListenerC0159m f594c0;

    /* renamed from: d */
    public long f595d;

    /* renamed from: d0 */
    public final C0691d f596d0;

    /* renamed from: e */
    public final boolean f597e;

    /* renamed from: e0 */
    public final C1178c f598e0;

    /* renamed from: f */
    public final C0457u f599f;

    /* renamed from: f0 */
    public final AtomicReference f600f0;

    /* renamed from: g */
    public C1587d f601g;

    /* renamed from: g0 */
    public final C0186s2 f602g0;

    /* renamed from: h */
    public final EmptySemanticsElement f603h;

    /* renamed from: h0 */
    public final C0186s2 f604h0;

    /* renamed from: i */
    public final C1318u f605i;

    /* renamed from: i0 */
    public final C2278v0 f606i0;

    /* renamed from: j */
    public final ViewOnDragListenerC0161m1 f607j;

    /* renamed from: j0 */
    public int f608j0;

    /* renamed from: k */
    public final ViewOnDragListenerC0161m1 f609k;

    /* renamed from: k0 */
    public final C2278v0 f610k0;

    /* renamed from: l */
    public final C0178q2 f611l;

    /* renamed from: l0 */
    public final C1372i f612l0;

    /* renamed from: m */
    public final InterfaceC1174d f613m;

    /* renamed from: m0 */
    public final C0437k f614m0;

    /* renamed from: n */
    public final InterfaceC1174d f615n;

    /* renamed from: n0 */
    public final C0026b f616n0;

    /* renamed from: o */
    public final C0001a f617o;

    /* renamed from: o0 */
    public final C0186s2 f618o0;

    /* renamed from: p */
    public final C0453s f619p;

    /* renamed from: p0 */
    public MotionEvent f620p0;

    /* renamed from: q */
    public final AndroidComposeView f621q;

    /* renamed from: q0 */
    public long f622q0;

    /* renamed from: r */
    public final C0811k f623r;

    /* renamed from: r0 */
    public final C0170o2 f624r0;

    /* renamed from: s */
    public final AndroidComposeViewAccessibilityDelegateCompat f625s;

    /* renamed from: s0 */
    public final C0416h f626s0;

    /* renamed from: t */
    public final C1348g f627t;

    /* renamed from: t0 */
    public final RunnableC0187t f628t0;

    /* renamed from: u */
    public final ArrayList f629u;

    /* renamed from: u0 */
    public final RunnableC0064d f630u0;

    /* renamed from: v */
    public ArrayList f631v;

    /* renamed from: v0 */
    public boolean f632v0;

    /* renamed from: w */
    public boolean f633w;

    /* renamed from: w0 */
    public final C0183s f634w0;

    /* renamed from: x */
    public final C2052b f635x;

    /* renamed from: x0 */
    public final InterfaceC0116c1 f636x0;

    /* renamed from: y */
    public final C2063m f637y;

    /* renamed from: y0 */
    public boolean f638y0;

    /* renamed from: z */
    public InterfaceC2210c f639z;

    /* renamed from: z0 */
    public final C0186s2 f640z0;

    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.ui.platform.k] */
    /* JADX WARN: Type inference failed for: r8v20, types: [androidx.compose.ui.platform.l] */
    /* JADX WARN: Type inference failed for: r8v21, types: [androidx.compose.ui.platform.m] */
    public AndroidComposeView(Context context, InterfaceC1639i interfaceC1639i) {
        C0453s c0453s;
        C0416h c0416h;
        boolean z6;
        C0443n c0443n;
        C0434i0 c0434i0;
        super(context);
        this.f593c = interfaceC1639i;
        this.f595d = C1535c.f6904d;
        int i7 = 1;
        this.f597e = true;
        this.f599f = new C0457u();
        this.f601g = AbstractC1445k.m3505d(context);
        this.f603h = EmptySemanticsElement.f992a;
        this.f605i = new C1318u(new C0175q(this, 0));
        ViewOnDragListenerC0161m1 viewOnDragListenerC0161m1 = new ViewOnDragListenerC0161m1();
        this.f607j = viewOnDragListenerC0161m1;
        this.f609k = viewOnDragListenerC0161m1;
        this.f611l = new C0178q2();
        this.f613m = AbstractC0101a.m276a(new C0175q(this, i7));
        this.f615n = AbstractC0102a.m277a();
        this.f617o = new C0001a(27);
        C0453s c0453s2 = new C0453s(AbstractC0807g.f5083a.addAndGet(1), false);
        AbstractC0459v abstractC0459v = c0453s2.f2491q;
        C2301j c2301j = C2301j.f9372b;
        if (!AbstractC2326h.m5095a(abstractC0459v, c2301j)) {
            c0453s2.f2491q = c2301j;
            c0453s2.f2492r.f2406a.setValue(c2301j);
            c0453s2.m1574u();
        }
        InterfaceC1585b density = getDensity();
        boolean zM5095a = AbstractC2326h.m5095a(c0453s2.f2493s, density);
        C0434i0 c0434i02 = c0453s2.f2497w;
        if (!zM5095a) {
            c0453s2.f2493s = density;
            c0453s2.m1574u();
            C0453s c0453sM1566m = c0453s2.m1566m();
            if (c0453sM1566m != null) {
                c0453sM1566m.m1572s();
            }
            c0453s2.m1573t();
            AbstractC1173c abstractC1173c = c0434i02.f2400e;
            if ((abstractC1173c.f6081e & 16) != 0) {
                while (abstractC1173c != null) {
                    if ((abstractC1173c.f6080d & 16) != 0) {
                        for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
                            if (abstractC1173c2 instanceof C0419b) {
                                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c2).f2349o);
                                throw new ClassCastException();
                            }
                        }
                    }
                    if ((abstractC1173c.f6081e & 16) == 0) {
                        break;
                    } else {
                        abstractC1173c = abstractC1173c.f6083g;
                    }
                }
            }
        }
        InterfaceC1174d interfaceC1174dMo3058a = this.f603h.mo3058a(this.f615n).mo3058a((FocusOwnerImpl$modifier$1) ((C1318u) getFocusOwner()).f6441d).mo3058a(this.f613m).mo3058a(this.f607j.f822c);
        if (c0453s2.f2477c && c0453s2.f2472A != C1172b.f6078a) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if (c0453s2.f2474C) {
            throw new IllegalArgumentException("modifier is updated when deactivated");
        }
        c0453s2.f2472A = interfaceC1174dMo3058a;
        C0464x0 c0464x0 = c0434i02.f2399d;
        AbstractC0446o0 abstractC0446o0 = c0434i02.f2397b;
        C0453s c0453s3 = c0434i02.f2396a;
        AbstractC1173c abstractC1173c3 = c0434i02.f2400e;
        AbstractC1173c abstractC1173cM1498b = AbstractC0438k0.f2407a;
        if (abstractC1173c3 == abstractC1173cM1498b) {
            throw new IllegalStateException("padChain called on already padded chain");
        }
        abstractC1173c3.f6082f = abstractC1173cM1498b;
        abstractC1173cM1498b.f6083g = abstractC1173c3;
        C0416h c0416h2 = c0434i02.f2401f;
        int i8 = c0416h2 != null ? c0416h2.f2331e : 0;
        C0416h c0416h3 = c0434i02.f2402g;
        c0416h3 = c0416h3 == null ? new C0416h(new AbstractC0430g0[16]) : c0416h3;
        int i9 = c0416h3.f2331e;
        C0416h c0416h4 = new C0416h(new InterfaceC1174d[i9 < 16 ? 16 : i9]);
        c0416h4.m1427b(interfaceC1174dMo3058a);
        C0172p0 c0172p0 = null;
        while (c0416h4.m1434i()) {
            InterfaceC1174d interfaceC1174d = (InterfaceC1174d) c0416h4.m1435j(c0416h4.f2331e - 1);
            if (interfaceC1174d instanceof C1171a) {
                C1171a c1171a = (C1171a) interfaceC1174d;
                c0416h4.m1427b(c1171a.f6077b);
                c0416h4.m1427b(c1171a.f6076a);
            } else if (interfaceC1174d instanceof AbstractC0430g0) {
                c0416h3.m1427b(interfaceC1174d);
            } else {
                c0172p0 = c0172p0 == null ? new C0172p0(4, c0416h3) : c0172p0;
                interfaceC1174d.mo1488b(c0172p0);
                c0172p0 = c0172p0;
            }
        }
        if (c0416h3.f2331e == i8) {
            AbstractC1173c abstractC1173c4 = abstractC1173cM1498b.f6083g;
            int i10 = 0;
            while (abstractC1173c4 != null && i10 < i8) {
                if (c0416h2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                AbstractC0430g0 abstractC0430g0 = (AbstractC0430g0) c0416h2.f2329c[i10];
                AbstractC0430g0 abstractC0430g02 = (AbstractC0430g0) c0416h3.f2329c[i10];
                c0434i0 = c0434i02;
                int iM1510a = AbstractC0438k0.m1510a(abstractC0430g0, abstractC0430g02);
                if (iM1510a == 0) {
                    abstractC1173c4 = abstractC1173c4.f6082f;
                    break;
                }
                if (iM1510a == 1) {
                    C0434i0.m1500f(abstractC0430g0, abstractC0430g02, abstractC1173c4);
                }
                abstractC1173c4 = abstractC1173c4.f6083g;
                i10++;
                c0434i02 = c0434i0;
            }
            c0434i0 = c0434i02;
            AbstractC1173c abstractC1173c5 = abstractC1173c4;
            if (i10 >= i8) {
                c0453s = c0453s3;
                c0434i02 = c0434i0;
                c0416h = c0416h3;
                z6 = false;
            } else {
                if (c0416h2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                if (abstractC1173c5 == null) {
                    throw new IllegalStateException("structuralUpdate requires a non-null tail");
                }
                c0416h = c0416h3;
                boolean zM1577x = c0453s3.m1577x();
                int i11 = i10;
                c0453s = c0453s3;
                c0434i02 = c0434i0;
                c0434i02.m1502e(i11, c0416h2, c0416h, abstractC1173c5, zM1577x);
                z6 = true;
            }
        } else {
            c0453s = c0453s3;
            if (!c0453s.m1577x() && i8 == 0) {
                for (int i12 = 0; i12 < c0416h3.f2331e; i12++) {
                    abstractC1173cM1498b = C0434i0.m1498b((AbstractC0430g0) c0416h3.f2329c[i12], abstractC1173cM1498b);
                }
                int i13 = 0;
                for (AbstractC1173c abstractC1173c6 = c0434i02.f2399d.f6082f; abstractC1173c6 != null && abstractC1173c6 != AbstractC0438k0.f2407a; abstractC1173c6 = abstractC1173c6.f6082f) {
                    i13 |= abstractC1173c6.f6080d;
                    abstractC1173c6.f6081e = i13;
                }
                z6 = true;
                c0416h = c0416h3;
            } else if (c0416h3.f2331e != 0) {
                c0416h2 = c0416h2 == null ? new C0416h(new AbstractC0430g0[16]) : c0416h2;
                c0416h = c0416h3;
                c0434i02.m1502e(0, c0416h2, c0416h, abstractC1173cM1498b, c0453s.m1577x());
                z6 = true;
            } else {
                if (c0416h2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                AbstractC1173c abstractC1173c7 = abstractC1173cM1498b.f6083g;
                for (int i14 = 0; abstractC1173c7 != null && i14 < c0416h2.f2331e; i14++) {
                    abstractC1173c7 = C0434i0.m1499c(abstractC1173c7).f6083g;
                }
                C0453s c0453sM1566m2 = c0453s.m1566m();
                abstractC0446o0.f2448m = c0453sM1566m2 != null ? c0453sM1566m2.f2497w.f2397b : null;
                c0434i02.f2398c = abstractC0446o0;
                c0416h = c0416h3;
                z6 = false;
            }
        }
        c0434i02.f2401f = c0416h;
        if (c0416h2 != null) {
            c0416h2.m1431f();
        } else {
            c0416h2 = null;
        }
        c0434i02.f2402g = c0416h2;
        C0436j0 c0436j0 = AbstractC0438k0.f2407a;
        AbstractC1173c abstractC1173c8 = c0436j0.f6083g;
        abstractC1173c8 = abstractC1173c8 == null ? c0464x0 : abstractC1173c8;
        abstractC1173c8.f6082f = null;
        c0436j0.f6083g = null;
        c0436j0.f6081e = -1;
        c0436j0.f6085i = null;
        if (abstractC1173c8 == c0436j0) {
            throw new IllegalStateException("trimChain did not update the head");
        }
        c0434i02.f2400e = abstractC1173c8;
        if (z6) {
            for (AbstractC1173c abstractC1173c9 = c0464x0.f6082f; abstractC1173c9 != null; abstractC1173c9 = abstractC1173c9.f6082f) {
                C0419b c0419b = ((abstractC1173c9.f6080d & 2) == 0 || !(abstractC1173c9 instanceof C0419b)) ? null : (C0419b) abstractC1173c9;
                if (c0419b != null) {
                    AbstractC0446o0 abstractC0446o02 = abstractC1173c9.f6085i;
                    if (abstractC0446o02 != null) {
                        C0443n c0443n2 = (C0443n) abstractC0446o02;
                        C0419b c0419b2 = c0443n2.f2430F;
                        c0443n2.f2430F = c0419b;
                        c0443n = c0443n2;
                        if (c0419b2 != abstractC1173c9) {
                            InterfaceC0452r0 interfaceC0452r0 = c0443n2.f2445A;
                            c0443n = c0443n2;
                            if (interfaceC0452r0 != null) {
                                interfaceC0452r0.invalidate();
                                c0443n = c0443n2;
                            }
                        }
                    } else {
                        C0443n c0443n3 = new C0443n(c0453s, c0419b);
                        abstractC1173c9.f6085i = c0443n3;
                        c0443n = c0443n3;
                    }
                    abstractC0446o0.f2448m = c0443n;
                    c0443n.f2447l = abstractC0446o0;
                    abstractC0446o0 = c0443n;
                } else {
                    abstractC1173c9.f6085i = abstractC0446o0;
                }
            }
            C0453s c0453sM1566m3 = c0453s.m1566m();
            abstractC0446o0.f2448m = c0453sM1566m3 != null ? c0453sM1566m3.f2497w.f2397b : null;
            c0434i02.f2398c = abstractC0446o0;
        }
        c0453s2.f2498x.m1448e();
        if (c0434i02.m1501d(512) && c0453s2.f2479e == null) {
            c0453s2.m1555J(c0453s2);
        }
        this.f619p = c0453s2;
        this.f621q = this;
        this.f623r = new C0811k(getRoot());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.f625s = androidComposeViewAccessibilityDelegateCompat;
        this.f627t = new C1348g();
        this.f629u = new ArrayList();
        this.f635x = new C2052b();
        this.f637y = new C2063m(getRoot());
        this.f639z = C0171p.f864d;
        int i15 = Build.VERSION.SDK_INT;
        this.f568A = i15 >= 26 ? new C1342a(this, getAutofillTree()) : null;
        this.f570C = new C0143i(context);
        C0139h c0139h = new C0139h();
        Object systemService = context.getSystemService("accessibility");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        this.f571D = c0139h;
        this.f572E = new C0458u0(new C0175q(this, i));
        this.f578K = new C0428f0(getRoot());
        ViewConfiguration.get(context);
        this.f579L = new C0186s2();
        this.f580M = AbstractC1445k.m3507f(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f581N = new int[]{0, 0};
        float[] fArrM3740d = AbstractC1579l.m3740d();
        this.f582O = AbstractC1579l.m3740d();
        this.f583P = AbstractC1579l.m3740d();
        this.f584Q = -1L;
        this.f586S = C1535c.f6903c;
        this.f587T = true;
        this.f588U = AbstractC2253n.m4979u(null);
        C0183s c0183s = new C0183s(this, i7);
        C0241u c0241u = AbstractC2279v1.f9336a;
        this.f589V = new C2283x(c0183s);
        this.f591a0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.k
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Class cls = AndroidComposeView.f566A0;
                this.f811c.m291B();
            }
        };
        this.f592b0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.l
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.f566A0;
                this.f813a.m291B();
            }
        };
        this.f594c0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.m
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z7) {
                this.f818c.f614m0.f2406a.setValue(new C1854a(z7 ? 1 : 2));
            }
        };
        this.f596d0 = new C0691d(getView(), this);
        C1178c c1178c = new C1178c();
        new AtomicReference(null);
        this.f598e0 = c1178c;
        this.f600f0 = new AtomicReference(null);
        getTextInputService();
        this.f602g0 = new C0186s2();
        this.f604h0 = new C0186s2();
        C1107g c1107gM2969a = AbstractC1102b.m2969a(context);
        C2251m0 c2251m0 = C2251m0.f9240f;
        int i16 = AbstractC2217b.f9087b;
        this.f606i0 = new C2278v0(c1107gM2969a, c2251m0);
        this.f608j0 = i15 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        EnumC1594k enumC1594k = EnumC1594k.f7007c;
        if (layoutDirection != 0 && layoutDirection == 1) {
            enumC1594k = EnumC1594k.f7008d;
        }
        this.f610k0 = AbstractC2253n.m4979u(enumC1594k);
        this.f612l0 = new C1372i(11);
        this.f614m0 = new C0437k(isInTouchMode() ? 1 : 2);
        C0026b c0026b = new C0026b();
        new C0416h(new C0419b[16]);
        new C0416h(new AbstractC0000a[16]);
        new C0416h(new C0453s[16]);
        new C0416h(new AbstractC0000a[16]);
        this.f616n0 = c0026b;
        this.f618o0 = new C0186s2();
        this.f624r0 = new C0170o2(0);
        this.f626s0 = new C0416h(new InterfaceC2208a[16]);
        this.f628t0 = new RunnableC0187t(this);
        this.f630u0 = new RunnableC0064d(3, this);
        this.f634w0 = new C0183s(this, 0);
        this.f636x0 = i15 >= 29 ? new C0126e1() : new C0121d1(fArrM3740d);
        setWillNotDraw(false);
        setFocusable(true);
        if (i15 >= 26) {
            C0164n0.f824a.m566a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC1945z0.m4474p(this, androidComposeViewAccessibilityDelegateCompat);
        setOnDragListener(this.f607j);
        getRoot().m1557a(this);
        if (i15 >= 29) {
            C0156l0.f814a.m532a(this);
        }
        C0186s2 c0186s2 = new C0186s2();
        InterfaceC2057g.f8119a.getClass();
        this.f640z0 = c0186s2;
    }

    /* renamed from: f */
    public static void m285f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).m301s();
            } else if (childAt instanceof ViewGroup) {
                m285f((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: g */
    public static long m286g(int i7) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            return (0 << 32) | size;
        }
        if (mode == 0) {
            return (0 << 32) | Integer.MAX_VALUE;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j7 = size;
        return j7 | (j7 << 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0167o get_viewTreeOwners() {
        return (C0167o) this.f588U.getValue();
    }

    /* renamed from: h */
    public static View m287h(int i7, View view) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (AbstractC2326h.m5095a(declaredMethod.invoke(view, null), Integer.valueOf(i7))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View viewM287h = m287h(i7, viewGroup.getChildAt(i8));
                    if (viewM287h != null) {
                        return viewM287h;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public static void m288k(C0453s c0453s) {
        c0453s.m1573t();
        C0416h c0416hM1570q = c0453s.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                m288k((C0453s) objArr[i8]);
                i8++;
            } while (i8 < i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082 A[LOOP:0: B:22:0x004c->B:39:0x0082, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0085 A[EDGE_INSN: B:41:0x0085->B:40:0x0085 BREAK  A[LOOP:0: B:22:0x004c->B:39:0x0082], SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m289m(android.view.MotionEvent r6) {
        /*
            float r0 = r6.getX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 != 0) goto L85
            int r1 = r6.getPointerCount()
            r4 = r3
        L4c:
            if (r4 >= r1) goto L85
            float r0 = r6.getX(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            float r0 = r6.getY(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r0 < r5) goto L7d
            androidx.compose.ui.platform.r1 r0 = androidx.compose.p008ui.platform.C0181r1.f889a
            boolean r0 = r0.m619a(r6, r4)
            if (r0 != 0) goto L7d
            goto L7f
        L7d:
            r0 = r2
            goto L80
        L7f:
            r0 = r3
        L80:
            if (r0 != 0) goto L85
            int r4 = r4 + 1
            goto L4c
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeView.m289m(android.view.MotionEvent):boolean");
    }

    private void setFontFamilyResolver(InterfaceC1105e interfaceC1105e) {
        this.f606i0.setValue(interfaceC1105e);
    }

    private void setLayoutDirection(EnumC1594k enumC1594k) {
        this.f610k0.setValue(enumC1594k);
    }

    private final void set_viewTreeOwners(C0167o c0167o) {
        this.f588U.setValue(c0167o);
    }

    /* renamed from: A */
    public final void m290A(MotionEvent motionEvent, int i7, long j7, boolean z6) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i7 != 9 && i7 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i8 = 0; i8 < pointerCount; i8++) {
            pointerPropertiesArr[i8] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i9 = 0; i9 < pointerCount; i9++) {
            pointerCoordsArr[i9] = new MotionEvent.PointerCoords();
        }
        int i10 = 0;
        while (i10 < pointerCount) {
            int i11 = ((actionIndex < 0 || i10 < actionIndex) ? 0 : 1) + i10;
            motionEvent.getPointerProperties(i11, pointerPropertiesArr[i10]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i10];
            motionEvent.getPointerCoords(i11, pointerCoords);
            long jM298p = m298p(AbstractC1445k.m3508g(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C1535c.m3660b(jM298p);
            pointerCoords.y = C1535c.m3661c(jM298p);
            i10++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j7 : motionEvent.getDownTime(), j7, i7, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z6 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C2061k c2061kM4606a = this.f635x.m4606a(motionEventObtain, this);
        AbstractC2326h.m5096b(c2061kM4606a);
        this.f637y.m4613a(c2061kM4606a, this, true);
        motionEventObtain.recycle();
    }

    /* renamed from: B */
    public final void m291B() {
        int[] iArr = this.f581N;
        getLocationOnScreen(iArr);
        long j7 = this.f580M;
        int i7 = AbstractC1591h.f6996b;
        int i8 = (int) (j7 >> 32);
        int i9 = (int) (j7 & 4294967295L);
        boolean z6 = false;
        int i10 = iArr[0];
        if (i8 != i10 || i9 != iArr[1]) {
            this.f580M = AbstractC1445k.m3507f(i10, iArr[1]);
            if (i8 != Integer.MAX_VALUE && i9 != Integer.MAX_VALUE) {
                getRoot().f2498x.f2345n.m1615A();
                z6 = true;
            }
        }
        this.f578K.m1470a(z6);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C1342a c1342a;
        if (Build.VERSION.SDK_INT < 26 || (c1342a = this.f568A) == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            int iKeyAt = sparseArray.keyAt(i7);
            AutofillValue autofillValueM3290e = AbstractC1343b.m3290e(sparseArray.get(iKeyAt));
            C1346e c1346e = C1346e.f6524a;
            if (c1346e.m3317d(autofillValueM3290e)) {
                C1348g c1348g = c1342a.f6521b;
                c1346e.m3322i(autofillValueM3290e).toString();
                if (c1348g.f6526a.get(Integer.valueOf(iKeyAt)) != null) {
                    throw new ClassCastException();
                }
            } else {
                if (c1346e.m3315b(autofillValueM3290e)) {
                    throw new C1072u("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (c1346e.m3316c(autofillValueM3290e)) {
                    throw new C1072u("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (c1346e.m3318e(autofillValueM3290e)) {
                    throw new C1072u("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0302e
    /* renamed from: b */
    public final void mo292b(InterfaceC0332t interfaceC0332t) {
        setShowLayoutBounds(C0186s2.m624a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        this.f625s.m336p(this.f595d, false);
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        this.f625s.m336p(this.f595d, true);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchDraw(android.graphics.Canvas r6) {
        /*
            r5 = this;
            boolean r0 = r5.isAttachedToWindow()
            if (r0 != 0) goto Ld
            b1.s r0 = r5.getRoot()
            m288k(r0)
        Ld:
            r0 = 1
            r5.m299q(r0)
            java.lang.Object r1 = p065i0.AbstractC0992m.f5565b
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicReference r2 = p065i0.AbstractC0992m.f5572i     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L2b
            i0.b r2 = (p065i0.C0981b) r2     // Catch: java.lang.Throwable -> L2b
            b0.d r2 = r2.f5532h     // Catch: java.lang.Throwable -> L2b
            r3 = 0
            if (r2 == 0) goto L29
            boolean r2 = r2.m1425c()     // Catch: java.lang.Throwable -> L2b
            if (r2 != r0) goto L29
            r2 = r0
            goto L2d
        L29:
            r2 = r3
            goto L2d
        L2b:
            r6 = move-exception
            goto L91
        L2d:
            monitor-exit(r1)
            if (r2 == 0) goto L33
            p065i0.AbstractC0992m.m2764a()
        L33:
            r5.f633w = r0
            a0.a r0 = r5.f617o
            java.lang.Object r1 = r0.f9d
            p0.a r1 = (p120p0.C1568a) r1
            android.graphics.Canvas r2 = r1.f6952a
            r1.f6952a = r6
            b1.s r4 = r5.getRoot()
            r4.m1562i(r1)
            java.lang.Object r0 = r0.f9d
            p0.a r0 = (p120p0.C1568a) r0
            r0.f6952a = r2
            java.util.ArrayList r0 = r5.f629u
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6b
            java.util.ArrayList r0 = r5.f629u
            int r0 = r0.size()
            r1 = r3
        L5b:
            if (r1 >= r0) goto L6b
            java.util.ArrayList r2 = r5.f629u
            java.lang.Object r2 = r2.get(r1)
            b1.r0 r2 = (p011b1.InterfaceC0452r0) r2
            r2.mo351f()
            int r1 = r1 + 1
            goto L5b
        L6b:
            boolean r0 = androidx.compose.p008ui.platform.ViewLayer.f689v
            if (r0 == 0) goto L7d
            int r0 = r6.save()
            r1 = 0
            r6.clipRect(r1, r1, r1, r1)
            super.dispatchDraw(r6)
            r6.restoreToCount(r0)
        L7d:
            java.util.ArrayList r6 = r5.f629u
            r6.clear()
            r5.f633w = r3
            java.util.ArrayList r6 = r5.f631v
            if (r6 == 0) goto L90
            java.util.ArrayList r0 = r5.f629u
            r0.addAll(r6)
            r6.clear()
        L90:
            return
        L91:
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeView.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C2177a c2177a;
        int size;
        C0434i0 c0434i0;
        AbstractC1173c abstractC1173c;
        C0434i0 c0434i02;
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (m289m(motionEvent) || !isAttachedToWindow()) ? super.dispatchGenericMotionEvent(motionEvent) : (m294j(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        Context context = getContext();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            Method method = AbstractC1870c1.f7800a;
            AbstractC1862a1.m4213b(viewConfiguration);
        } else {
            AbstractC1870c1.m4235a(viewConfiguration, context);
        }
        Context context2 = getContext();
        if (i7 >= 26) {
            AbstractC1862a1.m4212a(viewConfiguration);
        } else {
            AbstractC1870c1.m4235a(viewConfiguration, context2);
        }
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        C1493g c1493gM3518q = AbstractC1445k.m3518q((C1493g) ((C1318u) getFocusOwner()).f6438a);
        if (c1493gM3518q != null) {
            AbstractC1173c abstractC1173c2 = c1493gM3518q.f6079c;
            if (!abstractC1173c2.f6090n) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1173c abstractC1173c3 = abstractC1173c2.f6082f;
            C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493gM3518q);
            loop0: while (true) {
                if (c0453sM1606o == null) {
                    abstractC1173c = null;
                    break;
                }
                if ((c0453sM1606o.f2497w.f2400e.f6081e & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    while (abstractC1173c3 != null) {
                        if ((abstractC1173c3.f6080d & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            abstractC1173c = abstractC1173c3;
                            while (abstractC1173c != null) {
                                if (abstractC1173c instanceof C2177a) {
                                    break loop0;
                                }
                                abstractC1173c = null;
                            }
                        }
                        abstractC1173c3 = abstractC1173c3.f6082f;
                    }
                }
                c0453sM1606o = c0453sM1606o.m1566m();
                abstractC1173c3 = (c0453sM1606o == null || (c0434i02 = c0453sM1606o.f2497w) == null) ? null : c0434i02.f2399d;
            }
            c2177a = (C2177a) abstractC1173c;
        } else {
            c2177a = null;
        }
        if (c2177a != null) {
            AbstractC1173c abstractC1173c4 = c2177a.f6079c;
            if (!abstractC1173c4.f6090n) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1173c abstractC1173c5 = abstractC1173c4.f6082f;
            C0453s c0453sM1606o2 = AbstractC0459v.m1606o(c2177a);
            ArrayList arrayList = null;
            while (c0453sM1606o2 != null) {
                if ((c0453sM1606o2.f2497w.f2400e.f6081e & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    while (abstractC1173c5 != null) {
                        if ((abstractC1173c5.f6080d & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            for (AbstractC1173c abstractC1173c6 = abstractC1173c5; abstractC1173c6 != null; abstractC1173c6 = null) {
                                if (abstractC1173c6 instanceof C2177a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC1173c6);
                                }
                            }
                        }
                        abstractC1173c5 = abstractC1173c5.f6082f;
                    }
                }
                c0453sM1606o2 = c0453sM1606o2.m1566m();
                abstractC1173c5 = (c0453sM1606o2 == null || (c0434i0 = c0453sM1606o2.f2497w) == null) ? null : c0434i0.f2399d;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i8 = size - 1;
                    ((C2177a) arrayList.get(size)).getClass();
                    if (i8 < 0) {
                        break;
                    }
                    size = i8;
                }
            }
            for (AbstractC1173c abstractC1173c7 = abstractC1173c4; abstractC1173c7 != null; abstractC1173c7 = null) {
                if (abstractC1173c7 instanceof C2177a) {
                }
            }
            while (abstractC1173c4 != null) {
                if (abstractC1173c4 instanceof C2177a) {
                }
                abstractC1173c4 = null;
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    C0171p c0171p = ((C2177a) arrayList.get(i9)).f8984o;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d4, code lost:
    
        if (((r12 & ((~r12) << 6)) & (-9187201950435737472L)) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d6, code lost:
    
        r2 = r6.m3901b(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00dc, code lost:
    
        if (r6.f7211e != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ed, code lost:
    
        if (((r6.f7207a[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f0, code lost:
    
        r2 = r6.f7209c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f4, code lost:
    
        if (r2 <= 8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0108, code lost:
    
        if (java.lang.Long.compare((r6.f7210d * 32) ^ Long.MIN_VALUE, (r2 * 25) ^ Long.MIN_VALUE) > 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010a, code lost:
    
        r6.m3903d(p126q.AbstractC1671r.m3929b(r6.f7209c));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0114, code lost:
    
        r6.m3903d(p126q.AbstractC1671r.m3929b(r6.f7209c));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x011d, code lost:
    
        r2 = r6.m3901b(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0121, code lost:
    
        r35 = r2;
        r6.f7210d++;
        r2 = r6.f7211e;
        r5 = r6.f7207a;
        r9 = r35 >> 3;
        r10 = r5[r9];
        r12 = (r35 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013d, code lost:
    
        if (((r10 >> r12) & 255) != 128) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x013f, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0142, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0144, code lost:
    
        r6.f7211e = r2 - r14;
        r5[r9] = (r10 & (~(255 << r12))) | (r7 << r12);
        r2 = r6.f7209c;
        r9 = ((r35 - 7) & r2) + (r2 & 7);
        r2 = r9 >> 3;
        r9 = (r9 & 7) << 3;
        r5[r2] = (r7 << r9) | (r5[r2] & (~(255 << r9)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f2, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01f4, code lost:
    
        r13 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x033f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x037d A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r41) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C1493g c1493gM3518q;
        C0434i0 c0434i0;
        if (isFocused() && (c1493gM3518q = AbstractC1445k.m3518q((C1493g) ((C1318u) getFocusOwner()).f6438a)) != null) {
            AbstractC1173c abstractC1173c = c1493gM3518q.f6079c;
            if (!abstractC1173c.f6090n) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1173c abstractC1173c2 = abstractC1173c.f6082f;
            C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493gM3518q);
            while (c0453sM1606o != null) {
                if ((c0453sM1606o.f2497w.f2400e.f6081e & 131072) != 0) {
                    while (abstractC1173c2 != null) {
                        if ((abstractC1173c2.f6080d & 131072) != 0) {
                            for (AbstractC1173c abstractC1173c3 = abstractC1173c2; abstractC1173c3 != null; abstractC1173c3 = null) {
                            }
                        }
                        abstractC1173c2 = abstractC1173c2.f6082f;
                    }
                }
                c0453sM1606o = c0453sM1606o.m1566m();
                abstractC1173c2 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f632v0) {
            RunnableC0064d runnableC0064d = this.f630u0;
            removeCallbacks(runnableC0064d);
            MotionEvent motionEvent2 = this.f620p0;
            AbstractC2326h.m5096b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f632v0 = false;
            } else {
                runnableC0064d.run();
            }
        }
        if (!m289m(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m297o(motionEvent))) {
            int iM294j = m294j(motionEvent);
            if ((iM294j & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iM294j & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return m287h(i7, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i7));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this.f574G == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this.f574G = androidViewsHandler;
            addView(androidViewsHandler);
        }
        AndroidViewsHandler androidViewsHandler2 = this.f574G;
        AbstractC2326h.m5096b(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1344c getAutofill() {
        return this.f568A;
    }

    @Override // p011b1.InterfaceC0454s0
    public C1348g getAutofillTree() {
        return this.f627t;
    }

    public final InterfaceC2210c getConfigurationChangeObserver() {
        return this.f639z;
    }

    public InterfaceC1639i getCoroutineContext() {
        return this.f593c;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1585b getDensity() {
        return this.f601g;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1421a getDragAndDropManager() {
        return this.f609k;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1488b getFocusOwner() {
        return this.f605i;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C1493g c1493gM3518q = AbstractC1445k.m3518q((C1493g) ((C1318u) getFocusOwner()).f6438a);
        C1386i c1386i = null;
        C1536d c1536dM3520s = c1493gM3518q != null ? AbstractC1445k.m3520s(c1493gM3518q) : null;
        if (c1536dM3520s != null) {
            rect.left = AbstractC0000a.m23k0(c1536dM3520s.f6908a);
            rect.top = AbstractC0000a.m23k0(c1536dM3520s.f6909b);
            rect.right = AbstractC0000a.m23k0(c1536dM3520s.f6910c);
            rect.bottom = AbstractC0000a.m23k0(c1536dM3520s.f6911d);
            c1386i = C1386i.f6605a;
        }
        if (c1386i == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1105e getFontFamilyResolver() {
        return (InterfaceC1105e) this.f606i0.getValue();
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1104d getFontLoader() {
        return this.f604h0;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1838a getHapticFeedBack() {
        return this.f612l0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f578K.f2376b.m581M();
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC1855b getInputModeManager() {
        return this.f614m0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f584Q;
    }

    @Override // android.view.View, android.view.ViewParent, p011b1.InterfaceC0454s0
    public EnumC1594k getLayoutDirection() {
        return (EnumC1594k) this.f610k0.getValue();
    }

    public long getMeasureIteration() {
        C0428f0 c0428f0 = this.f578K;
        if (c0428f0.f2377c) {
            return c0428f0.f2380f;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass");
    }

    public C0026b getModifierLocalManager() {
        return this.f616n0;
    }

    @Override // p011b1.InterfaceC0454s0
    public AbstractC2297f getPlacementScope() {
        int i7 = AbstractC2300i.f9371b;
        return new C2294c(1, this);
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC2058h getPointerIconService() {
        return this.f640z0;
    }

    @Override // p011b1.InterfaceC0454s0
    public C0453s getRoot() {
        return this.f619p;
    }

    public InterfaceC0460v0 getRootForTest() {
        return this.f621q;
    }

    public C0811k getSemanticsOwner() {
        return this.f623r;
    }

    @Override // p011b1.InterfaceC0454s0
    public C0457u getSharedDrawScope() {
        return this.f599f;
    }

    @Override // p011b1.InterfaceC0454s0
    public boolean getShowLayoutBounds() {
        return this.f573F;
    }

    @Override // p011b1.InterfaceC0454s0
    public C0458u0 getSnapshotObserver() {
        return this.f572E;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC0117c2 getSoftwareKeyboardController() {
        return this.f602g0;
    }

    @Override // p011b1.InterfaceC0454s0
    public C1178c getTextInputService() {
        return this.f598e0;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC0122d2 getTextToolbar() {
        return this.f618o0;
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC0146i2 getViewConfiguration() {
        return this.f579L;
    }

    public final C0167o getViewTreeOwners() {
        return (C0167o) this.f589V.getValue();
    }

    @Override // p011b1.InterfaceC0454s0
    public InterfaceC0174p2 getWindowInfo() {
        return this.f611l;
    }

    /* renamed from: i */
    public final void m293i(C0453s c0453s, boolean z6) {
        this.f578K.m1473d(c0453s, z6);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m294j(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AndroidComposeView.m294j(android.view.MotionEvent):int");
    }

    /* renamed from: l */
    public final void m295l(C0453s c0453s) {
        int i7 = 0;
        this.f578K.m1483o(c0453s, false);
        C0416h c0416hM1570q = c0453s.m1570q();
        int i8 = c0416hM1570q.f2331e;
        if (i8 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            do {
                m295l((C0453s) objArr[i7]);
                i7++;
            } while (i7 < i8);
        }
    }

    /* renamed from: n */
    public final boolean m296n(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y6 = motionEvent.getY();
        return 0.0f <= x5 && x5 <= ((float) getWidth()) && 0.0f <= y6 && y6 <= ((float) getHeight());
    }

    /* renamed from: o */
    public final boolean m297o(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f620p0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Collection] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC0322o lifecycle;
        InterfaceC0332t interfaceC0332t;
        C1342a c1342a;
        super.onAttachedToWindow();
        m295l(getRoot());
        m288k(getRoot());
        C0996q c0996q = getSnapshotObserver().f2510a;
        C0104a c0104a = c0996q.f5592d;
        C0241u c0241u = AbstractC0992m.f5564a;
        AbstractC0992m.m2769f(C0991l.f5562e);
        synchronized (AbstractC0992m.f5565b) {
            AbstractC0992m.f5570g = AbstractC1446l.m3536j0(AbstractC0992m.f5570g, c0104a);
        }
        c0996q.f5595g = new C0727d(2, c0104a);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26 && (c1342a = this.f568A) != null) {
            C1347f.f6525a.m3323a(c1342a);
        }
        int i8 = 0;
        C0738c c0738c = new C0738c(new C0880e(i8, new C0881f(AbstractC0884i.m2563k0(this, C0333t0.f1787d), C0333t0.f1788e)));
        InterfaceC0332t interfaceC0332t2 = (InterfaceC0332t) (!c0738c.hasNext() ? null : c0738c.next());
        C0738c c0738c2 = new C0738c(new C0880e(i8, new C0881f(AbstractC0884i.m2563k0(this, C1504g.f6828d), C1504g.f6829e)));
        InterfaceC1503f interfaceC1503f = (InterfaceC1503f) (!c0738c2.hasNext() ? null : c0738c2.next());
        C0167o viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC0332t2 != null && interfaceC1503f != null && (interfaceC0332t2 != (interfaceC0332t = viewTreeOwners.f831a) || interfaceC1503f != interfaceC0332t))) {
            if (interfaceC0332t2 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (interfaceC1503f == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f831a.getLifecycle()) != null) {
                lifecycle.mo1039b(this);
            }
            interfaceC0332t2.getLifecycle().mo1038a(this);
            C0167o c0167o = new C0167o(interfaceC0332t2, interfaceC1503f);
            set_viewTreeOwners(c0167o);
            InterfaceC2210c interfaceC2210c = this.f590W;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(c0167o);
            }
            this.f590W = null;
        }
        this.f614m0.f2406a.setValue(new C1854a(isInTouchMode() ? 1 : 2));
        C0167o viewTreeOwners2 = getViewTreeOwners();
        AbstractC2326h.m5096b(viewTreeOwners2);
        viewTreeOwners2.f831a.getLifecycle().mo1038a(this);
        C0167o viewTreeOwners3 = getViewTreeOwners();
        AbstractC2326h.m5096b(viewTreeOwners3);
        viewTreeOwners3.f831a.getLifecycle().mo1038a(this.f625s);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f591a0);
        getViewTreeObserver().addOnScrollChangedListener(this.f592b0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f594c0);
        if (i7 >= 31) {
            C0160m0.f819a.m563b(this, new ViewTranslationCallbackC0163n());
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f600f0.get() != null) {
            throw new ClassCastException();
        }
        this.f596d0.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f601g = AbstractC1445k.m3505d(getContext());
        int i7 = Build.VERSION.SDK_INT;
        if ((i7 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f608j0) {
            this.f608j0 = i7 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(AbstractC1102b.m2969a(getContext()));
        }
        this.f639z.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f600f0.get() != null) {
            throw new ClassCastException();
        }
        this.f596d0.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f625s;
        androidComposeViewAccessibilityDelegateCompat.getClass();
        C0125e0.f757a.m385b(androidComposeViewAccessibilityDelegateCompat, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1342a c1342a;
        AbstractC0322o lifecycle;
        AbstractC0322o lifecycle2;
        super.onDetachedFromWindow();
        C0996q c0996q = getSnapshotObserver().f2510a;
        C0727d c0727d = c0996q.f5595g;
        if (c0727d != null) {
            c0727d.m2287a();
        }
        synchronized (c0996q.f5594f) {
            C0416h c0416h = c0996q.f5594f;
            int i7 = c0416h.f2331e;
            if (i7 > 0) {
                Object[] objArr = c0416h.f2329c;
                int i8 = 0;
                do {
                    C0995p c0995p = (C0995p) objArr[i8];
                    ((C1668o) c0995p.f5581e.f9d).m3910a();
                    c0995p.f5582f.m3910a();
                    ((C1668o) c0995p.f5587k.f9d).m3910a();
                    c0995p.f5588l.clear();
                    i8++;
                } while (i8 < i7);
            }
        }
        C0167o viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycle2 = viewTreeOwners.f831a.getLifecycle()) != null) {
            lifecycle2.mo1039b(this);
        }
        C0167o viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycle = viewTreeOwners2.f831a.getLifecycle()) != null) {
            lifecycle.mo1039b(this.f625s);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && (c1342a = this.f568A) != null) {
            C1347f.f6525a.m3324b(c1342a);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f591a0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f592b0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f594c0);
        if (i9 >= 31) {
            C0160m0.f819a.m562a(this);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z6, int i7, Rect rect) {
        super.onFocusChanged(z6, i7, rect);
        C1494h c1494h = (C1494h) ((C1318u) getFocusOwner()).f6440c;
        c1494h.f6813b.m1427b(new C0179r(z6, this));
        boolean z7 = c1494h.f6814c;
        EnumC1492f enumC1492f = EnumC1492f.f6805c;
        EnumC1492f enumC1492f2 = EnumC1492f.f6807e;
        if (z7) {
            if (!z6) {
                AbstractC1445k.m3516o((C1493g) ((C1318u) getFocusOwner()).f6438a, true, true);
                return;
            }
            C1493g c1493g = (C1493g) ((C1318u) getFocusOwner()).f6438a;
            if (c1493g.m3587m() == enumC1492f2) {
                c1493g.m3590p(enumC1492f);
                return;
            }
            return;
        }
        try {
            c1494h.f6814c = true;
            if (z6) {
                C1493g c1493g2 = (C1493g) ((C1318u) getFocusOwner()).f6438a;
                if (c1493g2.m3587m() == enumC1492f2) {
                    c1493g2.m3590p(enumC1492f);
                }
            } else {
                AbstractC1445k.m3516o((C1493g) ((C1318u) getFocusOwner()).f6438a, true, true);
            }
            C1494h.m3592b(c1494h);
        } catch (Throwable th) {
            C1494h.m3592b(c1494h);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        this.f578K.m1475g(this.f634w0);
        this.f576I = null;
        m291B();
        if (this.f574G != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i9 - i7, i10 - i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        C0428f0 c0428f0 = this.f578K;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m295l(getRoot());
            }
            long jM286g = m286g(i7);
            long jM286g2 = m286g(i8);
            long jM3502a = AbstractC1445k.m3502a((int) (jM286g >>> 32), (int) (jM286g & 4294967295L), (int) (jM286g2 >>> 32), (int) (4294967295L & jM286g2));
            C1584a c1584a = this.f576I;
            if (c1584a == null) {
                this.f576I = new C1584a(jM3502a);
                this.f577J = false;
            } else {
                if (!(c1584a.f6985a == jM3502a)) {
                    this.f577J = true;
                }
            }
            c0428f0.m1484p(jM3502a);
            c0428f0.m1476h();
            setMeasuredDimension(getRoot().f2498x.f2345n.f9362c, getRoot().f2498x.f2345n.f9363d);
            if (this.f574G != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f2498x.f2345n.f9362c, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f2498x.f2345n.f9363d, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i7) {
        C1342a c1342a;
        if (Build.VERSION.SDK_INT < 26 || viewStructure == null || (c1342a = this.f568A) == null) {
            return;
        }
        C1348g c1348g = c1342a.f6521b;
        int size = c1348g.f6526a.size();
        C1345d c1345d = C1345d.f6523a;
        int iM3310a = c1345d.m3310a(viewStructure, size);
        for (Map.Entry entry : c1348g.f6526a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureM3311b = c1345d.m3311b(viewStructure, iM3310a);
            if (viewStructureM3311b != null) {
                C1346e c1346e = C1346e.f6524a;
                AutofillId autofillIdM3314a = c1346e.m3314a(viewStructure);
                AbstractC2326h.m5096b(autofillIdM3314a);
                c1346e.m3320g(viewStructureM3311b, autofillIdM3314a, iIntValue);
                c1345d.m3313d(viewStructureM3311b, iIntValue, c1342a.f6520a.getContext().getPackageName(), null, null);
                c1346e.m3321h(viewStructureM3311b, 1);
                throw null;
            }
            iM3310a++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        if (this.f597e) {
            EnumC1594k enumC1594k = EnumC1594k.f7007c;
            if (i7 != 0 && i7 == 1) {
                enumC1594k = EnumC1594k.f7008d;
            }
            setLayoutDirection(enumC1594k);
            ((C1318u) getFocusOwner()).f6442e = enumC1594k;
        }
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f625s;
        androidComposeViewAccessibilityDelegateCompat.getClass();
        C0125e0.f757a.m386c(androidComposeViewAccessibilityDelegateCompat, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z6) {
        boolean zM624a;
        this.f611l.f882a.setValue(Boolean.valueOf(z6));
        this.f638y0 = true;
        super.onWindowFocusChanged(z6);
        if (!z6 || getShowLayoutBounds() == (zM624a = C0186s2.m624a())) {
            return;
        }
        setShowLayoutBounds(zM624a);
        m288k(getRoot());
    }

    /* renamed from: p */
    public final long m298p(long j7) {
        m305w();
        long jM3742f = AbstractC1579l.m3742f(this.f582O, j7);
        return AbstractC1445k.m3508g(C1535c.m3660b(this.f586S) + C1535c.m3660b(jM3742f), C1535c.m3661c(this.f586S) + C1535c.m3661c(jM3742f));
    }

    /* renamed from: q */
    public final void m299q(boolean z6) {
        C0183s c0183s;
        C0428f0 c0428f0 = this.f578K;
        if (c0428f0.f2376b.m581M() || ((C0416h) c0428f0.f2378d.f862d).m1434i()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z6) {
                try {
                    c0183s = this.f634w0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                c0183s = null;
            }
            if (c0428f0.m1475g(c0183s)) {
                requestLayout();
            }
            c0428f0.m1470a(false);
            Trace.endSection();
        }
    }

    /* renamed from: r */
    public final void m300r(InterfaceC0452r0 interfaceC0452r0, boolean z6) {
        ArrayList arrayList = this.f629u;
        if (!z6) {
            if (this.f633w) {
                return;
            }
            arrayList.remove(interfaceC0452r0);
            ArrayList arrayList2 = this.f631v;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC0452r0);
                return;
            }
            return;
        }
        if (!this.f633w) {
            arrayList.add(interfaceC0452r0);
            return;
        }
        ArrayList arrayList3 = this.f631v;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f631v = arrayList3;
        }
        arrayList3.add(interfaceC0452r0);
    }

    /* renamed from: s */
    public final void m301s() {
        if (this.f569B) {
            C0996q c0996q = getSnapshotObserver().f2510a;
            synchronized (c0996q.f5594f) {
                try {
                    C0416h c0416h = c0996q.f5594f;
                    int i7 = c0416h.f2331e;
                    int i8 = 0;
                    for (int i9 = 0; i9 < i7; i9++) {
                        C0995p c0995p = (C0995p) c0416h.f2329c[i9];
                        c0995p.m2791f();
                        if (!(c0995p.f5582f.f7222e != 0)) {
                            i8++;
                        } else if (i8 > 0) {
                            Object[] objArr = c0416h.f2329c;
                            objArr[i9 - i8] = objArr[i9];
                        }
                    }
                    int i10 = i7 - i8;
                    AbstractC1444j.m3476b0(c0416h.f2329c, i10, i7);
                    c0416h.f2331e = i10;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f569B = false;
        }
        AndroidViewsHandler androidViewsHandler = this.f574G;
        if (androidViewsHandler != null) {
            m285f(androidViewsHandler);
        }
        while (this.f626s0.m1434i()) {
            int i11 = this.f626s0.f2331e;
            for (int i12 = 0; i12 < i11; i12++) {
                Object[] objArr2 = this.f626s0.f2329c;
                InterfaceC2208a interfaceC2208a = (InterfaceC2208a) objArr2[i12];
                objArr2[i12] = null;
                if (interfaceC2208a != null) {
                    interfaceC2208a.invoke();
                }
            }
            this.f626s0.m1436k(0, i11);
        }
    }

    public final void setConfigurationChangeObserver(InterfaceC2210c interfaceC2210c) {
        this.f639z = interfaceC2210c;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j7) {
        this.f584Q = j7;
    }

    public final void setOnViewTreeOwnersAvailable(InterfaceC2210c interfaceC2210c) {
        C0167o viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            interfaceC2210c.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f590W = interfaceC2210c;
    }

    @Override // p011b1.InterfaceC0454s0
    public void setShowLayoutBounds(boolean z6) {
        this.f573F = z6;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public final void m302t(C0453s c0453s) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f625s;
        androidComposeViewAccessibilityDelegateCompat.f676x = true;
        if (androidComposeViewAccessibilityDelegateCompat.m314B() || androidComposeViewAccessibilityDelegateCompat.f677y != null) {
            androidComposeViewAccessibilityDelegateCompat.m317E(c0453s);
        }
    }

    /* renamed from: u */
    public final void m303u(C0453s c0453s, boolean z6, boolean z7) {
        C0428f0 c0428f0 = this.f578K;
        if (z6) {
            if (c0428f0.m1481m(c0453s, z7)) {
                m306x(c0453s);
            }
        } else if (c0428f0.m1483o(c0453s, z7)) {
            m306x(c0453s);
        }
    }

    /* renamed from: v */
    public final void m304v() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f625s;
        androidComposeViewAccessibilityDelegateCompat.f676x = true;
        if ((androidComposeViewAccessibilityDelegateCompat.m314B() || androidComposeViewAccessibilityDelegateCompat.f677y != null) && !androidComposeViewAccessibilityDelegateCompat.f653L) {
            androidComposeViewAccessibilityDelegateCompat.f653L = true;
            androidComposeViewAccessibilityDelegateCompat.f665m.post(androidComposeViewAccessibilityDelegateCompat.f654M);
        }
    }

    /* renamed from: w */
    public final void m305w() {
        if (this.f585R) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f584Q) {
            this.f584Q = jCurrentAnimationTimeMillis;
            InterfaceC0116c1 interfaceC0116c1 = this.f636x0;
            float[] fArr = this.f582O;
            interfaceC0116c1.mo379a(this, fArr);
            AbstractC0148j0.m456e(fArr, this.f583P);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f581N;
            view.getLocationOnScreen(iArr);
            float f7 = iArr[0];
            float f8 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f586S = AbstractC1445k.m3508g(f7 - iArr[0], f8 - iArr[1]);
        }
    }

    /* renamed from: x */
    public final void m306x(C0453s c0453s) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c0453s != null) {
            while (c0453s != null && c0453s.f2498x.f2345n.f2545m == 1) {
                if (!this.f577J) {
                    C0453s c0453sM1566m = c0453s.m1566m();
                    if (c0453sM1566m == null) {
                        break;
                    }
                    long j7 = c0453sM1566m.f2497w.f2397b.f9365f;
                    if (C1584a.m3748b(j7) == C1584a.m3750d(j7) && C1584a.m3747a(j7) == C1584a.m3749c(j7)) {
                        break;
                    }
                }
                c0453s = c0453s.m1566m();
            }
            if (c0453s == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: y */
    public final long m307y(long j7) {
        m305w();
        return AbstractC1579l.m3742f(this.f583P, AbstractC1445k.m3508g(C1535c.m3660b(j7) - C1535c.m3660b(this.f586S), C1535c.m3661c(j7) - C1535c.m3661c(this.f586S)));
    }

    /* renamed from: z */
    public final int m308z(MotionEvent motionEvent) {
        Object obj;
        if (this.f638y0) {
            this.f638y0 = false;
            int metaState = motionEvent.getMetaState();
            this.f611l.getClass();
            C0178q2.f881b.setValue(new C2064n(metaState));
        }
        C2052b c2052b = this.f635x;
        C2061k c2061kM4606a = c2052b.m4606a(motionEvent, this);
        C2063m c2063m = this.f637y;
        if (c2061kM4606a == null) {
            c2063m.m4614b();
            return 0;
        }
        List list = (List) c2061kM4606a.f8136a;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i7 = size - 1;
                obj = list.get(size);
                if (((C2062l) obj).f8142e) {
                    break;
                }
                if (i7 < 0) {
                    break;
                }
                size = i7;
            }
            obj = null;
        } else {
            obj = null;
        }
        C2062l c2062l = (C2062l) obj;
        if (c2062l != null) {
            this.f595d = c2062l.f8141d;
        }
        int iM4613a = c2063m.m4613a(c2061kM4606a, this, m296n(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iM4613a & 1) != 0) {
            return iM4613a;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c2052b.f8105c.delete(pointerId);
        c2052b.f8104b.delete(pointerId);
        return iM4613a;
    }

    @Override // p011b1.InterfaceC0454s0
    public C0139h getAccessibilityManager() {
        return this.f571D;
    }

    @Override // p011b1.InterfaceC0454s0
    public C0143i getClipboardManager() {
        return this.f570C;
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
