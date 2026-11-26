package p164v1;

import java.util.Arrays;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v1.e */
/* loaded from: classes.dex */
public final class C2028e implements Comparable {

    /* renamed from: c */
    public boolean f8054c;

    /* renamed from: g */
    public float f8058g;

    /* renamed from: n */
    public int f8065n;

    /* renamed from: d */
    public int f8055d = -1;

    /* renamed from: e */
    public int f8056e = -1;

    /* renamed from: f */
    public int f8057f = 0;

    /* renamed from: h */
    public boolean f8059h = false;

    /* renamed from: i */
    public final float[] f8060i = new float[9];

    /* renamed from: j */
    public final float[] f8061j = new float[9];

    /* renamed from: k */
    public C2025b[] f8062k = new C2025b[16];

    /* renamed from: l */
    public int f8063l = 0;

    /* renamed from: m */
    public int f8064m = 0;

    public C2028e(int i7) {
        this.f8065n = i7;
    }

    /* renamed from: a */
    public final void m4591a(C2025b c2025b) {
        int i7 = 0;
        while (true) {
            int i8 = this.f8063l;
            if (i7 >= i8) {
                C2025b[] c2025bArr = this.f8062k;
                if (i8 >= c2025bArr.length) {
                    this.f8062k = (C2025b[]) Arrays.copyOf(c2025bArr, c2025bArr.length * 2);
                }
                C2025b[] c2025bArr2 = this.f8062k;
                int i9 = this.f8063l;
                c2025bArr2[i9] = c2025b;
                this.f8063l = i9 + 1;
                return;
            }
            if (this.f8062k[i7] == c2025b) {
                return;
            } else {
                i7++;
            }
        }
    }

    /* renamed from: b */
    public final void m4592b(C2025b c2025b) {
        int i7 = this.f8063l;
        int i8 = 0;
        while (i8 < i7) {
            if (this.f8062k[i8] == c2025b) {
                while (i8 < i7 - 1) {
                    C2025b[] c2025bArr = this.f8062k;
                    int i9 = i8 + 1;
                    c2025bArr[i8] = c2025bArr[i9];
                    i8 = i9;
                }
                this.f8063l--;
                return;
            }
            i8++;
        }
    }

    /* renamed from: c */
    public final void m4593c() {
        this.f8065n = 5;
        this.f8057f = 0;
        this.f8055d = -1;
        this.f8056e = -1;
        this.f8058g = 0.0f;
        this.f8059h = false;
        int i7 = this.f8063l;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f8062k[i8] = null;
        }
        this.f8063l = 0;
        this.f8064m = 0;
        this.f8054c = false;
        Arrays.fill(this.f8061j, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f8055d - ((C2028e) obj).f8055d;
    }

    /* renamed from: d */
    public final void m4594d(C2026c c2026c, float f7) {
        this.f8058g = f7;
        this.f8059h = true;
        int i7 = this.f8063l;
        this.f8056e = -1;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f8062k[i8].m4567h(c2026c, this, false);
        }
        this.f8063l = 0;
    }

    /* renamed from: e */
    public final void m4595e(C2026c c2026c, C2025b c2025b) {
        int i7 = this.f8063l;
        for (int i8 = 0; i8 < i7; i8++) {
            this.f8062k[i8].mo4568i(c2026c, c2025b, false);
        }
        this.f8063l = 0;
    }

    public final String toString() {
        return HttpUrl.FRAGMENT_ENCODE_SET + this.f8055d;
    }
}
