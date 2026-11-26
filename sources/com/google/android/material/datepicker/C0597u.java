package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0354e1;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p151t2.AbstractC1945z0;
import p151t2.C1877e0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.u */
/* loaded from: classes.dex */
public final class C0597u extends AbstractC0354e1 {

    /* renamed from: a */
    public final TextView f3456a;

    /* renamed from: b */
    public final MaterialCalendarGridView f3457b;

    public C0597u(LinearLayout linearLayout, boolean z6) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f3456a = textView;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        new C1877e0(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).m2442d(textView, Boolean.TRUE);
        this.f3457b = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z6) {
            return;
        }
        textView.setVisibility(8);
    }
}
