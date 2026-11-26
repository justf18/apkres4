package p027d2;

import java.util.Arrays;
import okhttp3.internal.p118ws.WebSocketProtocol;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.h */
/* loaded from: classes.dex */
public final class C0704h {

    /* renamed from: a */
    public int[] f4432a;

    /* renamed from: b */
    public int[] f4433b;

    /* renamed from: c */
    public int f4434c;

    /* renamed from: d */
    public int[] f4435d;

    /* renamed from: e */
    public float[] f4436e;

    /* renamed from: f */
    public int f4437f;

    /* renamed from: g */
    public int[] f4438g;

    /* renamed from: h */
    public String[] f4439h;

    /* renamed from: i */
    public int f4440i;

    /* renamed from: j */
    public int[] f4441j;

    /* renamed from: k */
    public boolean[] f4442k;

    /* renamed from: l */
    public int f4443l;

    /* renamed from: a */
    public final void m2252a(int i7, float f7) {
        int i8 = this.f4437f;
        int[] iArr = this.f4435d;
        if (i8 >= iArr.length) {
            this.f4435d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f4436e;
            this.f4436e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f4435d;
        int i9 = this.f4437f;
        iArr2[i9] = i7;
        float[] fArr2 = this.f4436e;
        this.f4437f = i9 + 1;
        fArr2[i9] = f7;
    }

    /* renamed from: b */
    public final void m2253b(int i7, int i8) {
        int i9 = this.f4434c;
        int[] iArr = this.f4432a;
        if (i9 >= iArr.length) {
            this.f4432a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f4433b;
            this.f4433b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f4432a;
        int i10 = this.f4434c;
        iArr3[i10] = i7;
        int[] iArr4 = this.f4433b;
        this.f4434c = i10 + 1;
        iArr4[i10] = i8;
    }

    /* renamed from: c */
    public final void m2254c(int i7, String str) {
        int i8 = this.f4440i;
        int[] iArr = this.f4438g;
        if (i8 >= iArr.length) {
            this.f4438g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f4439h;
            this.f4439h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f4438g;
        int i9 = this.f4440i;
        iArr2[i9] = i7;
        String[] strArr2 = this.f4439h;
        this.f4440i = i9 + 1;
        strArr2[i9] = str;
    }

    /* renamed from: d */
    public final void m2255d(int i7, boolean z6) {
        int i8 = this.f4443l;
        int[] iArr = this.f4441j;
        if (i8 >= iArr.length) {
            this.f4441j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f4442k;
            this.f4442k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f4441j;
        int i9 = this.f4443l;
        iArr2[i9] = i7;
        boolean[] zArr2 = this.f4442k;
        this.f4443l = i9 + 1;
        zArr2[i9] = z6;
    }

    /* renamed from: e */
    public final void m2256e(C0705i c0705i) {
        for (int i7 = 0; i7 < this.f4434c; i7++) {
            int i8 = this.f4432a[i7];
            int i9 = this.f4433b[i7];
            if (i8 == 6) {
                c0705i.f4448e.f4456D = i9;
            } else if (i8 == 7) {
                c0705i.f4448e.f4457E = i9;
            } else if (i8 == 8) {
                c0705i.f4448e.f4463K = i9;
            } else if (i8 == 27) {
                c0705i.f4448e.f4458F = i9;
            } else if (i8 == 28) {
                c0705i.f4448e.f4460H = i9;
            } else if (i8 == 41) {
                c0705i.f4448e.f4475W = i9;
            } else if (i8 == 42) {
                c0705i.f4448e.f4476X = i9;
            } else if (i8 == 61) {
                c0705i.f4448e.f4453A = i9;
            } else if (i8 == 62) {
                c0705i.f4448e.f4454B = i9;
            } else if (i8 == 72) {
                c0705i.f4448e.f4492g0 = i9;
            } else if (i8 == 73) {
                c0705i.f4448e.f4494h0 = i9;
            } else if (i8 == 88) {
                c0705i.f4447d.f4533l = i9;
            } else if (i8 == 89) {
                c0705i.f4447d.f4534m = i9;
            } else if (i8 == 2) {
                c0705i.f4448e.f4462J = i9;
            } else if (i8 == 31) {
                c0705i.f4448e.f4464L = i9;
            } else if (i8 == 34) {
                c0705i.f4448e.f4461I = i9;
            } else if (i8 == 38) {
                c0705i.f4444a = i9;
            } else if (i8 == 64) {
                c0705i.f4447d.f4523b = i9;
            } else if (i8 == 66) {
                c0705i.f4447d.f4527f = i9;
            } else if (i8 == 76) {
                c0705i.f4447d.f4526e = i9;
            } else if (i8 == 78) {
                c0705i.f4446c.f4537c = i9;
            } else if (i8 == 97) {
                c0705i.f4448e.f4510p0 = i9;
            } else if (i8 == 93) {
                c0705i.f4448e.f4465M = i9;
            } else if (i8 != 94) {
                switch (i8) {
                    case 11:
                        c0705i.f4448e.f4469Q = i9;
                        break;
                    case 12:
                        c0705i.f4448e.f4470R = i9;
                        break;
                    case 13:
                        c0705i.f4448e.f4466N = i9;
                        break;
                    case 14:
                        c0705i.f4448e.f4468P = i9;
                        break;
                    case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                        c0705i.f4448e.f4471S = i9;
                        break;
                    case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                        c0705i.f4448e.f4467O = i9;
                        break;
                    case 17:
                        c0705i.f4448e.f4487e = i9;
                        break;
                    case 18:
                        c0705i.f4448e.f4489f = i9;
                        break;
                    default:
                        switch (i8) {
                            case 21:
                                c0705i.f4448e.f4485d = i9;
                                break;
                            case 22:
                                c0705i.f4446c.f4536b = i9;
                                break;
                            case 23:
                                c0705i.f4448e.f4483c = i9;
                                break;
                            case 24:
                                c0705i.f4448e.f4459G = i9;
                                break;
                            default:
                                switch (i8) {
                                    case 54:
                                        c0705i.f4448e.f4477Y = i9;
                                        break;
                                    case 55:
                                        c0705i.f4448e.f4478Z = i9;
                                        break;
                                    case 56:
                                        c0705i.f4448e.f4480a0 = i9;
                                        break;
                                    case 57:
                                        c0705i.f4448e.f4482b0 = i9;
                                        break;
                                    case 58:
                                        c0705i.f4448e.f4484c0 = i9;
                                        break;
                                    case 59:
                                        c0705i.f4448e.f4486d0 = i9;
                                        break;
                                    default:
                                        switch (i8) {
                                            case 82:
                                                c0705i.f4447d.f4524c = i9;
                                                break;
                                            case 83:
                                                c0705i.f4449f.f4549i = i9;
                                                break;
                                            case 84:
                                                c0705i.f4447d.f4531j = i9;
                                                break;
                                        }
                                }
                        }
                }
            } else {
                c0705i.f4448e.f4472T = i9;
            }
        }
        for (int i10 = 0; i10 < this.f4437f; i10++) {
            int i11 = this.f4435d[i10];
            float f7 = this.f4436e[i10];
            if (i11 == 19) {
                c0705i.f4448e.f4491g = f7;
            } else if (i11 == 20) {
                c0705i.f4448e.f4518x = f7;
            } else if (i11 == 37) {
                c0705i.f4448e.f4519y = f7;
            } else if (i11 == 60) {
                c0705i.f4449f.f4542b = f7;
            } else if (i11 == 63) {
                c0705i.f4448e.f4455C = f7;
            } else if (i11 == 79) {
                c0705i.f4447d.f4528g = f7;
            } else if (i11 == 85) {
                c0705i.f4447d.f4530i = f7;
            } else if (i11 == 39) {
                c0705i.f4448e.f4474V = f7;
            } else if (i11 != 40) {
                switch (i11) {
                    case 43:
                        c0705i.f4446c.f4538d = f7;
                        break;
                    case 44:
                        C0709m c0709m = c0705i.f4449f;
                        c0709m.f4554n = f7;
                        c0709m.f4553m = true;
                        break;
                    case 45:
                        c0705i.f4449f.f4543c = f7;
                        break;
                    case 46:
                        c0705i.f4449f.f4544d = f7;
                        break;
                    case 47:
                        c0705i.f4449f.f4545e = f7;
                        break;
                    case 48:
                        c0705i.f4449f.f4546f = f7;
                        break;
                    case 49:
                        c0705i.f4449f.f4547g = f7;
                        break;
                    case 50:
                        c0705i.f4449f.f4548h = f7;
                        break;
                    case 51:
                        c0705i.f4449f.f4550j = f7;
                        break;
                    case 52:
                        c0705i.f4449f.f4551k = f7;
                        break;
                    case 53:
                        c0705i.f4449f.f4552l = f7;
                        break;
                    default:
                        switch (i11) {
                            case 67:
                                c0705i.f4447d.f4529h = f7;
                                break;
                            case 68:
                                c0705i.f4446c.f4539e = f7;
                                break;
                            case 69:
                                c0705i.f4448e.f4488e0 = f7;
                                break;
                            case 70:
                                c0705i.f4448e.f4490f0 = f7;
                                break;
                        }
                }
            } else {
                c0705i.f4448e.f4473U = f7;
            }
        }
        for (int i12 = 0; i12 < this.f4440i; i12++) {
            int i13 = this.f4438g[i12];
            String str = this.f4439h[i12];
            if (i13 == 5) {
                c0705i.f4448e.f4520z = str;
            } else if (i13 == 65) {
                c0705i.f4447d.f4525d = str;
            } else if (i13 == 74) {
                C0706j c0706j = c0705i.f4448e;
                c0706j.f4500k0 = str;
                c0706j.f4498j0 = null;
            } else if (i13 == 77) {
                c0705i.f4448e.f4502l0 = str;
            } else if (i13 == 90) {
                c0705i.f4447d.f4532k = str;
            }
        }
        for (int i14 = 0; i14 < this.f4443l; i14++) {
            int i15 = this.f4441j[i14];
            boolean z6 = this.f4442k[i14];
            if (i15 == 44) {
                c0705i.f4449f.f4553m = z6;
            } else if (i15 == 75) {
                c0705i.f4448e.f4508o0 = z6;
            } else if (i15 == 80) {
                c0705i.f4448e.f4504m0 = z6;
            } else if (i15 == 81) {
                c0705i.f4448e.f4506n0 = z6;
            }
        }
    }
}
