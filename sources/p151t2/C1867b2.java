package p151t2;

import android.os.Build;
import android.view.View;
import p090l2.C1353c;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.b2 */
/* loaded from: classes.dex */
public class C1867b2 {

    /* renamed from: b */
    public static final C1879e2 f7793b;

    /* renamed from: a */
    public final C1879e2 f7794a;

    static {
        int i7 = Build.VERSION.SDK_INT;
        f7793b = (i7 >= 30 ? new C1931u1() : i7 >= 29 ? new C1928t1() : new C1925s1()).mo4420b().f7805a.mo4220a().f7805a.mo4221b().f7805a.mo4222c();
    }

    public C1867b2(C1879e2 c1879e2) {
        this.f7794a = c1879e2;
    }

    /* renamed from: a */
    public C1879e2 mo4220a() {
        return this.f7794a;
    }

    /* renamed from: b */
    public C1879e2 mo4221b() {
        return this.f7794a;
    }

    /* renamed from: c */
    public C1879e2 mo4222c() {
        return this.f7794a;
    }

    /* renamed from: e */
    public C1896j mo4223e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867b2)) {
            return false;
        }
        C1867b2 c1867b2 = (C1867b2) obj;
        return mo4231n() == c1867b2.mo4231n() && mo4230m() == c1867b2.mo4230m() && AbstractC1841b.m4190a(mo4227j(), c1867b2.mo4227j()) && AbstractC1841b.m4190a(mo4225h(), c1867b2.mo4225h()) && AbstractC1841b.m4190a(mo4223e(), c1867b2.mo4223e());
    }

    /* renamed from: f */
    public C1353c mo4215f(int i7) {
        return C1353c.f6528e;
    }

    /* renamed from: g */
    public C1353c mo4224g() {
        return mo4227j();
    }

    /* renamed from: h */
    public C1353c mo4225h() {
        return C1353c.f6528e;
    }

    public int hashCode() {
        return AbstractC1841b.m4191b(Boolean.valueOf(mo4231n()), Boolean.valueOf(mo4230m()), mo4227j(), mo4225h(), mo4223e());
    }

    /* renamed from: i */
    public C1353c mo4226i() {
        return mo4227j();
    }

    /* renamed from: j */
    public C1353c mo4227j() {
        return C1353c.f6528e;
    }

    /* renamed from: k */
    public C1353c mo4228k() {
        return mo4227j();
    }

    /* renamed from: l */
    public C1879e2 mo4229l(int i7, int i8, int i9, int i10) {
        return f7793b;
    }

    /* renamed from: m */
    public boolean mo4230m() {
        return false;
    }

    /* renamed from: n */
    public boolean mo4231n() {
        return false;
    }

    /* renamed from: d */
    public void mo4214d(View view) {
    }

    /* renamed from: o */
    public void mo4232o(C1353c[] c1353cArr) {
    }

    /* renamed from: p */
    public void mo4233p(C1879e2 c1879e2) {
    }

    /* renamed from: q */
    public void mo4234q(C1353c c1353c) {
    }
}
