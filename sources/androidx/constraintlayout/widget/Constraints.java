package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import p027d2.AbstractC0714r;
import p027d2.C0699c;
import p027d2.C0705i;
import p027d2.C0706j;
import p027d2.C0710n;
import p027d2.C0711o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: c */
    public C0710n f1260c;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0711o();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0711o c0711o = new C0711o(context, attributeSet);
        c0711o.f4568r0 = 1.0f;
        c0711o.f4569s0 = false;
        c0711o.f4570t0 = 0.0f;
        c0711o.f4571u0 = 0.0f;
        c0711o.f4572v0 = 0.0f;
        c0711o.f4573w0 = 0.0f;
        c0711o.f4574x0 = 1.0f;
        c0711o.f4575y0 = 1.0f;
        c0711o.f4576z0 = 0.0f;
        c0711o.f4564A0 = 0.0f;
        c0711o.f4565B0 = 0.0f;
        c0711o.f4566C0 = 0.0f;
        c0711o.f4567D0 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4587g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 15) {
                c0711o.f4568r0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4568r0);
            } else if (index == 28) {
                c0711o.f4570t0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4570t0);
                c0711o.f4569s0 = true;
            } else if (index == 23) {
                c0711o.f4572v0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4572v0);
            } else if (index == 24) {
                c0711o.f4573w0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4573w0);
            } else if (index == 22) {
                c0711o.f4571u0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4571u0);
            } else if (index == 20) {
                c0711o.f4574x0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4574x0);
            } else if (index == 21) {
                c0711o.f4575y0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4575y0);
            } else if (index == 16) {
                c0711o.f4576z0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4576z0);
            } else if (index == 17) {
                c0711o.f4564A0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4564A0);
            } else if (index == 18) {
                c0711o.f4565B0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4565B0);
            } else if (index == 19) {
                c0711o.f4566C0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4566C0);
            } else if (index == 27) {
                c0711o.f4567D0 = typedArrayObtainStyledAttributes.getFloat(index, c0711o.f4567D0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0711o;
    }

    public C0710n getConstraintSet() {
        if (this.f1260c == null) {
            this.f1260c = new C0710n();
        }
        C0710n c0710n = this.f1260c;
        c0710n.getClass();
        int childCount = getChildCount();
        HashMap map = c0710n.f4563f;
        map.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            C0711o c0711o = (C0711o) childAt.getLayoutParams();
            int id = childAt.getId();
            if (c0710n.f4562e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new C0705i());
            }
            C0705i c0705i = (C0705i) map.get(Integer.valueOf(id));
            if (c0705i != null) {
                if (childAt instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                    C0706j c0706j = c0705i.f4448e;
                    c0705i.m2260d(id, c0711o);
                    if (constraintHelper instanceof Barrier) {
                        c0706j.f4496i0 = 1;
                        Barrier barrier = (Barrier) constraintHelper;
                        c0706j.f4492g0 = barrier.getType();
                        c0706j.f4498j0 = barrier.getReferencedIds();
                        c0706j.f4494h0 = barrier.getMargin();
                    }
                }
                c0705i.m2260d(id, c0711o);
            }
        }
        return this.f1260c;
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0699c(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
    }
}
