package p164v1;

import androidx.compose.p008ui.platform.C0170o2;
import androidx.recyclerview.widget.C0385p;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v1.d */
/* loaded from: classes.dex */
public final class C2027d extends C2025b {

    /* renamed from: f */
    public C2028e[] f8050f;

    /* renamed from: g */
    public C2028e[] f8051g;

    /* renamed from: h */
    public int f8052h;

    /* renamed from: i */
    public C0170o2 f8053i;

    @Override // p164v1.C2025b
    /* renamed from: d */
    public final C2028e mo4563d(boolean[] zArr) {
        int i7 = -1;
        for (int i8 = 0; i8 < this.f8052h; i8++) {
            C2028e[] c2028eArr = this.f8050f;
            C2028e c2028e = c2028eArr[i8];
            if (!zArr[c2028e.f8055d]) {
                C0170o2 c0170o2 = this.f8053i;
                c0170o2.f862d = c2028e;
                int i9 = 8;
                if (i7 == -1) {
                    while (i9 >= 0) {
                        float f7 = ((C2028e) c0170o2.f862d).f8061j[i9];
                        if (f7 <= 0.0f) {
                            if (f7 < 0.0f) {
                                i7 = i8;
                                break;
                            }
                            i9--;
                        }
                    }
                } else {
                    C2028e c2028e2 = c2028eArr[i7];
                    while (true) {
                        if (i9 >= 0) {
                            float f8 = c2028e2.f8061j[i9];
                            float f9 = ((C2028e) c0170o2.f862d).f8061j[i9];
                            if (f9 == f8) {
                                i9--;
                            } else if (f9 < f8) {
                            }
                        }
                    }
                }
            }
        }
        if (i7 == -1) {
            return null;
        }
        return this.f8050f[i7];
    }

    @Override // p164v1.C2025b
    /* renamed from: e */
    public final boolean mo4564e() {
        return this.f8052h == 0;
    }

    @Override // p164v1.C2025b
    /* renamed from: i */
    public final void mo4568i(C2026c c2026c, C2025b c2025b, boolean z6) {
        C2028e c2028e = c2025b.f8028a;
        if (c2028e == null) {
            return;
        }
        float[] fArr = c2028e.f8061j;
        C2024a c2024a = c2025b.f8031d;
        int iM4555d = c2024a.m4555d();
        for (int i7 = 0; i7 < iM4555d; i7++) {
            C2028e c2028eM4556e = c2024a.m4556e(i7);
            float fM4557f = c2024a.m4557f(i7);
            C0170o2 c0170o2 = this.f8053i;
            c0170o2.f862d = c2028eM4556e;
            if (c2028eM4556e.f8054c) {
                boolean z7 = true;
                for (int i8 = 0; i8 < 9; i8++) {
                    float[] fArr2 = ((C2028e) c0170o2.f862d).f8061j;
                    float f7 = (fArr[i8] * fM4557f) + fArr2[i8];
                    fArr2[i8] = f7;
                    if (Math.abs(f7) < 1.0E-4f) {
                        ((C2028e) c0170o2.f862d).f8061j[i8] = 0.0f;
                    } else {
                        z7 = false;
                    }
                }
                if (z7) {
                    ((C2027d) c0170o2.f863e).m4590k((C2028e) c0170o2.f862d);
                }
            } else {
                for (int i9 = 0; i9 < 9; i9++) {
                    float f8 = fArr[i9];
                    if (f8 != 0.0f) {
                        float f9 = f8 * fM4557f;
                        if (Math.abs(f9) < 1.0E-4f) {
                            f9 = 0.0f;
                        }
                        ((C2028e) c0170o2.f862d).f8061j[i9] = f9;
                    } else {
                        ((C2028e) c0170o2.f862d).f8061j[i9] = 0.0f;
                    }
                }
                m4589j(c2028eM4556e);
            }
            this.f8029b = (c2025b.f8029b * fM4557f) + this.f8029b;
        }
        m4590k(c2028e);
    }

    /* renamed from: j */
    public final void m4589j(C2028e c2028e) {
        int i7;
        int i8 = this.f8052h + 1;
        C2028e[] c2028eArr = this.f8050f;
        if (i8 > c2028eArr.length) {
            C2028e[] c2028eArr2 = (C2028e[]) Arrays.copyOf(c2028eArr, c2028eArr.length * 2);
            this.f8050f = c2028eArr2;
            this.f8051g = (C2028e[]) Arrays.copyOf(c2028eArr2, c2028eArr2.length * 2);
        }
        C2028e[] c2028eArr3 = this.f8050f;
        int i9 = this.f8052h;
        c2028eArr3[i9] = c2028e;
        int i10 = i9 + 1;
        this.f8052h = i10;
        if (i10 > 1 && c2028eArr3[i9].f8055d > c2028e.f8055d) {
            int i11 = 0;
            while (true) {
                i7 = this.f8052h;
                if (i11 >= i7) {
                    break;
                }
                this.f8051g[i11] = this.f8050f[i11];
                i11++;
            }
            Arrays.sort(this.f8051g, 0, i7, new C0385p(6));
            for (int i12 = 0; i12 < this.f8052h; i12++) {
                this.f8050f[i12] = this.f8051g[i12];
            }
        }
        c2028e.f8054c = true;
        c2028e.m4591a(this);
    }

    /* renamed from: k */
    public final void m4590k(C2028e c2028e) {
        int i7 = 0;
        while (i7 < this.f8052h) {
            if (this.f8050f[i7] == c2028e) {
                while (true) {
                    int i8 = this.f8052h;
                    if (i7 >= i8 - 1) {
                        this.f8052h = i8 - 1;
                        c2028e.f8054c = false;
                        return;
                    } else {
                        C2028e[] c2028eArr = this.f8050f;
                        int i9 = i7 + 1;
                        c2028eArr[i7] = c2028eArr[i9];
                        i7 = i9;
                    }
                }
            } else {
                i7++;
            }
        }
    }

    @Override // p164v1.C2025b
    public final String toString() {
        C0170o2 c0170o2 = this.f8053i;
        String str = " goal -> (" + this.f8029b + ") : ";
        for (int i7 = 0; i7 < this.f8052h; i7++) {
            c0170o2.f862d = this.f8050f[i7];
            str = str + c0170o2 + " ";
        }
        return str;
    }
}
