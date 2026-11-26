package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
public final class C0593q<S> extends AbstractC0599w {

    /* renamed from: U */
    public int f3440U;

    /* renamed from: V */
    public C0577b f3441V;

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: h */
    public final void mo963h(Bundle bundle) {
        super.mo963h(bundle);
        if (bundle == null) {
            bundle = this.f1669h;
        }
        this.f3440U = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f3441V = (C0577b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: i */
    public final View mo997i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(m994d(), this.f3440U));
        throw null;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: m */
    public final void mo967m(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f3440U);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3441V);
    }
}
