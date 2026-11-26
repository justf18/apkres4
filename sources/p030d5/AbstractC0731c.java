package p030d5;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.RunnableC0230j;
import com.sekolah.cbt.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p005a4.C0047a;
import p015b5.C0515a;
import p015b5.C0525f;
import p015b5.C0529j;
import p015b5.C0533n;
import p015b5.C0535p;
import p029d4.C0724a;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1120c;
import p075j2.AbstractC1121d;
import p078j5.C1134b;
import p090l2.AbstractC1351a;
import p098m2.AbstractC1428b;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p138r4.AbstractC1768e;
import p138r4.AbstractC1769e0;
import p138r4.C1763b0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;
import p179x4.C2166d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d5.c */
/* loaded from: classes.dex */
public abstract class AbstractC0731c extends View {

    /* renamed from: A */
    public int f4648A;

    /* renamed from: B */
    public int f4649B;

    /* renamed from: C */
    public int f4650C;

    /* renamed from: D */
    public int f4651D;

    /* renamed from: E */
    public int f4652E;

    /* renamed from: F */
    public int f4653F;

    /* renamed from: G */
    public final int f4654G;

    /* renamed from: H */
    public float f4655H;

    /* renamed from: I */
    public MotionEvent f4656I;

    /* renamed from: J */
    public boolean f4657J;

    /* renamed from: K */
    public float f4658K;

    /* renamed from: L */
    public float f4659L;

    /* renamed from: M */
    public ArrayList f4660M;

    /* renamed from: N */
    public int f4661N;

    /* renamed from: O */
    public int f4662O;

    /* renamed from: P */
    public float f4663P;

    /* renamed from: Q */
    public float[] f4664Q;

    /* renamed from: R */
    public boolean f4665R;

    /* renamed from: S */
    public int f4666S;

    /* renamed from: T */
    public int f4667T;

    /* renamed from: U */
    public int f4668U;

    /* renamed from: V */
    public boolean f4669V;

    /* renamed from: W */
    public boolean f4670W;

    /* renamed from: a0 */
    public ColorStateList f4671a0;

    /* renamed from: b0 */
    public ColorStateList f4672b0;

    /* renamed from: c */
    public final Paint f4673c;

    /* renamed from: c0 */
    public ColorStateList f4674c0;

    /* renamed from: d */
    public final Paint f4675d;

    /* renamed from: d0 */
    public ColorStateList f4676d0;

    /* renamed from: e */
    public final Paint f4677e;

    /* renamed from: e0 */
    public ColorStateList f4678e0;

    /* renamed from: f */
    public final Paint f4679f;

    /* renamed from: f0 */
    public final C0529j f4680f0;

    /* renamed from: g */
    public final Paint f4681g;

    /* renamed from: g0 */
    public Drawable f4682g0;

    /* renamed from: h */
    public final Paint f4683h;

    /* renamed from: h0 */
    public List f4684h0;

    /* renamed from: i */
    public final C0729a f4685i;

    /* renamed from: i0 */
    public float f4686i0;

    /* renamed from: j */
    public final AccessibilityManager f4687j;

    /* renamed from: j0 */
    public int f4688j0;

    /* renamed from: k */
    public RunnableC0230j f4689k;

    /* renamed from: l */
    public final int f4690l;

    /* renamed from: m */
    public final ArrayList f4691m;

    /* renamed from: n */
    public final ArrayList f4692n;

    /* renamed from: o */
    public final ArrayList f4693o;

    /* renamed from: p */
    public boolean f4694p;

    /* renamed from: q */
    public ValueAnimator f4695q;

    /* renamed from: r */
    public ValueAnimator f4696r;

    /* renamed from: s */
    public final int f4697s;

    /* renamed from: t */
    public final int f4698t;

    /* renamed from: u */
    public final int f4699u;

    /* renamed from: v */
    public final int f4700v;

    /* renamed from: w */
    public final int f4701w;

    /* renamed from: x */
    public final int f4702x;

    /* renamed from: y */
    public final int f4703y;

    /* renamed from: z */
    public final int f4704z;

    public AbstractC0731c(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_Slider), attributeSet, i7);
        this.f4691m = new ArrayList();
        this.f4692n = new ArrayList();
        this.f4693o = new ArrayList();
        this.f4694p = false;
        this.f4657J = false;
        this.f4660M = new ArrayList();
        this.f4661N = -1;
        this.f4662O = -1;
        this.f4663P = 0.0f;
        this.f4665R = true;
        this.f4669V = false;
        C0529j c0529j = new C0529j();
        this.f4680f0 = c0529j;
        this.f4684h0 = Collections.EMPTY_LIST;
        this.f4688j0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4673c = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f4675d = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f4677e = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f4679f = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f4681g = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f4683h = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.f4704z = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.f4698t = dimensionPixelOffset;
        this.f4651D = dimensionPixelOffset;
        this.f4699u = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.f4700v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.f4701w = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.f4702x = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.f4654G = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        AbstractC1769e0.m4082c(context2, attributeSet, i7, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = AbstractC2085a.f8256Z;
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i7, R.style.Widget_MaterialComponents_Slider);
        this.f4690l = typedArrayObtainStyledAttributes.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
        this.f4658K = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.f4659L = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.f4658K));
        this.f4663P = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.f4703y = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(9, (float) Math.ceil(AbstractC1769e0.m4086g(getContext(), 48))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(21);
        int i8 = zHasValue ? 21 : 23;
        int i9 = zHasValue ? 21 : 22;
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, i8);
        setTrackInactiveTintList(colorStateListM3792v == null ? AbstractC1121d.m2981c(context2, R.color.material_slider_inactive_track_color) : colorStateListM3792v);
        ColorStateList colorStateListM3792v2 = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, i9);
        setTrackActiveTintList(colorStateListM3792v2 == null ? AbstractC1121d.m2981c(context2, R.color.material_slider_active_track_color) : colorStateListM3792v2);
        c0529j.m1758m(AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 10));
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            setThumbStrokeColor(AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 13));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(14, 0.0f));
        ColorStateList colorStateListM3792v3 = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 5);
        setHaloTintList(colorStateListM3792v3 == null ? AbstractC1121d.m2981c(context2, R.color.material_slider_halo_color) : colorStateListM3792v3);
        this.f4665R = typedArrayObtainStyledAttributes.getBoolean(20, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(15);
        int i10 = zHasValue2 ? 15 : 17;
        int i11 = zHasValue2 ? 15 : 16;
        ColorStateList colorStateListM3792v4 = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, i10);
        setTickInactiveTintList(colorStateListM3792v4 == null ? AbstractC1121d.m2981c(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListM3792v4);
        ColorStateList colorStateListM3792v5 = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, i11);
        setTickActiveTintList(colorStateListM3792v5 == null ? AbstractC1121d.m2981c(context2, R.color.material_slider_active_tick_marks_color) : colorStateListM3792v5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(11, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(24, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(18, 0));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(7, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        c0529j.m1762q(2);
        this.f4697s = ViewConfiguration.get(context2).getScaledTouchSlop();
        C0729a c0729a = new C0729a(this);
        this.f4685i = c0729a;
        AbstractC1945z0.m4474p(this, c0729a);
        this.f4687j = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: a */
    public final void m2289a(Drawable drawable) {
        int i7 = this.f4652E * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i7, i7);
        } else {
            float fMax = i7 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    /* renamed from: b */
    public final int m2290b() {
        int i7 = this.f4648A / 2;
        int i8 = this.f4649B;
        return i7 + ((i8 == 1 || i8 == 3) ? ((C1134b) this.f4691m.get(0)).getIntrinsicHeight() : 0);
    }

    /* renamed from: c */
    public final ValueAnimator m2291c(boolean z6) {
        int iM3771e0;
        TimeInterpolator timeInterpolatorM3772f0;
        float fFloatValue = z6 ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z6 ? this.f4696r : this.f4695q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z6 ? 1.0f : 0.0f);
        if (z6) {
            iM3771e0 = AbstractC1593j.m3771e0(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorM3772f0 = AbstractC1593j.m3772f0(getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8734e);
        } else {
            iM3771e0 = AbstractC1593j.m3771e0(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorM3772f0 = AbstractC1593j.m3772f0(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, AbstractC2156a.f8732c);
        }
        valueAnimatorOfFloat.setDuration(iM3771e0);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorM3772f0);
        valueAnimatorOfFloat.addUpdateListener(new C0724a(1, this));
        return valueAnimatorOfFloat;
    }

    /* renamed from: d */
    public final void m2292d(Canvas canvas, int i7, int i8, float f7, Drawable drawable) {
        canvas.save();
        canvas.translate((this.f4651D + ((int) (m2301m(f7) * i7))) - (drawable.getBounds().width() / 2.0f), i8 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f4685i.m1700q(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f4673c.setColor(m2294f(this.f4678e0));
        this.f4675d.setColor(m2294f(this.f4676d0));
        this.f4681g.setColor(m2294f(this.f4674c0));
        this.f4683h.setColor(m2294f(this.f4672b0));
        ArrayList arrayList = this.f4691m;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1134b c1134b = (C1134b) obj;
            if (c1134b.isStateful()) {
                c1134b.setState(getDrawableState());
            }
        }
        C0529j c0529j = this.f4680f0;
        if (c0529j.isStateful()) {
            c0529j.setState(getDrawableState());
        }
        int iM2294f = m2294f(this.f4671a0);
        Paint paint = this.f4679f;
        paint.setColor(iM2294f);
        paint.setAlpha(63);
    }

    /* renamed from: e */
    public final float[] m2293e() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f4660M.size() == 1) {
            fFloatValue2 = this.f4658K;
        }
        float fM2301m = m2301m(fFloatValue2);
        float fM2301m2 = m2301m(fFloatValue);
        return m2297i() ? new float[]{fM2301m2, fM2301m} : new float[]{fM2301m, fM2301m2};
    }

    /* renamed from: f */
    public final int m2294f(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: g */
    public final boolean m2295g(float f7) {
        double dDoubleValue = new BigDecimal(Float.toString(f7)).divide(new BigDecimal(Float.toString(this.f4663P)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f4685i.f2830m;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract float getValueFrom();

    public abstract float getValueTo();

    public List<Float> getValues() {
        return new ArrayList(this.f4660M);
    }

    /* renamed from: h */
    public final boolean m2296h(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m2297i() {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(this) == 1;
    }

    /* renamed from: j */
    public final void m2298j() {
        if (this.f4663P <= 0.0f) {
            return;
        }
        m2310w();
        int iMin = Math.min((int) (((this.f4659L - this.f4658K) / this.f4663P) + 1.0f), (this.f4668U / (this.f4650C * 2)) + 1);
        float[] fArr = this.f4664Q;
        if (fArr == null || fArr.length != iMin * 2) {
            this.f4664Q = new float[iMin * 2];
        }
        float f7 = this.f4668U / (iMin - 1);
        for (int i7 = 0; i7 < iMin * 2; i7 += 2) {
            float[] fArr2 = this.f4664Q;
            fArr2[i7] = ((i7 / 2.0f) * f7) + this.f4651D;
            fArr2[i7 + 1] = m2290b();
        }
    }

    /* renamed from: k */
    public final boolean m2299k(int i7) {
        int i8 = this.f4662O;
        long j7 = i8 + i7;
        long size = this.f4660M.size() - 1;
        if (j7 < 0) {
            j7 = 0;
        } else if (j7 > size) {
            j7 = size;
        }
        int i9 = (int) j7;
        this.f4662O = i9;
        if (i9 == i8) {
            return false;
        }
        if (this.f4661N != -1) {
            this.f4661N = i9;
        }
        m2308u();
        postInvalidate();
        return true;
    }

    /* renamed from: l */
    public final void m2300l(int i7) {
        if (m2297i()) {
            i7 = i7 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i7;
        }
        m2299k(i7);
    }

    /* renamed from: m */
    public final float m2301m(float f7) {
        float f8 = this.f4658K;
        float f9 = (f7 - f8) / (this.f4659L - f8);
        return m2297i() ? 1.0f - f9 : f9;
    }

    /* renamed from: n */
    public final void m2302n() {
        Iterator it = this.f4693o.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
    }

    /* renamed from: o */
    public boolean mo2015o() {
        if (this.f4661N == -1) {
            float f7 = this.f4686i0;
            if (m2297i()) {
                f7 = 1.0f - f7;
            }
            float f8 = this.f4659L;
            float f9 = this.f4658K;
            float fM144d = AbstractC0068h.m144d(f8, f9, f7, f9);
            float fM2301m = (m2301m(fM144d) * this.f4668U) + this.f4651D;
            this.f4661N = 0;
            float fAbs = Math.abs(((Float) this.f4660M.get(0)).floatValue() - fM144d);
            for (int i7 = 1; i7 < this.f4660M.size(); i7++) {
                float fAbs2 = Math.abs(((Float) this.f4660M.get(i7)).floatValue() - fM144d);
                float fM2301m2 = (m2301m(((Float) this.f4660M.get(i7)).floatValue()) * this.f4668U) + this.f4651D;
                if (Float.compare(fAbs2, fAbs) > 1) {
                    break;
                }
                boolean z6 = !m2297i() ? fM2301m2 - fM2301m >= 0.0f : fM2301m2 - fM2301m <= 0.0f;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.f4661N = i7;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fM2301m2 - fM2301m) < this.f4697s) {
                            this.f4661N = -1;
                            return false;
                        }
                        if (z6) {
                            this.f4661N = i7;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.f4661N == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.f4691m;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1134b c1134b = (C1134b) obj;
            ViewGroup viewGroupM4088i = AbstractC1769e0.m4088i(this);
            if (viewGroupM4088i == null) {
                c1134b.getClass();
            } else {
                c1134b.getClass();
                int[] iArr = new int[2];
                viewGroupM4088i.getLocationOnScreen(iArr);
                c1134b.f5899L = iArr[0];
                viewGroupM4088i.getWindowVisibleDisplayFrame(c1134b.f5893F);
                viewGroupM4088i.addOnLayoutChangeListener(c1134b.f5892E);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        RunnableC0230j runnableC0230j = this.f4689k;
        if (runnableC0230j != null) {
            removeCallbacks(runnableC0230j);
        }
        int i7 = 0;
        this.f4694p = false;
        ArrayList arrayList = this.f4691m;
        int size = arrayList.size();
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1134b c1134b = (C1134b) obj;
            ViewGroup viewGroupM4088i = AbstractC1769e0.m4088i(this);
            C1732b c1732b = viewGroupM4088i == null ? null : new C1732b(viewGroupM4088i);
            if (c1732b != null) {
                ((ViewOverlay) c1732b.f7427d).remove(c1134b);
                ViewGroup viewGroupM4088i2 = AbstractC1769e0.m4088i(this);
                if (viewGroupM4088i2 == null) {
                    c1134b.getClass();
                } else {
                    viewGroupM4088i2.removeOnLayoutChangeListener(c1134b.f5892E);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i7;
        if (this.f4670W) {
            m2310w();
            m2298j();
        }
        super.onDraw(canvas);
        int iM2290b = m2290b();
        int i8 = this.f4668U;
        float[] fArrM2293e = m2293e();
        int i9 = this.f4651D;
        float f7 = i8;
        float f8 = (fArrM2293e[1] * f7) + i9;
        float f9 = i9 + i8;
        Paint paint = this.f4673c;
        if (f8 < f9) {
            float f10 = iM2290b;
            canvas.drawLine(f8, f10, f9, f10, paint);
        }
        float f11 = this.f4651D;
        int i10 = 0;
        float f12 = (fArrM2293e[0] * f7) + f11;
        if (f12 > f11) {
            float f13 = iM2290b;
            canvas.drawLine(f11, f13, f12, f13, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.f4658K) {
            int i11 = this.f4668U;
            float[] fArrM2293e2 = m2293e();
            float f14 = this.f4651D;
            float f15 = i11;
            float f16 = (fArrM2293e2[1] * f15) + f14;
            float f17 = (fArrM2293e2[0] * f15) + f14;
            float f18 = iM2290b;
            canvas.drawLine(f17, f18, f16, f18, this.f4675d);
        }
        if (this.f4665R && this.f4663P > 0.0f) {
            float[] fArrM2293e3 = m2293e();
            int iRound = Math.round(fArrM2293e3[0] * ((this.f4664Q.length / 2) - 1));
            int iRound2 = Math.round(fArrM2293e3[1] * ((this.f4664Q.length / 2) - 1));
            float[] fArr = this.f4664Q;
            int i12 = iRound * 2;
            Paint paint2 = this.f4681g;
            canvas.drawPoints(fArr, 0, i12, paint2);
            int i13 = iRound2 * 2;
            canvas.drawPoints(this.f4664Q, i12, i13 - i12, this.f4683h);
            float[] fArr2 = this.f4664Q;
            canvas.drawPoints(fArr2, i13, fArr2.length - i13, paint2);
        }
        if ((this.f4657J || isFocused()) && isEnabled()) {
            int i14 = this.f4668U;
            if (!(getBackground() instanceof RippleDrawable)) {
                int iM2301m = (int) ((m2301m(((Float) this.f4660M.get(this.f4662O)).floatValue()) * i14) + this.f4651D);
                if (Build.VERSION.SDK_INT < 28) {
                    int i15 = this.f4653F;
                    canvas.clipRect(iM2301m - i15, iM2290b - i15, iM2301m + i15, i15 + iM2290b, Region.Op.UNION);
                }
                canvas.drawCircle(iM2301m, iM2290b, this.f4653F, this.f4679f);
            }
        }
        if ((this.f4661N != -1 || this.f4649B == 3) && isEnabled()) {
            if (this.f4649B != 2) {
                if (!this.f4694p) {
                    this.f4694p = true;
                    ValueAnimator valueAnimatorM2291c = m2291c(true);
                    this.f4695q = valueAnimatorM2291c;
                    this.f4696r = null;
                    valueAnimatorM2291c.start();
                }
                ArrayList arrayList = this.f4691m;
                Iterator it = arrayList.iterator();
                for (int i16 = 0; i16 < this.f4660M.size() && it.hasNext(); i16++) {
                    if (i16 != this.f4662O) {
                        m2303p((C1134b) it.next(), ((Float) this.f4660M.get(i16)).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.f4660M.size())));
                }
                m2303p((C1134b) it.next(), ((Float) this.f4660M.get(this.f4662O)).floatValue());
            }
        } else if (this.f4694p) {
            this.f4694p = false;
            ValueAnimator valueAnimatorM2291c2 = m2291c(false);
            this.f4696r = valueAnimatorM2291c2;
            this.f4695q = null;
            valueAnimatorM2291c2.addListener(new C0047a(3, this));
            this.f4696r.start();
        }
        int i17 = this.f4668U;
        while (i10 < this.f4660M.size()) {
            float fFloatValue = ((Float) this.f4660M.get(i10)).floatValue();
            Drawable drawable = this.f4682g0;
            if (drawable != null) {
                i7 = iM2290b;
                m2292d(canvas, i17, i7, fFloatValue, drawable);
            } else {
                i7 = iM2290b;
                if (i10 < this.f4684h0.size()) {
                    m2292d(canvas, i17, i7, fFloatValue, (Drawable) this.f4684h0.get(i10));
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle((m2301m(fFloatValue) * i17) + this.f4651D, i7, this.f4652E, this.f4677e);
                    }
                    m2292d(canvas, i17, i7, fFloatValue, this.f4680f0);
                }
            }
            i10++;
            iM2290b = i7;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z6, int i7, Rect rect) {
        super.onFocusChanged(z6, i7, rect);
        C0729a c0729a = this.f4685i;
        if (!z6) {
            this.f4661N = -1;
            c0729a.m1697n(this.f4662O);
            return;
        }
        if (i7 == 1) {
            m2299k(Integer.MAX_VALUE);
        } else if (i7 == 2) {
            m2299k(Integer.MIN_VALUE);
        } else if (i7 == 17) {
            m2300l(Integer.MAX_VALUE);
        } else if (i7 == 66) {
            m2300l(Integer.MIN_VALUE);
        }
        c0729a.m1695A(this.f4662O);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onKeyDown(int r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p030d5.AbstractC0731c.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        this.f4669V = false;
        return super.onKeyUp(i7, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9 = this.f4648A;
        int i10 = this.f4649B;
        super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(i9 + ((i10 == 1 || i10 == 3) ? ((C1134b) this.f4691m.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C0730b c0730b = (C0730b) parcelable;
        super.onRestoreInstanceState(c0730b.getSuperState());
        this.f4658K = c0730b.f4643c;
        this.f4659L = c0730b.f4644d;
        m2304q(c0730b.f4645e);
        this.f4663P = c0730b.f4646f;
        if (c0730b.f4647g) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0730b c0730b = new C0730b(super.onSaveInstanceState());
        c0730b.f4643c = this.f4658K;
        c0730b.f4644d = this.f4659L;
        c0730b.f4645e = new ArrayList(this.f4660M);
        c0730b.f4646f = this.f4663P;
        c0730b.f4647g = hasFocus();
        return c0730b;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        this.f4668U = Math.max(i7 - (this.f4651D * 2), 0);
        m2298j();
        m2308u();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p030d5.AbstractC0731c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 0) {
            ViewGroup viewGroupM4088i = AbstractC1769e0.m4088i(this);
            C1732b c1732b = viewGroupM4088i == null ? null : new C1732b(viewGroupM4088i);
            if (c1732b == null) {
                return;
            }
            ArrayList arrayList = this.f4691m;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((ViewOverlay) c1732b.f7427d).remove((C1134b) obj);
            }
        }
    }

    /* renamed from: p */
    public final void m2303p(C1134b c1134b, float f7) {
        String str = String.format(((float) ((int) f7)) == f7 ? "%.0f" : "%.2f", Float.valueOf(f7));
        if (!TextUtils.equals(c1134b.f5888A, str)) {
            c1134b.f5888A = str;
            c1134b.f5891D.f7544e = true;
            c1134b.invalidateSelf();
        }
        int iM2301m = (this.f4651D + ((int) (m2301m(f7) * this.f4668U))) - (c1134b.getIntrinsicWidth() / 2);
        int iM2290b = m2290b() - (this.f4654G + this.f4652E);
        c1134b.setBounds(iM2301m, iM2290b - c1134b.getIntrinsicHeight(), c1134b.getIntrinsicWidth() + iM2301m, iM2290b);
        Rect rect = new Rect(c1134b.getBounds());
        AbstractC1768e.m4079c(AbstractC1769e0.m4088i(this), this, rect);
        c1134b.setBounds(rect);
        ViewGroup viewGroupM4088i = AbstractC1769e0.m4088i(this);
        ((ViewOverlay) (viewGroupM4088i == null ? null : new C1732b(viewGroupM4088i)).f7427d).add(c1134b);
    }

    /* renamed from: q */
    public final void m2304q(ArrayList arrayList) {
        ViewGroup viewGroupM4088i;
        int resourceId;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.f4660M.size() == arrayList.size() && this.f4660M.equals(arrayList)) {
            return;
        }
        this.f4660M = arrayList;
        this.f4670W = true;
        int i7 = 0;
        this.f4662O = 0;
        m2308u();
        ArrayList arrayList2 = this.f4691m;
        if (arrayList2.size() > this.f4660M.size()) {
            List<C1134b> listSubList = arrayList2.subList(this.f4660M.size(), arrayList2.size());
            for (C1134b c1134b : listSubList) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1900k0.m4315b(this)) {
                    ViewGroup viewGroupM4088i2 = AbstractC1769e0.m4088i(this);
                    C1732b c1732b = viewGroupM4088i2 == null ? null : new C1732b(viewGroupM4088i2);
                    if (c1732b != null) {
                        ((ViewOverlay) c1732b.f7427d).remove(c1134b);
                        ViewGroup viewGroupM4088i3 = AbstractC1769e0.m4088i(this);
                        if (viewGroupM4088i3 == null) {
                            c1134b.getClass();
                        } else {
                            viewGroupM4088i3.removeOnLayoutChangeListener(c1134b.f5892E);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.f4660M.size()) {
            Context context = getContext();
            int i8 = this.f4690l;
            C1134b c1134b2 = new C1134b(context, i8);
            TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(c1134b2.f5889B, null, AbstractC2085a.f8274i0, 0, i8, new int[0]);
            Context context2 = c1134b2.f5889B;
            c1134b2.f5898K = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            C0533n c0533nM1776g = c1134b2.f2921c.f2902a.m1776g();
            c0533nM1776g.f2957k = c1134b2.m2983x();
            c1134b2.setShapeAppearanceModel(c0533nM1776g.m1768a());
            CharSequence text = typedArrayM4092m.getText(6);
            boolean zEquals = TextUtils.equals(c1134b2.f5888A, text);
            C1763b0 c1763b0 = c1134b2.f5891D;
            if (!zEquals) {
                c1134b2.f5888A = text;
                c1763b0.f7544e = true;
                c1134b2.invalidateSelf();
            }
            C2166d c2166d = (!typedArrayM4092m.hasValue(0) || (resourceId = typedArrayM4092m.getResourceId(0, 0)) == 0) ? null : new C2166d(context2, resourceId);
            if (c2166d != null && typedArrayM4092m.hasValue(1)) {
                c2166d.f8763j = AbstractC1593j.m3792v(context2, typedArrayM4092m, 1);
            }
            c1763b0.m4058c(c2166d, context2);
            TypedValue typedValueM3773g0 = AbstractC1593j.m3773g0(context2, R.attr.colorOnBackground, C1134b.class.getCanonicalName());
            int i9 = typedValueM3773g0.resourceId;
            int iM2976a = i9 != 0 ? AbstractC1120c.m2976a(context2, i9) : typedValueM3773g0.data;
            TypedValue typedValueM3773g02 = AbstractC1593j.m3773g0(context2, android.R.attr.colorBackground, C1134b.class.getCanonicalName());
            int i10 = typedValueM3773g02.resourceId;
            c1134b2.m1758m(ColorStateList.valueOf(typedArrayM4092m.getColor(7, AbstractC1351a.m3327c(AbstractC1351a.m3329e(iM2976a, 153), AbstractC1351a.m3329e(i10 != 0 ? AbstractC1120c.m2976a(context2, i10) : typedValueM3773g02.data, 229)))));
            TypedValue typedValueM3773g03 = AbstractC1593j.m3773g0(context2, R.attr.colorSurface, C1134b.class.getCanonicalName());
            int i11 = typedValueM3773g03.resourceId;
            c1134b2.m1763r(ColorStateList.valueOf(i11 != 0 ? AbstractC1120c.m2976a(context2, i11) : typedValueM3773g03.data));
            c1134b2.f5894G = typedArrayM4092m.getDimensionPixelSize(2, 0);
            c1134b2.f5895H = typedArrayM4092m.getDimensionPixelSize(4, 0);
            c1134b2.f5896I = typedArrayM4092m.getDimensionPixelSize(5, 0);
            c1134b2.f5897J = typedArrayM4092m.getDimensionPixelSize(3, 0);
            typedArrayM4092m.recycle();
            arrayList2.add(c1134b2);
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(this) && (viewGroupM4088i = AbstractC1769e0.m4088i(this)) != null) {
                int[] iArr = new int[2];
                viewGroupM4088i.getLocationOnScreen(iArr);
                c1134b2.f5899L = iArr[0];
                viewGroupM4088i.getWindowVisibleDisplayFrame(c1134b2.f5893F);
                viewGroupM4088i.addOnLayoutChangeListener(c1134b2.f5892E);
            }
        }
        int i12 = arrayList2.size() == 1 ? 0 : 1;
        int size = arrayList2.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList2.get(i13);
            i13++;
            ((C1134b) obj).m1764s(i12);
        }
        ArrayList arrayList3 = this.f4692n;
        int size2 = arrayList3.size();
        while (i7 < size2) {
            Object obj2 = arrayList3.get(i7);
            i7++;
            if (obj2 != null) {
                throw new ClassCastException();
            }
            Iterator it = this.f4660M.iterator();
            if (it.hasNext()) {
                ((Float) it.next()).getClass();
                throw null;
            }
        }
        postInvalidate();
    }

    /* renamed from: r */
    public final boolean m2305r(int i7, float f7) {
        this.f4662O = i7;
        if (Math.abs(f7 - ((Float) this.f4660M.get(i7)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.f4688j0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f8 = this.f4658K;
                minSeparation = AbstractC0068h.m144d(f8, this.f4659L, (minSeparation - this.f4651D) / this.f4668U, f8);
            }
        }
        if (m2297i()) {
            minSeparation = -minSeparation;
        }
        int i8 = i7 + 1;
        int i9 = i7 - 1;
        this.f4660M.set(i7, Float.valueOf(AbstractC1445k.m3514m(f7, i9 < 0 ? this.f4658K : minSeparation + ((Float) this.f4660M.get(i9)).floatValue(), i8 >= this.f4660M.size() ? this.f4659L : ((Float) this.f4660M.get(i8)).floatValue() - minSeparation)));
        Iterator it = this.f4692n.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            ((Float) this.f4660M.get(i7)).getClass();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f4687j;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.f4689k;
            if (runnable == null) {
                this.f4689k = new RunnableC0230j(this);
            } else {
                removeCallbacks(runnable);
            }
            RunnableC0230j runnableC0230j = this.f4689k;
            runnableC0230j.f1418d = i7;
            postDelayed(runnableC0230j, 200L);
        }
        return true;
    }

    /* renamed from: s */
    public final void m2306s() {
        double dRound;
        float f7 = this.f4686i0;
        float f8 = this.f4663P;
        if (f8 > 0.0f) {
            dRound = Math.round(f7 * r1) / ((int) ((this.f4659L - this.f4658K) / f8));
        } else {
            dRound = f7;
        }
        if (m2297i()) {
            dRound = 1.0d - dRound;
        }
        float f9 = this.f4659L;
        m2305r(this.f4661N, (float) ((dRound * (f9 - r1)) + this.f4658K));
    }

    public void setActiveThumbIndex(int i7) {
        this.f4661N = i7;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            drawableArr[i7] = getResources().getDrawable(iArr[i7]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        setLayerType(z6 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i7) {
        if (i7 < 0 || i7 >= this.f4660M.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f4662O = i7;
        this.f4685i.m1695A(i7);
        postInvalidate();
    }

    public void setHaloRadius(int i7) {
        if (i7 == this.f4653F) {
            return;
        }
        this.f4653F = i7;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.f4653F);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4671a0)) {
            return;
        }
        this.f4671a0 = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int iM2294f = m2294f(colorStateList);
        Paint paint = this.f4679f;
        paint.setColor(iM2294f);
        paint.setAlpha(63);
        invalidate();
    }

    public abstract void setLabelBehavior(int i7);

    public void setSeparationUnit(int i7) {
        this.f4688j0 = i7;
        this.f4670W = true;
        postInvalidate();
    }

    public void setStepSize(float f7) {
        if (f7 >= 0.0f) {
            if (this.f4663P != f7) {
                this.f4663P = f7;
                this.f4670W = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f7 + ") must be 0, or a factor of the valueFrom(" + this.f4658K + ")-valueTo(" + this.f4659L + ") range");
    }

    public abstract void setThumbElevation(float f7);

    public void setThumbRadius(int i7) {
        if (i7 == this.f4652E) {
            return;
        }
        this.f4652E = i7;
        C0525f c0525f = new C0525f(0);
        C0525f c0525f2 = new C0525f(0);
        C0525f c0525f3 = new C0525f(0);
        C0525f c0525f4 = new C0525f(0);
        float f7 = this.f4652E;
        AbstractC0000a abstractC0000aM41w = AbstractC0000a.m41w(0);
        C0515a c0515a = new C0515a(f7);
        C0515a c0515a2 = new C0515a(f7);
        C0515a c0515a3 = new C0515a(f7);
        C0515a c0515a4 = new C0515a(f7);
        C0535p c0535p = new C0535p();
        c0535p.f2960a = abstractC0000aM41w;
        c0535p.f2961b = abstractC0000aM41w;
        c0535p.f2962c = abstractC0000aM41w;
        c0535p.f2963d = abstractC0000aM41w;
        c0535p.f2964e = c0515a;
        c0535p.f2965f = c0515a2;
        c0535p.f2966g = c0515a3;
        c0535p.f2967h = c0515a4;
        c0535p.f2968i = c0525f;
        c0535p.f2969j = c0525f2;
        c0535p.f2970k = c0525f3;
        c0535p.f2971l = c0525f4;
        C0529j c0529j = this.f4680f0;
        c0529j.setShapeAppearanceModel(c0535p);
        int i8 = this.f4652E * 2;
        c0529j.setBounds(0, 0, i8, i8);
        Drawable drawable = this.f4682g0;
        if (drawable != null) {
            m2289a(drawable);
        }
        Iterator it = this.f4684h0.iterator();
        while (it.hasNext()) {
            m2289a((Drawable) it.next());
        }
        m2309v();
    }

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f7);

    public abstract void setTickActiveRadius(int i7);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i7);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackHeight(int i7);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        m2304q(arrayList);
    }

    /* renamed from: t */
    public final void m2307t(int i7, Rect rect) {
        int iM2301m = this.f4651D + ((int) (m2301m(getValues().get(i7).floatValue()) * this.f4668U));
        int iM2290b = m2290b();
        int i8 = this.f4652E;
        int i9 = this.f4703y;
        if (i8 <= i9) {
            i8 = i9;
        }
        int i10 = i8 / 2;
        rect.set(iM2301m - i10, iM2290b - i10, iM2301m + i10, iM2290b + i10);
    }

    /* renamed from: u */
    public final void m2308u() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iM2301m = (int) ((m2301m(((Float) this.f4660M.get(this.f4662O)).floatValue()) * this.f4668U) + this.f4651D);
            int iM2290b = m2290b();
            int i7 = this.f4653F;
            AbstractC1428b.m3422f(background, iM2301m - i7, iM2290b - i7, iM2301m + i7, iM2290b + i7);
        }
    }

    /* renamed from: v */
    public final void m2309v() {
        boolean z6;
        int iMax = Math.max(this.f4704z, Math.max(this.f4650C + getPaddingBottom() + getPaddingTop(), getPaddingBottom() + getPaddingTop() + (this.f4652E * 2)));
        boolean z7 = true;
        if (iMax == this.f4648A) {
            z6 = false;
        } else {
            this.f4648A = iMax;
            z6 = true;
        }
        int iMax2 = Math.max(Math.max(Math.max(this.f4652E - this.f4699u, 0), Math.max((this.f4650C - this.f4700v) / 2, 0)), Math.max(Math.max(this.f4666S - this.f4701w, 0), Math.max(this.f4667T - this.f4702x, 0))) + this.f4698t;
        if (this.f4651D == iMax2) {
            z7 = false;
        } else {
            this.f4651D = iMax2;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4316c(this)) {
                this.f4668U = Math.max(getWidth() - (this.f4651D * 2), 0);
                m2298j();
            }
        }
        if (z6) {
            requestLayout();
        } else if (z7) {
            postInvalidate();
        }
    }

    /* renamed from: w */
    public final void m2310w() {
        if (this.f4670W) {
            float f7 = this.f4658K;
            float f8 = this.f4659L;
            if (f7 >= f8) {
                throw new IllegalStateException("valueFrom(" + this.f4658K + ") must be smaller than valueTo(" + this.f4659L + ")");
            }
            if (f8 <= f7) {
                throw new IllegalStateException("valueTo(" + this.f4659L + ") must be greater than valueFrom(" + this.f4658K + ")");
            }
            if (this.f4663P > 0.0f && !m2295g(f8 - f7)) {
                throw new IllegalStateException("The stepSize(" + this.f4663P + ") must be 0, or a factor of the valueFrom(" + this.f4658K + ")-valueTo(" + this.f4659L + ") range");
            }
            ArrayList arrayList = this.f4660M;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                Float f9 = (Float) obj;
                if (f9.floatValue() < this.f4658K || f9.floatValue() > this.f4659L) {
                    throw new IllegalStateException("Slider value(" + f9 + ") must be greater or equal to valueFrom(" + this.f4658K + "), and lower or equal to valueTo(" + this.f4659L + ")");
                }
                if (this.f4663P > 0.0f && !m2295g(f9.floatValue() - this.f4658K)) {
                    float f10 = this.f4658K;
                    float f11 = this.f4663P;
                    throw new IllegalStateException("Value(" + f9 + ") must be equal to valueFrom(" + f10 + ") plus a multiple of stepSize(" + f11 + ") when using stepSize(" + f11 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f12 = this.f4663P;
            if (f12 > 0.0f && minSeparation > 0.0f) {
                if (this.f4688j0 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.f4663P + ")");
                }
                if (minSeparation < f12 || !m2295g(minSeparation)) {
                    float f13 = this.f4663P;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f13 + ") when using stepSize(" + f13 + ")");
                }
            }
            if (this.f4663P != 0.0f) {
                int i8 = (((int) r0) > this.f4659L ? 1 : (((int) r0) == this.f4659L ? 0 : -1));
            }
            this.f4670W = false;
        }
    }

    public void setValues(List<Float> list) {
        m2304q(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f4682g0 = null;
        this.f4684h0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.f4684h0;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            m2289a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
