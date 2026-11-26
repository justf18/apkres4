package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.emoji2.text.C0241u;
import androidx.recyclerview.widget.C0343b;
import com.sekolah.cbt.R;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p087l.AbstractC1257h1;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1311s0;
import p087l.C1314t;
import p087l.C1330x;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: c */
    public final C1314t f321c;

    /* renamed from: d */
    public final C0343b f322d;

    /* renamed from: e */
    public final C1311s0 f323e;

    /* renamed from: f */
    public C1330x f324f;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f324f == null) {
            this.f324f = new C1330x(this);
        }
        return this.f324f;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1311s0 c1311s0 = this.f323e;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            c1314t.m3236b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            return c1314t.f6426a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            return c1314t.f6427b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f323e.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f323e.m3224e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0836a.m2475V(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().m3266c(z6);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            if (c1314t.f6430e) {
                c1314t.f6430e = false;
            } else {
                c1314t.f6430e = true;
                c1314t.m3236b();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f323e;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f323e;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1593j.m3788r0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().m3267d(z6);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f322d;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            c1314t.f6426a = colorStateList;
            c1314t.f6428c = true;
            c1314t.m3236b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1314t c1314t = this.f321c;
        if (c1314t != null) {
            c1314t.f6427b = mode;
            c1314t.f6429d = true;
            c1314t.m3236b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f323e;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f323e;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        super.setTextAppearance(context, i7);
        C1311s0 c1311s0 = this.f323e;
        if (c1311s0 != null) {
            c1311s0.m3226g(context, i7);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        AbstractC1337y2.m3270a(this, getContext());
        C1311s0 c1311s0 = new C1311s0(this);
        this.f323e = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        c1311s0.m3222b();
        C0343b c0343b = new C0343b(this);
        this.f322d = c0343b;
        c0343b.m1240k(attributeSet, i7);
        this.f321c = new C1314t(this);
        Context context2 = getContext();
        int[] iArr = AbstractC0735a.f4723m;
        C0241u c0241uM845P = C0241u.m845P(context2, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        AbstractC1945z0.m4473o(this, getContext(), iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(AbstractC0836a.m2463H(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(AbstractC0836a.m2463H(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c0241uM845P.m888z(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(AbstractC1257h1.m3183c(typedArray.getInt(3, -1), null));
            }
            c0241uM845P.m863S();
            getEmojiTextViewHelper().m3265b(attributeSet, i7);
        } catch (Throwable th) {
            c0241uM845P.m863S();
            throw th;
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i7) {
        setCheckMarkDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }
}
