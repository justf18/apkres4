package p138r4;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.C0360g1;
import com.google.android.material.internal.NavigationMenuView;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.r */
/* loaded from: classes.dex */
public final class C1786r extends C0360g1 {

    /* renamed from: h */
    public final /* synthetic */ C1789u f7649h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1786r(C1789u c1789u, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f7649h = c1789u;
    }

    @Override // androidx.recyclerview.widget.C0360g1, p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        super.mo1281h(view, c1994n);
        C1789u c1789u = this.f7649h.f7659g.f7644d;
        int i7 = 0;
        for (int i8 = 0; i8 < c1789u.f7659g.f7641a.size(); i8++) {
            int itemViewType = c1789u.f7659g.getItemViewType(i8);
            if (itemViewType == 0 || itemViewType == 1) {
                i7++;
            }
        }
        c1994n.f7995a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i7, 1, false));
    }
}
