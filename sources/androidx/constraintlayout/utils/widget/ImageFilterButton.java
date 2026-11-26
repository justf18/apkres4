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
import androidx.appcompat.widget.AppCompatImageButton;
import p018c2.C0549a;
import p018c2.C0551c;
import p027d2.AbstractC0714r;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: f */
    public final C0551c f1130f;

    /* renamed from: g */
    public float f1131g;

    /* renamed from: h */
    public float f1132h;

    /* renamed from: i */
    public float f1133i;

    /* renamed from: j */
    public Path f1134j;

    /* renamed from: k */
    public ViewOutlineProvider f1135k;

    /* renamed from: l */
    public RectF f1136l;

    /* renamed from: m */
    public final Drawable[] f1137m;

    /* renamed from: n */
    public LayerDrawable f1138n;

    /* renamed from: o */
    public boolean f1139o;

    /* renamed from: p */
    public Drawable f1140p;

    /* renamed from: q */
    public Drawable f1141q;

    /* renamed from: r */
    public float f1142r;

    /* renamed from: s */
    public float f1143s;

    /* renamed from: t */
    public float f1144t;

    /* renamed from: u */
    public float f1145u;

    public ImageFilterButton(Context context) {
        super(context);
        this.f1130f = new C0551c();
        this.f1131g = 0.0f;
        this.f1132h = 0.0f;
        this.f1133i = Float.NaN;
        this.f1137m = new Drawable[2];
        this.f1139o = true;
        this.f1140p = null;
        this.f1141q = null;
        this.f1142r = Float.NaN;
        this.f1143s = Float.NaN;
        this.f1144t = Float.NaN;
        this.f1145u = Float.NaN;
        m708a(null);
    }

    private void setOverlay(boolean z6) {
        this.f1139o = z6;
    }

    /* renamed from: a */
    public final void m708a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4589i);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f1140p = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 4) {
                    this.f1131g = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1139o));
                } else if (index == 5) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f1142r));
                } else if (index == 6) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f1143s));
                } else if (index == 7) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f1145u));
                } else if (index == 8) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f1144t));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f1141q = drawable;
            Drawable drawable2 = this.f1140p;
            Drawable[] drawableArr = this.f1137m;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f1141q = drawable3;
                if (drawable3 != null) {
                    Drawable drawableMutate = drawable3.mutate();
                    this.f1141q = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f1141q = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.f1140p.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f1138n = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1131g * 255.0f));
            if (!this.f1139o) {
                this.f1138n.getDrawable(0).setAlpha((int) ((1.0f - this.f1131g) * 255.0f));
            }
            super.setImageDrawable(this.f1138n);
        }
    }

    /* renamed from: b */
    public final void m709b() {
        if (Float.isNaN(this.f1142r) && Float.isNaN(this.f1143s) && Float.isNaN(this.f1144t) && Float.isNaN(this.f1145u)) {
            return;
        }
        float f7 = Float.isNaN(this.f1142r) ? 0.0f : this.f1142r;
        float f8 = Float.isNaN(this.f1143s) ? 0.0f : this.f1143s;
        float f9 = Float.isNaN(this.f1144t) ? 1.0f : this.f1144t;
        float f10 = Float.isNaN(this.f1145u) ? 0.0f : this.f1145u;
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

    /* renamed from: c */
    public final void m710c() {
        if (Float.isNaN(this.f1142r) && Float.isNaN(this.f1143s) && Float.isNaN(this.f1144t) && Float.isNaN(this.f1145u)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m709b();
        }
    }

    public float getContrast() {
        return this.f1130f.f3022f;
    }

    public float getCrossfade() {
        return this.f1131g;
    }

    public float getImagePanX() {
        return this.f1142r;
    }

    public float getImagePanY() {
        return this.f1143s;
    }

    public float getImageRotate() {
        return this.f1145u;
    }

    public float getImageZoom() {
        return this.f1144t;
    }

    public float getRound() {
        return this.f1133i;
    }

    public float getRoundPercent() {
        return this.f1132h;
    }

    public float getSaturation() {
        return this.f1130f.f3021e;
    }

    public float getWarmth() {
        return this.f1130f.f3023g;
    }

    @Override // android.view.View
    public final void layout(int i7, int i8, int i9, int i10) {
        super.layout(i7, i8, i9, i10);
        m709b();
    }

    public void setAltImageResource(int i7) {
        Drawable drawableMutate = AbstractC0836a.m2463H(getContext(), i7).mutate();
        this.f1140p = drawableMutate;
        Drawable drawable = this.f1141q;
        Drawable[] drawableArr = this.f1137m;
        drawableArr[0] = drawable;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1138n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1131g);
    }

    public void setBrightness(float f7) {
        C0551c c0551c = this.f1130f;
        c0551c.f3020d = f7;
        c0551c.m1789a(this);
    }

    public void setContrast(float f7) {
        C0551c c0551c = this.f1130f;
        c0551c.f3022f = f7;
        c0551c.m1789a(this);
    }

    public void setCrossfade(float f7) {
        this.f1131g = f7;
        if (this.f1137m != null) {
            if (!this.f1139o) {
                this.f1138n.getDrawable(0).setAlpha((int) ((1.0f - this.f1131g) * 255.0f));
            }
            this.f1138n.getDrawable(1).setAlpha((int) (this.f1131g * 255.0f));
            super.setImageDrawable(this.f1138n);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f1140p == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f1141q = drawableMutate;
        Drawable[] drawableArr = this.f1137m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1140p;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1138n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1131g);
    }

    public void setImagePanX(float f7) {
        this.f1142r = f7;
        m710c();
    }

    public void setImagePanY(float f7) {
        this.f1143s = f7;
        m710c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i7) {
        if (this.f1140p == null) {
            super.setImageResource(i7);
            return;
        }
        Drawable drawableMutate = AbstractC0836a.m2463H(getContext(), i7).mutate();
        this.f1141q = drawableMutate;
        Drawable[] drawableArr = this.f1137m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1140p;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1138n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1131g);
    }

    public void setImageRotate(float f7) {
        this.f1145u = f7;
        m710c();
    }

    public void setImageZoom(float f7) {
        this.f1144t = f7;
        m710c();
    }

    public void setRound(float f7) {
        if (Float.isNaN(f7)) {
            this.f1133i = f7;
            float f8 = this.f1132h;
            this.f1132h = -1.0f;
            setRoundPercent(f8);
            return;
        }
        boolean z6 = this.f1133i != f7;
        this.f1133i = f7;
        if (f7 != 0.0f) {
            if (this.f1134j == null) {
                this.f1134j = new Path();
            }
            if (this.f1136l == null) {
                this.f1136l = new RectF();
            }
            if (this.f1135k == null) {
                C0549a c0549a = new C0549a(this, 1);
                this.f1135k = c0549a;
                setOutlineProvider(c0549a);
            }
            setClipToOutline(true);
            this.f1136l.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1134j.reset();
            Path path = this.f1134j;
            RectF rectF = this.f1136l;
            float f9 = this.f1133i;
            path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f7) {
        boolean z6 = this.f1132h != f7;
        this.f1132h = f7;
        if (f7 != 0.0f) {
            if (this.f1134j == null) {
                this.f1134j = new Path();
            }
            if (this.f1136l == null) {
                this.f1136l = new RectF();
            }
            if (this.f1135k == null) {
                C0549a c0549a = new C0549a(this, 0);
                this.f1135k = c0549a;
                setOutlineProvider(c0549a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1132h) / 2.0f;
            this.f1136l.set(0.0f, 0.0f, width, height);
            this.f1134j.reset();
            this.f1134j.addRoundRect(this.f1136l, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z6) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f7) {
        C0551c c0551c = this.f1130f;
        c0551c.f3021e = f7;
        c0551c.m1789a(this);
    }

    public void setWarmth(float f7) {
        C0551c c0551c = this.f1130f;
        c0551c.f3023g = f7;
        c0551c.m1789a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1130f = new C0551c();
        this.f1131g = 0.0f;
        this.f1132h = 0.0f;
        this.f1133i = Float.NaN;
        this.f1137m = new Drawable[2];
        this.f1139o = true;
        this.f1140p = null;
        this.f1141q = null;
        this.f1142r = Float.NaN;
        this.f1143s = Float.NaN;
        this.f1144t = Float.NaN;
        this.f1145u = Float.NaN;
        m708a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1130f = new C0551c();
        this.f1131g = 0.0f;
        this.f1132h = 0.0f;
        this.f1133i = Float.NaN;
        this.f1137m = new Drawable[2];
        this.f1139o = true;
        this.f1140p = null;
        this.f1141q = null;
        this.f1142r = Float.NaN;
        this.f1143s = Float.NaN;
        this.f1144t = Float.NaN;
        this.f1145u = Float.NaN;
        m708a(attributeSet);
    }
}
