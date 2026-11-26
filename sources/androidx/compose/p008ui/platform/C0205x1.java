package androidx.compose.p008ui.platform;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import p001a0.C0001a;
import p011b1.InterfaceC0452r0;
import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p112o0.C1534b;
import p112o0.C1535c;
import p120p0.AbstractC1569b;
import p120p0.AbstractC1579l;
import p120p0.AbstractC1583p;
import p120p0.C1568a;
import p120p0.C1581n;
import p120p0.InterfaceC1571d;
import p121p1.AbstractC1591h;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.x1 */
/* loaded from: classes.dex */
public final class C0205x1 implements InterfaceC0452r0 {

    /* renamed from: c */
    public final AndroidComposeView f944c;

    /* renamed from: d */
    public InterfaceC2210c f945d;

    /* renamed from: e */
    public InterfaceC2208a f946e;

    /* renamed from: f */
    public boolean f947f;

    /* renamed from: g */
    public final C0185s1 f948g;

    /* renamed from: h */
    public boolean f949h;

    /* renamed from: i */
    public boolean f950i;

    /* renamed from: j */
    public C0001a f951j;

    /* renamed from: k */
    public final C0173p1 f952k = new C0173p1(C0136g1.f779e);

    /* renamed from: l */
    public final C0001a f953l = new C0001a(27);

    /* renamed from: m */
    public long f954m = AbstractC1583p.f6980a;

    /* renamed from: n */
    public final InterfaceC0149j1 f955n;

    /* renamed from: o */
    public int f956o;

    public C0205x1(AndroidComposeView androidComposeView, C0172p0 c0172p0, C0140h0 c0140h0) {
        this.f944c = androidComposeView;
        this.f945d = c0172p0;
        this.f946e = c0140h0;
        this.f948g = new C0185s1(androidComposeView.getDensity());
        InterfaceC0149j1 c0197v1 = Build.VERSION.SDK_INT >= 29 ? new C0197v1() : new C0189t1(androidComposeView);
        c0197v1.mo472J();
        c0197v1.mo490p(false);
        this.f955n = c0197v1;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: a */
    public final long mo346a(long j7, boolean z6) {
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        C0173p1 c0173p1 = this.f952k;
        if (!z6) {
            return AbstractC1579l.m3742f(c0173p1.m616b(interfaceC0149j1), j7);
        }
        float[] fArrM615a = c0173p1.m615a(interfaceC0149j1);
        return fArrM615a != null ? AbstractC1579l.m3742f(fArrM615a, j7) : C1535c.f6903c;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: b */
    public final void mo347b(long j7) {
        int i7 = (int) (j7 >> 32);
        int i8 = (int) (j7 & 4294967295L);
        long j8 = this.f954m;
        int i9 = AbstractC1583p.f6981b;
        float f7 = i7;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32)) * f7;
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        interfaceC0149j1.mo487m(fIntBitsToFloat);
        float f8 = i8;
        interfaceC0149j1.mo497w(Float.intBitsToFloat((int) (4294967295L & this.f954m)) * f8);
        if (interfaceC0149j1.mo491q(interfaceC0149j1.mo485k(), interfaceC0149j1.mo484j(), interfaceC0149j1.mo485k() + i7, interfaceC0149j1.mo484j() + i8)) {
            long jM3509h = AbstractC1445k.m3509h(f7, f8);
            C0185s1 c0185s1 = this.f948g;
            long j9 = c0185s1.f897d;
            int i10 = AbstractC1538f.f6922c;
            if (j9 != jM3509h) {
                c0185s1.f897d = jM3509h;
                c0185s1.f901h = true;
            }
            interfaceC0149j1.mo470H(c0185s1.m621b());
            if (!this.f947f && !this.f949h) {
                this.f944c.invalidate();
                m661i(true);
            }
            this.f952k.m617c();
        }
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: c */
    public final void mo348c(C1581n c1581n, EnumC1594k enumC1594k, InterfaceC1585b interfaceC1585b) {
        InterfaceC2208a interfaceC2208a;
        int i7 = c1581n.f6973c | this.f956o;
        int i8 = i7 & 4096;
        if (i8 != 0) {
            this.f954m = c1581n.f6977g;
        }
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        boolean zMo463A = interfaceC0149j1.mo463A();
        C0185s1 c0185s1 = this.f948g;
        boolean z6 = zMo463A && c0185s1.f902i;
        if ((i7 & 1) != 0) {
            interfaceC0149j1.mo499y();
        }
        if ((i7 & 2) != 0) {
            interfaceC0149j1.mo469G();
        }
        if ((i7 & 4) != 0) {
            interfaceC0149j1.mo489o();
        }
        if ((i7 & 8) != 0) {
            interfaceC0149j1.mo496v();
        }
        if ((i7 & 16) != 0) {
            interfaceC0149j1.mo486l();
        }
        if ((i7 & 32) != 0) {
            interfaceC0149j1.mo493s();
        }
        if ((i7 & 64) != 0) {
            interfaceC0149j1.mo495u(AbstractC1579l.m3746j(c1581n.f6974d));
        }
        if ((i7 & 128) != 0) {
            interfaceC0149j1.mo471I(AbstractC1579l.m3746j(c1581n.f6975e));
        }
        if ((i7 & 1024) != 0) {
            interfaceC0149j1.mo498x();
        }
        if ((i7 & 256) != 0) {
            interfaceC0149j1.mo478d();
        }
        if ((i7 & 512) != 0) {
            interfaceC0149j1.mo488n();
        }
        if ((i7 & 2048) != 0) {
            interfaceC0149j1.mo467E(c1581n.f6976f);
        }
        if (i8 != 0) {
            long j7 = this.f954m;
            int i9 = AbstractC1583p.f6981b;
            interfaceC0149j1.mo487m(Float.intBitsToFloat((int) (j7 >> 32)) * interfaceC0149j1.mo476b());
            interfaceC0149j1.mo497w(Float.intBitsToFloat((int) (this.f954m & 4294967295L)) * interfaceC0149j1.mo475a());
        }
        if ((i7 & 24576) != 0) {
            interfaceC0149j1.mo465C(false);
            interfaceC0149j1.mo490p(false);
        }
        if ((131072 & i7) != 0) {
            interfaceC0149j1.mo482h();
        }
        if ((32768 & i7) != 0) {
            interfaceC0149j1.mo494t();
        }
        c0185s1.m622c(c1581n.f6978h, false, enumC1594k, interfaceC1585b);
        if (c0185s1.f901h) {
            interfaceC0149j1.mo470H(c0185s1.m621b());
        }
        AndroidComposeView androidComposeView = this.f944c;
        if (z6) {
            if (!this.f947f && !this.f949h) {
                androidComposeView.invalidate();
                m661i(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0133f3.f774a.m419a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        if (!this.f950i && interfaceC0149j1.mo474L() > 0.0f && (interfaceC2208a = this.f946e) != null) {
            interfaceC2208a.invoke();
        }
        if ((i7 & 7963) != 0) {
            this.f952k.m617c();
        }
        this.f956o = c1581n.f6973c;
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: d */
    public final void mo349d(C0172p0 c0172p0, C0140h0 c0140h0) {
        m661i(false);
        this.f949h = false;
        this.f950i = false;
        this.f954m = AbstractC1583p.f6980a;
        this.f945d = c0172p0;
        this.f946e = c0140h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[SYNTHETIC] */
    @Override // p011b1.InterfaceC0452r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void destroy() {
        /*
            r8 = this;
            androidx.compose.ui.platform.j1 r0 = r8.f955n
            boolean r1 = r0.mo468F()
            if (r1 == 0) goto Lb
            r0.mo492r()
        Lb:
            r0 = 0
            r8.f945d = r0
            r8.f946e = r0
            r0 = 1
            r8.f949h = r0
            r1 = 0
            r8.m661i(r1)
            androidx.compose.ui.platform.AndroidComposeView r2 = r8.f944c
            r2.f569B = r0
            androidx.compose.ui.platform.DrawChildContainer r0 = r2.f575H
            if (r0 == 0) goto L21
            androidx.compose.ui.platform.j2 r0 = androidx.compose.p008ui.platform.ViewLayer.f685r
        L21:
            androidx.compose.ui.platform.o2 r0 = r2.f624r0
        L23:
            java.lang.Object r2 = r0.f863e
            java.lang.ref.ReferenceQueue r2 = (java.lang.ref.ReferenceQueue) r2
            java.lang.Object r3 = r0.f862d
            b0.h r3 = (p010b0.C0416h) r3
            java.lang.ref.Reference r2 = r2.poll()
            if (r2 == 0) goto L4b
            int r4 = r3.f2331e
            if (r4 <= 0) goto L45
            java.lang.Object[] r5 = r3.f2329c
            r6 = r1
        L38:
            r7 = r5[r6]
            boolean r7 = p193z5.AbstractC2326h.m5095a(r2, r7)
            if (r7 == 0) goto L41
            goto L46
        L41:
            int r6 = r6 + 1
            if (r6 < r4) goto L38
        L45:
            r6 = -1
        L46:
            if (r6 < 0) goto L4b
            r3.m1435j(r6)
        L4b:
            if (r2 != 0) goto L23
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            java.lang.Object r0 = r0.f863e
            java.lang.ref.ReferenceQueue r0 = (java.lang.ref.ReferenceQueue) r0
            r1.<init>(r8, r0)
            r3.m1427b(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0205x1.destroy():void");
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: e */
    public final void mo350e(long j7) {
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        int iMo485k = interfaceC0149j1.mo485k();
        int iMo484j = interfaceC0149j1.mo484j();
        int i7 = AbstractC1591h.f6996b;
        int i8 = (int) (j7 >> 32);
        int i9 = (int) (j7 & 4294967295L);
        if (iMo485k == i8 && iMo484j == i9) {
            return;
        }
        if (iMo485k != i8) {
            interfaceC0149j1.mo479e(i8 - iMo485k);
        }
        if (iMo484j != i9) {
            interfaceC0149j1.mo464B(i9 - iMo484j);
        }
        int i10 = Build.VERSION.SDK_INT;
        AndroidComposeView androidComposeView = this.f944c;
        if (i10 >= 26) {
            C0133f3.f774a.m419a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        this.f952k.m617c();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    @Override // p011b1.InterfaceC0452r0
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo351f() {
        /*
            r4 = this;
            boolean r0 = r4.f947f
            androidx.compose.ui.platform.j1 r1 = r4.f955n
            if (r0 != 0) goto Le
            boolean r0 = r1.mo468F()
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            boolean r0 = r1.mo463A()
            if (r0 == 0) goto L20
            androidx.compose.ui.platform.s1 r0 = r4.f948g
            boolean r2 = r0.f902i
            if (r2 == 0) goto L20
            r0.m623d()
            p0.k r0 = r0.f900g
            goto L21
        L20:
            r0 = 0
        L21:
            y5.c r2 = r4.f945d
            if (r2 == 0) goto L2a
            a0.a r3 = r4.f953l
            r1.mo466D(r3, r0, r2)
        L2a:
            r0 = 0
            r4.m661i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0205x1.mo351f():void");
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: g */
    public final void mo352g(InterfaceC1571d interfaceC1571d) {
        Canvas canvas = AbstractC1569b.f6953a;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas", interfaceC1571d);
        Canvas canvas2 = ((C1568a) interfaceC1571d).f6952a;
        boolean zIsHardwareAccelerated = canvas2.isHardwareAccelerated();
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        if (zIsHardwareAccelerated) {
            mo351f();
            boolean z6 = interfaceC0149j1.mo474L() > 0.0f;
            this.f950i = z6;
            if (z6) {
                interfaceC1571d.mo3723h();
            }
            interfaceC0149j1.mo483i(canvas2);
            if (this.f950i) {
                interfaceC1571d.mo3720e();
                return;
            }
            return;
        }
        float fMo485k = interfaceC0149j1.mo485k();
        float fMo484j = interfaceC0149j1.mo484j();
        float fMo500z = interfaceC0149j1.mo500z();
        float fMo480f = interfaceC0149j1.mo480f();
        if (interfaceC0149j1.mo477c() < 1.0f) {
            C0001a c0001a = this.f951j;
            if (c0001a == null) {
                Paint paint = new Paint(7);
                c0001a = new C0001a(26, false);
                c0001a.f9d = paint;
                this.f951j = c0001a;
            }
            Paint paint2 = (Paint) c0001a.f9d;
            paint2.setAlpha((int) Math.rint(interfaceC0149j1.mo477c() * 255.0f));
            canvas2.saveLayer(fMo485k, fMo484j, fMo500z, fMo480f, paint2);
        } else {
            interfaceC1571d.mo3719d();
        }
        interfaceC1571d.mo3717b(fMo485k, fMo484j);
        interfaceC1571d.mo3722g(this.f952k.m616b(interfaceC0149j1));
        if (interfaceC0149j1.mo463A() || interfaceC0149j1.mo481g()) {
            this.f948g.m620a(interfaceC1571d);
        }
        InterfaceC2210c interfaceC2210c = this.f945d;
        if (interfaceC2210c != null) {
            interfaceC2210c.invoke(interfaceC1571d);
        }
        interfaceC1571d.mo3718c();
        m661i(false);
    }

    @Override // p011b1.InterfaceC0452r0
    /* renamed from: h */
    public final void mo353h(C1534b c1534b, boolean z6) {
        InterfaceC0149j1 interfaceC0149j1 = this.f955n;
        C0173p1 c0173p1 = this.f952k;
        if (!z6) {
            AbstractC1579l.m3743g(c0173p1.m616b(interfaceC0149j1), c1534b);
            return;
        }
        float[] fArrM615a = c0173p1.m615a(interfaceC0149j1);
        if (fArrM615a != null) {
            AbstractC1579l.m3743g(fArrM615a, c1534b);
            return;
        }
        c1534b.f6898a = 0.0f;
        c1534b.f6899b = 0.0f;
        c1534b.f6900c = 0.0f;
        c1534b.f6901d = 0.0f;
    }

    /* renamed from: i */
    public final void m661i(boolean z6) {
        if (z6 != this.f947f) {
            this.f947f = z6;
            this.f944c.m300r(this, z6);
        }
    }

    @Override // p011b1.InterfaceC0452r0
    public final void invalidate() {
        if (this.f947f || this.f949h) {
            return;
        }
        this.f944c.invalidate();
        m661i(true);
    }
}
