package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.recyclerview.widget.C0343b;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p001a0.C0001a;
import p048g.AbstractC0836a;
import p087l.AbstractC1281m0;
import p087l.AbstractC1309r3;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1227b1;
import p087l.C1311s0;
import p087l.C1319u0;
import p087l.C1330x;
import p087l.C1338z;
import p087l.InterfaceC1315t0;
import p090l2.AbstractC1357g;
import p121p1.AbstractC1593j;
import p136r2.AbstractC1740e;
import p136r2.C1739d;
import p172w2.AbstractC2079b;
import p172w2.AbstractC2080c;
import p177x2.AbstractC2149p;
import p177x2.AbstractC2150q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatTextView extends TextView {

    /* renamed from: c */
    public final C0343b f356c;

    /* renamed from: d */
    public final C1311s0 f357d;

    /* renamed from: e */
    public final C1338z f358e;

    /* renamed from: f */
    public C1330x f359f;

    /* renamed from: g */
    public boolean f360g;

    /* renamed from: h */
    public C0001a f361h;

    /* renamed from: i */
    public Future f362i;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f359f == null) {
            this.f359f = new C1330x(this);
        }
        return this.f359f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeMaxTextSize();
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            return Math.round(c1311s0.f6418i.f6221e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeMinTextSize();
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            return Math.round(c1311s0.f6418i.f6220d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeStepGranularity();
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            return Math.round(c1311s0.f6418i.f6219c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1311s0 c1311s0 = this.f357d;
        return c1311s0 != null ? c1311s0.f6418i.f6222f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            return c1311s0.f6418i.f6217a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1315t0 getSuperCaller() {
        if (this.f361h == null) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 28) {
                this.f361h = new C1319u0(this);
            } else if (i7 >= 26) {
                this.f361h = new C0001a(20, this);
            }
        }
        return this.f361h;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f357d.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f357d.m3224e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f362i;
        if (future != null) {
            try {
                this.f362i = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                AbstractC1593j.m3755J(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1338z c1338z;
        if (Build.VERSION.SDK_INT >= 28 || (c1338z = this.f358e) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1338z.f6490c;
        return textClassifier == null ? AbstractC1281m0.m3201a((TextView) c1338z.f6489b) : textClassifier;
    }

    public C1739d getTextMetricsParamsCompat() {
        return AbstractC1593j.m3755J(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i7;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f357d.getClass();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 && inputConnectionOnCreateInputConnection != null) {
            CharSequence text = getText();
            if (i8 >= 30) {
                AbstractC2079b.m4636a(editorInfo, text);
            } else {
                text.getClass();
                if (i8 >= 30) {
                    AbstractC2079b.m4636a(editorInfo, text);
                } else {
                    int i9 = editorInfo.initialSelStart;
                    int i10 = editorInfo.initialSelEnd;
                    int i11 = i9 > i10 ? i10 : i9;
                    if (i9 <= i10) {
                        i9 = i10;
                    }
                    int length = text.length();
                    if (i11 < 0 || i9 > length || (i7 = editorInfo.inputType & 4095) == 129 || i7 == 225 || i7 == 18) {
                        AbstractC2080c.m4637a(editorInfo, null, 0, 0);
                    } else if (length <= 2048) {
                        AbstractC2080c.m4637a(editorInfo, text, i11, i9);
                    } else {
                        int i12 = i9 - i11;
                        int i13 = i12 > 1024 ? 0 : i12;
                        int i14 = 2048 - i13;
                        int iMin = Math.min(text.length() - i9, i14 - Math.min(i11, (int) (i14 * 0.8d)));
                        int iMin2 = Math.min(i11, i14 - iMin);
                        int i15 = i11 - iMin2;
                        if (Character.isLowSurrogate(text.charAt(i15))) {
                            i15++;
                            iMin2--;
                        }
                        if (Character.isHighSurrogate(text.charAt((i9 + iMin) - 1))) {
                            iMin--;
                        }
                        int i16 = iMin2 + i13;
                        AbstractC2080c.m4637a(editorInfo, i13 != i12 ? TextUtils.concat(text.subSequence(i15, i15 + iMin2), text.subSequence(i9, iMin + i9)) : text.subSequence(i15, i16 + iMin + i15), iMin2, i16);
                    }
                }
            }
        }
        AbstractC0836a.m2475V(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 == null || AbstractC1309r3.f6408b) {
            return;
        }
        c1311s0.f6418i.m3138a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i8) {
        Future future = this.f362i;
        if (future != null) {
            try {
                this.f362i = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                AbstractC1593j.m3755J(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i7, i8);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        super.onTextChanged(charSequence, i7, i8, i9);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            C1227b1 c1227b1 = c1311s0.f6418i;
            if (AbstractC1309r3.f6408b || !c1227b1.m3140e()) {
                return;
            }
            c1227b1.m3138a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().m3266c(z6);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i7, int i8, int i9, int i10) {
        if (AbstractC1309r3.f6408b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i7, i8, i9, i10);
            return;
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3227h(i7, i8, i9, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i7) {
        if (AbstractC1309r3.f6408b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i7);
            return;
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3228i(iArr, i7);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i7) {
        if (AbstractC1309r3.f6408b) {
            super.setAutoSizeTextTypeWithDefaults(i7);
            return;
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3229j(i7);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1311s0 c1311s0 = this.f357d;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m3264a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo86n(i7);
        } else {
            AbstractC1593j.m3776j0(this, i7);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo80h(i7);
        } else {
            AbstractC1593j.m3778k0(this, i7);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i7) {
        AbstractC1593j.m3775j(i7);
        if (i7 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i7 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(AbstractC1740e abstractC1740e) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC1593j.m3755J(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f356c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f357d;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f357d;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3226g(context, i7);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1338z c1338z;
        if (Build.VERSION.SDK_INT >= 28 || (c1338z = this.f358e) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1338z.f6490c = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC1740e> future) {
        this.f362i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1739d c1739d) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c1739d.f7444b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i7 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i7 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i7 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i7 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i7 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i7 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i7 = 7;
            }
        }
        AbstractC2149p.m4788h(this, i7);
        getPaint().set(c1739d.f7443a);
        AbstractC2150q.m4793e(this, c1739d.f7445c);
        AbstractC2150q.m4796h(this, c1739d.f7446d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i7, float f7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z6 = AbstractC1309r3.f6408b;
        if (z6) {
            super.setTextSize(i7, f7);
            return;
        }
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            C1227b1 c1227b1 = c1311s0.f6418i;
            if (z6 || c1227b1.m3140e()) {
                return;
            }
            c1227b1.m3141f(i7, f7);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i7) {
        Typeface typefaceCreate;
        if (this.f360g) {
            return;
        }
        if (typeface == null || i7 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            AbstractC0836a abstractC0836a = AbstractC1357g.f6536a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i7);
        }
        this.f360g = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i7);
        } finally {
            this.f360g = false;
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        this.f360g = false;
        this.f361h = null;
        AbstractC1337y2.m3270a(this, getContext());
        C0343b c0343b = new C0343b(this);
        this.f356c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f357d = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        c1311s0.m3222b();
        C1338z c1338z = new C1338z();
        c1338z.f6489b = this;
        this.f358e = c1338z;
        getEmojiTextViewHelper().m3265b(attributeSet, i7);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i7 != 0 ? AbstractC0836a.m2463H(context, i7) : null, i8 != 0 ? AbstractC0836a.m2463H(context, i8) : null, i9 != 0 ? AbstractC0836a.m2463H(context, i9) : null, i10 != 0 ? AbstractC0836a.m2463H(context, i10) : null);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i7 != 0 ? AbstractC0836a.m2463H(context, i7) : null, i8 != 0 ? AbstractC0836a.m2463H(context, i8) : null, i9 != 0 ? AbstractC0836a.m2463H(context, i9) : null, i10 != 0 ? AbstractC0836a.m2463H(context, i10) : null);
        C1311s0 c1311s0 = this.f357d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }
}
