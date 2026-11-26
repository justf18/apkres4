package p090l2;

import android.graphics.Path;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.f */
/* loaded from: classes.dex */
public final class C1356f {

    /* renamed from: a */
    public char f6534a;

    /* renamed from: b */
    public float[] f6535b;

    /* renamed from: a */
    public static void m3336a(Path path, float f7, float f8, float f9, float f10, float f11, float f12, float f13, boolean z6, boolean z7) {
        double d7;
        double d8;
        double radians = Math.toRadians(f13);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d9 = f7;
        double d10 = f8;
        double d11 = f11;
        double d12 = ((d10 * dSin) + (d9 * dCos)) / d11;
        double d13 = f12;
        double d14 = ((d10 * dCos) + ((-f7) * dSin)) / d13;
        double d15 = f10;
        double d16 = ((d15 * dSin) + (f9 * dCos)) / d11;
        double d17 = ((d15 * dCos) + ((-f9) * dSin)) / d13;
        double d18 = d12 - d16;
        double d19 = d14 - d17;
        double d20 = (d12 + d16) / 2.0d;
        double d21 = (d14 + d17) / 2.0d;
        double d22 = (d19 * d19) + (d18 * d18);
        if (d22 == 0.0d) {
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            float fSqrt = (float) (Math.sqrt(d22) / 1.99999d);
            m3336a(path, f7, f8, f9, f10, f11 * fSqrt, fSqrt * f12, f13, z6, z7);
            return;
        }
        double dSqrt = Math.sqrt(d23);
        double d24 = d18 * dSqrt;
        double d25 = dSqrt * d19;
        if (z6 == z7) {
            d7 = d20 - d25;
            d8 = d21 + d24;
        } else {
            d7 = d20 + d25;
            d8 = d21 - d24;
        }
        double dAtan2 = Math.atan2(d14 - d8, d12 - d7);
        double dAtan22 = Math.atan2(d17 - d8, d16 - d7) - dAtan2;
        if (z7 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d26 = d7 * d11;
        double d27 = d8 * d13;
        double d28 = (d26 * dCos) - (d27 * dSin);
        double d29 = (d27 * dCos) + (d26 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d30 = -d11;
        double d31 = d30 * dCos2;
        double d32 = d13 * dSin2;
        double d33 = (d31 * dSin3) - (d32 * dCos3);
        double d34 = d30 * dSin2;
        double d35 = d13 * dCos2;
        double d36 = dAtan22 / iCeil;
        double d37 = (dCos3 * d35) + (dSin3 * d34);
        int i7 = 0;
        double d38 = d9;
        double d39 = d10;
        double d40 = dAtan2;
        while (i7 < iCeil) {
            double d41 = d40 + d36;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            double d42 = d36;
            double d43 = (((d11 * dCos2) * dCos4) + d28) - (d32 * dSin4);
            double d44 = d28;
            double d45 = (d35 * dSin4) + (d11 * dSin2 * dCos4) + d29;
            double d46 = (d31 * dSin4) - (d32 * dCos4);
            double d47 = (dCos4 * d35) + (dSin4 * d34);
            double d48 = d41 - d40;
            double dTan = Math.tan(d48 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d48)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d33 * dSqrt2) + d38), (float) ((d37 * dSqrt2) + d39), (float) (d43 - (dSqrt2 * d46)), (float) (d45 - (dSqrt2 * d47)), (float) d43, (float) d45);
            i7++;
            d39 = d45;
            iCeil = iCeil;
            d34 = d34;
            dCos2 = dCos2;
            d40 = d41;
            d37 = d47;
            d33 = d46;
            d28 = d44;
            d38 = d43;
            d36 = d42;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m3337b(C1356f[] c1356fArr, Path path) {
        int i7;
        int i8;
        float[] fArr;
        int i9;
        char c7;
        float f7;
        float f8;
        float[] fArr2;
        boolean z6;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        Path path2 = path;
        int i10 = 6;
        float[] fArr3 = new float[6];
        int i11 = 0;
        char c8 = 'm';
        int i12 = 0;
        while (i12 < c1356fArr.length) {
            C1356f c1356f = c1356fArr[i12];
            char c9 = c1356f.f6534a;
            float[] fArr4 = c1356f.f6535b;
            float f18 = fArr3[i11];
            float f19 = fArr3[1];
            float f20 = fArr3[2];
            float f21 = fArr3[3];
            float f22 = fArr3[4];
            float f23 = fArr3[5];
            switch (c9) {
                case 'A':
                case 'a':
                    i7 = 7;
                    break;
                case 'C':
                case 'c':
                    i7 = i10;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i7 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i7 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f22, f23);
                    f18 = f22;
                    f20 = f18;
                    f19 = f23;
                    f21 = f19;
                default:
                    i7 = 2;
                    break;
            }
            float f24 = f19;
            float f25 = f22;
            float f26 = f23;
            float f27 = f18;
            int i13 = i11;
            while (i13 < fArr4.length) {
                if (c9 == 'A') {
                    i8 = i13;
                    fArr = fArr4;
                    i9 = i11;
                    float f28 = f24;
                    c7 = c9;
                    int i14 = i8 + 5;
                    int i15 = i8 + 6;
                    m3336a(path, f27, f28, fArr[i14], fArr[i15], fArr[i8], fArr[i8 + 1], fArr[i8 + 2], fArr[i8 + 3] != 0.0f ? 1 : i9, fArr[i8 + 4] != 0.0f ? 1 : i9);
                    f20 = fArr[i14];
                    f27 = f20;
                    f7 = fArr[i15];
                    f21 = f7;
                } else if (c9 == 'C') {
                    i8 = i13;
                    c7 = c9;
                    fArr = fArr4;
                    i9 = i11;
                    int i16 = i8 + 2;
                    int i17 = i8 + 3;
                    int i18 = i8 + 4;
                    int i19 = i8 + 5;
                    path2.cubicTo(fArr[i8], fArr[i8 + 1], fArr[i16], fArr[i17], fArr[i18], fArr[i19]);
                    float f29 = fArr[i18];
                    float f30 = fArr[i19];
                    f27 = f29;
                    f20 = fArr[i16];
                    f21 = fArr[i17];
                    f7 = f30;
                } else if (c9 != 'H') {
                    if (c9 != 'Q') {
                        i9 = i11;
                        if (c9 == 'V') {
                            i8 = i13;
                            c7 = c9;
                            fArr = fArr4;
                            path2.lineTo(f27, fArr[i8]);
                            f7 = fArr[i8];
                        } else if (c9 != 'a') {
                            if (c9 == 'c') {
                                i8 = i13;
                                int i20 = i8 + 2;
                                int i21 = i8 + 3;
                                int i22 = i8 + 4;
                                int i23 = i8 + 5;
                                path2.rCubicTo(fArr4[i8], fArr4[i8 + 1], fArr4[i20], fArr4[i21], fArr4[i22], fArr4[i23]);
                                float f31 = fArr4[i20] + f27;
                                float f32 = f24 + fArr4[i21];
                                f27 += fArr4[i22];
                                f24 += fArr4[i23];
                                f20 = f31;
                                f21 = f32;
                            } else if (c9 != 'h') {
                                if (c9 != 'q') {
                                    if (c9 != 'v') {
                                        if (c9 == 'L') {
                                            i8 = i13;
                                            int i24 = i8 + 1;
                                            path2.lineTo(fArr4[i8], fArr4[i24]);
                                            f13 = fArr4[i8];
                                            f7 = fArr4[i24];
                                        } else if (c9 == 'M') {
                                            i8 = i13;
                                            f13 = fArr4[i8];
                                            f7 = fArr4[i8 + 1];
                                            if (i8 > 0) {
                                                path2.lineTo(f13, f7);
                                            } else {
                                                path2.moveTo(f13, f7);
                                                f27 = f13;
                                                f25 = f27;
                                                f26 = f7;
                                                c7 = c9;
                                                fArr = fArr4;
                                            }
                                        } else if (c9 == 'S') {
                                            i8 = i13;
                                            if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                f27 = (f27 * 2.0f) - f20;
                                                f24 = (f24 * 2.0f) - f21;
                                            }
                                            float f33 = f27;
                                            int i25 = i8 + 1;
                                            int i26 = i8 + 2;
                                            int i27 = i8 + 3;
                                            path2.cubicTo(f33, f24, fArr4[i8], fArr4[i25], fArr4[i26], fArr4[i27]);
                                            f8 = fArr4[i8];
                                            f21 = fArr4[i25];
                                            f27 = fArr4[i26];
                                            f7 = fArr4[i27];
                                            c7 = c9;
                                            fArr = fArr4;
                                        } else if (c9 == 'T') {
                                            i8 = i13;
                                            if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                f27 = (f27 * 2.0f) - f20;
                                                f24 = (f24 * 2.0f) - f21;
                                            }
                                            float f34 = f24;
                                            int i28 = i8 + 1;
                                            path2.quadTo(f27, f34, fArr4[i8], fArr4[i28]);
                                            f21 = f34;
                                            c7 = c9;
                                            fArr = fArr4;
                                            f20 = f27;
                                            f27 = fArr4[i8];
                                            f7 = fArr4[i28];
                                        } else if (c9 == 'l') {
                                            i8 = i13;
                                            int i29 = i8 + 1;
                                            path2.rLineTo(fArr4[i8], fArr4[i29]);
                                            f27 += fArr4[i8];
                                            f12 = fArr4[i29];
                                        } else if (c9 == 'm') {
                                            i8 = i13;
                                            float f35 = fArr4[i8];
                                            f27 += f35;
                                            float f36 = fArr4[i8 + 1];
                                            f24 += f36;
                                            if (i8 > 0) {
                                                path2.rLineTo(f35, f36);
                                            } else {
                                                path2.rMoveTo(f35, f36);
                                                fArr = fArr4;
                                                f25 = f27;
                                                f7 = f24;
                                                f26 = f7;
                                                c7 = c9;
                                            }
                                        } else if (c9 == 's') {
                                            if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                f14 = f24 - f21;
                                                f15 = f27 - f20;
                                            } else {
                                                f15 = 0.0f;
                                                f14 = 0.0f;
                                            }
                                            int i30 = i13 + 1;
                                            int i31 = i13 + 2;
                                            int i32 = i13 + 3;
                                            i8 = i13;
                                            path2.rCubicTo(f15, f14, fArr4[i13], fArr4[i30], fArr4[i31], fArr4[i32]);
                                            f9 = fArr4[i8] + f27;
                                            f10 = f24 + fArr4[i30];
                                            f27 += fArr4[i31];
                                            f11 = fArr4[i32];
                                        } else if (c9 != 't') {
                                            i8 = i13;
                                        } else {
                                            if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                f16 = f27 - f20;
                                                f17 = f24 - f21;
                                            } else {
                                                f17 = 0.0f;
                                                f16 = 0.0f;
                                            }
                                            int i33 = i13 + 1;
                                            path2.rQuadTo(f16, f17, fArr4[i13], fArr4[i33]);
                                            float f37 = f16 + f27;
                                            float f38 = f24 + f17;
                                            f27 += fArr4[i13];
                                            f24 += fArr4[i33];
                                            f21 = f38;
                                            i8 = i13;
                                            f20 = f37;
                                        }
                                        f27 = f13;
                                        c7 = c9;
                                        fArr = fArr4;
                                    } else {
                                        i8 = i13;
                                        path2.rLineTo(0.0f, fArr4[i8]);
                                        f12 = fArr4[i8];
                                    }
                                    f24 += f12;
                                } else {
                                    i8 = i13;
                                    int i34 = i8 + 1;
                                    int i35 = i8 + 2;
                                    int i36 = i8 + 3;
                                    path2.rQuadTo(fArr4[i8], fArr4[i34], fArr4[i35], fArr4[i36]);
                                    f9 = fArr4[i8] + f27;
                                    f10 = f24 + fArr4[i34];
                                    f27 += fArr4[i35];
                                    f11 = fArr4[i36];
                                }
                                f24 += f11;
                                f20 = f9;
                                f21 = f10;
                            } else {
                                i8 = i13;
                                path2.rLineTo(fArr4[i8], 0.0f);
                                f27 += fArr4[i8];
                            }
                            fArr = fArr4;
                            f7 = f24;
                            c7 = c9;
                        } else {
                            i8 = i13;
                            int i37 = i8 + 5;
                            float f39 = fArr4[i37] + f27;
                            int i38 = i8 + 6;
                            float f40 = fArr4[i38] + f24;
                            float f41 = fArr4[i8];
                            float f42 = fArr4[i8 + 1];
                            float f43 = fArr4[i8 + 2];
                            if (fArr4[i8 + 3] != 0.0f) {
                                fArr2 = fArr4;
                                z6 = 1;
                            } else {
                                fArr2 = fArr4;
                                z6 = i9;
                            }
                            float f44 = fArr2[i8 + 4];
                            fArr = fArr2;
                            float f45 = f27;
                            boolean z7 = f44 != 0.0f ? 1 : i9;
                            float f46 = f24;
                            c7 = c9;
                            m3336a(path, f45, f46, f39, f40, f41, f42, f43, z6, z7);
                            f27 = f45 + fArr[i37];
                            f7 = fArr[i38] + f46;
                            f21 = f7;
                            f20 = f27;
                        }
                    } else {
                        i8 = i13;
                        c7 = c9;
                        fArr = fArr4;
                        i9 = i11;
                        int i39 = i8 + 1;
                        int i40 = i8 + 2;
                        int i41 = i8 + 3;
                        path2.quadTo(fArr[i8], fArr[i39], fArr[i40], fArr[i41]);
                        f8 = fArr[i8];
                        f21 = fArr[i39];
                        f27 = fArr[i40];
                        f7 = fArr[i41];
                    }
                    f20 = f8;
                } else {
                    i8 = i13;
                    fArr = fArr4;
                    i9 = i11;
                    f7 = f24;
                    c7 = c9;
                    path2.lineTo(fArr[i8], f7);
                    f27 = fArr[i8];
                }
                c8 = c7;
                c9 = c8;
                i11 = i9;
                fArr4 = fArr;
                f24 = f7;
                i13 = i8 + i7;
                path2 = path;
            }
            fArr3[i11] = f27;
            fArr3[1] = f24;
            fArr3[2] = f20;
            fArr3[3] = f21;
            fArr3[4] = f25;
            fArr3[5] = f26;
            c8 = c1356fArr[i12].f6534a;
            i12++;
            path2 = path;
            i10 = 6;
        }
    }
}
