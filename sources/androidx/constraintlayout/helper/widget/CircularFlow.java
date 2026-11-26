package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;
import java.util.HashMap;
import p027d2.AbstractC0714r;
import p027d2.C0699c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* renamed from: w */
    public static int f1022w;

    /* renamed from: x */
    public static float f1023x;

    /* renamed from: m */
    public ConstraintLayout f1024m;

    /* renamed from: n */
    public int f1025n;

    /* renamed from: o */
    public float[] f1026o;

    /* renamed from: p */
    public int[] f1027p;

    /* renamed from: q */
    public int f1028q;

    /* renamed from: r */
    public int f1029r;

    /* renamed from: s */
    public String f1030s;

    /* renamed from: t */
    public String f1031t;

    /* renamed from: u */
    public Float f1032u;

    /* renamed from: v */
    public Integer f1033v;

    public CircularFlow(Context context) {
        super(context);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1029r = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                m677s(str.substring(i7).trim());
                return;
            } else {
                m677s(str.substring(i7, iIndexOf).trim());
                i7 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f1028q = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                m678t(str.substring(i7).trim());
                return;
            } else {
                m678t(str.substring(i7, iIndexOf).trim());
                i7 = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f1026o, this.f1029r);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f1027p, this.f1028q);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 33) {
                    this.f1025n = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 29) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1030s = string;
                    setAngles(string);
                } else if (index == 32) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f1031t = string2;
                    setRadius(string2);
                } else if (index == 30) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, f1023x));
                    this.f1032u = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == 31) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f1022w));
                    this.f1033v = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        String str = this.f1030s;
        if (str != null) {
            this.f1026o = new float[1];
            setAngles(str);
        }
        String str2 = this.f1031t;
        if (str2 != null) {
            this.f1027p = new int[1];
            setRadius(str2);
        }
        Float f7 = this.f1032u;
        if (f7 != null) {
            setDefaultAngle(f7.floatValue());
        }
        Integer num = this.f1033v;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        this.f1024m = (ConstraintLayout) getParent();
        for (int i7 = 0; i7 < this.f1235d; i7++) {
            View viewM732d = this.f1024m.m732d(this.f1234c[i7]);
            if (viewM732d != null) {
                int i8 = f1022w;
                float f8 = f1023x;
                int[] iArr = this.f1027p;
                HashMap map = this.f1241j;
                if (iArr == null || i7 >= iArr.length) {
                    Integer num2 = this.f1033v;
                    if (num2 == null || num2.intValue() == -1) {
                    } else {
                        this.f1028q++;
                        if (this.f1027p == null) {
                            this.f1027p = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f1027p = radius;
                        radius[this.f1028q - 1] = i8;
                    }
                } else {
                    i8 = iArr[i7];
                }
                float[] fArr = this.f1026o;
                if (fArr == null || i7 >= fArr.length) {
                    Float f9 = this.f1032u;
                    if (f9 == null || f9.floatValue() == -1.0f) {
                    } else {
                        this.f1029r++;
                        if (this.f1026o == null) {
                            this.f1026o = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f1026o = angles;
                        angles[this.f1029r - 1] = f8;
                    }
                } else {
                    f8 = fArr[i7];
                }
                C0699c c0699c = (C0699c) viewM732d.getLayoutParams();
                c0699c.f4400r = f8;
                c0699c.f4396p = this.f1025n;
                c0699c.f4398q = i8;
                viewM732d.setLayoutParams(c0699c);
            }
        }
        m725e();
    }

    /* renamed from: s */
    public final void m677s(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f1236e == null || (fArr = this.f1026o) == null) {
            return;
        }
        if (this.f1029r + 1 > fArr.length) {
            this.f1026o = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f1026o[this.f1029r] = Integer.parseInt(str);
        this.f1029r++;
    }

    public void setDefaultAngle(float f7) {
        f1023x = f7;
    }

    public void setDefaultRadius(int i7) {
        f1022w = i7;
    }

    /* renamed from: t */
    public final void m678t(String str) {
        Context context;
        int[] iArr;
        if (str == null || str.length() == 0 || (context = this.f1236e) == null || (iArr = this.f1027p) == null) {
            return;
        }
        if (this.f1028q + 1 > iArr.length) {
            this.f1027p = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f1027p[this.f1028q] = (int) (Integer.parseInt(str) * context.getResources().getDisplayMetrics().density);
        this.f1028q++;
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
