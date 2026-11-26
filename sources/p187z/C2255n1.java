package p187z;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.n1 */
/* loaded from: classes.dex */
public final class C2255n1 {

    /* renamed from: a */
    public final C2258o1 f9252a;

    /* renamed from: b */
    public final int[] f9253b;

    /* renamed from: c */
    public final int f9254c;

    /* renamed from: d */
    public final Object[] f9255d;

    /* renamed from: e */
    public final int f9256e;

    /* renamed from: f */
    public boolean f9257f;

    /* renamed from: g */
    public int f9258g;

    /* renamed from: h */
    public int f9259h;

    /* renamed from: i */
    public int f9260i;

    /* renamed from: j */
    public int f9261j;

    /* renamed from: k */
    public int f9262k;

    /* renamed from: l */
    public int f9263l;

    public C2255n1(C2258o1 c2258o1) {
        this.f9252a = c2258o1;
        this.f9253b = c2258o1.f9264c;
        int i7 = c2258o1.f9265d;
        this.f9254c = i7;
        this.f9255d = c2258o1.f9266e;
        this.f9256e = c2258o1.f9267f;
        this.f9259h = i7;
        this.f9260i = -1;
    }

    /* renamed from: a */
    public final C2220c m4985a(int i7) {
        ArrayList arrayList = this.f9252a.f9271j;
        int iM4982x = AbstractC2253n.m4982x(arrayList, i7, this.f9254c);
        if (iM4982x >= 0) {
            return (C2220c) arrayList.get(iM4982x);
        }
        C2220c c2220c = new C2220c(i7);
        arrayList.add(-(iM4982x + 1), c2220c);
        return c2220c;
    }

    /* renamed from: b */
    public final Object m4986b(int[] iArr, int i7) {
        int length;
        if (!AbstractC2253n.m4965g(iArr, i7)) {
            return C2244k.f9192a;
        }
        int i8 = i7 * 5;
        if (i8 >= iArr.length) {
            length = iArr.length;
        } else {
            int i9 = iArr[i8 + 4];
            int i10 = 1;
            switch (iArr[i8 + 1] >> 29) {
                case 0:
                    i10 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
            length = i10 + i9;
        }
        return this.f9255d[length];
    }

    /* renamed from: c */
    public final void m4987c() {
        this.f9257f = true;
        C2258o1 c2258o1 = this.f9252a;
        int i7 = c2258o1.f9268g;
        if (i7 > 0) {
            c2258o1.f9268g = i7 - 1;
        } else {
            AbstractC2253n.m4974p("Unexpected reader close()");
            throw null;
        }
    }

    /* renamed from: d */
    public final void m4988d() {
        if (this.f9261j == 0) {
            if (this.f9258g != this.f9259h) {
                AbstractC2253n.m4974p("endGroup() not called at the end of a group");
                throw null;
            }
            int i7 = (this.f9260i * 5) + 2;
            int[] iArr = this.f9253b;
            int i8 = iArr[i7];
            this.f9260i = i8;
            this.f9259h = i8 < 0 ? this.f9254c : i8 + iArr[(i8 * 5) + 3];
        }
    }

    /* renamed from: e */
    public final Object m4989e() {
        int i7 = this.f9258g;
        if (i7 < this.f9259h) {
            return m4986b(this.f9253b, i7);
        }
        return 0;
    }

    /* renamed from: f */
    public final Object m4990f(int i7, int i8) {
        int[] iArr = this.f9253b;
        int iM4971m = AbstractC2253n.m4971m(iArr, i7);
        int i9 = i7 + 1;
        int i10 = iM4971m + i8;
        return i10 < (i9 < this.f9254c ? iArr[(i9 * 5) + 4] : this.f9256e) ? this.f9255d[i10] : C2244k.f9192a;
    }

    /* renamed from: g */
    public final Object m4991g() {
        int i7;
        if (this.f9261j > 0 || (i7 = this.f9262k) >= this.f9263l) {
            return C2244k.f9192a;
        }
        this.f9262k = i7 + 1;
        return this.f9255d[i7];
    }

    /* renamed from: h */
    public final Object m4992h(int i7) {
        int[] iArr = this.f9253b;
        if (!AbstractC2253n.m4967i(iArr, i7)) {
            return null;
        }
        if (!AbstractC2253n.m4967i(iArr, i7)) {
            return C2244k.f9192a;
        }
        return this.f9255d[iArr[(i7 * 5) + 4]];
    }

    /* renamed from: i */
    public final Object m4993i(int[] iArr, int i7) {
        if (!AbstractC2253n.m4966h(iArr, i7)) {
            return null;
        }
        int i8 = i7 * 5;
        int i9 = iArr[i8 + 4];
        int i10 = 1;
        switch (iArr[i8 + 1] >> 30) {
            case 0:
                i10 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        return this.f9255d[i10 + i9];
    }

    /* renamed from: j */
    public final void m4994j(int i7) {
        if (this.f9261j != 0) {
            AbstractC2253n.m4974p("Cannot reposition while in an empty region");
            throw null;
        }
        this.f9258g = i7;
        int[] iArr = this.f9253b;
        int i8 = this.f9254c;
        int i9 = i7 < i8 ? iArr[(i7 * 5) + 2] : -1;
        this.f9260i = i9;
        if (i9 < 0) {
            this.f9259h = i8;
        } else {
            this.f9259h = iArr[(i9 * 5) + 3] + i9;
        }
        this.f9262k = 0;
        this.f9263l = 0;
    }

    /* renamed from: k */
    public final int m4995k() {
        if (this.f9261j != 0) {
            AbstractC2253n.m4974p("Cannot skip while in an empty region");
            throw null;
        }
        int i7 = this.f9258g;
        int[] iArr = this.f9253b;
        int iM4969k = AbstractC2253n.m4967i(iArr, i7) ? 1 : AbstractC2253n.m4969k(iArr, this.f9258g);
        int i8 = this.f9258g;
        this.f9258g = iArr[(i8 * 5) + 3] + i8;
        return iM4969k;
    }

    /* renamed from: l */
    public final void m4996l() {
        if (this.f9261j == 0) {
            this.f9258g = this.f9259h;
        } else {
            AbstractC2253n.m4974p("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
    }

    /* renamed from: m */
    public final void m4997m() {
        if (this.f9261j <= 0) {
            int i7 = this.f9260i;
            int i8 = this.f9258g;
            int[] iArr = this.f9253b;
            if (AbstractC2253n.m4970l(iArr, i8) != i7) {
                throw new IllegalArgumentException("Invalid slot table detected");
            }
            this.f9260i = i8;
            this.f9259h = AbstractC2253n.m4964f(iArr, i8) + i8;
            int i9 = i8 + 1;
            this.f9258g = i9;
            this.f9262k = AbstractC2253n.m4971m(iArr, i8);
            this.f9263l = i8 >= this.f9254c + (-1) ? this.f9256e : AbstractC2253n.m4963e(iArr, i9);
        }
    }

    public final String toString() {
        int i7;
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f9258g);
        sb.append(", key=");
        int i8 = this.f9258g;
        if (i8 < this.f9259h) {
            i7 = this.f9253b[i8 * 5];
        } else {
            i7 = 0;
        }
        sb.append(i7);
        sb.append(", parent=");
        sb.append(this.f9260i);
        sb.append(", end=");
        sb.append(this.f9259h);
        sb.append(')');
        return sb.toString();
    }
}
