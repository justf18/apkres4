package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.emoji2.text.RunnableC0230j;
import androidx.recyclerview.widget.C0344b0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import p001a0.C0001a;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
public final class C0589m<S> extends AbstractC0599w {

    /* renamed from: U */
    public int f3400U;

    /* renamed from: V */
    public C0577b f3401V;

    /* renamed from: W */
    public C0594r f3402W;

    /* renamed from: X */
    public int f3403X;

    /* renamed from: Y */
    public C0579c f3404Y;

    /* renamed from: Z */
    public RecyclerView f3405Z;

    /* renamed from: a0 */
    public RecyclerView f3406a0;

    /* renamed from: b0 */
    public View f3407b0;

    /* renamed from: c0 */
    public View f3408c0;

    /* renamed from: d0 */
    public View f3409d0;

    /* renamed from: e0 */
    public View f3410e0;

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: h */
    public final void mo963h(Bundle bundle) {
        super.mo963h(bundle);
        if (bundle == null) {
            bundle = this.f1669h;
        }
        this.f3400U = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f3401V = (C0577b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f3402W = (C0594r) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: i */
    public final View mo997i(LayoutInflater layoutInflater, ViewGroup viewGroup) throws Resources.NotFoundException {
        int i7;
        int i8;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m994d(), this.f3400U);
        this.f3404Y = new C0579c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C0594r c0594r = this.f3401V.f3372c;
        if (C0592p.m1940B(contextThemeWrapper, R.attr.windowFullscreen)) {
            i7 = com.sekolah.cbt.R.layout.mtrl_calendar_vertical;
            i8 = 1;
        } else {
            i7 = com.sekolah.cbt.R.layout.mtrl_calendar_horizontal;
            i8 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i7, viewGroup, false);
        Resources resources = m1001u().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.mtrl_calendar_days_of_week_height);
        int i9 = C0595s.f3449f;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_calendar_month_vertical_padding) * (i9 - 1)) + (resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.mtrl_calendar_day_height) * i9) + resources.getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.sekolah.cbt.R.id.mtrl_calendar_days_of_week);
        AbstractC1945z0.m4474p(gridView, new C0583g(0));
        int i10 = this.f3401V.f3376g;
        gridView.setAdapter((ListAdapter) (i10 > 0 ? new C0581e(i10) : new C0581e()));
        gridView.setNumColumns(c0594r.f3445f);
        gridView.setEnabled(false);
        this.f3406a0 = (RecyclerView) viewInflate.findViewById(com.sekolah.cbt.R.id.mtrl_calendar_months);
        this.f3406a0.setLayoutManager(new C0584h(this, i8, i8));
        this.f3406a0.setTag("MONTHS_VIEW_GROUP_TAG");
        C0598v c0598v = new C0598v(contextThemeWrapper, this.f3401V, new C0001a(6, this));
        this.f3406a0.setAdapter(c0598v);
        int integer = contextThemeWrapper.getResources().getInteger(com.sekolah.cbt.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.sekolah.cbt.R.id.mtrl_calendar_year_selector_frame);
        this.f3405Z = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f3405Z.setLayoutManager(new GridLayoutManager(integer));
            this.f3405Z.setAdapter(new C0578b0(this));
            RecyclerView recyclerView2 = this.f3405Z;
            C0585i c0585i = new C0585i();
            AbstractC0602z.m1951c(null);
            AbstractC0602z.m1951c(null);
            recyclerView2.m1175g(c0585i);
        }
        if (viewInflate.findViewById(com.sekolah.cbt.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.sekolah.cbt.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC1945z0.m4474p(materialButton, new C0586j(0, this));
            View viewFindViewById = viewInflate.findViewById(com.sekolah.cbt.R.id.month_navigation_previous);
            this.f3407b0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.sekolah.cbt.R.id.month_navigation_next);
            this.f3408c0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f3409d0 = viewInflate.findViewById(com.sekolah.cbt.R.id.mtrl_calendar_year_selector_frame);
            this.f3410e0 = viewInflate.findViewById(com.sekolah.cbt.R.id.mtrl_calendar_day_selector_frame);
            m1938z(1);
            materialButton.setText(this.f3402W.m1944c());
            this.f3406a0.m1176h(new C0587k(this, c0598v, materialButton));
            materialButton.setOnClickListener(new ViewOnClickListenerC0588l(0, this));
            this.f3408c0.setOnClickListener(new ViewOnClickListenerC0582f(this, c0598v, 1));
            this.f3407b0.setOnClickListener(new ViewOnClickListenerC0582f(this, c0598v, 0));
        }
        if (!C0592p.m1940B(contextThemeWrapper, R.attr.windowFullscreen)) {
            new C0344b0().m1253a(this.f3406a0);
        }
        this.f3406a0.m1169b0(c0598v.f3458a.f3372c.m1945d(this.f3402W));
        AbstractC1945z0.m4474p(this.f3406a0, new C0583g(1));
        return viewInflate;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: m */
    public final void mo967m(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f3400U);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3401V);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f3402W);
    }

    /* renamed from: y */
    public final void m1937y(C0594r c0594r) {
        C0598v c0598v = (C0598v) this.f3406a0.getAdapter();
        int iM1945d = c0598v.f3458a.f3372c.m1945d(c0594r);
        int iM1945d2 = iM1945d - c0598v.f3458a.f3372c.m1945d(this.f3402W);
        boolean z6 = Math.abs(iM1945d2) > 3;
        boolean z7 = iM1945d2 > 0;
        this.f3402W = c0594r;
        if (z6 && z7) {
            this.f3406a0.m1169b0(iM1945d - 3);
            this.f3406a0.post(new RunnableC0230j(iM1945d, 1, this));
        } else if (!z6) {
            this.f3406a0.post(new RunnableC0230j(iM1945d, 1, this));
        } else {
            this.f3406a0.m1169b0(iM1945d + 3);
            this.f3406a0.post(new RunnableC0230j(iM1945d, 1, this));
        }
    }

    /* renamed from: z */
    public final void m1938z(int i7) {
        this.f3403X = i7;
        if (i7 == 2) {
            this.f3405Z.getLayoutManager().mo1133n0(this.f3402W.f3444e - ((C0578b0) this.f3405Z.getAdapter()).f3379a.f3401V.f3372c.f3444e);
            this.f3409d0.setVisibility(0);
            this.f3410e0.setVisibility(8);
            this.f3407b0.setVisibility(8);
            this.f3408c0.setVisibility(8);
            return;
        }
        if (i7 == 1) {
            this.f3409d0.setVisibility(8);
            this.f3410e0.setVisibility(0);
            this.f3407b0.setVisibility(0);
            this.f3408c0.setVisibility(0);
            m1937y(this.f3402W);
        }
    }
}
