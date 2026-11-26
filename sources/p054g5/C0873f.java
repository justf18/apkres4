package p054g5;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.C0603a;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g5.f */
/* loaded from: classes.dex */
public final class C0873f extends LinearLayout {

    /* renamed from: e */
    public static final /* synthetic */ int f5293e = 0;

    /* renamed from: c */
    public ValueAnimator f5294c;

    /* renamed from: d */
    public final /* synthetic */ TabLayout f5295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0873f(TabLayout tabLayout, Context context) {
        super(context);
        this.f5295d = tabLayout;
        setWillNotDraw(false);
    }

    /* renamed from: a */
    public final void m2552a(int i7) {
        TabLayout tabLayout = this.f5295d;
        if (tabLayout.f3802U == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i7);
            C0603a c0603a = tabLayout.f3792K;
            Drawable drawable = tabLayout.f3818q;
            c0603a.getClass();
            RectF rectFM2035a = C0603a.m2035a(tabLayout, childAt);
            drawable.setBounds((int) rectFM2035a.left, drawable.getBounds().top, (int) rectFM2035a.right, drawable.getBounds().bottom);
            tabLayout.f3804c = i7;
        }
    }

    /* renamed from: b */
    public final void m2553b(int i7) {
        TabLayout tabLayout = this.f5295d;
        Rect bounds = tabLayout.f3818q.getBounds();
        tabLayout.f3818q.setBounds(bounds.left, 0, bounds.right, i7);
        requestLayout();
    }

    /* renamed from: c */
    public final void m2554c(View view, View view2, float f7) {
        TabLayout tabLayout = this.f5295d;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f3818q;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f3818q.getBounds().bottom);
        } else {
            tabLayout.f3792K.mo2036b(tabLayout, view, view2, f7, tabLayout.f3818q);
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4280k(this);
    }

    /* renamed from: d */
    public final void m2555d(int i7, int i8, boolean z6) {
        TabLayout tabLayout = this.f5295d;
        if (tabLayout.f3804c == i7) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i7);
        if (childAt2 == null) {
            m2552a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f3804c = i7;
        C0872e c0872e = new C0872e(this, childAt, childAt2);
        if (!z6) {
            this.f5294c.removeAllUpdateListeners();
            this.f5294c.addUpdateListener(c0872e);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f5294c = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.f3793L);
        valueAnimator.setDuration(i8);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(c0872e);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f5295d;
        int iHeight = tabLayout.f3818q.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f3818q.getIntrinsicHeight();
        }
        int i7 = tabLayout.f3785D;
        if (i7 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i7 != 1) {
            height = 0;
            if (i7 != 2) {
                iHeight = i7 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f3818q.getBounds().width() > 0) {
            Rect bounds = tabLayout.f3818q.getBounds();
            tabLayout.f3818q.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.f3818q.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        ValueAnimator valueAnimator = this.f5294c;
        TabLayout tabLayout = this.f5295d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            m2555d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f3804c == -1) {
            tabLayout.f3804c = tabLayout.getSelectedTabPosition();
        }
        m2552a(tabLayout.f3804c);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f5295d;
        boolean z6 = true;
        if (tabLayout.f3783B == 1 || tabLayout.f3786E == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) AbstractC1769e0.m4086g(getContext(), 16)) * 2)) {
                boolean z7 = false;
                for (int i10 = 0; i10 < childCount; i10++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i10).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z7 = true;
                    }
                }
                z6 = z7;
            } else {
                tabLayout.f3783B = 0;
                tabLayout.m2027k(false);
            }
            if (z6) {
                super.onMeasure(i7, i8);
            }
        }
    }
}
