package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.sekolah.cbt.R;
import java.util.HashMap;
import java.util.WeakHashMap;
import p043f2.C0821e;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p178x3.C2160e;
import p178x3.C2162g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: k */
    public HashMap f3987k;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: D */
    public final C0170o2 mo2080D(Context context, boolean z6) {
        int i7 = z6 ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        C0170o2 c0170o2 = new C0170o2(17, false);
        c0170o2.f862d = C2160e.m4808b(context, i7);
        c0170o2.f863e = new C2162g();
        return c0170o2;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: w */
    public final void mo2074w(View view, View view2, boolean z6, boolean z7) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z6) {
                this.f3987k = new HashMap(childCount);
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                boolean z8 = (childAt.getLayoutParams() instanceof C0821e) && (((C0821e) childAt.getLayoutParams()).f5136a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z8) {
                    if (z6) {
                        this.f3987k.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4288s(childAt, 4);
                    } else {
                        HashMap map = this.f3987k;
                        if (map != null && map.containsKey(childAt)) {
                            int iIntValue = ((Integer) this.f3987k.get(childAt)).intValue();
                            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                            AbstractC1889h0.m4288s(childAt, iIntValue);
                        }
                    }
                }
            }
            if (!z6) {
                this.f3987k = null;
            }
        }
        super.mo2074w(view, view2, z6, z7);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
