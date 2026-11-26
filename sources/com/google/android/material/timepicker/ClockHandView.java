package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
class ClockHandView extends View {

    /* renamed from: c */
    public final ValueAnimator f3953c;

    /* renamed from: d */
    public boolean f3954d;

    /* renamed from: e */
    public final ArrayList f3955e;

    /* renamed from: f */
    public final int f3956f;

    /* renamed from: g */
    public final float f3957g;

    /* renamed from: h */
    public final Paint f3958h;

    /* renamed from: i */
    public final RectF f3959i;

    /* renamed from: j */
    public final int f3960j;

    /* renamed from: k */
    public float f3961k;

    /* renamed from: l */
    public boolean f3962l;

    /* renamed from: m */
    public double f3963m;

    /* renamed from: n */
    public int f3964n;

    /* renamed from: o */
    public int f3965o;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f3953c = new ValueAnimator();
        this.f3955e = new ArrayList();
        Paint paint = new Paint();
        this.f3958h = paint;
        this.f3959i = new RectF();
        this.f3965o = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8279n, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        AbstractC1593j.m3771e0(context, R.attr.motionDurationLong2, 200);
        AbstractC1593j.m3772f0(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8731b);
        this.f3964n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f3956f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f3960j = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f3957g = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m2072b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final int m2071a(int i7) {
        return i7 == 2 ? Math.round(this.f3964n * 0.66f) : this.f3964n;
    }

    /* renamed from: b */
    public final void m2072b(float f7) {
        ValueAnimator valueAnimator = this.f3953c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f8 = f7 % 360.0f;
        this.f3961k = f8;
        this.f3963m = Math.toRadians(f8 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM2071a = m2071a(this.f3965o);
        float fCos = (((float) Math.cos(this.f3963m)) * fM2071a) + width;
        float fSin = (fM2071a * ((float) Math.sin(this.f3963m))) + height;
        float f9 = this.f3956f;
        this.f3959i.set(fCos - f9, fSin - f9, fCos + f9, fSin + f9);
        ArrayList arrayList = this.f3955e;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ClockFaceView clockFaceView = (ClockFaceView) ((InterfaceC0609d) obj);
            if (Math.abs(clockFaceView.f3948K - f8) > 0.001f) {
                clockFaceView.f3948K = f8;
                clockFaceView.m2070q();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f7 = width;
        float fM2071a = m2071a(this.f3965o);
        float fCos = (((float) Math.cos(this.f3963m)) * fM2071a) + f7;
        float f8 = height;
        float fSin = (fM2071a * ((float) Math.sin(this.f3963m))) + f8;
        Paint paint = this.f3958h;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f3956f, paint);
        double dSin = Math.sin(this.f3963m);
        paint.setStrokeWidth(this.f3960j);
        canvas.drawLine(f7, f8, width + ((int) (Math.cos(this.f3963m) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f7, f8, this.f3957g, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        if (this.f3953c.isRunning()) {
            return;
        }
        m2072b(this.f3961k);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z8 = false;
        if (actionMasked == 0) {
            this.f3962l = false;
            z6 = true;
            z7 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z7 = this.f3962l;
            if (this.f3954d) {
                this.f3965o = AbstractC1593j.m3783p((float) (getWidth() / 2), (float) (getHeight() / 2), x5, y6) <= ((float) m2071a(2)) + AbstractC1769e0.m4086g(getContext(), 12) ? 2 : 1;
            }
            z6 = false;
        } else {
            z7 = false;
            z6 = false;
        }
        boolean z9 = this.f3962l;
        int degrees = (int) Math.toDegrees(Math.atan2(y6 - (getHeight() / 2), x5 - (getWidth() / 2)));
        int i7 = degrees + 90;
        if (i7 < 0) {
            i7 = degrees + 450;
        }
        float f7 = i7;
        boolean z10 = this.f3961k != f7;
        if (z6 && z10) {
            z8 = true;
        } else if (z10 || z7) {
            m2072b(f7);
            z8 = true;
        }
        this.f3962l = z9 | z8;
        return true;
    }
}
