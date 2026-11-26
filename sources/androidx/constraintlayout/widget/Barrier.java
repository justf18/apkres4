package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import p027d2.AbstractC0714r;
import p027d2.C0705i;
import p027d2.C0706j;
import p027d2.C0711o;
import p176x1.C2121a;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.C2130j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: k */
    public int f1231k;

    /* renamed from: l */
    public int f1232l;

    /* renamed from: m */
    public C2121a f1233m;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f1233m.f8503x0;
    }

    public int getMargin() {
        return this.f1233m.f8504y0;
    }

    public int getType() {
        return this.f1231k;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        this.f1233m = new C2121a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4583c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f1233m.f8503x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.f1233m.f8504y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1237f = this.f1233m;
        m730q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: l */
    public final void mo679l(C0705i c0705i, C2130j c2130j, C0711o c0711o, SparseArray sparseArray) {
        super.mo679l(c0705i, c2130j, c0711o, sparseArray);
        C0706j c0706j = c0705i.f4448e;
        if (c2130j instanceof C2121a) {
            C2121a c2121a = (C2121a) c2130j;
            m721r(c2121a, c0706j.f4492g0, ((C2126f) c2130j.f8558V).f8630z0);
            c2121a.f8503x0 = c0706j.f4508o0;
            c2121a.f8504y0 = c0706j.f4494h0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: m */
    public final void mo680m(C2125e c2125e, boolean z6) {
        m721r(c2125e, this.f1231k, z6);
    }

    /* renamed from: r */
    public final void m721r(C2125e c2125e, int i7, boolean z6) {
        this.f1232l = i7;
        if (z6) {
            int i8 = this.f1231k;
            if (i8 == 5) {
                this.f1232l = 1;
            } else if (i8 == 6) {
                this.f1232l = 0;
            }
        } else {
            int i9 = this.f1231k;
            if (i9 == 5) {
                this.f1232l = 0;
            } else if (i9 == 6) {
                this.f1232l = 1;
            }
        }
        if (c2125e instanceof C2121a) {
            ((C2121a) c2125e).f8502w0 = this.f1232l;
        }
    }

    public void setAllowsGoneWidget(boolean z6) {
        this.f1233m.f8503x0 = z6;
    }

    public void setDpMargin(int i7) {
        this.f1233m.f8504y0 = (int) ((i7 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i7) {
        this.f1233m.f8504y0 = i7;
    }

    public void setType(int i7) {
        this.f1231k = i7;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        super.setVisibility(8);
    }
}
