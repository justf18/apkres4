package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.recyclerview.widget.C0343b;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import p087l.AbstractC1309r3;
import p087l.AbstractC1337y2;
import p087l.AbstractC1341z2;
import p087l.C1227b1;
import p087l.C1311s0;
import p087l.C1330x;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatButton extends Button {

    /* renamed from: c */
    public final C0343b f314c;

    /* renamed from: d */
    public final C1311s0 f315d;

    /* renamed from: e */
    public C1330x f316e;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f316e == null) {
            this.f316e = new C1330x(this);
        }
        return this.f316e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            c0343b.m1230a();
        }
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            c1311s0.m3222b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeMaxTextSize();
        }
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
        return c1311s0 != null ? c1311s0.f6418i.f6222f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC1309r3.f6408b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            return c1311s0.f6418i.f6217a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            return c0343b.m1237h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            return c0343b.m1238i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f315d.m3223d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f315d.m3224e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 == null || AbstractC1309r3.f6408b) {
            return;
        }
        c1311s0.f6418i.m3138a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        super.onTextChanged(charSequence, i7, i8, i9);
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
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
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            c1311s0.m3229j(i7);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            c0343b.m1242m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            c0343b.m1243n(i7);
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

    public void setSupportAllCaps(boolean z6) {
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            c1311s0.f6410a.setAllCaps(z6);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            c0343b.m1248s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0343b c0343b = this.f314c;
        if (c0343b != null) {
            c0343b.m1249t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1311s0 c1311s0 = this.f315d;
        c1311s0.m3230k(colorStateList);
        c1311s0.m3222b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1311s0 c1311s0 = this.f315d;
        c1311s0.m3231l(mode);
        c1311s0.m3222b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        super.setTextAppearance(context, i7);
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            c1311s0.m3226g(context, i7);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i7, float f7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z6 = AbstractC1309r3.f6408b;
        if (z6) {
            super.setTextSize(i7, f7);
            return;
        }
        C1311s0 c1311s0 = this.f315d;
        if (c1311s0 != null) {
            C1227b1 c1227b1 = c1311s0.f6418i;
            if (z6 || c1227b1.m3140e()) {
                return;
            }
            c1227b1.m3141f(i7, f7);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1341z2.m3285a(context);
        AbstractC1337y2.m3270a(this, getContext());
        C0343b c0343b = new C0343b(this);
        this.f314c = c0343b;
        c0343b.m1240k(attributeSet, i7);
        C1311s0 c1311s0 = new C1311s0(this);
        this.f315d = c1311s0;
        c1311s0.m3225f(attributeSet, i7);
        c1311s0.m3222b();
        getEmojiTextViewHelper().m3265b(attributeSet, i7);
    }
}
