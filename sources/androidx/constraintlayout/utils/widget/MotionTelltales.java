package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import p003a2.AbstractC0033f;
import p003a2.AbstractC0038k;
import p012b2.AbstractInterpolatorC0490o;
import p012b2.C0489n;
import p012b2.C0499x;
import p027d2.AbstractC0714r;
import p083k2.C1180a;
import p171w1.C2066b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: n */
    public final Paint f1224n;

    /* renamed from: o */
    public MotionLayout f1225o;

    /* renamed from: p */
    public final float[] f1226p;

    /* renamed from: q */
    public final Matrix f1227q;

    /* renamed from: r */
    public int f1228r;

    /* renamed from: s */
    public int f1229s;

    /* renamed from: t */
    public float f1230t;

    public MotionTelltales(Context context) {
        super(context);
        this.f1224n = new Paint();
        this.f1226p = new float[2];
        this.f1227q = new Matrix();
        this.f1228r = 0;
        this.f1229s = -65281;
        this.f1230t = 0.25f;
        m720b(context, null);
    }

    /* renamed from: b */
    public final void m720b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4600t);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 0) {
                    this.f1229s = typedArrayObtainStyledAttributes.getColor(index, this.f1229s);
                } else if (index == 2) {
                    this.f1228r = typedArrayObtainStyledAttributes.getInt(index, this.f1228r);
                } else if (index == 1) {
                    this.f1230t = typedArrayObtainStyledAttributes.getFloat(index, this.f1230t);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i8 = this.f1229s;
        Paint paint = this.f1224n;
        paint.setColor(i8);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i7;
        Matrix matrix;
        int i8;
        float f7;
        float[] fArr;
        int i9;
        int i10;
        int i11;
        char c7;
        AbstractC0033f abstractC0033f;
        AbstractC0033f abstractC0033f2;
        AbstractC0038k abstractC0038k;
        AbstractC0033f abstractC0033f3;
        AbstractC0033f abstractC0033f4;
        AbstractC0033f abstractC0033f5;
        double[] dArr;
        C1180a c1180a;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        Matrix matrix2 = motionTelltales.getMatrix();
        Matrix matrix3 = motionTelltales.f1227q;
        matrix2.invert(matrix3);
        if (motionTelltales.f1225o == null) {
            ViewParent parent = motionTelltales.getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.f1225o = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = motionTelltales.getWidth();
        int height = motionTelltales.getHeight();
        int i12 = 5;
        float[] fArr2 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i13 = 0;
        while (i13 < i12) {
            float f8 = fArr2[i13];
            int i14 = 0;
            while (i14 < i12) {
                float f9 = fArr2[i14];
                MotionLayout motionLayout = motionTelltales.f1225o;
                int i15 = motionTelltales.f1228r;
                float fMo112a = motionLayout.f1124x;
                float f10 = motionLayout.f1082I;
                if (motionLayout.f1120v != null) {
                    float fSignum = Math.signum(motionLayout.f1085K - f10);
                    float interpolation = motionLayout.f1120v.getInterpolation(motionLayout.f1082I + 1.0E-5f);
                    float interpolation2 = motionLayout.f1120v.getInterpolation(motionLayout.f1082I);
                    fMo112a = (((interpolation - interpolation2) / 1.0E-5f) * fSignum) / motionLayout.f1078G;
                    f10 = interpolation2;
                }
                AbstractInterpolatorC0490o abstractInterpolatorC0490o = motionLayout.f1120v;
                if (abstractInterpolatorC0490o != null) {
                    fMo112a = abstractInterpolatorC0490o.mo112a();
                }
                float f11 = fMo112a;
                C0489n c0489n = (C0489n) motionLayout.f1074E.get(motionTelltales);
                int i16 = i15 & 1;
                float[] fArr3 = motionTelltales.f1226p;
                if (i16 == 0) {
                    int width2 = motionTelltales.getWidth();
                    int height2 = motionTelltales.getHeight();
                    float[] fArr4 = c0489n.f2736v;
                    c7 = 0;
                    C0499x c0499x = c0489n.f2720f;
                    float fM1666b = c0489n.m1666b(f10, fArr4);
                    f7 = f11;
                    HashMap map = c0489n.f2739y;
                    fArr = fArr2;
                    AbstractC0038k abstractC0038k2 = map == null ? null : (AbstractC0038k) map.get("translationX");
                    i9 = i13;
                    HashMap map2 = c0489n.f2739y;
                    AbstractC0038k abstractC0038k3 = map2 == null ? null : (AbstractC0038k) map2.get("translationY");
                    float f12 = f8;
                    HashMap map3 = c0489n.f2739y;
                    AbstractC0038k abstractC0038k4 = map3 == null ? null : (AbstractC0038k) map3.get("rotation");
                    i10 = i14;
                    HashMap map4 = c0489n.f2739y;
                    i8 = height;
                    AbstractC0038k abstractC0038k5 = map4 == null ? null : (AbstractC0038k) map4.get("scaleX");
                    i7 = width;
                    HashMap map5 = c0489n.f2739y;
                    matrix = matrix3;
                    AbstractC0038k abstractC0038k6 = map5 == null ? null : (AbstractC0038k) map5.get("scaleY");
                    HashMap map6 = c0489n.f2740z;
                    AbstractC0033f abstractC0033f6 = map6 == null ? null : (AbstractC0033f) map6.get("translationX");
                    HashMap map7 = c0489n.f2740z;
                    AbstractC0033f abstractC0033f7 = map7 == null ? null : (AbstractC0033f) map7.get("translationY");
                    HashMap map8 = c0489n.f2740z;
                    AbstractC0033f abstractC0033f8 = map8 == null ? null : (AbstractC0033f) map8.get("rotation");
                    HashMap map9 = c0489n.f2740z;
                    AbstractC0033f abstractC0033f9 = map9 == null ? null : (AbstractC0033f) map9.get("scaleX");
                    HashMap map10 = c0489n.f2740z;
                    AbstractC0033f abstractC0033f10 = map10 != null ? (AbstractC0033f) map10.get("scaleY") : null;
                    C1180a c1180a2 = new C1180a();
                    i11 = i15;
                    c1180a2.f6101e = 0.0f;
                    c1180a2.f6100d = 0.0f;
                    c1180a2.f6099c = 0.0f;
                    c1180a2.f6098b = 0.0f;
                    c1180a2.f6097a = 0.0f;
                    if (abstractC0038k4 != null) {
                        abstractC0033f = abstractC0033f10;
                        abstractC0033f2 = abstractC0033f9;
                        c1180a2.f6101e = (float) abstractC0038k4.f70a.mo3800F(fM1666b);
                        c1180a2.f6102f = abstractC0038k4.m122a(fM1666b);
                    } else {
                        abstractC0033f = abstractC0033f10;
                        abstractC0033f2 = abstractC0033f9;
                    }
                    if (abstractC0038k2 != null) {
                        abstractC0038k = abstractC0038k2;
                        c1180a2.f6099c = (float) abstractC0038k2.f70a.mo3800F(fM1666b);
                    } else {
                        abstractC0038k = abstractC0038k2;
                    }
                    if (abstractC0038k3 != null) {
                        c1180a2.f6100d = (float) abstractC0038k3.f70a.mo3800F(fM1666b);
                    }
                    if (abstractC0038k5 != null) {
                        c1180a2.f6097a = (float) abstractC0038k5.f70a.mo3800F(fM1666b);
                    }
                    if (abstractC0038k6 != null) {
                        c1180a2.f6098b = (float) abstractC0038k6.f70a.mo3800F(fM1666b);
                    }
                    if (abstractC0033f8 != null) {
                        c1180a2.f6101e = abstractC0033f8.m117b(fM1666b);
                    }
                    if (abstractC0033f6 != null) {
                        c1180a2.f6099c = abstractC0033f6.m117b(fM1666b);
                    }
                    if (abstractC0033f7 != null) {
                        c1180a2.f6100d = abstractC0033f7.m117b(fM1666b);
                    }
                    AbstractC0033f abstractC0033f11 = abstractC0033f2;
                    if (abstractC0033f2 != null) {
                        c1180a2.f6097a = abstractC0033f11.m117b(fM1666b);
                    }
                    if (abstractC0033f != null) {
                        abstractC0033f3 = abstractC0033f;
                        c1180a2.f6098b = abstractC0033f3.m117b(fM1666b);
                    } else {
                        abstractC0033f3 = abstractC0033f;
                    }
                    C2066b c2066b = c0489n.f2725k;
                    if (c2066b != null) {
                        double[] dArr2 = c0489n.f2730p;
                        if (dArr2.length > 0) {
                            double d7 = fM1666b;
                            c2066b.mo3798C(d7, dArr2);
                            c0489n.f2725k.mo3801G(d7, c0489n.f2731q);
                            int[] iArr = c0489n.f2729o;
                            double[] dArr3 = c0489n.f2731q;
                            double[] dArr4 = c0489n.f2730p;
                            c0499x.getClass();
                            C0499x.m1686e(f9, f12, fArr3, iArr, dArr3, dArr4);
                            fArr3 = fArr3;
                            f8 = f12;
                            f9 = f9;
                            c1180a = c1180a2;
                        } else {
                            c1180a = c1180a2;
                            f9 = f9;
                            f8 = f12;
                            fArr3 = fArr3;
                        }
                        c1180a.m3066a(f9, f8, width2, height2, fArr3);
                    } else {
                        fArr3 = fArr3;
                        if (c0489n.f2724j != null) {
                            double dM1666b = c0489n.m1666b(fM1666b, fArr4);
                            c0489n.f2724j[0].mo3801G(dM1666b, c0489n.f2731q);
                            c0489n.f2724j[0].mo3798C(dM1666b, c0489n.f2730p);
                            float f13 = fArr4[0];
                            int i17 = 0;
                            while (true) {
                                dArr = c0489n.f2731q;
                                if (i17 >= dArr.length) {
                                    break;
                                }
                                dArr[i17] = dArr[i17] * f13;
                                i17++;
                            }
                            int[] iArr2 = c0489n.f2729o;
                            double[] dArr5 = c0489n.f2730p;
                            c0499x.getClass();
                            C0499x.m1686e(f9, f12, fArr3, iArr2, dArr, dArr5);
                            fArr3 = fArr3;
                            f8 = f12;
                            f9 = f9;
                            c1180a2.m3066a(f9, f8, width2, height2, fArr3);
                        } else {
                            C0499x c0499x2 = c0489n.f2721g;
                            float f14 = c0499x2.f2785g - c0499x.f2785g;
                            float f15 = c0499x2.f2786h - c0499x.f2786h;
                            float f16 = c0499x2.f2787i - c0499x.f2787i;
                            float f17 = f15 + (c0499x2.f2788j - c0499x.f2788j);
                            fArr3[0] = ((f14 + f16) * f9) + ((1.0f - f9) * f14);
                            fArr3[1] = (f17 * f12) + ((1.0f - f12) * f15);
                            c1180a2.f6101e = 0.0f;
                            c1180a2.f6100d = 0.0f;
                            c1180a2.f6099c = 0.0f;
                            c1180a2.f6098b = 0.0f;
                            c1180a2.f6097a = 0.0f;
                            if (abstractC0038k4 != null) {
                                abstractC0033f4 = abstractC0033f3;
                                abstractC0033f5 = abstractC0033f11;
                                c1180a2.f6101e = (float) abstractC0038k4.f70a.mo3800F(fM1666b);
                                c1180a2.f6102f = abstractC0038k4.m122a(fM1666b);
                            } else {
                                abstractC0033f4 = abstractC0033f3;
                                abstractC0033f5 = abstractC0033f11;
                            }
                            if (abstractC0038k != null) {
                                c1180a2.f6099c = (float) abstractC0038k.f70a.mo3800F(fM1666b);
                            }
                            if (abstractC0038k3 != null) {
                                c1180a2.f6100d = (float) abstractC0038k3.f70a.mo3800F(fM1666b);
                            }
                            if (abstractC0038k5 != null) {
                                c1180a2.f6097a = (float) abstractC0038k5.f70a.mo3800F(fM1666b);
                            }
                            if (abstractC0038k6 != null) {
                                c1180a2.f6098b = (float) abstractC0038k6.f70a.mo3800F(fM1666b);
                            }
                            if (abstractC0033f8 != null) {
                                c1180a2.f6101e = abstractC0033f8.m117b(fM1666b);
                            }
                            if (abstractC0033f6 != null) {
                                c1180a2.f6099c = abstractC0033f6.m117b(fM1666b);
                            }
                            if (abstractC0033f7 != null) {
                                c1180a2.f6100d = abstractC0033f7.m117b(fM1666b);
                            }
                            if (abstractC0033f5 != null) {
                                c1180a2.f6097a = abstractC0033f5.m117b(fM1666b);
                            }
                            if (abstractC0033f4 != null) {
                                c1180a2.f6098b = abstractC0033f4.m117b(fM1666b);
                            }
                            f9 = f9;
                            f8 = f12;
                            c1180a2.m3066a(f9, f8, width2, height2, fArr3);
                        }
                    }
                } else {
                    i7 = width;
                    matrix = matrix3;
                    i8 = height;
                    f7 = f11;
                    fArr = fArr2;
                    i9 = i13;
                    i10 = i14;
                    i11 = i15;
                    c7 = 0;
                    c0489n.m1668d(f10, f9, f8, fArr3);
                }
                if (i11 < 2) {
                    fArr3[c7] = fArr3[c7] * f7;
                    fArr3[1] = fArr3[1] * f7;
                }
                motionTelltales = this;
                float[] fArr5 = motionTelltales.f1226p;
                matrix3 = matrix;
                matrix3.mapVectors(fArr5);
                int i18 = i7;
                float f18 = i18 * f9;
                int i19 = i8;
                float f19 = i19 * f8;
                float f20 = fArr5[c7];
                float f21 = motionTelltales.f1230t;
                float f22 = f19 - (fArr5[1] * f21);
                matrix3.mapVectors(fArr5);
                canvas.drawLine(f18, f19, f18 - (f20 * f21), f22, motionTelltales.f1224n);
                i14 = i10 + 1;
                width = i18;
                height = i19;
                fArr2 = fArr;
                i13 = i9;
                i12 = 5;
            }
            i13++;
            height = height;
            i12 = 5;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f1167h = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1224n = new Paint();
        this.f1226p = new float[2];
        this.f1227q = new Matrix();
        this.f1228r = 0;
        this.f1229s = -65281;
        this.f1230t = 0.25f;
        m720b(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1224n = new Paint();
        this.f1226p = new float[2];
        this.f1227q = new Matrix();
        this.f1228r = 0;
        this.f1229s = -65281;
        this.f1230t = 0.25f;
        m720b(context, attributeSet);
    }
}
