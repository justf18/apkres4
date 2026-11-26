package p011b1;

import androidx.compose.p008ui.platform.C0140h0;
import p101m5.AbstractC1445k;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.a0 */
/* loaded from: classes.dex */
public final class C0418a0 {

    /* renamed from: a */
    public final C0453s f2332a;

    /* renamed from: c */
    public boolean f2334c;

    /* renamed from: d */
    public boolean f2335d;

    /* renamed from: e */
    public boolean f2336e;

    /* renamed from: f */
    public boolean f2337f;

    /* renamed from: g */
    public boolean f2338g;

    /* renamed from: h */
    public boolean f2339h;

    /* renamed from: i */
    public int f2340i;

    /* renamed from: j */
    public int f2341j;

    /* renamed from: k */
    public boolean f2342k;

    /* renamed from: l */
    public boolean f2343l;

    /* renamed from: m */
    public int f2344m;

    /* renamed from: o */
    public C0463x f2346o;

    /* renamed from: b */
    public int f2333b = 5;

    /* renamed from: n */
    public final C0465y f2345n = new C0465y(this);

    /* renamed from: p */
    public long f2347p = AbstractC1445k.m3502a(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);

    /* renamed from: q */
    public final C0140h0 f2348q = new C0140h0(4, this);

    public C0418a0(C0453s c0453s) {
        this.f2332a = c0453s;
    }

    /* renamed from: a */
    public final AbstractC0446o0 m1444a() {
        return this.f2332a.f2497w.f2398c;
    }

    /* renamed from: b */
    public final void m1445b(int i7) {
        int i8 = this.f2344m;
        this.f2344m = i7;
        if ((i8 == 0) != (i7 == 0)) {
            C0453s c0453sM1566m = this.f2332a.m1566m();
            C0418a0 c0418a0 = c0453sM1566m != null ? c0453sM1566m.f2498x : null;
            if (c0418a0 != null) {
                if (i7 == 0) {
                    c0418a0.m1445b(c0418a0.f2344m - 1);
                } else {
                    c0418a0.m1445b(c0418a0.f2344m + 1);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m1446c(boolean z6) {
        if (this.f2343l != z6) {
            this.f2343l = z6;
            if (z6 && !this.f2342k) {
                m1445b(this.f2344m + 1);
            } else {
                if (z6 || this.f2342k) {
                    return;
                }
                m1445b(this.f2344m - 1);
            }
        }
    }

    /* renamed from: d */
    public final void m1447d(boolean z6) {
        if (this.f2342k != z6) {
            this.f2342k = z6;
            if (z6 && !this.f2343l) {
                m1445b(this.f2344m + 1);
            } else {
                if (z6 || this.f2343l) {
                    return;
                }
                m1445b(this.f2344m - 1);
            }
        }
    }

    /* renamed from: e */
    public final void m1448e() {
        this.f2345n.f2539B.m1444a().m1523U();
        C0463x c0463x = this.f2346o;
        if (c0463x != null) {
            AbstractC0424d0 abstractC0424d0Mo1493S = c0463x.f2536v.m1444a().mo1493S();
            AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
            abstractC0424d0Mo1493S.f2358k.m1523U();
        }
    }
}
