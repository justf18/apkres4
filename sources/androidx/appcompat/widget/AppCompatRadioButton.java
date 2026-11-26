package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.recyclerview.widget.C0343b;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1311s0;
import p087l.C1314t;
import p087l.C1330x;
import p177x2.InterfaceC2155v;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements InterfaceC2155v {

    /* renamed from: c */
    public final C1314t f341c;

    /* renamed from: d */
    public final C0343b f342d;

    /* renamed from: e */
    public final C1311s0 f343e;

    /* renamed from: f */
    public C1330x f344f;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f344f == null) {
            this.f344f = new C1330x(this);
        }
        return this.f344f;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f343e;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            c1314t.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    @Override // p177x2.InterfaceC2155v
    public ColorStateList getSupportButtonTintList() {
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            return c1314t.f6426a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            return c1314t.f6427b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f343e.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f343e.m3224e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().m3266c(z6);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            if (c1314t.f6430e) {
                c1314t.f6430e = false;
            } else {
                c1314t.f6430e = true;
                c1314t.m3235a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f343e;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f343e;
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
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f342d;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    @Override // p177x2.InterfaceC2155v
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            c1314t.f6426a = colorStateList;
            c1314t.f6428c = true;
            c1314t.m3235a();
        }
    }

    @Override // p177x2.InterfaceC2155v
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1314t c1314t = this.f341c;
        if (c1314t != null) {
            c1314t.f6427b = mode;
            c1314t.f6429d = true;
            c1314t.m3235a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f343e;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f343e;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        AbstractC1337y2.m3270a(this, getContext());
        C1314t c1314t = new C1314t(this);
        this.f341c = c1314t;
        c1314t.m3237c(attributeSet, i7);
        C0343b c0343b = new C0343b(this);
        this.f342d = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f343e = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        getEmojiTextViewHelper().m3265b(attributeSet, i7);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i7) {
        setButtonDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }
}
