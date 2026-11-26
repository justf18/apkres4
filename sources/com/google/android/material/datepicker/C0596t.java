package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.t */
/* loaded from: classes.dex */
public final class C0596t implements AdapterView.OnItemClickListener {

    /* renamed from: c */
    public final /* synthetic */ MaterialCalendarGridView f3454c;

    /* renamed from: d */
    public final /* synthetic */ C0598v f3455d;

    public C0596t(C0598v c0598v, MaterialCalendarGridView materialCalendarGridView) {
        this.f3455d = c0598v;
        this.f3454c = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        MaterialCalendarGridView materialCalendarGridView = this.f3454c;
        C0595s c0595sM1936a = materialCalendarGridView.m1936a();
        if (i7 < c0595sM1936a.m1946a() || i7 > c0595sM1936a.m1948c()) {
            return;
        }
        if (materialCalendarGridView.m1936a().getItem(i7).longValue() >= ((C0589m) this.f3455d.f3459b.f9d).f3401V.f3374e.f3382c) {
            throw null;
        }
    }
}
