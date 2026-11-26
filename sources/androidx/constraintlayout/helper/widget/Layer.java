package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p176x1.C2125e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: A */
    public boolean f1035A;

    /* renamed from: B */
    public boolean f1036B;

    /* renamed from: k */
    public float f1037k;

    /* renamed from: l */
    public float f1038l;

    /* renamed from: m */
    public float f1039m;

    /* renamed from: n */
    public ConstraintLayout f1040n;

    /* renamed from: o */
    public float f1041o;

    /* renamed from: p */
    public float f1042p;

    /* renamed from: q */
    public float f1043q;

    /* renamed from: r */
    public float f1044r;

    /* renamed from: s */
    public float f1045s;

    /* renamed from: t */
    public float f1046t;

    /* renamed from: u */
    public float f1047u;

    /* renamed from: v */
    public float f1048v;

    /* renamed from: w */
    public final boolean f1049w;

    /* renamed from: x */
    public View[] f1050x;

    /* renamed from: y */
    public float f1051y;

    /* renamed from: z */
    public float f1052z;

    public Layer(Context context) {
        super(context);
        this.f1037k = Float.NaN;
        this.f1038l = Float.NaN;
        this.f1039m = Float.NaN;
        this.f1041o = 1.0f;
        this.f1042p = 1.0f;
        this.f1043q = Float.NaN;
        this.f1044r = Float.NaN;
        this.f1045s = Float.NaN;
        this.f1046t = Float.NaN;
        this.f1047u = Float.NaN;
        this.f1048v = Float.NaN;
        this.f1049w = true;
        this.f1050x = null;
        this.f1051y = 0.0f;
        this.f1052z = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: g */
    public final void mo682g(ConstraintLayout constraintLayout) {
        m726f(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 6) {
                    this.f1035A = true;
                } else if (index == 22) {
                    this.f1036B = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public final void mo683n() {
        m686s();
        this.f1043q = Float.NaN;
        this.f1044r = Float.NaN;
        C2125e c2125e = ((C0699c) getLayoutParams()).f4399q0;
        c2125e.m4703P(0);
        c2125e.m4700M(0);
        m685r();
        layout(((int) this.f1047u) - getPaddingLeft(), ((int) this.f1048v) - getPaddingTop(), getPaddingRight() + ((int) this.f1045s), getPaddingBottom() + ((int) this.f1046t));
        m687t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public final void mo684o(ConstraintLayout constraintLayout) {
        this.f1040n = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f1039m = rotation;
        } else {
            if (Float.isNaN(this.f1039m)) {
                return;
            }
            this.f1039m = rotation;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        this.f1040n = (ConstraintLayout) getParent();
        if (this.f1035A || this.f1036B) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i7 = 0; i7 < this.f1235d; i7++) {
                View viewM732d = this.f1040n.m732d(this.f1234c[i7]);
                if (viewM732d != null) {
                    if (this.f1035A) {
                        viewM732d.setVisibility(visibility);
                    }
                    if (this.f1036B && elevation > 0.0f) {
                        viewM732d.setTranslationZ(viewM732d.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    /* renamed from: r */
    public final void m685r() {
        if (this.f1040n == null) {
            return;
        }
        if (this.f1049w || Float.isNaN(this.f1043q) || Float.isNaN(this.f1044r)) {
            if (!Float.isNaN(this.f1037k) && !Float.isNaN(this.f1038l)) {
                this.f1044r = this.f1038l;
                this.f1043q = this.f1037k;
                return;
            }
            View[] viewArrM729j = m729j(this.f1040n);
            int left = viewArrM729j[0].getLeft();
            int top = viewArrM729j[0].getTop();
            int right = viewArrM729j[0].getRight();
            int bottom = viewArrM729j[0].getBottom();
            for (int i7 = 0; i7 < this.f1235d; i7++) {
                View view = viewArrM729j[i7];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f1045s = right;
            this.f1046t = bottom;
            this.f1047u = left;
            this.f1048v = top;
            if (Float.isNaN(this.f1037k)) {
                this.f1043q = (left + right) / 2;
            } else {
                this.f1043q = this.f1037k;
            }
            if (Float.isNaN(this.f1038l)) {
                this.f1044r = (top + bottom) / 2;
            } else {
                this.f1044r = this.f1038l;
            }
        }
    }

    /* renamed from: s */
    public final void m686s() {
        int i7;
        if (this.f1040n == null || (i7 = this.f1235d) == 0) {
            return;
        }
        View[] viewArr = this.f1050x;
        if (viewArr == null || viewArr.length != i7) {
            this.f1050x = new View[i7];
        }
        for (int i8 = 0; i8 < this.f1235d; i8++) {
            this.f1050x[i8] = this.f1040n.m732d(this.f1234c[i8]);
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        m725e();
    }

    @Override // android.view.View
    public void setPivotX(float f7) {
        this.f1037k = f7;
        m687t();
    }

    @Override // android.view.View
    public void setPivotY(float f7) {
        this.f1038l = f7;
        m687t();
    }

    @Override // android.view.View
    public void setRotation(float f7) {
        this.f1039m = f7;
        m687t();
    }

    @Override // android.view.View
    public void setScaleX(float f7) {
        this.f1041o = f7;
        m687t();
    }

    @Override // android.view.View
    public void setScaleY(float f7) {
        this.f1042p = f7;
        m687t();
    }

    @Override // android.view.View
    public void setTranslationX(float f7) {
        this.f1051y = f7;
        m687t();
    }

    @Override // android.view.View
    public void setTranslationY(float f7) {
        this.f1052z = f7;
        m687t();
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        m725e();
    }

    /* renamed from: t */
    public final void m687t() {
        if (this.f1040n == null) {
            return;
        }
        if (this.f1050x == null) {
            m686s();
        }
        m685r();
        double radians = Float.isNaN(this.f1039m) ? 0.0d : Math.toRadians(this.f1039m);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f7 = this.f1041o;
        float f8 = f7 * fCos;
        float f9 = this.f1042p;
        float f10 = (-f9) * fSin;
        float f11 = f7 * fSin;
        float f12 = f9 * fCos;
        for (int i7 = 0; i7 < this.f1235d; i7++) {
            View view = this.f1050x[i7];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f13 = right - this.f1043q;
            float f14 = bottom - this.f1044r;
            float f15 = (((f10 * f14) + (f8 * f13)) - f13) + this.f1051y;
            float f16 = (((f12 * f14) + (f13 * f11)) - f14) + this.f1052z;
            view.setTranslationX(f15);
            view.setTranslationY(f16);
            view.setScaleY(this.f1042p);
            view.setScaleX(this.f1041o);
            if (!Float.isNaN(this.f1039m)) {
                view.setRotation(this.f1039m);
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1037k = Float.NaN;
        this.f1038l = Float.NaN;
        this.f1039m = Float.NaN;
        this.f1041o = 1.0f;
        this.f1042p = 1.0f;
        this.f1043q = Float.NaN;
        this.f1044r = Float.NaN;
        this.f1045s = Float.NaN;
        this.f1046t = Float.NaN;
        this.f1047u = Float.NaN;
        this.f1048v = Float.NaN;
        this.f1049w = true;
        this.f1050x = null;
        this.f1051y = 0.0f;
        this.f1052z = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1037k = Float.NaN;
        this.f1038l = Float.NaN;
        this.f1039m = Float.NaN;
        this.f1041o = 1.0f;
        this.f1042p = 1.0f;
        this.f1043q = Float.NaN;
        this.f1044r = Float.NaN;
        this.f1045s = Float.NaN;
        this.f1046t = Float.NaN;
        this.f1047u = Float.NaN;
        this.f1048v = Float.NaN;
        this.f1049w = true;
        this.f1050x = null;
        this.f1051y = 0.0f;
        this.f1052z = 0.0f;
    }
}
