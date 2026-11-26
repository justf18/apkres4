package p001a0;

import java.util.ArrayList;
import p000a.AbstractC0000a;
import p011b1.C0435j;
import p187z.AbstractC2233g0;
import p187z.AbstractC2253n;
import p187z.C2250m;
import p187z.C2290z0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.b */
/* loaded from: classes.dex */
public final class C0002b {

    /* renamed from: a */
    public final C2250m f10a;

    /* renamed from: b */
    public C0001a f11b;

    /* renamed from: c */
    public boolean f12c;

    /* renamed from: f */
    public int f15f;

    /* renamed from: g */
    public int f16g;

    /* renamed from: l */
    public int f21l;

    /* renamed from: d */
    public final C0435j f13d = new C0435j();

    /* renamed from: e */
    public final boolean f14e = true;

    /* renamed from: h */
    public final C2290z0 f17h = new C2290z0(1);

    /* renamed from: i */
    public int f18i = -1;

    /* renamed from: j */
    public int f19j = -1;

    /* renamed from: k */
    public int f20k = -1;

    public C0002b(C2250m c2250m, C0001a c0001a) {
        this.f10a = c2250m;
        this.f11b = c0001a;
    }

    /* renamed from: a */
    public final void m91a() {
        C2290z0 c2290z0 = this.f17h;
        if (c2290z0.f9358a.isEmpty()) {
            this.f16g++;
        } else {
            c2290z0.f9358a.remove(r0.size() - 1);
        }
    }

    /* renamed from: b */
    public final void m92b() {
        int i7;
        C0002b c0002b = this;
        int i8 = c0002b.f16g;
        int i9 = 0;
        if (i8 > 0) {
            C0024x c0024x = (C0024x) c0002b.f11b.f9d;
            C0021u c0021u = C0021u.f41c;
            int i10 = c0021u.f43b;
            c0024x.m110h(c0021u);
            AbstractC0000a.m26m0(c0024x, 0, i8);
            int i11 = c0024x.f54g;
            int i12 = c0021u.f42a;
            i7 = 1;
            if (i11 != C0024x.m103a(c0024x, i12) || c0024x.f55h != C0024x.m103a(c0024x, i10)) {
                StringBuilder sb = new StringBuilder();
                int i13 = 0;
                while (i13 < i12) {
                    int i14 = i12;
                    if (((1 << i13) & c0024x.f54g) != 0) {
                        if (i9 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c0021u.mo97b(i13));
                        i9++;
                    }
                    i13++;
                    i12 = i14;
                }
                String string = sb.toString();
                StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
                int i15 = 0;
                int i16 = 0;
                while (i16 < i10) {
                    int i17 = i10;
                    if (((1 << i16) & c0024x.f55h) != 0) {
                        if (i9 > 0) {
                            sbM4897d.append(", ");
                        }
                        sbM4897d.append(c0021u.mo98c(i16));
                        i15++;
                    }
                    i16++;
                    i10 = i17;
                }
                String string2 = sbM4897d.toString();
                AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c0021u);
                sb2.append(". Not all arguments were provided. Missing ");
                AbstractC2233g0.m4898e(sb2, i9, " int arguments (", string, ") and ");
                throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i15, " object arguments (", string2, ").").toString());
            }
            c0002b.f16g = 0;
        } else {
            i7 = 1;
            c0002b = this;
        }
        C2290z0 c2290z0 = c0002b.f17h;
        ArrayList arrayList = c2290z0.f9358a;
        ArrayList arrayList2 = c2290z0.f9358a;
        if (arrayList.isEmpty()) {
            return;
        }
        C0001a c0001a = c0002b.f11b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i18 = 0; i18 < size; i18++) {
            objArr[i18] = arrayList2.get(i18);
        }
        c0001a.getClass();
        if (size != 0) {
            C0024x c0024x2 = (C0024x) c0001a.f9d;
            C0005e c0005e = C0005e.f25c;
            int i19 = c0005e.f43b;
            int i20 = c0005e.f42a;
            c0024x2.m110h(c0005e);
            AbstractC0000a.m28o0(c0024x2, 0, objArr);
            if (c0024x2.f54g != C0024x.m103a(c0024x2, i20) || c0024x2.f55h != C0024x.m103a(c0024x2, i19)) {
                StringBuilder sb3 = new StringBuilder();
                int i21 = 0;
                for (int i22 = 0; i22 < i20; i22++) {
                    if (((i7 << i22) & c0024x2.f54g) != 0) {
                        if (i21 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(c0005e.mo97b(i22));
                        i21++;
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sbM4897d2 = AbstractC2233g0.m4897d(string3, "StringBuilder().apply(builderAction).toString()");
                int i23 = 0;
                int i24 = 0;
                while (i23 < i19) {
                    int i25 = i19;
                    if (((i7 << i23) & c0024x2.f55h) != 0) {
                        if (i21 > 0) {
                            sbM4897d2.append(", ");
                        }
                        sbM4897d2.append(c0005e.mo98c(i23));
                        i24++;
                    }
                    i23++;
                    i19 = i25;
                }
                String string4 = sbM4897d2.toString();
                AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string4);
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(c0005e);
                sb4.append(". Not all arguments were provided. Missing ");
                AbstractC2233g0.m4898e(sb4, i21, " int arguments (", string3, ") and ");
                throw new IllegalStateException(AbstractC2233g0.m4896c(sb4, i24, " object arguments (", string4, ").").toString());
            }
        }
        arrayList2.clear();
    }

    /* renamed from: c */
    public final void m93c() {
        int i7 = this.f21l;
        if (i7 > 0) {
            int i8 = this.f18i;
            if (i8 >= 0) {
                m92b();
                C0024x c0024x = (C0024x) this.f11b.f9d;
                C0017q c0017q = C0017q.f37c;
                int i9 = c0017q.f43b;
                c0024x.m110h(c0017q);
                AbstractC0000a.m26m0(c0024x, 0, i8);
                AbstractC0000a.m26m0(c0024x, 1, i7);
                int i10 = c0024x.f54g;
                int i11 = c0017q.f42a;
                if (i10 != C0024x.m103a(c0024x, i11) || c0024x.f55h != C0024x.m103a(c0024x, i9)) {
                    StringBuilder sb = new StringBuilder();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < i11) {
                        int i14 = i11;
                        if (((1 << i13) & c0024x.f54g) != 0) {
                            if (i12 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0017q.mo97b(i13));
                            i12++;
                        }
                        i13++;
                        i11 = i14;
                    }
                    String string = sb.toString();
                    StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
                    int i15 = 0;
                    int i16 = 0;
                    while (i16 < i9) {
                        int i17 = i9;
                        if (((1 << i16) & c0024x.f55h) != 0) {
                            if (i12 > 0) {
                                sbM4897d.append(", ");
                            }
                            sbM4897d.append(c0017q.mo98c(i16));
                            i15++;
                        }
                        i16++;
                        i9 = i17;
                    }
                    String string2 = sbM4897d.toString();
                    AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0017q);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC2233g0.m4898e(sb2, i12, " int arguments (", string, ") and ");
                    throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i15, " object arguments (", string2, ").").toString());
                }
                this.f18i = -1;
            } else {
                int i18 = this.f20k;
                int i19 = this.f19j;
                m92b();
                C0024x c0024x2 = (C0024x) this.f11b.f9d;
                C0014n c0014n = C0014n.f34c;
                int i20 = c0014n.f43b;
                c0024x2.m110h(c0014n);
                AbstractC0000a.m26m0(c0024x2, 1, i18);
                AbstractC0000a.m26m0(c0024x2, 0, i19);
                AbstractC0000a.m26m0(c0024x2, 2, i7);
                int i21 = c0024x2.f54g;
                int i22 = c0014n.f42a;
                if (i21 != C0024x.m103a(c0024x2, i22) || c0024x2.f55h != C0024x.m103a(c0024x2, i20)) {
                    int i23 = 0;
                    StringBuilder sb3 = new StringBuilder();
                    for (int i24 = 0; i24 < i22; i24++) {
                        if (((1 << i24) & c0024x2.f54g) != 0) {
                            if (i23 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(c0014n.mo97b(i24));
                            i23++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbM4897d2 = AbstractC2233g0.m4897d(string3, "StringBuilder().apply(builderAction).toString()");
                    int i25 = 0;
                    int i26 = 0;
                    while (i25 < i20) {
                        int i27 = i20;
                        if (((1 << i25) & c0024x2.f55h) != 0) {
                            if (i23 > 0) {
                                sbM4897d2.append(", ");
                            }
                            sbM4897d2.append(c0014n.mo98c(i25));
                            i26++;
                        }
                        i25++;
                        i20 = i27;
                    }
                    String string4 = sbM4897d2.toString();
                    AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string4);
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(c0014n);
                    sb4.append(". Not all arguments were provided. Missing ");
                    AbstractC2233g0.m4898e(sb4, i23, " int arguments (", string3, ") and ");
                    throw new IllegalStateException(AbstractC2233g0.m4896c(sb4, i26, " object arguments (", string4, ").").toString());
                }
                this.f19j = -1;
                this.f20k = -1;
            }
            this.f21l = 0;
        }
    }

    /* renamed from: d */
    public final void m94d(boolean z6) {
        C2250m c2250m = this.f10a;
        int i7 = z6 ? c2250m.f9202C.f9260i : c2250m.f9202C.f9258g;
        int i8 = i7 - this.f15f;
        if (i8 < 0) {
            AbstractC2253n.m4974p("Tried to seek backward");
            throw null;
        }
        if (i8 > 0) {
            C0024x c0024x = (C0024x) this.f11b.f9d;
            C0004d c0004d = C0004d.f24c;
            int i9 = c0004d.f43b;
            c0024x.m110h(c0004d);
            AbstractC0000a.m26m0(c0024x, 0, i8);
            int i10 = c0024x.f54g;
            int i11 = c0004d.f42a;
            if (i10 == C0024x.m103a(c0024x, i11) && c0024x.f55h == C0024x.m103a(c0024x, i9)) {
                this.f15f = i7;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                if (((1 << i13) & c0024x.f54g) != 0) {
                    if (i12 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0004d.mo97b(i13));
                    i12++;
                }
            }
            String string = sb.toString();
            StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
            int i14 = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                if (((1 << i15) & c0024x.f55h) != 0) {
                    if (i12 > 0) {
                        sbM4897d.append(", ");
                    }
                    sbM4897d.append(c0004d.mo98c(i15));
                    i14++;
                }
            }
            String string2 = sbM4897d.toString();
            AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0004d);
            sb2.append(". Not all arguments were provided. Missing ");
            AbstractC2233g0.m4898e(sb2, i12, " int arguments (", string, ") and ");
            throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i14, " object arguments (", string2, ").").toString());
        }
    }

    /* renamed from: e */
    public final void m95e(int i7, int i8) {
        if (i8 > 0) {
            if (i7 < 0) {
                AbstractC2253n.m4974p(("Invalid remove index " + i7).toString());
                throw null;
            }
            if (this.f18i == i7) {
                this.f21l += i8;
                return;
            }
            m93c();
            this.f18i = i7;
            this.f21l = i8;
        }
    }
}
