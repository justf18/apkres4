package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.SpinnerAdapter;
import androidx.emoji2.text.C0235o;
import androidx.recyclerview.widget.C0376m;
import com.sekolah.cbt.R;
import p087l.C1268j2;
import p087l.C1273k2;
import p087l.C1307r1;
import p087l.RunnableC1255h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: c */
    public RunnableC1255h f396c;

    /* renamed from: d */
    public final LinearLayoutCompat f397d;

    /* renamed from: e */
    public AppCompatSpinner f398e;

    /* renamed from: f */
    public boolean f399f;

    /* renamed from: g */
    public int f400g;

    /* renamed from: h */
    public int f401h;

    /* renamed from: i */
    public int f402i;

    /* renamed from: j */
    public int f403j;

    static {
        new DecelerateInterpolator();
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        new C0376m(1, this);
        setHorizontalScrollBarEnabled(false);
        C0235o c0235oM834b = C0235o.m834b(context);
        setContentHeight(c0235oM834b.m836d());
        this.f401h = c0235oM834b.f1437a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new C1307r1(-2, -1));
        this.f397d = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: a */
    public final void m226a() {
        AppCompatSpinner appCompatSpinner = this.f398e;
        if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
            return;
        }
        removeView(this.f398e);
        addView(this.f397d, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f398e.getSelectedItemPosition());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RunnableC1255h runnableC1255h = this.f396c;
        if (runnableC1255h != null) {
            post(runnableC1255h);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0235o c0235oM834b = C0235o.m834b(getContext());
        setContentHeight(c0235oM834b.m836d());
        this.f401h = c0235oM834b.f1437a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC1255h runnableC1255h = this.f396c;
        if (runnableC1255h != null) {
            removeCallbacks(runnableC1255h);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i7, long j7) {
        ((C1273k2) view).getClass();
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        boolean z6 = mode == 1073741824;
        setFillViewport(z6);
        LinearLayoutCompat linearLayoutCompat = this.f397d;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f400g = -1;
        } else {
            if (childCount > 2) {
                this.f400g = (int) (View.MeasureSpec.getSize(i7) * 0.4f);
            } else {
                this.f400g = View.MeasureSpec.getSize(i7) / 2;
            }
            this.f400g = Math.min(this.f400g, this.f401h);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f402i, 1073741824);
        if (z6 || !this.f399f) {
            m226a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i7)) {
                AppCompatSpinner appCompatSpinner = this.f398e;
                if (appCompatSpinner == null || appCompatSpinner.getParent() != this) {
                    if (this.f398e == null) {
                        AppCompatSpinner appCompatSpinner2 = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
                        appCompatSpinner2.setLayoutParams(new C1307r1(-2, -1));
                        appCompatSpinner2.setOnItemSelectedListener(this);
                        this.f398e = appCompatSpinner2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.f398e, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f398e.getAdapter() == null) {
                        this.f398e.setAdapter((SpinnerAdapter) new C1268j2(this));
                    }
                    Runnable runnable = this.f396c;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f396c = null;
                    }
                    this.f398e.setSelection(this.f403j);
                }
            } else {
                m226a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i7, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z6 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f403j);
    }

    public void setAllowCollapse(boolean z6) {
        this.f399f = z6;
    }

    public void setContentHeight(int i7) {
        this.f402i = i7;
        requestLayout();
    }

    public void setTabSelected(int i7) {
        this.f403j = i7;
        LinearLayoutCompat linearLayoutCompat = this.f397d;
        int childCount = linearLayoutCompat.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i8);
            boolean z6 = i8 == i7;
            childAt.setSelected(z6);
            if (z6) {
                View childAt2 = linearLayoutCompat.getChildAt(i7);
                Runnable runnable = this.f396c;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                RunnableC1255h runnableC1255h = new RunnableC1255h(1, this, childAt2);
                this.f396c = runnableC1255h;
                post(runnableC1255h);
            }
            i8++;
        }
        AppCompatSpinner appCompatSpinner = this.f398e;
        if (appCompatSpinner == null || i7 < 0) {
            return;
        }
        appCompatSpinner.setSelection(i7);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
