package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.sekolah.cbt.R;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: v */
    public static final /* synthetic */ int f3966v = 0;

    /* renamed from: u */
    public final Chip f3967u;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ViewOnClickListenerC0612g viewOnClickListenerC0612g = new ViewOnClickListenerC0612g(this);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        materialButtonToggleGroup.f3275e.add(new C0611f());
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f3967u = chip2;
        ViewOnTouchListenerC0614i viewOnTouchListenerC0614i = new ViewOnTouchListenerC0614i(new GestureDetector(getContext(), new C0613h(this)));
        chip.setOnTouchListener(viewOnTouchListenerC0614i);
        chip2.setOnTouchListener(viewOnTouchListenerC0614i);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(viewOnClickListenerC0612g);
        chip2.setOnClickListener(viewOnClickListenerC0612g);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (view == this && i7 == 0) {
            this.f3967u.sendAccessibilityEvent(8);
        }
    }
}
