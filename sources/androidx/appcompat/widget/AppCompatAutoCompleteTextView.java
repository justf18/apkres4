package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.emoji2.text.C0241u;
import androidx.recyclerview.widget.C0343b;
import p048g.AbstractC0836a;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1311s0;
import p087l.C1338z;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView {

    /* renamed from: f */
    public static final int[] f310f = {R.attr.popupBackground};

    /* renamed from: c */
    public final C0343b f311c;

    /* renamed from: d */
    public final C1311s0 f312d;

    /* renamed from: e */
    public final C1338z f313e;

    public AppCompatAutoCompleteTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f312d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f312d.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f312d.m3224e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0836a.m2475V(inputConnectionOnCreateInputConnection, editorInfo, this);
        return this.f313e.m3275c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f312d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f312d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1593j.m3788r0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i7) {
        setDropDownBackgroundDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        this.f313e.m3276d(z6);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f313e.m3274a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f311c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f312d;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f312d;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        super.setTextAppearance(context, i7);
        C1311s0 c1311s0 = this.f312d;
        if (c1311s0 != null) {
            c1311s0.m3226g(context, i7);
        }
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.autoCompleteTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        AbstractC1337y2.m3270a(this, getContext());
        C0241u c0241uM845P = C0241u.m845P(getContext(), attributeSet, f310f, i7);
        if (((TypedArray) c0241uM845P.f1450e).hasValue(0)) {
            setDropDownBackgroundDrawable(c0241uM845P.m847A(0));
        }
        c0241uM845P.m863S();
        C0343b c0343b = new C0343b(this);
        this.f311c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f312d = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        c1311s0.m3222b();
        C1338z c1338z = new C1338z(this);
        this.f313e = c1338z;
        c1338z.mo3133b(attributeSet, i7);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerM3274a = c1338z.m3274a(keyListener);
        if (keyListenerM3274a == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM3274a);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }
}
