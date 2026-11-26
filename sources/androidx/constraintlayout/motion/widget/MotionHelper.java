package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;
import p012b2.InterfaceC0497v;
import p027d2.AbstractC0714r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements InterfaceC0497v {

    /* renamed from: k */
    public boolean f1061k;

    /* renamed from: l */
    public boolean f1062l;

    /* renamed from: m */
    public float f1063m;

    /* renamed from: n */
    public View[] f1064n;

    public MotionHelper(Context context) {
        super(context);
        this.f1061k = false;
        this.f1062l = false;
    }

    public float getProgress() {
        return this.f1063m;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: k */
    public final void mo676k(AttributeSet attributeSet) {
        super.mo676k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4596p);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 1) {
                    this.f1061k = typedArrayObtainStyledAttributes.getBoolean(index, this.f1061k);
                } else if (index == 0) {
                    this.f1062l = typedArrayObtainStyledAttributes.getBoolean(index, this.f1062l);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(View view, float f7) {
    }

    public void setProgress(float f7) {
        this.f1063m = f7;
        int i7 = 0;
        if (this.f1235d > 0) {
            this.f1064n = m729j((ConstraintLayout) getParent());
            while (i7 < this.f1235d) {
                setProgress(this.f1064n[i7], f7);
                i7++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i7 < childCount) {
            View childAt = viewGroup.getChildAt(i7);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f7);
            }
            i7++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1061k = false;
        this.f1062l = false;
        mo676k(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1061k = false;
        this.f1062l = false;
        mo676k(attributeSet);
    }

    /* renamed from: a */
    public void mo674a(int i7) {
    }

    /* renamed from: r */
    public void mo688r(MotionLayout motionLayout, HashMap map) {
    }
}
