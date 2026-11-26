package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.sekolah.cbt.R;
import p015b5.AbstractC0536q;
import p015b5.C0529j;
import p015b5.C0535p;
import p015b5.C0537r;
import p015b5.InterfaceC0516a0;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1121d;
import p121p1.AbstractC1593j;
import p131q4.C1728a;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements InterfaceC0516a0 {

    /* renamed from: f */
    public final C0537r f3507f;

    /* renamed from: g */
    public final RectF f3508g;

    /* renamed from: h */
    public final RectF f3509h;

    /* renamed from: i */
    public final Paint f3510i;

    /* renamed from: j */
    public final Paint f3511j;

    /* renamed from: k */
    public final Path f3512k;

    /* renamed from: l */
    public ColorStateList f3513l;

    /* renamed from: m */
    public C0529j f3514m;

    /* renamed from: n */
    public C0535p f3515n;

    /* renamed from: o */
    public float f3516o;

    /* renamed from: p */
    public final Path f3517p;

    /* renamed from: q */
    public int f3518q;

    /* renamed from: r */
    public int f3519r;

    /* renamed from: s */
    public int f3520s;

    /* renamed from: t */
    public int f3521t;

    /* renamed from: u */
    public int f3522u;

    /* renamed from: v */
    public int f3523v;

    /* renamed from: w */
    public boolean f3524w;

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: b */
    public final boolean m1970b() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: d */
    public final void m1971d(int i7, int i8) {
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float paddingRight = i7 - getPaddingRight();
        float paddingBottom = i8 - getPaddingBottom();
        RectF rectF = this.f3508g;
        rectF.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
        C0535p c0535p = this.f3515n;
        C0537r c0537r = this.f3507f;
        Path path = this.f3512k;
        c0537r.m1778a(c0535p, 1.0f, rectF, null, path);
        Path path2 = this.f3517p;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f3509h;
        rectF2.set(0.0f, 0.0f, i7, i8);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f3521t;
    }

    public final int getContentPaddingEnd() {
        int i7 = this.f3523v;
        return i7 != Integer.MIN_VALUE ? i7 : m1970b() ? this.f3518q : this.f3520s;
    }

    public int getContentPaddingLeft() {
        int i7;
        int i8;
        if (this.f3522u != Integer.MIN_VALUE || this.f3523v != Integer.MIN_VALUE) {
            if (m1970b() && (i8 = this.f3523v) != Integer.MIN_VALUE) {
                return i8;
            }
            if (!m1970b() && (i7 = this.f3522u) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f3518q;
    }

    public int getContentPaddingRight() {
        int i7;
        int i8;
        if (this.f3522u != Integer.MIN_VALUE || this.f3523v != Integer.MIN_VALUE) {
            if (m1970b() && (i8 = this.f3522u) != Integer.MIN_VALUE) {
                return i8;
            }
            if (!m1970b() && (i7 = this.f3523v) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f3520s;
    }

    public final int getContentPaddingStart() {
        int i7 = this.f3522u;
        return i7 != Integer.MIN_VALUE ? i7 : m1970b() ? this.f3520s : this.f3518q;
    }

    public int getContentPaddingTop() {
        return this.f3519r;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public C0535p getShapeAppearanceModel() {
        return this.f3515n;
    }

    public ColorStateList getStrokeColor() {
        return this.f3513l;
    }

    public float getStrokeWidth() {
        return this.f3516o;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f3517p, this.f3511j);
        if (this.f3513l == null) {
            return;
        }
        float f7 = this.f3516o;
        Paint paint = this.f3510i;
        paint.setStrokeWidth(f7);
        int colorForState = this.f3513l.getColorForState(getDrawableState(), this.f3513l.getDefaultColor());
        if (this.f3516o <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f3512k, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (!this.f3524w && isLayoutDirectionResolved()) {
            this.f3524w = true;
            if (!isPaddingRelative() && this.f3522u == Integer.MIN_VALUE && this.f3523v == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        m1971d(i7, i8);
    }

    public void setContentPadding(int i7, int i8, int i9, int i10) {
        this.f3522u = Integer.MIN_VALUE;
        this.f3523v = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.f3518q) + i7, (super.getPaddingTop() - this.f3519r) + i8, (super.getPaddingRight() - this.f3520s) + i9, (super.getPaddingBottom() - this.f3521t) + i10);
        this.f3518q = i7;
        this.f3519r = i8;
        this.f3520s = i9;
        this.f3521t = i10;
    }

    public void setContentPaddingRelative(int i7, int i8, int i9, int i10) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i7, (super.getPaddingTop() - this.f3519r) + i8, (super.getPaddingEnd() - getContentPaddingEnd()) + i9, (super.getPaddingBottom() - this.f3521t) + i10);
        this.f3518q = m1970b() ? i9 : i7;
        this.f3519r = i8;
        if (!m1970b()) {
            i7 = i9;
        }
        this.f3520s = i7;
        this.f3521t = i10;
    }

    @Override // android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
        super.setPadding(getContentPaddingLeft() + i7, getContentPaddingTop() + i8, getContentPaddingRight() + i9, getContentPaddingBottom() + i10);
    }

    @Override // android.view.View
    public void setPaddingRelative(int i7, int i8, int i9, int i10) {
        super.setPaddingRelative(getContentPaddingStart() + i7, getContentPaddingTop() + i8, getContentPaddingEnd() + i9, getContentPaddingBottom() + i10);
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        this.f3515n = c0535p;
        C0529j c0529j = this.f3514m;
        if (c0529j != null) {
            c0529j.setShapeAppearanceModel(c0535p);
        }
        m1971d(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f3513l = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i7) {
        setStrokeColor(AbstractC1121d.m2981c(getContext(), i7));
    }

    public void setStrokeWidth(float f7) {
        if (this.f3516o != f7) {
            this.f3516o = f7;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i7) {
        setStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, i7);
        this.f3507f = AbstractC0536q.f2972a;
        this.f3512k = new Path();
        this.f3524w = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f3511j = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f3508g = new RectF();
        this.f3509h = new RectF();
        this.f3517p = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC2085a.f8254X, i7, R.style.Widget_MaterialComponents_ShapeableImageView);
        setLayerType(2, null);
        this.f3513l = AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 9);
        this.f3516o = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f3518q = dimensionPixelSize;
        this.f3519r = dimensionPixelSize;
        this.f3520s = dimensionPixelSize;
        this.f3521t = dimensionPixelSize;
        this.f3518q = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f3519r = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f3520s = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f3521t = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.f3522u = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.f3523v = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f3510i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f3515n = C0535p.m1773d(context2, attributeSet, i7, R.style.Widget_MaterialComponents_ShapeableImageView).m1768a();
        setOutlineProvider(new C1728a(this));
    }
}
