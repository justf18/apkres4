package androidx.compose.p008ui.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p001a0.C0001a;
import p011b1.InterfaceC0452r0;
import p091l3.C1372i;
import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p112o0.C1534b;
import p112o0.C1535c;
import p120p0.AbstractC1579l;
import p120p0.AbstractC1583p;
import p120p0.C1568a;
import p120p0.C1581n;
import p120p0.InterfaceC1571d;
import p120p0.InterfaceC1578k;
import p121p1.AbstractC1591h;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ViewLayer extends View implements InterfaceC0452r0 {

    /* renamed from: r */
    public static final C0150j2 f685r = new C0150j2();

    /* renamed from: s */
    public static Method f686s;

    /* renamed from: t */
    public static Field f687t;

    /* renamed from: u */
    public static boolean f688u;

    /* renamed from: v */
    public static boolean f689v;

    /* renamed from: c */
    public final AndroidComposeView f690c;

    /* renamed from: d */
    public final DrawChildContainer f691d;

    /* renamed from: e */
    public InterfaceC2210c f692e;

    /* renamed from: f */
    public InterfaceC2208a f693f;

    /* renamed from: g */
    public final C0185s1 f694g;

    /* renamed from: h */
    public boolean f695h;

    /* renamed from: i */
    public Rect f696i;

    /* renamed from: j */
    public boolean f697j;

    /* renamed from: k */
    public boolean f698k;

    /* renamed from: l */
    public final C0001a f699l;

    /* renamed from: m */
    public final C0173p1 f700m;

    /* renamed from: n */
    public long f701n;

    /* renamed from: o */
    public boolean f702o;

    /* renamed from: p */
    public final long f703p;

    /* renamed from: q */
    public int f704q;

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, C0172p0 c0172p0, C0140h0 c0140h0) {
        super(androidComposeView.getContext());
        this.f690c = androidComposeView;
        this.f691d = drawChildContainer;
        this.f692e = c0172p0;
        this.f693f = c0140h0;
        this.f694g = new C0185s1(androidComposeView.getDensity());
        this.f699l = new C0001a(27);
        this.f700m = new C0173p1(C0136g1.f780f);
        this.f701n = AbstractC1583p.f6980a;
        this.f702o = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.f703p = View.generateViewId();
    }

    private final InterfaceC1578k getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        C0185s1 c0185s1 = this.f694g;
        if (!c0185s1.f902i) {
            return null;
        }
        c0185s1.m623d();
        return c0185s1.f900g;
    }

    private final void setInvalidated(boolean z6) {
        if (z6 != this.f697j) {
            this.f697j = z6;
            this.f690c.m300r(this, z6);
        }
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: a */
    public final long mo346a(long j7, boolean z6) {
        C0173p1 c0173p1 = this.f700m;
        if (!z6) {
            return AbstractC1579l.m3742f(c0173p1.m616b(this), j7);
        }
        float[] fArrM615a = c0173p1.m615a(this);
        return fArrM615a != null ? AbstractC1579l.m3742f(fArrM615a, j7) : C1535c.f6903c;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: b */
    public final void mo347b(long j7) {
        int i7 = (int) (j7 >> 32);
        int i8 = (int) (j7 & 4294967295L);
        if (i7 == getWidth() && i8 == getHeight()) {
            return;
        }
        long j8 = this.f701n;
        int i9 = AbstractC1583p.f6981b;
        float f7 = i7;
        setPivotX(Float.intBitsToFloat((int) (j8 >> 32)) * f7);
        float f8 = i8;
        setPivotY(Float.intBitsToFloat((int) (4294967295L & this.f701n)) * f8);
        long jM3509h = AbstractC1445k.m3509h(f7, f8);
        C0185s1 c0185s1 = this.f694g;
        long j9 = c0185s1.f897d;
        int i10 = AbstractC1538f.f6922c;
        if (j9 != jM3509h) {
            c0185s1.f897d = jM3509h;
            c0185s1.f901h = true;
        }
        setOutlineProvider(c0185s1.m621b() != null ? f685r : null);
        layout(getLeft(), getTop(), getLeft() + i7, getTop() + i8);
        m354i();
        this.f700m.m617c();
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: c */
    public final void mo348c(C1581n c1581n, EnumC1594k enumC1594k, InterfaceC1585b interfaceC1585b) {
        InterfaceC2208a interfaceC2208a;
        int i7 = c1581n.f6973c | this.f704q;
        if ((i7 & 4096) != 0) {
            long j7 = c1581n.f6977g;
            this.f701n = j7;
            int i8 = AbstractC1583p.f6981b;
            setPivotX(Float.intBitsToFloat((int) (j7 >> 32)) * getWidth());
            setPivotY(Float.intBitsToFloat((int) (this.f701n & 4294967295L)) * getHeight());
        }
        if ((i7 & 1) != 0) {
            setScaleX(1.0f);
        }
        if ((i7 & 2) != 0) {
            setScaleY(1.0f);
        }
        if ((i7 & 4) != 0) {
            setAlpha(1.0f);
        }
        if ((i7 & 8) != 0) {
            setTranslationX(0.0f);
        }
        if ((i7 & 16) != 0) {
            setTranslationY(0.0f);
        }
        if ((i7 & 32) != 0) {
            setElevation(0.0f);
        }
        if ((i7 & 1024) != 0) {
            setRotation(0.0f);
        }
        if ((i7 & 256) != 0) {
            setRotationX(0.0f);
        }
        if ((i7 & 512) != 0) {
            setRotationY(0.0f);
        }
        if ((i7 & 2048) != 0) {
            setCameraDistancePx(c1581n.f6976f);
        }
        boolean z6 = getManualClipPath() != null;
        if ((i7 & 24576) != 0) {
            this.f695h = false;
            m354i();
            setClipToOutline(false);
        }
        C1372i c1372i = c1581n.f6978h;
        C0185s1 c0185s1 = this.f694g;
        boolean zM622c = c0185s1.m622c(c1372i, false, enumC1594k, interfaceC1585b);
        if (c0185s1.f901h) {
            setOutlineProvider(c0185s1.m621b() != null ? f685r : null);
        }
        boolean z7 = getManualClipPath() != null;
        if (z6 != z7 || (z7 && zM622c)) {
            invalidate();
        }
        if (!this.f698k && getElevation() > 0.0f && (interfaceC2208a = this.f693f) != null) {
            interfaceC2208a.invoke();
        }
        if ((i7 & 7963) != 0) {
            this.f700m.m617c();
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int i10 = i7 & 64;
            C0162m2 c0162m2 = C0162m2.f823a;
            if (i10 != 0) {
                c0162m2.m564a(this, AbstractC1579l.m3746j(c1581n.f6974d));
            }
            if ((i7 & 128) != 0) {
                c0162m2.m565b(this, AbstractC1579l.m3746j(c1581n.f6975e));
            }
        }
        if (i9 >= 31 && (131072 & i7) != 0) {
            C0166n2.f830a.m567a(this, null);
        }
        if ((32768 & i7) != 0) {
            setLayerType(0, null);
            this.f702o = true;
        }
        this.f704q = c1581n.f6973c;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: d */
    public final void mo349d(C0172p0 c0172p0, C0140h0 c0140h0) {
        this.f691d.addView(this);
        this.f695h = false;
        this.f698k = false;
        this.f701n = AbstractC1583p.f6980a;
        this.f692e = c0172p0;
        this.f693f = c0140h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[SYNTHETIC] */
    @Override // p011b1.InterfaceC0452r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void destroy() {
        /*
            r8 = this;
            r0 = 0
            r8.setInvalidated(r0)
            r1 = 1
            androidx.compose.ui.platform.AndroidComposeView r2 = r8.f690c
            r2.f569B = r1
            r1 = 0
            r8.f692e = r1
            r8.f693f = r1
            androidx.compose.ui.platform.o2 r1 = r2.f624r0
        L10:
            java.lang.Object r2 = r1.f863e
            java.lang.ref.ReferenceQueue r2 = (java.lang.ref.ReferenceQueue) r2
            java.lang.Object r3 = r1.f862d
            b0.h r3 = (p010b0.C0416h) r3
            java.lang.ref.Reference r2 = r2.poll()
            if (r2 == 0) goto L38
            int r4 = r3.f2331e
            if (r4 <= 0) goto L32
            java.lang.Object[] r5 = r3.f2329c
            r6 = r0
        L25:
            r7 = r5[r6]
            boolean r7 = p193z5.AbstractC2326h.m5095a(r2, r7)
            if (r7 == 0) goto L2e
            goto L33
        L2e:
            int r6 = r6 + 1
            if (r6 < r4) goto L25
        L32:
            r6 = -1
        L33:
            if (r6 < 0) goto L38
            r3.m1435j(r6)
        L38:
            if (r2 != 0) goto L10
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            java.lang.Object r1 = r1.f863e
            java.lang.ref.ReferenceQueue r1 = (java.lang.ref.ReferenceQueue) r1
            r0.<init>(r8, r1)
            r3.m1427b(r0)
            androidx.compose.ui.platform.DrawChildContainer r0 = r8.f691d
            r0.removeViewInLayout(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.ViewLayer.destroy():void");
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z6;
        C0001a c0001a = this.f699l;
        C1568a c1568a = (C1568a) c0001a.f9d;
        Canvas canvas2 = c1568a.f6952a;
        c1568a.f6952a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z6 = false;
        } else {
            c1568a.mo3719d();
            this.f694g.m620a(c1568a);
            z6 = true;
        }
        InterfaceC2210c interfaceC2210c = this.f692e;
        if (interfaceC2210c != null) {
            interfaceC2210c.invoke(c1568a);
        }
        if (z6) {
            c1568a.mo3718c();
        }
        ((C1568a) c0001a.f9d).f6952a = canvas2;
        setInvalidated(false);
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: e */
    public final void mo350e(long j7) {
        int i7 = AbstractC1591h.f6996b;
        int i8 = (int) (j7 >> 32);
        int left = getLeft();
        C0173p1 c0173p1 = this.f700m;
        if (i8 != left) {
            offsetLeftAndRight(i8 - getLeft());
            c0173p1.m617c();
        }
        int i9 = (int) (j7 & 4294967295L);
        if (i9 != getTop()) {
            offsetTopAndBottom(i9 - getTop());
            c0173p1.m617c();
        }
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: f */
    public final void mo351f() {
        if (!this.f697j || f689v) {
            return;
        }
        AbstractC0148j0.m462k(this);
        setInvalidated(false);
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: g */
    public final void mo352g(InterfaceC1571d interfaceC1571d) {
        boolean z6 = getElevation() > 0.0f;
        this.f698k = z6;
        if (z6) {
            interfaceC1571d.mo3723h();
        }
        this.f691d.m345a(interfaceC1571d, this, getDrawingTime());
        if (this.f698k) {
            interfaceC1571d.mo3720e();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final DrawChildContainer getContainer() {
        return this.f691d;
    }

    public long getLayerId() {
        return this.f703p;
    }

    public final AndroidComposeView getOwnerView() {
        return this.f690c;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0154k2.m531a(this.f690c);
        }
        return -1L;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: h */
    public final void mo353h(C1534b c1534b, boolean z6) {
        C0173p1 c0173p1 = this.f700m;
        if (!z6) {
            AbstractC1579l.m3743g(c0173p1.m616b(this), c1534b);
            return;
        }
        float[] fArrM615a = c0173p1.m615a(this);
        if (fArrM615a != null) {
            AbstractC1579l.m3743g(fArrM615a, c1534b);
            return;
        }
        c1534b.f6898a = 0.0f;
        c1534b.f6899b = 0.0f;
        c1534b.f6900c = 0.0f;
        c1534b.f6901d = 0.0f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f702o;
    }

    /* renamed from: i */
    public final void m354i() {
        Rect rect;
        if (this.f695h) {
            Rect rect2 = this.f696i;
            if (rect2 == null) {
                this.f696i = new Rect(0, 0, getWidth(), getHeight());
            } else {
                AbstractC2326h.m5096b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f696i;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View, p011b1.InterfaceC0452r0
    public final void invalidate() {
        if (this.f697j) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f690c.invalidate();
    }

    public final void setCameraDistancePx(float f7) {
        setCameraDistance(f7 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
    }
}
