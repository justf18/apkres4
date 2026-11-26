package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0356f0;
import com.sekolah.cbt.R;
import java.util.Locale;
import p015b5.C0525f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.b0 */
/* loaded from: classes.dex */
public final class C0578b0 extends AbstractC0356f0 {

    /* renamed from: a */
    public final C0589m f3379a;

    public C0578b0(C0589m c0589m) {
        this.f3379a = c0589m;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final int getItemCount() {
        return this.f3379a.f3401V.f3377h;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final void onBindViewHolder(AbstractC0354e1 abstractC0354e1, int i7) {
        C0576a0 c0576a0 = (C0576a0) abstractC0354e1;
        C0589m c0589m = this.f3379a;
        int i8 = c0589m.f3401V.f3372c.f3444e + i7;
        c0576a0.f3371a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i8)));
        TextView textView = c0576a0.f3371a;
        Context context = textView.getContext();
        textView.setContentDescription(AbstractC0602z.m1950b().get(1) == i8 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i8)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i8)));
        C0579c c0579c = c0589m.f3404Y;
        if (AbstractC0602z.m1950b().get(1) == i8) {
            C0525f c0525f = c0579c.f3381b;
        } else {
            C0525f c0525f2 = c0579c.f3380a;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0356f0
    public final AbstractC0354e1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new C0576a0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
