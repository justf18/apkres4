package androidx.compose.p008ui.platform;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import p000a.AbstractC0000a;
import p091l3.C1372i;
import p101m5.AbstractC1445k;
import p112o0.AbstractC1533a;
import p112o0.AbstractC1538f;
import p112o0.C1535c;
import p112o0.C1536d;
import p112o0.C1537e;
import p120p0.AbstractC1579l;
import p120p0.C1570c;
import p120p0.C1576i;
import p120p0.C1577j;
import p120p0.InterfaceC1578k;
import p120p0.InterfaceC1582o;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.s1 */
/* loaded from: classes.dex */
public final class C0185s1 {

    /* renamed from: a */
    public InterfaceC1585b f894a;

    /* renamed from: b */
    public boolean f895b = true;

    /* renamed from: c */
    public final Outline f896c;

    /* renamed from: d */
    public long f897d;

    /* renamed from: e */
    public InterfaceC1582o f898e;

    /* renamed from: f */
    public C1570c f899f;

    /* renamed from: g */
    public InterfaceC1578k f900g;

    /* renamed from: h */
    public boolean f901h;

    /* renamed from: i */
    public boolean f902i;

    /* renamed from: j */
    public InterfaceC1578k f903j;

    /* renamed from: k */
    public C1537e f904k;

    /* renamed from: l */
    public float f905l;

    /* renamed from: m */
    public long f906m;

    /* renamed from: n */
    public long f907n;

    /* renamed from: o */
    public boolean f908o;

    /* renamed from: p */
    public EnumC1594k f909p;

    public C0185s1(InterfaceC1585b interfaceC1585b) {
        this.f894a = interfaceC1585b;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f896c = outline;
        long j7 = AbstractC1538f.f6920a;
        this.f897d = j7;
        this.f898e = AbstractC1579l.f6969a;
        this.f906m = C1535c.f6902b;
        this.f907n = j7;
        this.f909p = EnumC1594k.f7007c;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m620a(p120p0.InterfaceC1571d r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0185s1.m620a(p0.d):void");
    }

    /* renamed from: b */
    public final Outline m621b() {
        m623d();
        if (this.f908o && this.f895b) {
            return this.f896c;
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m622c(C1372i c1372i, boolean z6, EnumC1594k enumC1594k, InterfaceC1585b interfaceC1585b) {
        this.f896c.setAlpha(1.0f);
        boolean zM5095a = AbstractC2326h.m5095a(this.f898e, c1372i);
        boolean z7 = !zM5095a;
        if (!zM5095a) {
            this.f898e = c1372i;
            this.f901h = true;
        }
        if (this.f908o != z6) {
            this.f908o = z6;
            this.f901h = true;
        }
        if (this.f909p != enumC1594k) {
            this.f909p = enumC1594k;
            this.f901h = true;
        }
        if (!AbstractC2326h.m5095a(this.f894a, interfaceC1585b)) {
            this.f894a = interfaceC1585b;
            this.f901h = true;
        }
        return z7;
    }

    /* renamed from: d */
    public final void m623d() {
        if (this.f901h) {
            this.f906m = C1535c.f6902b;
            long j7 = this.f897d;
            this.f907n = j7;
            this.f905l = 0.0f;
            this.f900g = null;
            this.f901h = false;
            this.f902i = false;
            boolean z6 = this.f908o;
            Outline outline = this.f896c;
            if (!z6 || AbstractC1538f.m3669b(j7) <= 0.0f || AbstractC1538f.m3668a(this.f897d) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f895b = true;
            AbstractC1579l abstractC1579lMo3382a = this.f898e.mo3382a(this.f897d, this.f909p, this.f894a);
            if (abstractC1579lMo3382a instanceof C1576i) {
                C1536d c1536d = ((C1576i) abstractC1579lMo3382a).f6967e;
                float f7 = c1536d.f6908a;
                float f8 = c1536d.f6909b;
                this.f906m = AbstractC1445k.m3508g(f7, f8);
                this.f907n = AbstractC1445k.m3509h(c1536d.m3666c(), c1536d.m3665b());
                outline.setRect(AbstractC0000a.m23k0(f7), AbstractC0000a.m23k0(f8), AbstractC0000a.m23k0(c1536d.f6910c), AbstractC0000a.m23k0(c1536d.f6911d));
                return;
            }
            if (abstractC1579lMo3382a instanceof C1577j) {
                C1537e c1537e = ((C1577j) abstractC1579lMo3382a).f6968e;
                float f9 = c1537e.f6915d;
                float f10 = c1537e.f6914c;
                float f11 = c1537e.f6913b;
                float f12 = c1537e.f6912a;
                float fM3655b = AbstractC1533a.m3655b(c1537e.f6916e);
                this.f906m = AbstractC1445k.m3508g(f12, f11);
                this.f907n = AbstractC1445k.m3509h(f10 - f12, f9 - f11);
                if (AbstractC1445k.m3483B(c1537e)) {
                    this.f896c.setRoundRect(AbstractC0000a.m23k0(f12), AbstractC0000a.m23k0(f11), AbstractC0000a.m23k0(f10), AbstractC0000a.m23k0(f9), fM3655b);
                    this.f905l = fM3655b;
                    return;
                }
                C1570c c1570c = this.f899f;
                if (c1570c == null) {
                    c1570c = new C1570c();
                    this.f899f = c1570c;
                }
                Path path = c1570c.f6954a;
                path.reset();
                c1570c.m3725a(c1537e);
                if (Build.VERSION.SDK_INT > 28 || path.isConvex()) {
                    outline.setConvexPath(path);
                    this.f902i = true ^ outline.canClip();
                } else {
                    this.f895b = false;
                    outline.setEmpty();
                    this.f902i = true;
                }
                this.f900g = c1570c;
            }
        }
    }
}
