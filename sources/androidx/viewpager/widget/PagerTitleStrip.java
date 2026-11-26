package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.util.ArrayList;
import p152t3.C1949c;
import p152t3.C1950d;
import p152t3.InterfaceC1951e;
import p152t3.InterfaceC1955i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@InterfaceC1951e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: p */
    public static final int[] f2238p = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* renamed from: q */
    public static final int[] f2239q = {R.attr.textAllCaps};

    /* renamed from: c */
    public ViewPager f2240c;

    /* renamed from: d */
    public final TextView f2241d;

    /* renamed from: e */
    public final TextView f2242e;

    /* renamed from: f */
    public final TextView f2243f;

    /* renamed from: g */
    public int f2244g;

    /* renamed from: h */
    public float f2245h;

    /* renamed from: i */
    public int f2246i;

    /* renamed from: j */
    public int f2247j;

    /* renamed from: k */
    public boolean f2248k;

    /* renamed from: l */
    public boolean f2249l;

    /* renamed from: m */
    public final C1949c f2250m;

    /* renamed from: n */
    public int f2251n;

    /* renamed from: o */
    public int f2252o;

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        Context context = textView.getContext();
        C1950d c1950d = new C1950d();
        c1950d.f7901c = context.getResources().getConfiguration().locale;
        textView.setTransformationMethod(c1950d);
    }

    /* renamed from: a */
    public final void m1399a() {
        ViewPager viewPager = this.f2240c;
        if (viewPager != null) {
            this.f2244g = -1;
            this.f2245h = -1.0f;
            m1400b(viewPager.getCurrentItem());
            requestLayout();
        }
    }

    /* renamed from: b */
    public final void m1400b(int i7) {
        this.f2248k = true;
        TextView textView = this.f2241d;
        textView.setText((CharSequence) null);
        TextView textView2 = this.f2242e;
        textView2.setText((CharSequence) null);
        TextView textView3 = this.f2243f;
        textView3.setText((CharSequence) null);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f2244g = i7;
        if (!this.f2249l) {
            mo1398c(i7, this.f2245h, false);
        }
        this.f2248k = false;
    }

    /* renamed from: c */
    public void mo1398c(int i7, float f7, boolean z6) {
        int i8;
        int i9;
        int i10;
        int i11;
        if (i7 != this.f2244g) {
            this.f2240c.getAdapter();
            m1400b(i7);
        } else if (!z6 && f7 == this.f2245h) {
            return;
        }
        this.f2249l = true;
        TextView textView = this.f2241d;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.f2242e;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.f2243f;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i12 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i13 = paddingRight + i12;
        int i14 = (width - (paddingLeft + i12)) - i13;
        float f8 = f7 + 0.5f;
        if (f8 > 1.0f) {
            f8 -= 1.0f;
        }
        int i15 = ((width - i13) - ((int) (i14 * f8))) - i12;
        int i16 = measuredWidth2 + i15;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i17 = iMax - baseline;
        int i18 = iMax - baseline2;
        int i19 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i17, textView2.getMeasuredHeight() + i18), textView3.getMeasuredHeight() + i19);
        int i20 = this.f2247j & 112;
        if (i20 == 16) {
            i8 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else {
            if (i20 != 80) {
                i9 = i17 + paddingTop;
                i10 = paddingTop + i18;
                i11 = paddingTop + i19;
                textView2.layout(i15, i10, i16, textView2.getMeasuredHeight() + i10);
                int iMin = Math.min(paddingLeft, (i15 - this.f2246i) - measuredWidth);
                textView.layout(iMin, i9, iMin + measuredWidth, textView.getMeasuredHeight() + i9);
                int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i16 + this.f2246i);
                textView3.layout(iMax3, i11, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i11);
                this.f2245h = f7;
                this.f2249l = false;
            }
            i8 = (height - paddingBottom) - iMax2;
        }
        i9 = i17 + i8;
        i10 = i8 + i18;
        i11 = i8 + i19;
        textView2.layout(i15, i10, i16, textView2.getMeasuredHeight() + i10);
        int iMin2 = Math.min(paddingLeft, (i15 - this.f2246i) - measuredWidth);
        textView.layout(iMin2, i9, iMin2 + measuredWidth, textView.getMeasuredHeight() + i9);
        int iMax32 = Math.max((width - paddingRight) - measuredWidth3, i16 + this.f2246i);
        textView3.layout(iMax32, i11, iMax32 + measuredWidth3, textView3.getMeasuredHeight() + i11);
        this.f2245h = f7;
        this.f2249l = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f2246i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        viewPager.getAdapter();
        C1949c c1949c = this.f2250m;
        viewPager.f2262G = c1949c;
        if (viewPager.f2263H == null) {
            viewPager.f2263H = new ArrayList();
        }
        viewPager.f2263H.add(c1949c);
        this.f2240c = viewPager;
        m1399a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f2240c;
        if (viewPager != null) {
            viewPager.getAdapter();
            m1399a();
            ViewPager viewPager2 = this.f2240c;
            InterfaceC1955i interfaceC1955i = viewPager2.f2262G;
            viewPager2.f2262G = null;
            ArrayList arrayList = viewPager2.f2263H;
            if (arrayList != null) {
                arrayList.remove(this.f2250m);
            }
            this.f2240c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        if (this.f2240c != null) {
            float f7 = this.f2245h;
            if (f7 < 0.0f) {
                f7 = 0.0f;
            }
            mo1398c(this.f2244g, f7, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int iMax;
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i7);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, (int) (size * 0.2f), -2);
        this.f2241d.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.f2242e;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.f2243f.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i8) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i8);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i8, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2248k) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i7) {
        this.f2247j = i7;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f7) {
        int i7 = ((int) (f7 * 255.0f)) & 255;
        this.f2251n = i7;
        int i8 = (i7 << 24) | (this.f2252o & 16777215);
        this.f2241d.setTextColor(i8);
        this.f2243f.setTextColor(i8);
    }

    public void setTextColor(int i7) {
        this.f2252o = i7;
        this.f2242e.setTextColor(i7);
        int i8 = (this.f2251n << 24) | (this.f2252o & 16777215);
        this.f2241d.setTextColor(i8);
        this.f2243f.setTextColor(i8);
    }

    public void setTextSize(int i7, float f7) {
        this.f2241d.setTextSize(i7, f7);
        this.f2242e.setTextSize(i7, f7);
        this.f2243f.setTextSize(i7, f7);
    }

    public void setTextSpacing(int i7) {
        this.f2246i = i7;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f2244g = -1;
        this.f2245h = -1.0f;
        this.f2250m = new C1949c(this);
        TextView textView = new TextView(context);
        this.f2241d = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f2242e = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f2243f = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2238p);
        boolean z6 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f2247j = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f2252o = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setEllipsize(truncateAt);
        textView3.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f2239q);
            z6 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z6) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f2246i = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
