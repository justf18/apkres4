package p120p0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p091l3.C1372i;
import p101m5.AbstractC1445k;
import p112o0.C1534b;
import p112o0.C1535c;
import p127q0.AbstractC1676b;
import p127q0.AbstractC1677c;
import p127q0.C1678d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.l */
/* loaded from: classes.dex */
public abstract class AbstractC1579l {

    /* renamed from: a */
    public static final C1372i f6969a = new C1372i(5);

    /* renamed from: b */
    public static Method f6970b;

    /* renamed from: c */
    public static Method f6971c;

    /* renamed from: d */
    public static boolean f6972d;

    /* renamed from: a */
    public static final long m3737a(float f7, float f8, float f9, float f10, AbstractC1677c abstractC1677c) {
        float fMo3947b = abstractC1677c.mo3947b(0);
        if (f7 <= abstractC1677c.mo3946a(0) && fMo3947b <= f7) {
            float fMo3947b2 = abstractC1677c.mo3947b(1);
            if (f8 <= abstractC1677c.mo3946a(1) && fMo3947b2 <= f8) {
                float fMo3947b3 = abstractC1677c.mo3947b(2);
                if (f9 <= abstractC1677c.mo3946a(2) && fMo3947b3 <= f9 && 0.0f <= f10 && f10 <= 1.0f) {
                    if (abstractC1677c.mo3948c()) {
                        long j7 = (((((((int) ((f7 * 255.0f) + 0.5f)) << 16) | (((int) ((f10 * 255.0f) + 0.5f)) << 24)) | (((int) ((f8 * 255.0f) + 0.5f)) << 8)) | ((int) ((f9 * 255.0f) + 0.5f))) & 4294967295L) << 32;
                        int i7 = C1573f.f6962f;
                        return j7;
                    }
                    long j8 = abstractC1677c.f7246b;
                    int i8 = AbstractC1676b.f7244e;
                    if (((int) (j8 >> 32)) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int i9 = abstractC1677c.f7247c;
                    if (i9 == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    short sM3735a = AbstractC1574g.m3735a(f7);
                    long jM3735a = ((AbstractC1574g.m3735a(f8) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((sM3735a & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((AbstractC1574g.m3735a(f9) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((int) ((Math.max(0.0f, Math.min(f10, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (i9 & 63);
                    int i10 = C1573f.f6962f;
                    return jM3735a;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f7 + ", green = " + f8 + ", blue = " + f9 + ", alpha = " + f10 + " outside the range for " + abstractC1677c).toString());
    }

    /* renamed from: b */
    public static final long m3738b(long j7) {
        long j8 = (j7 & 4294967295L) << 32;
        int i7 = C1573f.f6962f;
        return j8;
    }

    /* renamed from: c */
    public static long m3739c(int i7, int i8, int i9) {
        long j7 = (((((i7 & 255) << 16) | (-16777216)) | ((i8 & 255) << 8)) | (i9 & 255)) << 32;
        int i10 = C1573f.f6962f;
        return j7;
    }

    /* renamed from: d */
    public static float[] m3740d() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* renamed from: e */
    public static void m3741e(Canvas canvas, boolean z6) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            C1572e.f6957a.m3726a(canvas, z6);
            return;
        }
        if (!f6972d) {
            try {
                if (i7 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f6970b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f6971c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f6970b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f6971c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f6970b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f6971c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f6972d = true;
        }
        if (z6) {
            try {
                Method method4 = f6970b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z6 || (method = f6971c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* renamed from: f */
    public static final long m3742f(float[] fArr, long j7) {
        float fM3660b = C1535c.m3660b(j7);
        float fM3661c = C1535c.m3661c(j7);
        float f7 = 1 / (((fArr[7] * fM3661c) + (fArr[3] * fM3660b)) + fArr[15]);
        if (Float.isInfinite(f7) || Float.isNaN(f7)) {
            f7 = 0.0f;
        }
        return AbstractC1445k.m3508g(((fArr[4] * fM3661c) + (fArr[0] * fM3660b) + fArr[12]) * f7, ((fArr[5] * fM3661c) + (fArr[1] * fM3660b) + fArr[13]) * f7);
    }

    /* renamed from: g */
    public static final void m3743g(float[] fArr, C1534b c1534b) {
        long jM3742f = m3742f(fArr, AbstractC1445k.m3508g(c1534b.f6898a, c1534b.f6899b));
        long jM3742f2 = m3742f(fArr, AbstractC1445k.m3508g(c1534b.f6898a, c1534b.f6901d));
        long jM3742f3 = m3742f(fArr, AbstractC1445k.m3508g(c1534b.f6900c, c1534b.f6899b));
        long jM3742f4 = m3742f(fArr, AbstractC1445k.m3508g(c1534b.f6900c, c1534b.f6901d));
        c1534b.f6898a = Math.min(Math.min(C1535c.m3660b(jM3742f), C1535c.m3660b(jM3742f2)), Math.min(C1535c.m3660b(jM3742f3), C1535c.m3660b(jM3742f4)));
        c1534b.f6899b = Math.min(Math.min(C1535c.m3661c(jM3742f), C1535c.m3661c(jM3742f2)), Math.min(C1535c.m3661c(jM3742f3), C1535c.m3661c(jM3742f4)));
        c1534b.f6900c = Math.max(Math.max(C1535c.m3660b(jM3742f), C1535c.m3660b(jM3742f2)), Math.max(C1535c.m3660b(jM3742f3), C1535c.m3660b(jM3742f4)));
        c1534b.f6901d = Math.max(Math.max(C1535c.m3661c(jM3742f), C1535c.m3661c(jM3742f2)), Math.max(C1535c.m3661c(jM3742f3), C1535c.m3661c(jM3742f4)));
    }

    /* renamed from: h */
    public static final void m3744h(float[] fArr) {
        int i7 = 0;
        while (i7 < 4) {
            int i8 = 0;
            while (i8 < 4) {
                fArr[(i8 * 4) + i7] = i7 == i8 ? 1.0f : 0.0f;
                i8++;
            }
            i7++;
        }
    }

    /* renamed from: i */
    public static final void m3745i(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[2];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = fArr[6];
        float f14 = fArr[7];
        float f15 = fArr[8];
        fArr[0] = f7;
        fArr[1] = f10;
        fArr[2] = 0.0f;
        fArr[3] = f13;
        fArr[4] = f8;
        fArr[5] = f11;
        fArr[6] = 0.0f;
        fArr[7] = f14;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f9;
        fArr[13] = f12;
        fArr[14] = 0.0f;
        fArr[15] = f15;
    }

    /* renamed from: j */
    public static final int m3746j(long j7) {
        float[] fArr = C1678d.f7248a;
        return (int) (C1573f.m3727a(j7, C1678d.f7250c) >>> 32);
    }
}
