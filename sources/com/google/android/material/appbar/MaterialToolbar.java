package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.C0385p;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.C0529j;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p080k.MenuC1157m;
import p098m2.AbstractC1428b;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: e0 */
    public static final ImageView.ScaleType[] f3114e0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: W */
    public Integer f3115W;

    /* renamed from: a0 */
    public boolean f3116a0;

    /* renamed from: b0 */
    public boolean f3117b0;

    /* renamed from: c0 */
    public ImageView.ScaleType f3118c0;

    /* renamed from: d0 */
    public Boolean f3119d0;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f3118c0;
    }

    public Integer getNavigationIconTint() {
        return this.f3115W;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* renamed from: m */
    public final void mo258m(int i7) {
        Menu menu = getMenu();
        boolean z6 = menu instanceof MenuC1157m;
        if (z6) {
            ((MenuC1157m) menu).m3042y();
        }
        super.mo258m(i7);
        if (z6) {
            ((MenuC1157m) menu).m3041x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z6, i7, i8, i9, i10);
        C0385p c0385p = AbstractC1769e0.f7622c;
        int i11 = 0;
        ImageView imageView2 = null;
        if (this.f3116a0 || this.f3117b0) {
            ArrayList arrayListM4090k = AbstractC1769e0.m4090k(this, getTitle());
            TextView textView = arrayListM4090k.isEmpty() ? null : (TextView) Collections.min(arrayListM4090k, c0385p);
            ArrayList arrayListM4090k2 = AbstractC1769e0.m4090k(this, getSubtitle());
            TextView textView2 = arrayListM4090k2.isEmpty() ? null : (TextView) Collections.max(arrayListM4090k2, c0385p);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i12 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i12 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i12 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f3116a0 && textView != null) {
                    m1832x(textView, pair);
                }
                if (this.f3117b0 && textView2 != null) {
                    m1832x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i11 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i11);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i11++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f3119d0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f3118c0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        AbstractC0000a.m24l0(this, f7);
    }

    public void setLogoAdjustViewBounds(boolean z6) {
        Boolean bool = this.f3119d0;
        if (bool == null || bool.booleanValue() != z6) {
            this.f3119d0 = Boolean.valueOf(z6);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f3118c0 != scaleType) {
            this.f3118c0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f3115W != null) {
            drawable = drawable.mutate();
            AbstractC1428b.m3423g(drawable, this.f3115W.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i7) {
        this.f3115W = Integer.valueOf(i7);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z6) {
        if (this.f3117b0 != z6) {
            this.f3117b0 = z6;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z6) {
        if (this.f3116a0 != z6) {
            this.f3116a0 = z6;
            requestLayout();
        }
    }

    /* renamed from: x */
    public final void m1832x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i7 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i8 = measuredWidth2 + i7;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i7, 0), Math.max(i8 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i7 += iMax;
            i8 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i8 - i7, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i7, textView.getTop(), i8, textView.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListM2462G;
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_Toolbar), attributeSet, i7);
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8242L, i7, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayM4092m.hasValue(2)) {
            setNavigationIconTint(typedArrayM4092m.getColor(2, -1));
        }
        this.f3116a0 = typedArrayM4092m.getBoolean(4, false);
        this.f3117b0 = typedArrayM4092m.getBoolean(3, false);
        int i8 = typedArrayM4092m.getInt(1, -1);
        if (i8 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f3114e0;
            if (i8 < scaleTypeArr.length) {
                this.f3118c0 = scaleTypeArr[i8];
            }
        }
        if (typedArrayM4092m.hasValue(0)) {
            this.f3119d0 = Boolean.valueOf(typedArrayM4092m.getBoolean(0, false));
        }
        typedArrayM4092m.recycle();
        Drawable background = getBackground();
        if (background == null) {
            colorStateListM2462G = ColorStateList.valueOf(0);
        } else {
            colorStateListM2462G = AbstractC0836a.m2462G(background);
        }
        if (colorStateListM2462G != null) {
            C0529j c0529j = new C0529j();
            c0529j.m1758m(colorStateListM2462G);
            c0529j.m1756k(context2);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            c0529j.m1757l(AbstractC1909n0.m4346i(this));
            AbstractC1889h0.m4286q(this, c0529j);
        }
    }
}
