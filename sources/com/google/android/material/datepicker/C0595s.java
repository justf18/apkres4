package com.google.android.material.datepicker;

import android.widget.BaseAdapter;
import java.util.Calendar;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.s */
/* loaded from: classes.dex */
public final class C0595s extends BaseAdapter {

    /* renamed from: f */
    public static final int f3449f = AbstractC0602z.m1951c(null).getMaximum(4);

    /* renamed from: g */
    public static final int f3450g = (AbstractC0602z.m1951c(null).getMaximum(7) + AbstractC0602z.m1951c(null).getMaximum(5)) - 1;

    /* renamed from: c */
    public final C0594r f3451c;

    /* renamed from: d */
    public C0579c f3452d;

    /* renamed from: e */
    public final C0577b f3453e;

    public C0595s(C0594r c0594r, C0577b c0577b) {
        this.f3451c = c0594r;
        this.f3453e = c0577b;
        throw null;
    }

    /* renamed from: a */
    public final int m1946a() {
        int firstDayOfWeek = this.f3453e.f3376g;
        C0594r c0594r = this.f3451c;
        Calendar calendar = c0594r.f3442c;
        int i7 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i8 = i7 - firstDayOfWeek;
        return i8 < 0 ? i8 + c0594r.f3445f : i8;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i7) {
        if (i7 < m1946a() || i7 > m1948c()) {
            return null;
        }
        int iM1946a = (i7 - m1946a()) + 1;
        Calendar calendarM1949a = AbstractC0602z.m1949a(this.f3451c.f3442c);
        calendarM1949a.set(5, iM1946a);
        return Long.valueOf(calendarM1949a.getTimeInMillis());
    }

    /* renamed from: c */
    public final int m1948c() {
        return (m1946a() + this.f3451c.f3446g) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f3450g;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7 / this.f3451c.f3445f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            android.content.Context r0 = r7.getContext()
            com.google.android.material.datepicker.c r1 = r4.f3452d
            if (r1 != 0) goto Lf
            com.google.android.material.datepicker.c r1 = new com.google.android.material.datepicker.c
            r1.<init>(r0)
            r4.f3452d = r1
        Lf:
            r0 = r6
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r6 != 0) goto L27
            android.content.Context r6 = r7.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r0 = 2131427409(0x7f0b0051, float:1.8476433E38)
            android.view.View r6 = r6.inflate(r0, r7, r1)
            r0 = r6
            android.widget.TextView r0 = (android.widget.TextView) r0
        L27:
            int r6 = r4.m1946a()
            int r6 = r5 - r6
            if (r6 < 0) goto L5d
            com.google.android.material.datepicker.r r7 = r4.f3451c
            int r2 = r7.f3446g
            if (r6 < r2) goto L36
            goto L5d
        L36:
            r2 = 1
            int r6 = r6 + r2
            r0.setTag(r7)
            android.content.res.Resources r7 = r0.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r3 = "%d"
            java.lang.String r6 = java.lang.String.format(r7, r3, r6)
            r0.setText(r6)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L65
        L5d:
            r6 = 8
            r0.setVisibility(r6)
            r0.setEnabled(r1)
        L65:
            java.lang.Long r5 = r4.getItem(r5)
            if (r5 != 0) goto L6c
            goto L6e
        L6c:
            if (r0 != 0) goto L6f
        L6e:
            return r0
        L6f:
            r0.getContext()
            java.util.Calendar r5 = com.google.android.material.datepicker.AbstractC0602z.m1950b()
            r5.getTimeInMillis()
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C0595s.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
