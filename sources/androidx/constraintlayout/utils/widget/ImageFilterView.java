package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import p018c2.C0550b;
import p018c2.C0551c;
import p027d2.AbstractC0714r;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: f */
    public final C0551c f1146f;

    /* renamed from: g */
    public boolean f1147g;

    /* renamed from: h */
    public Drawable f1148h;

    /* renamed from: i */
    public Drawable f1149i;

    /* renamed from: j */
    public float f1150j;

    /* renamed from: k */
    public float f1151k;

    /* renamed from: l */
    public float f1152l;

    /* renamed from: m */
    public Path f1153m;

    /* renamed from: n */
    public ViewOutlineProvider f1154n;

    /* renamed from: o */
    public RectF f1155o;

    /* renamed from: p */
    public final Drawable[] f1156p;

    /* renamed from: q */
    public LayerDrawable f1157q;

    /* renamed from: r */
    public float f1158r;

    /* renamed from: s */
    public float f1159s;

    /* renamed from: t */
    public float f1160t;

    /* renamed from: u */
    public float f1161u;

    public ImageFilterView(Context context) {
        super(context);
        this.f1146f = new C0551c();
        this.f1147g = true;
        this.f1148h = null;
        this.f1149i = null;
        this.f1150j = 0.0f;
        this.f1151k = 0.0f;
        this.f1152l = Float.NaN;
        this.f1156p = new Drawable[2];
        this.f1158r = Float.NaN;
        this.f1159s = Float.NaN;
        this.f1160t = Float.NaN;
        this.f1161u = Float.NaN;
    }

    private void setOverlay(boolean z6) {
        this.f1147g = z6;
    }

    /* renamed from: b */
    public final void m711b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4589i);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f1148h = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 4) {
                    this.f1150j = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1147g));
                } else if (index == 5) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f1158r));
                } else if (index == 6) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f1159s));
                } else if (index == 7) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f1161u));
                } else if (index == 8) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f1160t));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f1149i = drawable;
            Drawable drawable2 = this.f1148h;
            Drawable[] drawableArr = this.f1156p;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f1149i = drawable3;
                if (drawable3 != null) {
                    Drawable drawableMutate = drawable3.mutate();
                    this.f1149i = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f1149i = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.f1148h.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f1157q = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1150j * 255.0f));
            if (!this.f1147g) {
                this.f1157q.getDrawable(0).setAlpha((int) ((1.0f - this.f1150j) * 255.0f));
            }
            super.setImageDrawable(this.f1157q);
        }
    }

    /* renamed from: d */
    public final void m712d() {
        if (Float.isNaN(this.f1158r) && Float.isNaN(this.f1159s) && Float.isNaN(this.f1160t) && Float.isNaN(this.f1161u)) {
            return;
        }
        float f7 = Float.isNaN(this.f1158r) ? 0.0f : this.f1158r;
        float f8 = Float.isNaN(this.f1159s) ? 0.0f : this.f1159s;
        float f9 = Float.isNaN(this.f1160t) ? 1.0f : this.f1160t;
        float f10 = Float.isNaN(this.f1161u) ? 0.0f : this.f1161u;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f11 = f9 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f11, f11);
        float f12 = intrinsicWidth * f11;
        float f13 = f11 * intrinsicHeight;
        matrix.postTranslate(((((width - f12) * f7) + width) - f12) * 0.5f, ((((height - f13) * f8) + height) - f13) * 0.5f);
        matrix.postRotate(f10, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: e */
    public final void m713e() {
        if (Float.isNaN(this.f1158r) && Float.isNaN(this.f1159s) && Float.isNaN(this.f1160t) && Float.isNaN(this.f1161u)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m712d();
        }
    }

    public float getBrightness() {
        return this.f1146f.f3020d;
    }

    public float getContrast() {
        return this.f1146f.f3022f;
    }

    public float getCrossfade() {
        return this.f1150j;
    }

    public float getImagePanX() {
        return this.f1158r;
    }

    public float getImagePanY() {
        return this.f1159s;
    }

    public float getImageRotate() {
        return this.f1161u;
    }

    public float getImageZoom() {
        return this.f1160t;
    }

    public float getRound() {
        return this.f1152l;
    }

    public float getRoundPercent() {
        return this.f1151k;
    }

    public float getSaturation() {
        return this.f1146f.f3021e;
    }

    public float getWarmth() {
        return this.f1146f.f3023g;
    }

    @Override // android.view.View
    public final void layout(int i7, int i8, int i9, int i10) {
        super.layout(i7, i8, i9, i10);
        m712d();
    }

    public void setAltImageResource(int i7) {
        Drawable drawableMutate = AbstractC0836a.m2463H(getContext(), i7).mutate();
        this.f1148h = drawableMutate;
        Drawable drawable = this.f1149i;
        Drawable[] drawableArr = this.f1156p;
        drawableArr[0] = drawable;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1157q = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1150j);
    }

    public void setBrightness(float f7) {
        C0551c c0551c = this.f1146f;
        c0551c.f3020d = f7;
        c0551c.m1789a(this);
    }

    public void setContrast(float f7) {
        C0551c c0551c = this.f1146f;
        c0551c.f3022f = f7;
        c0551c.m1789a(this);
    }

    public void setCrossfade(float f7) {
        this.f1150j = f7;
        if (this.f1156p != null) {
            if (!this.f1147g) {
                this.f1157q.getDrawable(0).setAlpha((int) ((1.0f - this.f1150j) * 255.0f));
            }
            this.f1157q.getDrawable(1).setAlpha((int) (this.f1150j * 255.0f));
            super.setImageDrawable(this.f1157q);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f1148h == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f1149i = drawableMutate;
        Drawable[] drawableArr = this.f1156p;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1148h;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1157q = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1150j);
    }

    public void setImagePanX(float f7) {
        this.f1158r = f7;
        m713e();
    }

    public void setImagePanY(float f7) {
        this.f1159s = f7;
        m713e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        if (this.f1148h == null) {
            super.setImageResource(i7);
            return;
        }
        Drawable drawableMutate = AbstractC0836a.m2463H(getContext(), i7).mutate();
        this.f1149i = drawableMutate;
        Drawable[] drawableArr = this.f1156p;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1148h;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1157q = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1150j);
    }

    public void setImageRotate(float f7) {
        this.f1161u = f7;
        m713e();
    }

    public void setImageZoom(float f7) {
        this.f1160t = f7;
        m713e();
    }

    public void setRound(float f7) {
        if (Float.isNaN(f7)) {
            this.f1152l = f7;
            float f8 = this.f1151k;
            this.f1151k = -1.0f;
            setRoundPercent(f8);
            return;
        }
        boolean z6 = this.f1152l != f7;
        this.f1152l = f7;
        if (f7 != 0.0f) {
            if (this.f1153m == null) {
                this.f1153m = new Path();
            }
            if (this.f1155o == null) {
                this.f1155o = new RectF();
            }
            if (this.f1154n == null) {
                C0550b c0550b = new C0550b(this, 1);
                this.f1154n = c0550b;
                setOutlineProvider(c0550b);
            }
            setClipToOutline(true);
            this.f1155o.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1153m.reset();
            Path path = this.f1153m;
            RectF rectF = this.f1155o;
            float f9 = this.f1152l;
            path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f7) {
        boolean z6 = this.f1151k != f7;
        this.f1151k = f7;
        if (f7 != 0.0f) {
            if (this.f1153m == null) {
                this.f1153m = new Path();
            }
            if (this.f1155o == null) {
                this.f1155o = new RectF();
            }
            if (this.f1154n == null) {
                C0550b c0550b = new C0550b(this, 0);
                this.f1154n = c0550b;
                setOutlineProvider(c0550b);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1151k) / 2.0f;
            this.f1155o.set(0.0f, 0.0f, width, height);
            this.f1153m.reset();
            this.f1153m.addRoundRect(this.f1155o, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f7) {
        C0551c c0551c = this.f1146f;
        c0551c.f3021e = f7;
        c0551c.m1789a(this);
    }

    public void setWarmth(float f7) {
        C0551c c0551c = this.f1146f;
        c0551c.f3023g = f7;
        c0551c.m1789a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1146f = new C0551c();
        this.f1147g = true;
        this.f1148h = null;
        this.f1149i = null;
        this.f1150j = 0.0f;
        this.f1151k = 0.0f;
        this.f1152l = Float.NaN;
        this.f1156p = new Drawable[2];
        this.f1158r = Float.NaN;
        this.f1159s = Float.NaN;
        this.f1160t = Float.NaN;
        this.f1161u = Float.NaN;
        m711b(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1146f = new C0551c();
        this.f1147g = true;
        this.f1148h = null;
        this.f1149i = null;
        this.f1150j = 0.0f;
        this.f1151k = 0.0f;
        this.f1152l = Float.NaN;
        this.f1156p = new Drawable[2];
        this.f1158r = Float.NaN;
        this.f1159s = Float.NaN;
        this.f1160t = Float.NaN;
        this.f1161u = Float.NaN;
        m711b(attributeSet);
    }
}
