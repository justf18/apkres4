package p164v1;

import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0241u;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v1.a */
/* loaded from: classes.dex */
public final class C2024a {

    /* renamed from: b */
    public final C2025b f8019b;

    /* renamed from: c */
    public final C0241u f8020c;

    /* renamed from: a */
    public int f8018a = 0;

    /* renamed from: d */
    public int f8021d = 8;

    /* renamed from: e */
    public int[] f8022e = new int[8];

    /* renamed from: f */
    public int[] f8023f = new int[8];

    /* renamed from: g */
    public float[] f8024g = new float[8];

    /* renamed from: h */
    public int f8025h = -1;

    /* renamed from: i */
    public int f8026i = -1;

    /* renamed from: j */
    public boolean f8027j = false;

    public C2024a(C2025b c2025b, C0241u c0241u) {
        this.f8019b = c2025b;
        this.f8020c = c0241u;
    }

    /* renamed from: a */
    public final void m4552a(C2028e c2028e, float f7, boolean z6) {
        if (f7 <= -0.001f || f7 >= 0.001f) {
            int i7 = this.f8025h;
            C2025b c2025b = this.f8019b;
            if (i7 == -1) {
                this.f8025h = 0;
                this.f8024g[0] = f7;
                this.f8022e[0] = c2028e.f8055d;
                this.f8023f[0] = -1;
                c2028e.f8064m++;
                c2028e.m4591a(c2025b);
                this.f8018a++;
                if (this.f8027j) {
                    return;
                }
                int i8 = this.f8026i + 1;
                this.f8026i = i8;
                int[] iArr = this.f8022e;
                if (i8 >= iArr.length) {
                    this.f8027j = true;
                    this.f8026i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i9 = -1;
            for (int i10 = 0; i7 != -1 && i10 < this.f8018a; i10++) {
                int i11 = this.f8022e[i7];
                int i12 = c2028e.f8055d;
                if (i11 == i12) {
                    float[] fArr = this.f8024g;
                    float f8 = fArr[i7] + f7;
                    if (f8 > -0.001f && f8 < 0.001f) {
                        f8 = 0.0f;
                    }
                    fArr[i7] = f8;
                    if (f8 == 0.0f) {
                        if (i7 == this.f8025h) {
                            this.f8025h = this.f8023f[i7];
                        } else {
                            int[] iArr2 = this.f8023f;
                            iArr2[i9] = iArr2[i7];
                        }
                        if (z6) {
                            c2028e.m4592b(c2025b);
                        }
                        if (this.f8027j) {
                            this.f8026i = i7;
                        }
                        c2028e.f8064m--;
                        this.f8018a--;
                        return;
                    }
                    return;
                }
                if (i11 < i12) {
                    i9 = i7;
                }
                i7 = this.f8023f[i7];
            }
            int length = this.f8026i;
            int i13 = length + 1;
            if (this.f8027j) {
                int[] iArr3 = this.f8022e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i13;
            }
            int[] iArr4 = this.f8022e;
            if (length >= iArr4.length && this.f8018a < iArr4.length) {
                int i14 = 0;
                while (true) {
                    int[] iArr5 = this.f8022e;
                    if (i14 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i14] == -1) {
                        length = i14;
                        break;
                    }
                    i14++;
                }
            }
            int[] iArr6 = this.f8022e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i15 = this.f8021d * 2;
                this.f8021d = i15;
                this.f8027j = false;
                this.f8026i = length - 1;
                this.f8024g = Arrays.copyOf(this.f8024g, i15);
                this.f8022e = Arrays.copyOf(this.f8022e, this.f8021d);
                this.f8023f = Arrays.copyOf(this.f8023f, this.f8021d);
            }
            this.f8022e[length] = c2028e.f8055d;
            this.f8024g[length] = f7;
            if (i9 != -1) {
                int[] iArr7 = this.f8023f;
                iArr7[length] = iArr7[i9];
                iArr7[i9] = length;
            } else {
                this.f8023f[length] = this.f8025h;
                this.f8025h = length;
            }
            c2028e.f8064m++;
            c2028e.m4591a(c2025b);
            this.f8018a++;
            if (!this.f8027j) {
                this.f8026i++;
            }
            int i16 = this.f8026i;
            int[] iArr8 = this.f8022e;
            if (i16 >= iArr8.length) {
                this.f8027j = true;
                this.f8026i = iArr8.length - 1;
            }
        }
    }

    /* renamed from: b */
    public final void m4553b() {
        int i7 = this.f8025h;
        for (int i8 = 0; i7 != -1 && i8 < this.f8018a; i8++) {
            C2028e c2028e = ((C2028e[]) this.f8020c.f1451f)[this.f8022e[i7]];
            if (c2028e != null) {
                c2028e.m4592b(this.f8019b);
            }
            i7 = this.f8023f[i7];
        }
        this.f8025h = -1;
        this.f8026i = -1;
        this.f8027j = false;
        this.f8018a = 0;
    }

    /* renamed from: c */
    public final float m4554c(C2028e c2028e) {
        int i7 = this.f8025h;
        for (int i8 = 0; i7 != -1 && i8 < this.f8018a; i8++) {
            if (this.f8022e[i7] == c2028e.f8055d) {
                return this.f8024g[i7];
            }
            i7 = this.f8023f[i7];
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final int m4555d() {
        return this.f8018a;
    }

    /* renamed from: e */
    public final C2028e m4556e(int i7) {
        int i8 = this.f8025h;
        for (int i9 = 0; i8 != -1 && i9 < this.f8018a; i9++) {
            if (i9 == i7) {
                return ((C2028e[]) this.f8020c.f1451f)[this.f8022e[i8]];
            }
            i8 = this.f8023f[i8];
        }
        return null;
    }

    /* renamed from: f */
    public final float m4557f(int i7) {
        int i8 = this.f8025h;
        for (int i9 = 0; i8 != -1 && i9 < this.f8018a; i9++) {
            if (i9 == i7) {
                return this.f8024g[i8];
            }
            i8 = this.f8023f[i8];
        }
        return 0.0f;
    }

    /* renamed from: g */
    public final void m4558g(C2028e c2028e, float f7) {
        if (f7 == 0.0f) {
            m4559h(c2028e, true);
            return;
        }
        int i7 = this.f8025h;
        C2025b c2025b = this.f8019b;
        if (i7 == -1) {
            this.f8025h = 0;
            this.f8024g[0] = f7;
            this.f8022e[0] = c2028e.f8055d;
            this.f8023f[0] = -1;
            c2028e.f8064m++;
            c2028e.m4591a(c2025b);
            this.f8018a++;
            if (this.f8027j) {
                return;
            }
            int i8 = this.f8026i + 1;
            this.f8026i = i8;
            int[] iArr = this.f8022e;
            if (i8 >= iArr.length) {
                this.f8027j = true;
                this.f8026i = iArr.length - 1;
                return;
            }
            return;
        }
        int i9 = -1;
        for (int i10 = 0; i7 != -1 && i10 < this.f8018a; i10++) {
            int i11 = this.f8022e[i7];
            int i12 = c2028e.f8055d;
            if (i11 == i12) {
                this.f8024g[i7] = f7;
                return;
            }
            if (i11 < i12) {
                i9 = i7;
            }
            i7 = this.f8023f[i7];
        }
        int length = this.f8026i;
        int i13 = length + 1;
        if (this.f8027j) {
            int[] iArr2 = this.f8022e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i13;
        }
        int[] iArr3 = this.f8022e;
        if (length >= iArr3.length && this.f8018a < iArr3.length) {
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.f8022e;
                if (i14 >= iArr4.length) {
                    break;
                }
                if (iArr4[i14] == -1) {
                    length = i14;
                    break;
                }
                i14++;
            }
        }
        int[] iArr5 = this.f8022e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i15 = this.f8021d * 2;
            this.f8021d = i15;
            this.f8027j = false;
            this.f8026i = length - 1;
            this.f8024g = Arrays.copyOf(this.f8024g, i15);
            this.f8022e = Arrays.copyOf(this.f8022e, this.f8021d);
            this.f8023f = Arrays.copyOf(this.f8023f, this.f8021d);
        }
        this.f8022e[length] = c2028e.f8055d;
        this.f8024g[length] = f7;
        if (i9 != -1) {
            int[] iArr6 = this.f8023f;
            iArr6[length] = iArr6[i9];
            iArr6[i9] = length;
        } else {
            this.f8023f[length] = this.f8025h;
            this.f8025h = length;
        }
        c2028e.f8064m++;
        c2028e.m4591a(c2025b);
        int i16 = this.f8018a + 1;
        this.f8018a = i16;
        if (!this.f8027j) {
            this.f8026i++;
        }
        int[] iArr7 = this.f8022e;
        if (i16 >= iArr7.length) {
            this.f8027j = true;
        }
        if (this.f8026i >= iArr7.length) {
            this.f8027j = true;
            this.f8026i = iArr7.length - 1;
        }
    }

    /* renamed from: h */
    public final float m4559h(C2028e c2028e, boolean z6) {
        int i7 = this.f8025h;
        if (i7 == -1) {
            return 0.0f;
        }
        int i8 = 0;
        int i9 = -1;
        while (i7 != -1 && i8 < this.f8018a) {
            if (this.f8022e[i7] == c2028e.f8055d) {
                if (i7 == this.f8025h) {
                    this.f8025h = this.f8023f[i7];
                } else {
                    int[] iArr = this.f8023f;
                    iArr[i9] = iArr[i7];
                }
                if (z6) {
                    c2028e.m4592b(this.f8019b);
                }
                c2028e.f8064m--;
                this.f8018a--;
                this.f8022e[i7] = -1;
                if (this.f8027j) {
                    this.f8026i = i7;
                }
                return this.f8024g[i7];
            }
            i8++;
            i9 = i7;
            i7 = this.f8023f[i7];
        }
        return 0.0f;
    }

    public final String toString() {
        int i7 = this.f8025h;
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        for (int i8 = 0; i7 != -1 && i8 < this.f8018a; i8++) {
            str = (AbstractC0068h.m150j(str, " -> ") + this.f8024g[i7] + " : ") + ((C2028e[]) this.f8020c.f1451f)[this.f8022e[i7]];
            i7 = this.f8023f[i7];
        }
        return str;
    }
}
