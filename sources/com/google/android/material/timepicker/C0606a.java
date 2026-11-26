package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import p138r4.AbstractC1767d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.timepicker.a */
/* loaded from: classes.dex */
public final class C0606a extends AbstractC1767d0 {

    /* renamed from: c */
    public final /* synthetic */ ChipTextInputComboView f3968c;

    public C0606a(ChipTextInputComboView chipTextInputComboView) {
        this.f3968c = chipTextInputComboView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean zIsEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f3968c;
        if (zIsEmpty) {
            chipTextInputComboView.f3936c.setText(ChipTextInputComboView.m2068a(chipTextInputComboView, "00"));
            return;
        }
        String strM2068a = ChipTextInputComboView.m2068a(chipTextInputComboView, editable);
        Chip chip = chipTextInputComboView.f3936c;
        if (TextUtils.isEmpty(strM2068a)) {
            strM2068a = ChipTextInputComboView.m2068a(chipTextInputComboView, "00");
        }
        chip.setText(strM2068a);
    }
}
