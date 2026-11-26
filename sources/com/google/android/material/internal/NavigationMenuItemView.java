package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.datepicker.C0586j;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p080k.C1159o;
import p080k.InterfaceC1140a0;
import p083k2.AbstractC1188i;
import p083k2.AbstractC1193n;
import p087l.C1307r1;
import p098m2.AbstractC1428b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p177x2.AbstractC2149p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements InterfaceC1140a0 {

    /* renamed from: I */
    public static final int[] f3542I = {R.attr.state_checked};

    /* renamed from: A */
    public boolean f3543A;

    /* renamed from: B */
    public final CheckedTextView f3544B;

    /* renamed from: C */
    public FrameLayout f3545C;

    /* renamed from: D */
    public C1159o f3546D;

    /* renamed from: E */
    public ColorStateList f3547E;

    /* renamed from: F */
    public boolean f3548F;

    /* renamed from: G */
    public Drawable f3549G;

    /* renamed from: H */
    public final C0586j f3550H;

    /* renamed from: x */
    public int f3551x;

    /* renamed from: y */
    public boolean f3552y;

    /* renamed from: z */
    public boolean f3553z;

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f3545C == null) {
                this.f3545C = (FrameLayout) ((ViewStub) findViewById(com.sekolah.cbt.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f3545C.removeAllViews();
            this.f3545C.addView(view);
        }
    }

    @Override // p080k.InterfaceC1140a0
    /* renamed from: b */
    public final void mo183b(C1159o c1159o) {
        StateListDrawable stateListDrawable;
        this.f3546D = c1159o;
        int i7 = c1159o.f6028a;
        if (i7 > 0) {
            setId(i7);
        }
        setVisibility(c1159o.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.sekolah.cbt.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f3542I, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(this, stateListDrawable);
        }
        setCheckable(c1159o.isCheckable());
        setChecked(c1159o.isChecked());
        setEnabled(c1159o.isEnabled());
        setTitle(c1159o.f6032e);
        setIcon(c1159o.getIcon());
        setActionView(c1159o.getActionView());
        setContentDescription(c1159o.f6044q);
        AbstractC0836a.m2483c0(this, c1159o.f6045r);
        C1159o c1159o2 = this.f3546D;
        CharSequence charSequence = c1159o2.f6032e;
        CheckedTextView checkedTextView = this.f3544B;
        if (charSequence == null && c1159o2.getIcon() == null && this.f3546D.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f3545C;
            if (frameLayout != null) {
                C1307r1 c1307r1 = (C1307r1) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c1307r1).width = -1;
                this.f3545C.setLayoutParams(c1307r1);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f3545C;
        if (frameLayout2 != null) {
            C1307r1 c1307r12 = (C1307r1) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c1307r12).width = -2;
            this.f3545C.setLayoutParams(c1307r12);
        }
    }

    @Override // p080k.InterfaceC1140a0
    public C1159o getItemData() {
        return this.f3546D;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        C1159o c1159o = this.f3546D;
        if (c1159o != null && c1159o.isCheckable() && this.f3546D.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3542I);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z6) {
        refreshDrawableState();
        if (this.f3553z != z6) {
            this.f3553z = z6;
            this.f3550H.mo1285l(this.f3544B, 2048);
        }
    }

    public void setChecked(boolean z6) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f3544B;
        checkedTextView.setChecked(z6);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z6 && this.f3543A) ? 1 : 0);
    }

    public void setHorizontalPadding(int i7) {
        setPadding(i7, getPaddingTop(), i7, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f3548F) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                AbstractC1428b.m3424h(drawable, this.f3547E);
            }
            int i7 = this.f3551x;
            drawable.setBounds(0, 0, i7, i7);
        } else if (this.f3552y) {
            if (this.f3549G == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = AbstractC1193n.f6127a;
                Drawable drawableM3083a = AbstractC1188i.m3083a(resources, com.sekolah.cbt.R.drawable.navigation_empty_icon, theme);
                this.f3549G = drawableM3083a;
                if (drawableM3083a != null) {
                    int i8 = this.f3551x;
                    drawableM3083a.setBounds(0, 0, i8, i8);
                }
            }
            drawable = this.f3549G;
        }
        AbstractC2149p.m4785e(this.f3544B, drawable, null, null, null);
    }

    public void setIconPadding(int i7) {
        this.f3544B.setCompoundDrawablePadding(i7);
    }

    public void setIconSize(int i7) {
        this.f3551x = i7;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f3547E = colorStateList;
        this.f3548F = colorStateList != null;
        C1159o c1159o = this.f3546D;
        if (c1159o != null) {
            setIcon(c1159o.getIcon());
        }
    }

    public void setMaxLines(int i7) {
        this.f3544B.setMaxLines(i7);
    }

    public void setNeedsEmptyIcon(boolean z6) {
        this.f3552y = z6;
    }

    public void setTextAppearance(int i7) {
        this.f3544B.setTextAppearance(i7);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f3544B.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f3544B.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3543A = true;
        C0586j c0586j = new C0586j(4, this);
        this.f3550H = c0586j;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.sekolah.cbt.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.sekolah.cbt.R.id.design_menu_item_text);
        this.f3544B = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC1945z0.m4474p(checkedTextView, c0586j);
    }

    public void setShortcut(boolean z6, char c7) {
    }
}
