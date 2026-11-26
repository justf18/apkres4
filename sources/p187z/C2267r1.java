package p187z;

import java.util.ArrayList;
import java.util.HashMap;
import p011b1.C0435j;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.r1 */
/* loaded from: classes.dex */
public final class C2267r1 {

    /* renamed from: a */
    public final C2258o1 f9299a;

    /* renamed from: b */
    public int[] f9300b;

    /* renamed from: c */
    public Object[] f9301c;

    /* renamed from: d */
    public ArrayList f9302d;

    /* renamed from: e */
    public HashMap f9303e;

    /* renamed from: f */
    public int f9304f;

    /* renamed from: g */
    public int f9305g;

    /* renamed from: h */
    public int f9306h;

    /* renamed from: i */
    public int f9307i;

    /* renamed from: j */
    public int f9308j;

    /* renamed from: k */
    public int f9309k;

    /* renamed from: l */
    public int f9310l;

    /* renamed from: m */
    public int f9311m;

    /* renamed from: n */
    public int f9312n;

    /* renamed from: o */
    public final C0435j f9313o;

    /* renamed from: p */
    public final C0435j f9314p;

    /* renamed from: q */
    public final C0435j f9315q;

    /* renamed from: r */
    public int f9316r;

    /* renamed from: s */
    public int f9317s;

    /* renamed from: t */
    public int f9318t;

    /* renamed from: u */
    public boolean f9319u;

    /* renamed from: v */
    public C2290z0 f9320v;

    public C2267r1(C2258o1 c2258o1) {
        this.f9299a = c2258o1;
        int[] iArr = c2258o1.f9264c;
        this.f9300b = iArr;
        Object[] objArr = c2258o1.f9266e;
        this.f9301c = objArr;
        this.f9302d = c2258o1.f9271j;
        this.f9303e = c2258o1.f9272k;
        int i7 = c2258o1.f9265d;
        this.f9304f = i7;
        this.f9305g = (iArr.length / 5) - i7;
        int i8 = c2258o1.f9267f;
        this.f9308j = i8;
        this.f9309k = objArr.length - i8;
        this.f9310l = i7;
        this.f9313o = new C0435j();
        this.f9314p = new C0435j();
        this.f9315q = new C0435j();
        this.f9317s = i7;
        this.f9318t = -1;
    }

    /* renamed from: A */
    public final int m5022A(int[] iArr, int i7) {
        if (i7 >= m5039l()) {
            return this.f9301c.length - this.f9309k;
        }
        int iM4971m = AbstractC2253n.m4971m(iArr, i7);
        return iM4971m < 0 ? (this.f9301c.length - this.f9309k) + iM4971m + 1 : iM4971m;
    }

    /* renamed from: B */
    public final void m5023B() {
        if (this.f9311m != 0) {
            AbstractC2253n.m4974p("Key must be supplied when inserting");
            throw null;
        }
        C2251m0 c2251m0 = C2244k.f9192a;
        m5024C(0, c2251m0, c2251m0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public final void m5024C(int i7, Object obj, Object obj2, boolean z6) {
        int i8;
        HashMap map;
        C2220c c2220cM5025D;
        int i9 = this.f9318t;
        byte b6 = this.f9311m > 0;
        this.f9315q.m1505c(this.f9312n);
        C2251m0 c2251m0 = C2244k.f9192a;
        if (b6 == true) {
            m5043p(1);
            int i10 = this.f9316r;
            int iM5041n = m5041n(i10);
            int i11 = obj != c2251m0 ? 1 : 0;
            int i12 = (z6 || obj2 == c2251m0) ? 0 : 1;
            int[] iArr = this.f9300b;
            int i13 = this.f9318t;
            int i14 = this.f9306h;
            int i15 = z6 ? 1073741824 : 0;
            int i16 = i11 != 0 ? 536870912 : 0;
            int i17 = i12 != 0 ? 268435456 : 0;
            int i18 = iM5041n * 5;
            iArr[i18] = i7;
            iArr[i18 + 1] = i15 | i16 | i17;
            iArr[i18 + 2] = i13;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = i14;
            this.f9307i = i14;
            int i19 = (z6 ? 1 : 0) + i11 + i12;
            if (i19 > 0) {
                m5044q(i19, i10);
                Object[] objArr = this.f9301c;
                int i20 = this.f9306h;
                if (z6) {
                    objArr[i20] = obj2;
                    i20++;
                }
                if (i11 != 0) {
                    objArr[i20] = obj;
                    i20++;
                }
                if (i12 != 0) {
                    objArr[i20] = obj2;
                    i20++;
                }
                this.f9306h = i20;
            }
            this.f9312n = 0;
            i8 = i10 + 1;
            this.f9318t = i10;
            this.f9316r = i8;
            if (i9 >= 0 && (map = this.f9303e) != null && (c2220cM5025D = m5025D(i9)) != null) {
            }
        } else {
            this.f9313o.m1505c(i9);
            this.f9314p.m1505c((m5039l() - this.f9305g) - this.f9317s);
            int i21 = this.f9316r;
            int iM5041n2 = m5041n(i21);
            if (!AbstractC2326h.m5095a(obj2, c2251m0)) {
                if (z6) {
                    int i22 = this.f9316r;
                    int iM5041n3 = m5041n(i22);
                    int[] iArr2 = this.f9300b;
                    if (iM5041n3 >= iArr2.length || !AbstractC2253n.m4967i(iArr2, iM5041n3)) {
                        AbstractC2253n.m4974p(("Updating the node of a group at " + i22 + " that was not created with as a node group").toString());
                        throw null;
                    }
                    this.f9301c[m5034g(m5033f(this.f9300b, iM5041n3))] = obj2;
                } else {
                    m5026E(obj2);
                }
            }
            this.f9306h = m5022A(this.f9300b, iM5041n2);
            this.f9307i = m5033f(this.f9300b, m5041n(this.f9316r + 1));
            this.f9312n = AbstractC2253n.m4969k(this.f9300b, iM5041n2);
            this.f9318t = i21;
            this.f9316r = i21 + 1;
            i8 = i21 + this.f9300b[(iM5041n2 * 5) + 3];
        }
        this.f9317s = i8;
    }

    /* renamed from: D */
    public final C2220c m5025D(int i7) {
        ArrayList arrayList;
        int iM4982x;
        if (i7 < 0 || i7 >= m5040m() || (iM4982x = AbstractC2253n.m4982x((arrayList = this.f9302d), i7, m5040m())) < 0) {
            return null;
        }
        return (C2220c) arrayList.get(iM4982x);
    }

    /* renamed from: E */
    public final void m5026E(Object obj) {
        int iM5041n = m5041n(this.f9316r);
        if (!AbstractC2253n.m4965g(this.f9300b, iM5041n)) {
            AbstractC2253n.m4974p("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f9301c;
        int[] iArr = this.f9300b;
        int iM5033f = m5033f(iArr, iM5041n);
        int i7 = 1;
        switch (iArr[(iM5041n * 5) + 1] >> 29) {
            case 0:
                i7 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i7 = 2;
                break;
            default:
                i7 = 3;
                break;
        }
        objArr[m5034g(i7 + iM5033f)] = obj;
    }

    /* renamed from: F */
    public final void m5027F(int i7) {
        if (i7 >= 0) {
            C2290z0 c2290z0 = this.f9320v;
            if (c2290z0 == null) {
                c2290z0 = new C2290z0(0);
                this.f9320v = c2290z0;
            }
            c2290z0.m5062a(i7);
        }
    }

    /* renamed from: a */
    public final void m5028a(int i7) {
        if (i7 < 0) {
            AbstractC2253n.m4974p("Cannot seek backwards");
            throw null;
        }
        if (this.f9311m > 0) {
            throw new IllegalStateException("Cannot call seek() while inserting");
        }
        if (i7 == 0) {
            return;
        }
        int i8 = this.f9316r + i7;
        if (i8 >= this.f9318t && i8 <= this.f9317s) {
            this.f9316r = i8;
            int iM5033f = m5033f(this.f9300b, m5041n(i8));
            this.f9306h = iM5033f;
            this.f9307i = iM5033f;
            return;
        }
        AbstractC2253n.m4974p(("Cannot seek outside the current group (" + this.f9318t + '-' + this.f9317s + ')').toString());
        throw null;
    }

    /* renamed from: b */
    public final C2220c m5029b(int i7) {
        ArrayList arrayList = this.f9302d;
        int iM4982x = AbstractC2253n.m4982x(arrayList, i7, m5040m());
        if (iM4982x >= 0) {
            return (C2220c) arrayList.get(iM4982x);
        }
        if (i7 > this.f9304f) {
            i7 = -(m5040m() - i7);
        }
        C2220c c2220c = new C2220c(i7);
        arrayList.add(-(iM4982x + 1), c2220c);
        return c2220c;
    }

    /* renamed from: c */
    public final int m5030c(C2220c c2220c) {
        int i7 = c2220c.f9092a;
        return i7 < 0 ? m5040m() + i7 : i7;
    }

    /* renamed from: d */
    public final void m5031d() {
        int i7 = this.f9311m;
        this.f9311m = i7 + 1;
        if (i7 == 0) {
            this.f9314p.m1505c((m5039l() - this.f9305g) - this.f9317s);
        }
    }

    /* renamed from: e */
    public final void m5032e() {
        this.f9319u = true;
        if (this.f9313o.f2405b == 0) {
            m5046s(m5040m());
            m5047t(this.f9301c.length - this.f9309k, this.f9304f);
            int i7 = this.f9308j;
            AbstractC1444j.m3476b0(this.f9301c, i7, this.f9309k + i7);
            m5049v();
        }
        int[] iArr = this.f9300b;
        int i8 = this.f9304f;
        Object[] objArr = this.f9301c;
        int i9 = this.f9308j;
        ArrayList arrayList = this.f9302d;
        HashMap map = this.f9303e;
        C2258o1 c2258o1 = this.f9299a;
        if (!c2258o1.f9269h) {
            throw new IllegalArgumentException("Unexpected writer close()");
        }
        c2258o1.f9269h = false;
        c2258o1.f9264c = iArr;
        c2258o1.f9265d = i8;
        c2258o1.f9266e = objArr;
        c2258o1.f9267f = i9;
        c2258o1.f9271j = arrayList;
        c2258o1.f9272k = map;
    }

    /* renamed from: f */
    public final int m5033f(int[] iArr, int i7) {
        if (i7 >= m5039l()) {
            return this.f9301c.length - this.f9309k;
        }
        int iM4963e = AbstractC2253n.m4963e(iArr, i7);
        return iM4963e < 0 ? (this.f9301c.length - this.f9309k) + iM4963e + 1 : iM4963e;
    }

    /* renamed from: g */
    public final int m5034g(int i7) {
        return i7 < this.f9308j ? i7 : i7 + this.f9309k;
    }

    /* renamed from: h */
    public final void m5035h() {
        boolean z6 = this.f9311m > 0;
        int i7 = this.f9316r;
        int i8 = this.f9317s;
        int i9 = this.f9318t;
        int iM5041n = m5041n(i9);
        int i10 = this.f9312n;
        int i11 = i7 - i9;
        boolean zM4967i = AbstractC2253n.m4967i(this.f9300b, iM5041n);
        C0435j c0435j = this.f9315q;
        if (z6) {
            AbstractC2253n.m4972n(iM5041n, i11, this.f9300b);
            AbstractC2253n.m4973o(iM5041n, i10, this.f9300b);
            this.f9312n = c0435j.m1504b() + (zM4967i ? 1 : i10);
            this.f9318t = m5048u(this.f9300b, i9);
            return;
        }
        if (i7 != i8) {
            AbstractC2253n.m4974p("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f9300b;
        int i12 = iArr[(iM5041n * 5) + 3];
        int iM4969k = AbstractC2253n.m4969k(iArr, iM5041n);
        AbstractC2253n.m4972n(iM5041n, i11, this.f9300b);
        AbstractC2253n.m4973o(iM5041n, i10, this.f9300b);
        int iM1504b = this.f9313o.m1504b();
        this.f9317s = (m5039l() - this.f9305g) - this.f9314p.m1504b();
        this.f9318t = iM1504b;
        int iM5048u = m5048u(this.f9300b, i9);
        int iM1504b2 = c0435j.m1504b();
        this.f9312n = iM1504b2;
        if (iM5048u == iM1504b) {
            this.f9312n = iM1504b2 + (zM4967i ? 0 : i10 - iM4969k);
            return;
        }
        int i13 = i11 - i12;
        int i14 = zM4967i ? 0 : i10 - iM4969k;
        if (i13 != 0 || i14 != 0) {
            while (iM5048u != 0 && iM5048u != iM1504b && (i14 != 0 || i13 != 0)) {
                int iM5041n2 = m5041n(iM5048u);
                if (i13 != 0) {
                    int[] iArr2 = this.f9300b;
                    AbstractC2253n.m4972n(iM5041n2, iArr2[(iM5041n2 * 5) + 3] + i13, iArr2);
                }
                if (i14 != 0) {
                    int[] iArr3 = this.f9300b;
                    AbstractC2253n.m4973o(iM5041n2, AbstractC2253n.m4969k(iArr3, iM5041n2) + i14, iArr3);
                }
                if (AbstractC2253n.m4967i(this.f9300b, iM5041n2)) {
                    i14 = 0;
                }
                iM5048u = m5048u(this.f9300b, iM5048u);
            }
        }
        this.f9312n += i14;
    }

    /* renamed from: i */
    public final void m5036i() {
        int i7 = this.f9311m;
        if (i7 <= 0) {
            throw new IllegalStateException("Unbalanced begin/end insert");
        }
        int i8 = i7 - 1;
        this.f9311m = i8;
        if (i8 == 0) {
            if (this.f9315q.f2405b == this.f9313o.f2405b) {
                this.f9317s = (m5039l() - this.f9305g) - this.f9314p.m1504b();
            } else {
                AbstractC2253n.m4974p("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    /* renamed from: j */
    public final void m5037j(int i7) {
        if (this.f9311m > 0) {
            AbstractC2253n.m4974p("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i8 = this.f9318t;
        if (i8 != i7) {
            if (i7 < i8 || i7 >= this.f9317s) {
                AbstractC2253n.m4974p(("Started group at " + i7 + " must be a subgroup of the group at " + i8).toString());
                throw null;
            }
            int i9 = this.f9316r;
            int i10 = this.f9306h;
            int i11 = this.f9307i;
            this.f9316r = i7;
            m5023B();
            this.f9316r = i9;
            this.f9306h = i10;
            this.f9307i = i11;
        }
    }

    /* renamed from: k */
    public final void m5038k(int i7, int i8, int i9) {
        if (i7 >= this.f9304f) {
            i7 = -((m5040m() - i7) + 2);
        }
        while (i9 < i8) {
            this.f9300b[(m5041n(i9) * 5) + 2] = i7;
            int i10 = this.f9300b[(m5041n(i9) * 5) + 3] + i9;
            m5038k(i9, i10, i9 + 1);
            i9 = i10;
        }
    }

    /* renamed from: l */
    public final int m5039l() {
        return this.f9300b.length / 5;
    }

    /* renamed from: m */
    public final int m5040m() {
        return m5039l() - this.f9305g;
    }

    /* renamed from: n */
    public final int m5041n(int i7) {
        return i7 < this.f9304f ? i7 : i7 + this.f9305g;
    }

    /* renamed from: o */
    public final int m5042o(int i7) {
        return AbstractC2253n.m4964f(this.f9300b, m5041n(i7));
    }

    /* renamed from: p */
    public final void m5043p(int i7) {
        if (i7 > 0) {
            int i8 = this.f9316r;
            m5046s(i8);
            int i9 = this.f9304f;
            int i10 = this.f9305g;
            int[] iArr = this.f9300b;
            int length = iArr.length / 5;
            int i11 = length - i10;
            if (i10 < i7) {
                int iMax = Math.max(Math.max(length * 2, i11 + i7), 32);
                int[] iArr2 = new int[iMax * 5];
                int i12 = iMax - i11;
                AbstractC1444j.m3472X(0, 0, i9 * 5, iArr, iArr2);
                AbstractC1444j.m3472X((i9 + i12) * 5, (i10 + i9) * 5, length * 5, iArr, iArr2);
                this.f9300b = iArr2;
                i10 = i12;
            }
            int i13 = this.f9317s;
            if (i13 >= i9) {
                this.f9317s = i13 + i7;
            }
            int i14 = i9 + i7;
            this.f9304f = i14;
            this.f9305g = i10 - i7;
            int iM5033f = i11 > 0 ? m5033f(this.f9300b, m5041n(i8 + i7)) : 0;
            int i15 = this.f9310l >= i9 ? this.f9308j : 0;
            int i16 = this.f9309k;
            int length2 = this.f9301c.length;
            if (iM5033f > i15) {
                iM5033f = -(((length2 - i16) - iM5033f) + 1);
            }
            for (int i17 = i9; i17 < i14; i17++) {
                this.f9300b[(i17 * 5) + 4] = iM5033f;
            }
            int i18 = this.f9310l;
            if (i18 >= i9) {
                this.f9310l = i18 + i7;
            }
        }
    }

    /* renamed from: q */
    public final void m5044q(int i7, int i8) {
        if (i7 > 0) {
            m5047t(this.f9306h, i8);
            int i9 = this.f9308j;
            int i10 = this.f9309k;
            if (i10 < i7) {
                Object[] objArr = this.f9301c;
                int length = objArr.length;
                int i11 = length - i10;
                int iMax = Math.max(Math.max(length * 2, i11 + i7), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i12 = 0; i12 < iMax; i12++) {
                    objArr2[i12] = null;
                }
                int i13 = iMax - i11;
                AbstractC1444j.m3473Y(objArr, objArr2, 0, 0, i9);
                AbstractC1444j.m3473Y(objArr, objArr2, i9 + i13, i10 + i9, length);
                this.f9301c = objArr2;
                i10 = i13;
            }
            int i14 = this.f9307i;
            if (i14 >= i9) {
                this.f9307i = i14 + i7;
            }
            this.f9308j = i9 + i7;
            this.f9309k = i10 - i7;
        }
    }

    /* renamed from: r */
    public final void m5045r(C2258o1 c2258o1, int i7) {
        AbstractC2253n.m4981w(this.f9311m > 0);
        if (i7 == 0 && this.f9316r == 0 && this.f9299a.f9265d == 0) {
            int[] iArr = c2258o1.f9264c;
            int i8 = iArr[(i7 * 5) + 3];
            int i9 = c2258o1.f9265d;
            if (i8 == i9) {
                int[] iArr2 = this.f9300b;
                Object[] objArr = this.f9301c;
                ArrayList arrayList = this.f9302d;
                HashMap map = this.f9303e;
                Object[] objArr2 = c2258o1.f9266e;
                int i10 = c2258o1.f9267f;
                HashMap map2 = c2258o1.f9272k;
                this.f9300b = iArr;
                this.f9301c = objArr2;
                this.f9302d = c2258o1.f9271j;
                this.f9304f = i9;
                this.f9305g = (iArr.length / 5) - i9;
                this.f9308j = i10;
                this.f9309k = objArr2.length - i10;
                this.f9310l = i9;
                this.f9303e = map2;
                c2258o1.f9264c = iArr2;
                c2258o1.f9265d = 0;
                c2258o1.f9266e = objArr;
                c2258o1.f9267f = 0;
                c2258o1.f9271j = arrayList;
                c2258o1.f9272k = map;
                return;
            }
        }
        C2267r1 c2267r1M5000c = c2258o1.m5000c();
        try {
            AbstractC2253n.m4978t(c2267r1M5000c, i7, this, true, true, false);
        } finally {
            c2267r1M5000c.m5032e();
        }
    }

    /* renamed from: s */
    public final void m5046s(int i7) {
        C2220c c2220c;
        int i8;
        C2220c c2220c2;
        int i9;
        int i10;
        int i11 = this.f9305g;
        int i12 = this.f9304f;
        if (i12 != i7) {
            if (!this.f9302d.isEmpty()) {
                int iM5039l = m5039l() - this.f9305g;
                if (i12 < i7) {
                    for (int iM4968j = AbstractC2253n.m4968j(this.f9302d, i12, iM5039l); iM4968j < this.f9302d.size() && (i9 = (c2220c2 = (C2220c) this.f9302d.get(iM4968j)).f9092a) < 0 && (i10 = i9 + iM5039l) < i7; iM4968j++) {
                        c2220c2.f9092a = i10;
                    }
                } else {
                    for (int iM4968j2 = AbstractC2253n.m4968j(this.f9302d, i7, iM5039l); iM4968j2 < this.f9302d.size() && (i8 = (c2220c = (C2220c) this.f9302d.get(iM4968j2)).f9092a) >= 0; iM4968j2++) {
                        c2220c.f9092a = -(iM5039l - i8);
                    }
                }
            }
            if (i11 > 0) {
                int[] iArr = this.f9300b;
                int i13 = i7 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i7 < i12) {
                    AbstractC1444j.m3472X(i14 + i13, i13, i15, iArr, iArr);
                } else {
                    AbstractC1444j.m3472X(i15, i15 + i14, i13 + i14, iArr, iArr);
                }
            }
            if (i7 < i12) {
                i12 = i7 + i11;
            }
            int iM5039l2 = m5039l();
            AbstractC2253n.m4981w(i12 < iM5039l2);
            while (i12 < iM5039l2) {
                int i16 = (i12 * 5) + 2;
                int i17 = this.f9300b[i16];
                int iM5040m = i17 > -2 ? i17 : (m5040m() + i17) - (-2);
                if (iM5040m >= i7) {
                    iM5040m = -((m5040m() - iM5040m) - (-2));
                }
                if (iM5040m != i17) {
                    this.f9300b[i16] = iM5040m;
                }
                i12++;
                if (i12 == i7) {
                    i12 += i11;
                }
            }
        }
        this.f9304f = i7;
    }

    /* renamed from: t */
    public final void m5047t(int i7, int i8) {
        int i9 = this.f9309k;
        int i10 = this.f9308j;
        int i11 = this.f9310l;
        if (i10 != i7) {
            Object[] objArr = this.f9301c;
            if (i7 < i10) {
                AbstractC1444j.m3473Y(objArr, objArr, i7 + i9, i7, i10);
            } else {
                AbstractC1444j.m3473Y(objArr, objArr, i10, i10 + i9, i7 + i9);
            }
        }
        int iMin = Math.min(i8 + 1, m5040m());
        if (i11 != iMin) {
            int length = this.f9301c.length - i9;
            if (iMin < i11) {
                int iM5041n = m5041n(iMin);
                int iM5041n2 = m5041n(i11);
                int i12 = this.f9304f;
                while (iM5041n < iM5041n2) {
                    int[] iArr = this.f9300b;
                    int i13 = (iM5041n * 5) + 4;
                    int i14 = iArr[i13];
                    if (i14 < 0) {
                        AbstractC2253n.m4974p("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i13] = -((length - i14) + 1);
                    iM5041n++;
                    if (iM5041n == i12) {
                        iM5041n += this.f9305g;
                    }
                }
            } else {
                int iM5041n3 = m5041n(i11);
                int iM5041n4 = m5041n(iMin);
                while (iM5041n3 < iM5041n4) {
                    int[] iArr2 = this.f9300b;
                    int i15 = (iM5041n3 * 5) + 4;
                    int i16 = iArr2[i15];
                    if (i16 >= 0) {
                        AbstractC2253n.m4974p("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i15] = i16 + length + 1;
                    iM5041n3++;
                    if (iM5041n3 == this.f9304f) {
                        iM5041n3 += this.f9305g;
                    }
                }
            }
            this.f9310l = iMin;
        }
        this.f9308j = i7;
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f9316r + " end=" + this.f9317s + " size = " + m5040m() + " gap=" + this.f9304f + '-' + (this.f9304f + this.f9305g) + ')';
    }

    /* renamed from: u */
    public final int m5048u(int[] iArr, int i7) {
        int iM4970l = AbstractC2253n.m4970l(iArr, m5041n(i7));
        return iM4970l > -2 ? iM4970l : (m5040m() + iM4970l) - (-2);
    }

    /* renamed from: v */
    public final void m5049v() {
        boolean z6;
        C2290z0 c2290z0 = this.f9320v;
        if (c2290z0 != null) {
            while (!c2290z0.f9358a.isEmpty()) {
                int iM5063b = c2290z0.m5063b();
                int iM5041n = m5041n(iM5063b);
                int iM5042o = iM5063b + 1;
                int iM5042o2 = m5042o(iM5063b) + iM5063b;
                while (true) {
                    if (iM5042o >= iM5042o2) {
                        z6 = false;
                        break;
                    } else {
                        if ((this.f9300b[(m5041n(iM5042o) * 5) + 1] & 201326592) != 0) {
                            z6 = true;
                            break;
                        }
                        iM5042o += m5042o(iM5042o);
                    }
                }
                if (AbstractC2253n.m4962d(this.f9300b, iM5041n) != z6) {
                    int[] iArr = this.f9300b;
                    int i7 = (iM5041n * 5) + 1;
                    if (z6) {
                        iArr[i7] = iArr[i7] | 67108864;
                    } else {
                        iArr[i7] = iArr[i7] & (-67108865);
                    }
                    int iM5048u = m5048u(iArr, iM5063b);
                    if (iM5048u >= 0) {
                        c2290z0.m5062a(iM5048u);
                    }
                }
            }
        }
    }

    /* renamed from: w */
    public final boolean m5050w() {
        C2220c c2220cM5025D;
        if (this.f9311m != 0) {
            AbstractC2253n.m4974p("Cannot remove group while inserting");
            throw null;
        }
        int i7 = this.f9316r;
        int i8 = this.f9306h;
        int iM5041n = m5041n(this.f9316r);
        int iM4964f = AbstractC2253n.m4964f(this.f9300b, iM5041n) + this.f9316r;
        this.f9316r = iM4964f;
        this.f9306h = m5033f(this.f9300b, m5041n(iM4964f));
        int iM4969k = AbstractC2253n.m4967i(this.f9300b, iM5041n) ? 1 : AbstractC2253n.m4969k(this.f9300b, iM5041n);
        int i9 = this.f9318t;
        HashMap map = this.f9303e;
        if (map != null && (c2220cM5025D = m5025D(i9)) != null) {
        }
        C2290z0 c2290z0 = this.f9320v;
        if (c2290z0 != null) {
            ArrayList arrayList = c2290z0.f9358a;
            while (!arrayList.isEmpty() && ((Number) AbstractC1446l.m3530d0(arrayList)).intValue() >= i7) {
                c2290z0.m5063b();
            }
        }
        boolean zM5051x = m5051x(i7, this.f9316r - i7);
        m5052y(i8, this.f9306h - i8, i7 - 1);
        this.f9316r = i7;
        this.f9306h = i8;
        this.f9312n -= iM4969k;
        return zM5051x;
    }

    /* renamed from: x */
    public final boolean m5051x(int i7, int i8) {
        if (i8 > 0) {
            ArrayList arrayList = this.f9302d;
            m5046s(i7);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f9303e;
                int i9 = i7 + i8;
                int iM4968j = AbstractC2253n.m4968j(this.f9302d, i9, m5039l() - this.f9305g);
                if (iM4968j >= this.f9302d.size()) {
                    iM4968j--;
                }
                int i10 = iM4968j + 1;
                int i11 = 0;
                while (iM4968j >= 0) {
                    C2220c c2220c = (C2220c) this.f9302d.get(iM4968j);
                    int iM5030c = m5030c(c2220c);
                    if (iM5030c < i7) {
                        break;
                    }
                    if (iM5030c < i9) {
                        c2220c.f9092a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i11 == 0) {
                            i11 = iM4968j + 1;
                        }
                        i10 = iM4968j;
                    }
                    iM4968j--;
                }
                z = i10 < i11;
                if (z) {
                    this.f9302d.subList(i10, i11).clear();
                }
            }
            this.f9304f = i7;
            this.f9305g += i8;
            int i12 = this.f9310l;
            if (i12 > i7) {
                this.f9310l = Math.max(i7, i12 - i8);
            }
            int i13 = this.f9317s;
            if (i13 >= this.f9304f) {
                this.f9317s = i13 - i8;
            }
            int i14 = this.f9318t;
            if (i14 >= 0 && AbstractC2253n.m4962d(this.f9300b, m5041n(i14))) {
                m5027F(i14);
            }
        }
        return z;
    }

    /* renamed from: y */
    public final void m5052y(int i7, int i8, int i9) {
        if (i8 > 0) {
            int i10 = this.f9309k;
            int i11 = i7 + i8;
            m5047t(i11, i9);
            this.f9308j = i7;
            this.f9309k = i10 + i8;
            AbstractC1444j.m3476b0(this.f9301c, i7, i11);
            int i12 = this.f9307i;
            if (i12 >= i7) {
                this.f9307i = i12 - i8;
            }
        }
    }

    /* renamed from: z */
    public final void m5053z() {
        int i7 = this.f9317s;
        this.f9316r = i7;
        this.f9306h = m5033f(this.f9300b, m5041n(i7));
    }
}
