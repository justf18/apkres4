package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.recyclerview.widget.C0343b;
import p087l.AbstractC1337y2;
import p087l.C1311s0;
import p087l.C1330x;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatToggleButton extends ToggleButton {

    /* renamed from: c */
    public final C0343b f363c;

    /* renamed from: d */
    public final C1311s0 f364d;

    /* renamed from: e */
    public C1330x f365e;

    public AppCompatToggleButton(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f365e == null) {
            this.f365e = new C1330x(this);
        }
        return this.f365e;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f364d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f364d.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f364d.m3224e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().m3266c(z6);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f364d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f364d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().m3267d(z6);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m3264a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f363c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f364d;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f364d;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1337y2.m3270a(this, getContext());
        C0343b c0343b = new C0343b(this);
        this.f363c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f364d = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        getEmojiTextViewHelper().m3265b(attributeSet, i7);
    }
}
