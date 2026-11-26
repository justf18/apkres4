package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.f */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0582f implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f3387c;

    /* renamed from: d */
    public final /* synthetic */ C0598v f3388d;

    /* renamed from: e */
    public final /* synthetic */ C0589m f3389e;

    public /* synthetic */ ViewOnClickListenerC0582f(C0589m c0589m, C0598v c0598v, int i7) {
        this.f3387c = i7;
        this.f3389e = c0589m;
        this.f3388d = c0598v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3387c) {
            case 0:
                C0589m c0589m = this.f3389e;
                int iM1105L0 = ((LinearLayoutManager) c0589m.f3406a0.getLayoutManager()).m1105L0() - 1;
                if (iM1105L0 >= 0) {
                    Calendar calendarM1949a = AbstractC0602z.m1949a(this.f3388d.f3458a.f3372c.f3442c);
                    calendarM1949a.add(2, iM1105L0);
                    c0589m.m1937y(new C0594r(calendarM1949a));
                    break;
                }
                break;
            default:
                C0589m c0589m2 = this.f3389e;
                int iM1104K0 = ((LinearLayoutManager) c0589m2.f3406a0.getLayoutManager()).m1104K0() + 1;
                if (iM1104K0 < c0589m2.f3406a0.getAdapter().getItemCount()) {
                    Calendar calendarM1949a2 = AbstractC0602z.m1949a(this.f3388d.f3458a.f3372c.f3442c);
                    calendarM1949a2.add(2, iM1104K0);
                    c0589m2.m1937y(new C0594r(calendarM1949a2));
                    break;
                }
                break;
        }
    }
}
