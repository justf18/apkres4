package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.emoji2.text.C0232l;
import androidx.emoji2.text.C0241u;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p052g3.C0853h;
import p064i.C0979a;
import p075j2.AbstractC1121d;
import p087l.AbstractC1257h1;
import p087l.AbstractC1309r3;
import p087l.AbstractC1333x2;
import p087l.AbstractC1337y2;
import p087l.C1311s0;
import p087l.C1329w2;
import p087l.C1330x;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p151t2.C1877e0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: T */
    public static final C1329w2 f449T = new C1329w2(Float.class, "thumbPos", 0);

    /* renamed from: U */
    public static final int[] f450U = {R.attr.state_checked};

    /* renamed from: A */
    public final int f451A;

    /* renamed from: B */
    public float f452B;

    /* renamed from: C */
    public int f453C;

    /* renamed from: D */
    public int f454D;

    /* renamed from: E */
    public int f455E;

    /* renamed from: F */
    public int f456F;

    /* renamed from: G */
    public int f457G;

    /* renamed from: H */
    public int f458H;

    /* renamed from: I */
    public int f459I;

    /* renamed from: J */
    public boolean f460J;

    /* renamed from: K */
    public final TextPaint f461K;

    /* renamed from: L */
    public ColorStateList f462L;

    /* renamed from: M */
    public StaticLayout f463M;

    /* renamed from: N */
    public StaticLayout f464N;

    /* renamed from: O */
    public C0979a f465O;

    /* renamed from: P */
    public ObjectAnimator f466P;

    /* renamed from: Q */
    public C1330x f467Q;

    /* renamed from: R */
    public C0853h f468R;

    /* renamed from: S */
    public final Rect f469S;

    /* renamed from: c */
    public Drawable f470c;

    /* renamed from: d */
    public ColorStateList f471d;

    /* renamed from: e */
    public PorterDuff.Mode f472e;

    /* renamed from: f */
    public boolean f473f;

    /* renamed from: g */
    public boolean f474g;

    /* renamed from: h */
    public Drawable f475h;

    /* renamed from: i */
    public ColorStateList f476i;

    /* renamed from: j */
    public PorterDuff.Mode f477j;

    /* renamed from: k */
    public boolean f478k;

    /* renamed from: l */
    public boolean f479l;

    /* renamed from: m */
    public int f480m;

    /* renamed from: n */
    public int f481n;

    /* renamed from: o */
    public int f482o;

    /* renamed from: p */
    public boolean f483p;

    /* renamed from: q */
    public CharSequence f484q;

    /* renamed from: r */
    public CharSequence f485r;

    /* renamed from: s */
    public CharSequence f486s;

    /* renamed from: t */
    public CharSequence f487t;

    /* renamed from: u */
    public boolean f488u;

    /* renamed from: v */
    public int f489v;

    /* renamed from: w */
    public final int f490w;

    /* renamed from: x */
    public float f491x;

    /* renamed from: y */
    public float f492y;

    /* renamed from: z */
    public final VelocityTracker f493z;

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private C1330x getEmojiTextViewHelper() {
        if (this.f467Q == null) {
            this.f467Q = new C1330x(this);
        }
        return this.f467Q;
    }

    private boolean getTargetCheckedState() {
        return this.f452B > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC1309r3.m3219a(this) ? 1.0f - this.f452B : this.f452B) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f475h;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f469S;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f470c;
        Rect rectM3182b = drawable2 != null ? AbstractC1257h1.m3182b(drawable2) : AbstractC1257h1.f6270c;
        return ((((this.f453C - this.f455E) - rect.left) - rect.right) - rectM3182b.left) - rectM3182b.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f486s = charSequence;
        C1330x emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodMo2514j0 = ((AbstractC0836a) emojiTextViewHelper.f6477b.f9d).mo2514j0(this.f465O);
        if (transformationMethodMo2514j0 != null) {
            charSequence = transformationMethodMo2514j0.getTransformation(charSequence, this);
        }
        this.f487t = charSequence;
        this.f464N = null;
        if (this.f488u) {
            m245d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f484q = charSequence;
        C1330x emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodMo2514j0 = ((AbstractC0836a) emojiTextViewHelper.f6477b.f9d).mo2514j0(this.f465O);
        if (transformationMethodMo2514j0 != null) {
            charSequence = transformationMethodMo2514j0.getTransformation(charSequence, this);
        }
        this.f485r = charSequence;
        this.f463M = null;
        if (this.f488u) {
            m245d();
        }
    }

    /* renamed from: a */
    public final void m242a() {
        Drawable drawable = this.f470c;
        if (drawable != null) {
            if (this.f473f || this.f474g) {
                Drawable drawableMutate = drawable.mutate();
                this.f470c = drawableMutate;
                if (this.f473f) {
                    AbstractC1428b.m3424h(drawableMutate, this.f471d);
                }
                if (this.f474g) {
                    AbstractC1428b.m3425i(this.f470c, this.f472e);
                }
                if (this.f470c.isStateful()) {
                    this.f470c.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: b */
    public final void m243b() {
        Drawable drawable = this.f475h;
        if (drawable != null) {
            if (this.f478k || this.f479l) {
                Drawable drawableMutate = drawable.mutate();
                this.f475h = drawableMutate;
                if (this.f478k) {
                    AbstractC1428b.m3424h(drawableMutate, this.f476i);
                }
                if (this.f479l) {
                    AbstractC1428b.m3425i(this.f475h, this.f477j);
                }
                if (this.f475h.isStateful()) {
                    this.f475h.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m244c() {
        setTextOnInternal(this.f484q);
        setTextOffInternal(this.f486s);
        requestLayout();
    }

    /* renamed from: d */
    public final void m245d() {
        if (this.f468R == null && ((AbstractC0836a) this.f467Q.f6477b.f9d).mo2511O() && C0232l.f1421k != null) {
            C0232l c0232lM828a = C0232l.m828a();
            int iM829b = c0232lM828a.m829b();
            if (iM829b == 3 || iM829b == 0) {
                C0853h c0853h = new C0853h(this);
                this.f468R = c0853h;
                c0232lM828a.m833f(c0853h);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i7;
        int i8;
        int i9 = this.f456F;
        int i10 = this.f457G;
        int i11 = this.f458H;
        int i12 = this.f459I;
        int thumbOffset = getThumbOffset() + i9;
        Drawable drawable = this.f470c;
        Rect rectM3182b = drawable != null ? AbstractC1257h1.m3182b(drawable) : AbstractC1257h1.f6270c;
        Drawable drawable2 = this.f475h;
        Rect rect = this.f469S;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i13 = rect.left;
            thumbOffset += i13;
            if (rectM3182b != null) {
                int i14 = rectM3182b.left;
                if (i14 > i13) {
                    i9 += i14 - i13;
                }
                int i15 = rectM3182b.top;
                int i16 = rect.top;
                i7 = i15 > i16 ? (i15 - i16) + i10 : i10;
                int i17 = rectM3182b.right;
                int i18 = rect.right;
                if (i17 > i18) {
                    i11 -= i17 - i18;
                }
                int i19 = rectM3182b.bottom;
                int i20 = rect.bottom;
                if (i19 > i20) {
                    i8 = i12 - (i19 - i20);
                }
                this.f475h.setBounds(i9, i7, i11, i8);
            } else {
                i7 = i10;
            }
            i8 = i12;
            this.f475h.setBounds(i9, i7, i11, i8);
        }
        Drawable drawable3 = this.f470c;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i21 = thumbOffset - rect.left;
            int i22 = thumbOffset + this.f455E + rect.right;
            this.f470c.setBounds(i21, i10, i22, i12);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC1428b.m3422f(background, i21, i10, i22, i12);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f7, float f8) {
        super.drawableHotspotChanged(f7, f8);
        Drawable drawable = this.f470c;
        if (drawable != null) {
            AbstractC1428b.m3421e(drawable, f7, f8);
        }
        Drawable drawable2 = this.f475h;
        if (drawable2 != null) {
            AbstractC1428b.m3421e(drawable2, f7, f8);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f470c;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f475h;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC1309r3.m3219a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f453C;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f482o : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC1309r3.m3219a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f453C;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f482o : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1593j.m3786q0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f488u;
    }

    public boolean getSplitTrack() {
        return this.f483p;
    }

    public int getSwitchMinWidth() {
        return this.f481n;
    }

    public int getSwitchPadding() {
        return this.f482o;
    }

    public CharSequence getTextOff() {
        return this.f486s;
    }

    public CharSequence getTextOn() {
        return this.f484q;
    }

    public Drawable getThumbDrawable() {
        return this.f470c;
    }

    public final float getThumbPosition() {
        return this.f452B;
    }

    public int getThumbTextPadding() {
        return this.f480m;
    }

    public ColorStateList getThumbTintList() {
        return this.f471d;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f472e;
    }

    public Drawable getTrackDrawable() {
        return this.f475h;
    }

    public ColorStateList getTrackTintList() {
        return this.f476i;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f477j;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f470c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f475h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f466P;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f466P.end();
        this.f466P = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f450U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f475h;
        Rect rect = this.f469S;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i7 = this.f457G;
        int i8 = this.f459I;
        int i9 = i7 + rect.top;
        int i10 = i8 - rect.bottom;
        Drawable drawable2 = this.f470c;
        if (drawable != null) {
            if (!this.f483p || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM3182b = AbstractC1257h1.m3182b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM3182b.left;
                rect.right -= rectM3182b.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f463M : this.f464N;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f462L;
            TextPaint textPaint = this.f461K;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i9 + i10) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f484q : this.f486s;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z6, i7, i8, i9, i10);
        int iMax2 = 0;
        if (this.f470c != null) {
            Drawable drawable = this.f475h;
            Rect rect = this.f469S;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM3182b = AbstractC1257h1.m3182b(this.f470c);
            iMax = Math.max(0, rectM3182b.left - rect.left);
            iMax2 = Math.max(0, rectM3182b.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC1309r3.m3219a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f453C + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f453C) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i11 = this.f454D;
            int i12 = height2 - (i11 / 2);
            height = i11 + i12;
            paddingTop = i12;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f454D + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f454D;
        }
        this.f456F = paddingLeft;
        this.f457G = paddingTop;
        this.f459I = height;
        this.f458H = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i8) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int intrinsicWidth;
        int intrinsicHeight;
        int intrinsicHeight2 = 0;
        if (this.f488u) {
            StaticLayout staticLayout = this.f463M;
            TextPaint textPaint = this.f461K;
            if (staticLayout == null) {
                CharSequence charSequence = this.f485r;
                this.f463M = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f464N == null) {
                CharSequence charSequence2 = this.f487t;
                this.f464N = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f470c;
        Rect rect = this.f469S;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f470c.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f470c.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f455E = Math.max(this.f488u ? (this.f480m * 2) + Math.max(this.f463M.getWidth(), this.f464N.getWidth()) : 0, intrinsicWidth);
        Drawable drawable2 = this.f475h;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f475h.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f470c;
        if (drawable3 != null) {
            Rect rectM3182b = AbstractC1257h1.m3182b(drawable3);
            iMax = Math.max(iMax, rectM3182b.left);
            iMax2 = Math.max(iMax2, rectM3182b.right);
        }
        int iMax3 = this.f460J ? Math.max(this.f481n, (this.f455E * 2) + iMax + iMax2) : this.f481n;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f453C = iMax3;
        this.f454D = iMax4;
        super.onMeasure(i7, i8);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f484q : this.f486s;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z6) {
        super.setAllCaps(z6);
        getEmojiTextViewHelper().m3266c(z6);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) throws Resources.NotFoundException {
        super.setChecked(z6);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.f484q;
                if (string == null) {
                    string = getResources().getString(com.sekolah.cbt.R.string.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                new C1877e0(com.sekolah.cbt.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m2442d(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.f486s;
            if (string2 == null) {
                string2 = getResources().getString(com.sekolah.cbt.R.string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            new C1877e0(com.sekolah.cbt.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m2442d(this, obj2);
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4316c(this)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f449T, zIsChecked ? 1.0f : 0.0f);
                this.f466P = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                AbstractC1333x2.m3269a(this.f466P, true);
                this.f466P.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f466P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC1593j.m3788r0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z6) {
        getEmojiTextViewHelper().m3267d(z6);
        setTextOnInternal(this.f484q);
        setTextOffInternal(this.f486s);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z6) {
        this.f460J = z6;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m3264a(inputFilterArr));
    }

    public void setShowText(boolean z6) {
        if (this.f488u != z6) {
            this.f488u = z6;
            requestLayout();
            if (z6) {
                m245d();
            }
        }
    }

    public void setSplitTrack(boolean z6) {
        this.f483p = z6;
        invalidate();
    }

    public void setSwitchMinWidth(int i7) {
        this.f481n = i7;
        requestLayout();
    }

    public void setSwitchPadding(int i7) {
        this.f482o = i7;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        ColorStateList colorStateList;
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, AbstractC0735a.f4736z);
        if (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC1121d.m2981c(context, resourceId)) == null) {
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        }
        if (colorStateList != null) {
            this.f462L = colorStateList;
        } else {
            this.f462L = getTextColors();
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        if (dimensionPixelSize != 0) {
            float f7 = dimensionPixelSize;
            TextPaint textPaint = this.f461K;
            if (f7 != textPaint.getTextSize()) {
                textPaint.setTextSize(f7);
                requestLayout();
            }
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(1, -1);
        setSwitchTypeface(i8 != 1 ? i8 != 2 ? i8 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, typedArrayObtainStyledAttributes.getInt(2, -1));
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            Context context2 = getContext();
            C0979a c0979a = new C0979a();
            c0979a.f5524c = context2.getResources().getConfiguration().locale;
            this.f465O = c0979a;
        } else {
            this.f465O = null;
        }
        setTextOnInternal(this.f484q);
        setTextOffInternal(this.f486s);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setSwitchTypeface(Typeface typeface, int i7) {
        TextPaint textPaint = this.f461K;
        if (i7 <= 0) {
            textPaint.setFakeBoldText(false);
            textPaint.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i7) : Typeface.create(typeface, i7);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i8 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i7;
            textPaint.setFakeBoldText((i8 & 1) != 0);
            textPaint.setTextSkewX((i8 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void setTextOff(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f486s;
        if (string == null) {
            string = getResources().getString(com.sekolah.cbt.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        new C1877e0(com.sekolah.cbt.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m2442d(this, string);
    }

    public void setTextOn(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f484q;
        if (string == null) {
            string = getResources().getString(com.sekolah.cbt.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        new C1877e0(com.sekolah.cbt.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m2442d(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f470c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f470c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f7) {
        this.f452B = f7;
        invalidate();
    }

    public void setThumbResource(int i7) {
        setThumbDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setThumbTextPadding(int i7) {
        this.f480m = i7;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f471d = colorStateList;
        this.f473f = true;
        m242a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f472e = mode;
        this.f474g = true;
        m242a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f475h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f475h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i7) {
        setTrackDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f476i = colorStateList;
        this.f478k = true;
        m243b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f477j = mode;
        this.f479l = true;
        m243b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() throws Resources.NotFoundException {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f470c || drawable == this.f475h;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        this.f471d = null;
        this.f472e = null;
        this.f473f = false;
        this.f474g = false;
        this.f476i = null;
        this.f477j = null;
        this.f478k = false;
        this.f479l = false;
        this.f493z = VelocityTracker.obtain();
        this.f460J = true;
        this.f469S = new Rect();
        AbstractC1337y2.m3270a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f461K = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC0735a.f4735y;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        AbstractC1945z0.m4473o(this, context, iArr, attributeSet, typedArray, i7);
        Drawable drawableM847A = c0241uM845P.m847A(2);
        this.f470c = drawableM847A;
        if (drawableM847A != null) {
            drawableM847A.setCallback(this);
        }
        Drawable drawableM847A2 = c0241uM845P.m847A(11);
        this.f475h = drawableM847A2;
        if (drawableM847A2 != null) {
            drawableM847A2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f488u = typedArray.getBoolean(3, true);
        this.f480m = typedArray.getDimensionPixelSize(8, 0);
        this.f481n = typedArray.getDimensionPixelSize(5, 0);
        this.f482o = typedArray.getDimensionPixelSize(6, 0);
        this.f483p = typedArray.getBoolean(4, false);
        ColorStateList colorStateListM888z = c0241uM845P.m888z(9);
        if (colorStateListM888z != null) {
            this.f471d = colorStateListM888z;
            this.f473f = true;
        }
        PorterDuff.Mode modeM3183c = AbstractC1257h1.m3183c(typedArray.getInt(10, -1), null);
        if (this.f472e != modeM3183c) {
            this.f472e = modeM3183c;
            this.f474g = true;
        }
        if (this.f473f || this.f474g) {
            m242a();
        }
        ColorStateList colorStateListM888z2 = c0241uM845P.m888z(12);
        if (colorStateListM888z2 != null) {
            this.f476i = colorStateListM888z2;
            this.f478k = true;
        }
        PorterDuff.Mode modeM3183c2 = AbstractC1257h1.m3183c(typedArray.getInt(13, -1), null);
        if (this.f477j != modeM3183c2) {
            this.f477j = modeM3183c2;
            this.f479l = true;
        }
        if (this.f478k || this.f479l) {
            m243b();
        }
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            setSwitchTextAppearance(context, resourceId);
        }
        new C1311s0(this).m3225f(attributeSet, i7);
        c0241uM845P.m863S();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f490w = viewConfiguration.getScaledTouchSlop();
        this.f451A = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m3265b(attributeSet, i7);
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f461K;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }
}
