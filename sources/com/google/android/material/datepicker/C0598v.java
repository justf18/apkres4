package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0356f0;
import androidx.recyclerview.widget.C0388q0;
import com.sekolah.cbt.R;
import java.util.Calendar;
import p001a0.C0001a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.v */
/* loaded from: classes.dex */
public final class C0598v extends AbstractC0356f0 {

    /* renamed from: a */
    public final C0577b f3458a;

    /* renamed from: b */
    public final C0001a f3459b;

    /* renamed from: c */
    public final int f3460c;

    public C0598v(ContextThemeWrapper contextThemeWrapper, C0577b c0577b, C0001a c0001a) {
        C0594r c0594r = c0577b.f3372c;
        C0594r c0594r2 = c0577b.f3373d;
        C0594r c0594r3 = c0577b.f3375f;
        if (c0594r.f3442c.compareTo(c0594r3.f3442c) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c0594r3.f3442c.compareTo(c0594r2.f3442c) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f3460c = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * C0595s.f3449f) + (C0592p.m1940B(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f3458a = c0577b;
        this.f3459b = c0001a;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final int getItemCount() {
        return this.f3458a.f3378i;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final long getItemId(int i7) {
        Calendar calendarM1949a = AbstractC0602z.m1949a(this.f3458a.f3372c.f3442c);
        calendarM1949a.add(2, i7);
        calendarM1949a.set(5, 1);
        Calendar calendarM1949a2 = AbstractC0602z.m1949a(calendarM1949a);
        calendarM1949a2.get(2);
        calendarM1949a2.get(1);
        calendarM1949a2.getMaximum(7);
        calendarM1949a2.getActualMaximum(5);
        calendarM1949a2.getTimeInMillis();
        return calendarM1949a2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final void onBindViewHolder(AbstractC0354e1 abstractC0354e1, int i7) {
        C0597u c0597u = (C0597u) abstractC0354e1;
        C0577b c0577b = this.f3458a;
        Calendar calendarM1949a = AbstractC0602z.m1949a(c0577b.f3372c.f3442c);
        calendarM1949a.add(2, i7);
        C0594r c0594r = new C0594r(calendarM1949a);
        c0597u.f3456a.setText(c0594r.m1944c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c0597u.f3457b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.m1936a() == null || !c0594r.equals(materialCalendarGridView.m1936a().f3451c)) {
            new C0595s(c0594r, c0577b);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.m1936a().getClass();
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final AbstractC0354e1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C0592p.m1940B(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new C0597u(linearLayout, false);
        }
        linearLayout.setLayoutParams(new C0388q0(-1, this.f3460c));
        return new C0597u(linearLayout, true);
    }
}
