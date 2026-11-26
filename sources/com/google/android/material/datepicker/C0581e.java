package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.sekolah.cbt.R;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
public final class C0581e extends BaseAdapter {

    /* renamed from: f */
    public static final int f3383f;

    /* renamed from: c */
    public final Calendar f3384c;

    /* renamed from: d */
    public final int f3385d;

    /* renamed from: e */
    public final int f3386e;

    static {
        f3383f = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C0581e() {
        Calendar calendarM1951c = AbstractC0602z.m1951c(null);
        this.f3384c = calendarM1951c;
        this.f3385d = calendarM1951c.getMaximum(7);
        this.f3386e = calendarM1951c.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f3385d;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        int i8 = this.f3385d;
        if (i7 >= i8) {
            return null;
        }
        int i9 = i7 + this.f3386e;
        if (i9 > i8) {
            i9 -= i8;
        }
        return Integer.valueOf(i9);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i8 = i7 + this.f3386e;
        int i9 = this.f3385d;
        if (i8 > i9) {
            i8 -= i9;
        }
        Calendar calendar = this.f3384c;
        calendar.set(7, i8);
        textView.setText(calendar.getDisplayName(7, f3383f, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C0581e(int i7) {
        Calendar calendarM1951c = AbstractC0602z.m1951c(null);
        this.f3384c = calendarM1951c;
        this.f3385d = calendarM1951c.getMaximum(7);
        this.f3386e = i7;
    }
}
