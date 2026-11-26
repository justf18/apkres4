package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import com.google.android.material.datepicker.C0586j;
import p138r4.C1762b;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: i */
    public static final int[] f3526i = {R.attr.state_checked};

    /* renamed from: f */
    public boolean f3527f;

    /* renamed from: g */
    public boolean f3528g;

    /* renamed from: h */
    public boolean f3529h;

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f3527f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        return this.f3527f ? View.mergeDrawableStates(super.onCreateDrawableState(i7 + 1), f3526i) : super.onCreateDrawableState(i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1762b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1762b c1762b = (C1762b) parcelable;
        super.onRestoreInstanceState(c1762b.f90c);
        setChecked(c1762b.f7539e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1762b c1762b = new C1762b(super.onSaveInstanceState());
        c1762b.f7539e = this.f3527f;
        return c1762b;
    }

    public void setCheckable(boolean z6) {
        if (this.f3528g != z6) {
            this.f3528g = z6;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z6) {
        if (!this.f3528g || this.f3527f == z6) {
            return;
        }
        this.f3527f = z6;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z6) {
        this.f3529h = z6;
    }

    @Override // android.view.View
    public void setPressed(boolean z6) {
        if (this.f3529h) {
            super.setPressed(z6);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f3527f);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3528g = true;
        this.f3529h = true;
        AbstractC1945z0.m4474p(this, new C0586j(3, this));
    }
}
