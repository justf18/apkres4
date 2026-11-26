package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.VirtualLayout;
import p027d2.AbstractC0714r;
import p027d2.C0705i;
import p027d2.C0711o;
import p176x1.AbstractC2133m;
import p176x1.C2125e;
import p176x1.C2128h;
import p176x1.C2130j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: m */
    public C2128h f1034m;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        this.f1034m = new C2128h();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 0) {
                    this.f1034m.f8667Z0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    C2128h c2128h = this.f1034m;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c2128h.f8690w0 = dimensionPixelSize;
                    c2128h.f8691x0 = dimensionPixelSize;
                    c2128h.f8692y0 = dimensionPixelSize;
                    c2128h.f8693z0 = dimensionPixelSize;
                } else if (index == 18) {
                    C2128h c2128h2 = this.f1034m;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c2128h2.f8692y0 = dimensionPixelSize2;
                    c2128h2.f8683A0 = dimensionPixelSize2;
                    c2128h2.f8684B0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f1034m.f8693z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f1034m.f8683A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f1034m.f8690w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f1034m.f8684B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f1034m.f8691x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f1034m.f8665X0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f1034m.f8649H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f1034m.f8650I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f1034m.f8651J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f1034m.f8653L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f1034m.f8652K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f1034m.f8654M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f1034m.f8655N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f1034m.f8657P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f1034m.f8659R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f1034m.f8658Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f1034m.f8660S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f1034m.f8656O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f1034m.f8663V0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f1034m.f8664W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f1034m.f8661T0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f1034m.f8662U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f1034m.f8666Y0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1237f = this.f1034m;
        m730q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: l */
    public final void mo679l(C0705i c0705i, C2130j c2130j, C0711o c0711o, SparseArray sparseArray) {
        super.mo679l(c0705i, c2130j, c0711o, sparseArray);
        if (c2130j instanceof C2128h) {
            C2128h c2128h = (C2128h) c2130j;
            int i7 = c0711o.f4361V;
            if (i7 != -1) {
                c2128h.f8667Z0 = i7;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: m */
    public final void mo680m(C2125e c2125e, boolean z6) {
        C2128h c2128h = this.f1034m;
        int i7 = c2128h.f8692y0;
        if (i7 > 0 || c2128h.f8693z0 > 0) {
            if (z6) {
                c2128h.f8683A0 = c2128h.f8693z0;
                c2128h.f8684B0 = i7;
            } else {
                c2128h.f8683A0 = i7;
                c2128h.f8684B0 = c2128h.f8693z0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i7, int i8) {
        mo681r(this.f1034m, i7, i8);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: r */
    public final void mo681r(AbstractC2133m abstractC2133m, int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        if (abstractC2133m == null) {
            setMeasuredDimension(0, 0);
        } else {
            abstractC2133m.mo4739V(mode, size, mode2, size2);
            setMeasuredDimension(abstractC2133m.f8686D0, abstractC2133m.f8687E0);
        }
    }

    public void setFirstHorizontalBias(float f7) {
        this.f1034m.f8657P0 = f7;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i7) {
        this.f1034m.f8651J0 = i7;
        requestLayout();
    }

    public void setFirstVerticalBias(float f7) {
        this.f1034m.f8658Q0 = f7;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i7) {
        this.f1034m.f8652K0 = i7;
        requestLayout();
    }

    public void setHorizontalAlign(int i7) {
        this.f1034m.f8663V0 = i7;
        requestLayout();
    }

    public void setHorizontalBias(float f7) {
        this.f1034m.f8655N0 = f7;
        requestLayout();
    }

    public void setHorizontalGap(int i7) {
        this.f1034m.f8661T0 = i7;
        requestLayout();
    }

    public void setHorizontalStyle(int i7) {
        this.f1034m.f8649H0 = i7;
        requestLayout();
    }

    public void setLastHorizontalBias(float f7) {
        this.f1034m.f8659R0 = f7;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i7) {
        this.f1034m.f8653L0 = i7;
        requestLayout();
    }

    public void setLastVerticalBias(float f7) {
        this.f1034m.f8660S0 = f7;
        requestLayout();
    }

    public void setLastVerticalStyle(int i7) {
        this.f1034m.f8654M0 = i7;
        requestLayout();
    }

    public void setMaxElementsWrap(int i7) {
        this.f1034m.f8666Y0 = i7;
        requestLayout();
    }

    public void setOrientation(int i7) {
        this.f1034m.f8667Z0 = i7;
        requestLayout();
    }

    public void setPadding(int i7) {
        C2128h c2128h = this.f1034m;
        c2128h.f8690w0 = i7;
        c2128h.f8691x0 = i7;
        c2128h.f8692y0 = i7;
        c2128h.f8693z0 = i7;
        requestLayout();
    }

    public void setPaddingBottom(int i7) {
        this.f1034m.f8691x0 = i7;
        requestLayout();
    }

    public void setPaddingLeft(int i7) {
        this.f1034m.f8683A0 = i7;
        requestLayout();
    }

    public void setPaddingRight(int i7) {
        this.f1034m.f8684B0 = i7;
        requestLayout();
    }

    public void setPaddingTop(int i7) {
        this.f1034m.f8690w0 = i7;
        requestLayout();
    }

    public void setVerticalAlign(int i7) {
        this.f1034m.f8664W0 = i7;
        requestLayout();
    }

    public void setVerticalBias(float f7) {
        this.f1034m.f8656O0 = f7;
        requestLayout();
    }

    public void setVerticalGap(int i7) {
        this.f1034m.f8662U0 = i7;
        requestLayout();
    }

    public void setVerticalStyle(int i7) {
        this.f1034m.f8650I0 = i7;
        requestLayout();
    }

    public void setWrapMode(int i7) {
        this.f1034m.f8665X0 = i7;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
