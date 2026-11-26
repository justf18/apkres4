package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: c */
    public int f3562c;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m1974a(int i7, boolean z6) {
        super.setVisibility(i7);
        if (z6) {
            this.f3562c = i7;
        }
    }

    public final int getUserSetVisibility() {
        return this.f3562c;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i7) {
        m1974a(i7, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3562c = getVisibility();
    }
}
