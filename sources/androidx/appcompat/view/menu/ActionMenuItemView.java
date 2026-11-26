package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p080k.AbstractC1143c;
import p080k.C1141b;
import p080k.C1159o;
import p080k.InterfaceC1140a0;
import p080k.InterfaceC1156l;
import p080k.MenuC1157m;
import p087l.InterfaceC1275l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC1140a0, View.OnClickListener, InterfaceC1275l {

    /* renamed from: j */
    public C1159o f198j;

    /* renamed from: k */
    public CharSequence f199k;

    /* renamed from: l */
    public Drawable f200l;

    /* renamed from: m */
    public InterfaceC1156l f201m;

    /* renamed from: n */
    public C1141b f202n;

    /* renamed from: o */
    public AbstractC1143c f203o;

    /* renamed from: p */
    public boolean f204p;

    /* renamed from: q */
    public boolean f205q;

    /* renamed from: r */
    public final int f206r;

    /* renamed from: s */
    public int f207s;

    /* renamed from: t */
    public final int f208t;

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // p087l.InterfaceC1275l
    /* renamed from: a */
    public final boolean mo182a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p080k.InterfaceC1140a0
    /* renamed from: b */
    public final void mo183b(C1159o c1159o) {
        this.f198j = c1159o;
        setIcon(c1159o.getIcon());
        setTitle(c1159o.getTitleCondensed());
        setId(c1159o.f6028a);
        setVisibility(c1159o.isVisible() ? 0 : 8);
        setEnabled(c1159o.isEnabled());
        if (c1159o.hasSubMenu() && this.f202n == null) {
            this.f202n = new C1141b(this);
        }
    }

    @Override // p087l.InterfaceC1275l
    /* renamed from: c */
    public final boolean mo184c() {
        return !TextUtils.isEmpty(getText()) && this.f198j.getIcon() == null;
    }

    /* renamed from: f */
    public final boolean m185f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        if (i7 < 480) {
            return (i7 >= 640 && i8 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* renamed from: g */
    public final void m186g() {
        boolean z6 = true;
        boolean z7 = !TextUtils.isEmpty(this.f199k);
        if (this.f200l != null && ((this.f198j.f6052y & 4) != 4 || (!this.f204p && !this.f205q))) {
            z6 = false;
        }
        boolean z8 = z7 & z6;
        setText(z8 ? this.f199k : null);
        CharSequence charSequence = this.f198j.f6044q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z8 ? null : this.f198j.f6032e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f198j.f6045r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC0836a.m2483c0(this, z8 ? null : this.f198j.f6032e);
        } else {
            AbstractC0836a.m2483c0(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p080k.InterfaceC1140a0
    public C1159o getItemData() {
        return this.f198j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1156l interfaceC1156l = this.f201m;
        if (interfaceC1156l != null) {
            interfaceC1156l.mo187a(this.f198j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f204p = m185f();
        m186g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i9 = this.f207s) >= 0) {
            super.setPadding(i9, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i7, i8);
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int measuredWidth = getMeasuredWidth();
        int i10 = this.f206r;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i10) : i10;
        if (mode != 1073741824 && i10 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i8);
        }
        if (!zIsEmpty || this.f200l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f200l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1141b c1141b;
        if (this.f198j.hasSubMenu() && (c1141b = this.f202n) != null && c1141b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z6) {
        if (this.f205q != z6) {
            this.f205q = z6;
            C1159o c1159o = this.f198j;
            if (c1159o != null) {
                MenuC1157m menuC1157m = c1159o.f6041n;
                menuC1157m.f6008k = true;
                menuC1157m.mo3033p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f200l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i7 = this.f208t;
            if (intrinsicWidth > i7) {
                intrinsicHeight = (int) (intrinsicHeight * (i7 / intrinsicWidth));
                intrinsicWidth = i7;
            }
            if (intrinsicHeight > i7) {
                intrinsicWidth = (int) (intrinsicWidth * (i7 / intrinsicHeight));
            } else {
                i7 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i7);
        }
        setCompoundDrawables(drawable, null, null, null);
        m186g();
    }

    public void setItemInvoker(InterfaceC1156l interfaceC1156l) {
        this.f201m = interfaceC1156l;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
        this.f207s = i7;
        super.setPadding(i7, i8, i9, i10);
    }

    public void setPopupCallback(AbstractC1143c abstractC1143c) {
        this.f203o = abstractC1143c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f199k = charSequence;
        m186g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Resources resources = context.getResources();
        this.f204p = m185f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4713c, i7, 0);
        this.f206r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f208t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f207s = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z6) {
    }

    public void setChecked(boolean z6) {
    }

    public void setShortcut(boolean z6, char c7) {
    }
}
