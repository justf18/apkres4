package p166v3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.m */
/* loaded from: classes.dex */
public final class C2042m extends RecyclerView {

    /* renamed from: A0 */
    public final /* synthetic */ ViewPager2 f8090A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2042m(ViewPager2 viewPager2, Context context) {
        super(context);
        this.f8090A0 = viewPager2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f8090A0.f2311v.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f8090A0;
        accessibilityEvent.setFromIndex(viewPager2.f2295f);
        accessibilityEvent.setToIndex(viewPager2.f2295f);
        accessibilityEvent.setSource((ViewPager2) viewPager2.f2311v.f1466f);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f8090A0.f2309t && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f8090A0.f2309t && super.onTouchEvent(motionEvent);
    }
}
