package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import androidx.recyclerview.widget.AbstractC0392s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public final class C0587k extends AbstractC0392s0 {

    /* renamed from: a */
    public final /* synthetic */ C0598v f3395a;

    /* renamed from: b */
    public final /* synthetic */ MaterialButton f3396b;

    /* renamed from: c */
    public final /* synthetic */ C0589m f3397c;

    public C0587k(C0589m c0589m, C0598v c0598v, MaterialButton materialButton) {
        this.f3397c = c0589m;
        this.f3395a = c0598v;
        this.f3396b = materialButton;
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: a */
    public final void mo1298a(RecyclerView recyclerView, int i7) {
        if (i7 == 0) {
            recyclerView.announceForAccessibility(this.f3396b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0392s0
    /* renamed from: b */
    public final void mo1299b(RecyclerView recyclerView, int i7, int i8) {
        C0577b c0577b = this.f3395a.f3458a;
        C0589m c0589m = this.f3397c;
        int iM1104K0 = i7 < 0 ? ((LinearLayoutManager) c0589m.f3406a0.getLayoutManager()).m1104K0() : ((LinearLayoutManager) c0589m.f3406a0.getLayoutManager()).m1105L0();
        Calendar calendarM1949a = AbstractC0602z.m1949a(c0577b.f3372c.f3442c);
        calendarM1949a.add(2, iM1104K0);
        c0589m.f3402W = new C0594r(calendarM1949a);
        Calendar calendarM1949a2 = AbstractC0602z.m1949a(c0577b.f3372c.f3442c);
        calendarM1949a2.add(2, iM1104K0);
        calendarM1949a2.set(5, 1);
        Calendar calendarM1949a3 = AbstractC0602z.m1949a(calendarM1949a2);
        calendarM1949a3.get(2);
        calendarM1949a3.get(1);
        calendarM1949a3.getMaximum(7);
        calendarM1949a3.getActualMaximum(5);
        calendarM1949a3.getTimeInMillis();
        long timeInMillis = calendarM1949a3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = AbstractC0602z.f3462a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.f3396b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
