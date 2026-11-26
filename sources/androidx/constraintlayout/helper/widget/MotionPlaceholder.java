package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.VirtualLayout;
import p176x1.AbstractC2133m;
import p176x1.C2130j;
import p176x1.C2132l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionPlaceholder extends VirtualLayout {
    public MotionPlaceholder(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        this.f1237f = new C2132l();
        m730q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i7, int i8) {
        mo681r(null, i7, i8);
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

    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public final void mo690p(C2130j c2130j, SparseArray sparseArray) {
    }
}
