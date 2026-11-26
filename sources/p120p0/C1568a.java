package p120p0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Region;
import java.lang.reflect.InvocationTargetException;
import p001a0.C0001a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.a */
/* loaded from: classes.dex */
public final class C1568a implements InterfaceC1571d {

    /* renamed from: a */
    public Canvas f6952a;

    @Override // p120p0.InterfaceC1571d
    /* renamed from: a */
    public final void mo3716a(InterfaceC1578k interfaceC1578k) {
        Canvas canvas = this.f6952a;
        if (!(interfaceC1578k instanceof C1570c)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C1570c) interfaceC1578k).f6954a, Region.Op.INTERSECT);
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: b */
    public final void mo3717b(float f7, float f8) {
        this.f6952a.translate(f7, f8);
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: c */
    public final void mo3718c() {
        this.f6952a.restore();
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: d */
    public final void mo3719d() {
        this.f6952a.save();
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: e */
    public final void mo3720e() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC1579l.m3741e(this.f6952a, false);
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: f */
    public final void mo3721f(float f7, float f8, float f9, float f10) {
        this.f6952a.clipRect(f7, f8, f9, f10, Region.Op.INTERSECT);
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: g */
    public final void mo3722g(float[] fArr) {
        int i7 = 0;
        while (i7 < 4) {
            int i8 = 0;
            while (i8 < 4) {
                if (fArr[(i7 * 4) + i8] != (i7 == i8 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f7 = fArr[2];
                    if (f7 == 0.0f) {
                        float f8 = fArr[6];
                        if (f8 == 0.0f && fArr[10] == 1.0f && fArr[14] == 0.0f) {
                            float f9 = fArr[8];
                            if (f9 == 0.0f && fArr[9] == 0.0f && fArr[11] == 0.0f) {
                                float f10 = fArr[0];
                                float f11 = fArr[1];
                                float f12 = fArr[3];
                                float f13 = fArr[4];
                                float f14 = fArr[5];
                                float f15 = fArr[7];
                                float f16 = fArr[12];
                                float f17 = fArr[13];
                                float f18 = fArr[15];
                                fArr[0] = f10;
                                fArr[1] = f13;
                                fArr[2] = f16;
                                fArr[3] = f11;
                                fArr[4] = f14;
                                fArr[5] = f17;
                                fArr[6] = f12;
                                fArr[7] = f15;
                                fArr[8] = f18;
                                matrix.setValues(fArr);
                                fArr[0] = f10;
                                fArr[1] = f11;
                                fArr[2] = f7;
                                fArr[3] = f12;
                                fArr[4] = f13;
                                fArr[5] = f14;
                                fArr[6] = f8;
                                fArr[7] = f15;
                                fArr[8] = f9;
                                this.f6952a.concat(matrix);
                                return;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Android does not support arbitrary transforms");
                }
                i8++;
            }
            i7++;
        }
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: h */
    public final void mo3723h() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC1579l.m3741e(this.f6952a, true);
    }

    @Override // p120p0.InterfaceC1571d
    /* renamed from: i */
    public final void mo3724i(float f7, float f8, float f9, float f10, C0001a c0001a) {
        this.f6952a.drawRect(f7, f8, f9, f10, (Paint) c0001a.f9d);
    }
}
