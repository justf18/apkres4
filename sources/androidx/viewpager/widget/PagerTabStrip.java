package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import p075j2.AbstractC1120c;
import p152t3.ViewOnClickListenerC1948b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    public boolean f2222A;

    /* renamed from: B */
    public boolean f2223B;

    /* renamed from: C */
    public final int f2224C;

    /* renamed from: D */
    public boolean f2225D;

    /* renamed from: E */
    public float f2226E;

    /* renamed from: F */
    public float f2227F;

    /* renamed from: G */
    public final int f2228G;

    /* renamed from: r */
    public int f2229r;

    /* renamed from: s */
    public final int f2230s;

    /* renamed from: t */
    public final int f2231t;

    /* renamed from: u */
    public final int f2232u;

    /* renamed from: v */
    public final int f2233v;

    /* renamed from: w */
    public final int f2234w;

    /* renamed from: x */
    public final Paint f2235x;

    /* renamed from: y */
    public final Rect f2236y;

    /* renamed from: z */
    public int f2237z;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: c */
    public final void mo1398c(int i7, float f7, boolean z6) {
        int height = getHeight();
        TextView textView = this.f2242e;
        int left = textView.getLeft();
        int i8 = this.f2234w;
        int right = textView.getRight() + i8;
        int i9 = height - this.f2230s;
        Rect rect = this.f2236y;
        rect.set(left - i8, i9, right, height);
        super.mo1398c(i7, f7, z6);
        this.f2237z = (int) (Math.abs(f7 - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i8, i9, textView.getRight() + i8, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f2222A;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f2233v);
    }

    public int getTabIndicatorColor() {
        return this.f2229r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f2242e;
        int left = textView.getLeft();
        int i7 = this.f2234w;
        int i8 = left - i7;
        int right = textView.getRight() + i7;
        int i9 = height - this.f2230s;
        int i10 = (this.f2237z << 24) | (this.f2229r & 16777215);
        Paint paint = this.f2235x;
        paint.setColor(i10);
        float f7 = height;
        canvas.drawRect(i8, i9, right, f7, paint);
        if (this.f2222A) {
            paint.setColor((this.f2229r & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f2224C, getWidth() - getPaddingRight(), f7, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f2225D) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y6 = motionEvent.getY();
        if (action == 0) {
            this.f2226E = x5;
            this.f2227F = y6;
            this.f2225D = false;
            return true;
        }
        if (action == 1) {
            int left = this.f2242e.getLeft();
            int i7 = this.f2234w;
            if (x5 < left - i7) {
                ViewPager viewPager = this.f2240c;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                return true;
            }
            if (x5 > r5.getRight() + i7) {
                ViewPager viewPager2 = this.f2240c;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x5 - this.f2226E);
            float f7 = this.f2228G;
            if (fAbs > f7 || Math.abs(y6 - this.f2227F) > f7) {
                this.f2225D = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        super.setBackgroundColor(i7);
        if (this.f2223B) {
            return;
        }
        this.f2222A = (i7 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f2223B) {
            return;
        }
        this.f2222A = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        if (this.f2223B) {
            return;
        }
        this.f2222A = i7 == 0;
    }

    public void setDrawFullUnderline(boolean z6) {
        this.f2222A = z6;
        this.f2223B = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
        int i11 = this.f2231t;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setPadding(i7, i8, i9, i10);
    }

    public void setTabIndicatorColor(int i7) {
        this.f2229r = i7;
        this.f2235x.setColor(i7);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i7) {
        setTabIndicatorColor(AbstractC1120c.m2976a(getContext(), i7));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i7) {
        int i8 = this.f2232u;
        if (i7 < i8) {
            i7 = i8;
        }
        super.setTextSpacing(i7);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f2235x = paint;
        this.f2236y = new Rect();
        this.f2237z = 255;
        this.f2222A = false;
        this.f2223B = false;
        int i7 = this.f2252o;
        this.f2229r = i7;
        paint.setColor(i7);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f2230s = (int) ((3.0f * f7) + 0.5f);
        this.f2231t = (int) ((6.0f * f7) + 0.5f);
        this.f2232u = (int) (64.0f * f7);
        this.f2234w = (int) ((16.0f * f7) + 0.5f);
        this.f2224C = (int) ((1.0f * f7) + 0.5f);
        this.f2233v = (int) ((f7 * 32.0f) + 0.5f);
        this.f2228G = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f2241d.setFocusable(true);
        this.f2241d.setOnClickListener(new ViewOnClickListenerC1948b(this, 0));
        this.f2243f.setFocusable(true);
        this.f2243f.setOnClickListener(new ViewOnClickListenerC1948b(this, 1));
        if (getBackground() == null) {
            this.f2222A = true;
        }
    }
}
