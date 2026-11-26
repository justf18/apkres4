package p137r3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import okhttp3.internal.p118ws.WebSocketProtocol;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p048g.AbstractC0836a;
import p083k2.AbstractC1181b;
import p083k2.AbstractC1182c;
import p098m2.AbstractC1427a;
import p098m2.AbstractC1428b;
import p098m2.AbstractC1429c;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.o */
/* loaded from: classes.dex */
public final class C1759o extends AbstractC1750f {

    /* renamed from: l */
    public static final PorterDuff.Mode f7525l = PorterDuff.Mode.SRC_IN;

    /* renamed from: d */
    public C1757m f7526d;

    /* renamed from: e */
    public PorterDuffColorFilter f7527e;

    /* renamed from: f */
    public ColorFilter f7528f;

    /* renamed from: g */
    public boolean f7529g;

    /* renamed from: h */
    public boolean f7530h;

    /* renamed from: i */
    public final float[] f7531i;

    /* renamed from: j */
    public final Matrix f7532j;

    /* renamed from: k */
    public final Rect f7533k;

    public C1759o() {
        this.f7530h = true;
        this.f7531i = new float[9];
        this.f7532j = new Matrix();
        this.f7533k = new Rect();
        C1757m c1757m = new C1757m();
        c1757m.f7514c = null;
        c1757m.f7515d = f7525l;
        c1757m.f7513b = new C1756l();
        this.f7526d = c1757m;
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m4050a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f7470c;
        if (drawable == null) {
            return false;
        }
        AbstractC1428b.m3418b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f7533k;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f7528f;
        if (colorFilter == null) {
            colorFilter = this.f7527e;
        }
        Matrix matrix = this.f7532j;
        canvas.getMatrix(matrix);
        float[] fArr = this.f7531i;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && AbstractC1429c.m3426a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C1757m c1757m = this.f7526d;
        Bitmap bitmap = c1757m.f7517f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c1757m.f7517f.getHeight()) {
            c1757m.f7517f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c1757m.f7522k = true;
        }
        if (this.f7530h) {
            C1757m c1757m2 = this.f7526d;
            if (c1757m2.f7522k || c1757m2.f7518g != c1757m2.f7514c || c1757m2.f7519h != c1757m2.f7515d || c1757m2.f7521j != c1757m2.f7516e || c1757m2.f7520i != c1757m2.f7513b.getRootAlpha()) {
                C1757m c1757m3 = this.f7526d;
                c1757m3.f7517f.eraseColor(0);
                Canvas canvas2 = new Canvas(c1757m3.f7517f);
                C1756l c1756l = c1757m3.f7513b;
                c1756l.m4049a(c1756l.f7503g, C1756l.f7496p, canvas2, iMin, iMin2);
                C1757m c1757m4 = this.f7526d;
                c1757m4.f7518g = c1757m4.f7514c;
                c1757m4.f7519h = c1757m4.f7515d;
                c1757m4.f7520i = c1757m4.f7513b.getRootAlpha();
                c1757m4.f7521j = c1757m4.f7516e;
                c1757m4.f7522k = false;
            }
        } else {
            C1757m c1757m5 = this.f7526d;
            c1757m5.f7517f.eraseColor(0);
            Canvas canvas3 = new Canvas(c1757m5.f7517f);
            C1756l c1756l2 = c1757m5.f7513b;
            c1756l2.m4049a(c1756l2.f7503g, C1756l.f7496p, canvas3, iMin, iMin2);
        }
        C1757m c1757m6 = this.f7526d;
        if (c1757m6.f7513b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c1757m6.f7523l == null) {
                Paint paint2 = new Paint();
                c1757m6.f7523l = paint2;
                paint2.setFilterBitmap(true);
            }
            c1757m6.f7523l.setAlpha(c1757m6.f7513b.getRootAlpha());
            c1757m6.f7523l.setColorFilter(colorFilter);
            paint = c1757m6.f7523l;
        }
        canvas.drawBitmap(c1757m6.f7517f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1427a.m3412a(drawable) : this.f7526d.f7513b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f7526d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1428b.m3419c(drawable) : this.f7528f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7470c != null) {
            return new C1758n(this.f7470c.getConstantState());
        }
        this.f7526d.f7512a = getChangingConfigurations();
        return this.f7526d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f7526d.f7513b.f7505i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f7526d.f7513b.f7504h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f7470c;
        return drawable != null ? AbstractC1427a.m3415d(drawable) : this.f7526d.f7516e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C1757m c1757m = this.f7526d;
        if (c1757m == null) {
            return false;
        }
        C1756l c1756l = c1757m.f7513b;
        if (c1756l.f7510n == null) {
            c1756l.f7510n = Boolean.valueOf(c1756l.f7503g.mo4046a());
        }
        if (c1756l.f7510n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f7526d.f7514c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f7529g && super.mutate() == this) {
            C1757m c1757m = this.f7526d;
            C1757m c1757m2 = new C1757m();
            c1757m2.f7514c = null;
            c1757m2.f7515d = f7525l;
            if (c1757m != null) {
                c1757m2.f7512a = c1757m.f7512a;
                C1756l c1756l = new C1756l(c1757m.f7513b);
                c1757m2.f7513b = c1756l;
                if (c1757m.f7513b.f7501e != null) {
                    c1756l.f7501e = new Paint(c1757m.f7513b.f7501e);
                }
                if (c1757m.f7513b.f7500d != null) {
                    c1757m2.f7513b.f7500d = new Paint(c1757m.f7513b.f7500d);
                }
                c1757m2.f7514c = c1757m.f7514c;
                c1757m2.f7515d = c1757m.f7515d;
                c1757m2.f7516e = c1757m.f7516e;
            }
            this.f7526d = c1757m2;
            this.f7529g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z6;
        PorterDuff.Mode mode;
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C1757m c1757m = this.f7526d;
        ColorStateList colorStateList = c1757m.f7514c;
        if (colorStateList == null || (mode = c1757m.f7515d) == null) {
            z6 = false;
        } else {
            this.f7527e = m4050a(colorStateList, mode);
            invalidateSelf();
            z6 = true;
        }
        C1756l c1756l = c1757m.f7513b;
        if (c1756l.f7510n == null) {
            c1756l.f7510n = Boolean.valueOf(c1756l.f7503g.mo4046a());
        }
        if (c1756l.f7510n.booleanValue()) {
            boolean zMo4047b = c1757m.f7513b.f7503g.mo4047b(iArr);
            c1757m.f7522k |= zMo4047b;
            if (zMo4047b) {
                invalidateSelf();
                return true;
            }
        }
        return z6;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j7);
        } else {
            super.scheduleSelf(runnable, j7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setAlpha(i7);
        } else if (this.f7526d.f7513b.getRootAlpha() != i7) {
            this.f7526d.f7513b.setRootAlpha(i7);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z6) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1427a.m3416e(drawable, z6);
        } else {
            this.f7526d.f7516e = z6;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7528f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC0836a.m2481b0(drawable, i7);
        } else {
            setTintList(ColorStateList.valueOf(i7));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3424h(drawable, colorStateList);
            return;
        }
        C1757m c1757m = this.f7526d;
        if (c1757m.f7514c != colorStateList) {
            c1757m.f7514c = colorStateList;
            this.f7527e = m4050a(colorStateList, c1757m.f7515d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3425i(drawable, mode);
            return;
        }
        C1757m c1757m = this.f7526d;
        if (c1757m.f7515d != mode) {
            c1757m.f7515d = mode;
            this.f7527e = m4050a(c1757m.f7514c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z6, boolean z7) {
        Drawable drawable = this.f7470c;
        return drawable != null ? drawable.setVisible(z6, z7) : super.setVisible(z6, z7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i7;
        char c7;
        int i8;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f7470c;
        if (drawable != null) {
            AbstractC1428b.m3420d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1757m c1757m = this.f7526d;
        c1757m.f7513b = new C1756l();
        TypedArray typedArrayM3072f = AbstractC1181b.m3072f(resources, theme, attributeSet, AbstractC1745a.f7453a);
        C1757m c1757m2 = this.f7526d;
        C1756l c1756l = c1757m2.f7513b;
        int i9 = !AbstractC1181b.m3069c(xmlPullParser, "tintMode") ? -1 : typedArrayM3072f.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i9 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i9 != 5) {
            if (i9 != 9) {
                switch (i9) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c1757m2.f7515d = mode;
        ColorStateList colorStateListM3080a = null;
        int i10 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayM3072f.getValue(1, typedValue);
            int i11 = typedValue.type;
            if (i11 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i11 >= 28 && i11 <= 31) {
                colorStateListM3080a = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayM3072f.getResources();
                int resourceId = typedArrayM3072f.getResourceId(1, 0);
                ThreadLocal threadLocal = AbstractC1182c.f6110a;
                try {
                    colorStateListM3080a = AbstractC1182c.m3080a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            }
        }
        ColorStateList colorStateList = colorStateListM3080a;
        if (colorStateList != null) {
            c1757m2.f7514c = colorStateList;
        }
        boolean z6 = c1757m2.f7516e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z6 = typedArrayM3072f.getBoolean(5, z6);
        }
        c1757m2.f7516e = z6;
        float f7 = c1756l.f7506j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f7 = typedArrayM3072f.getFloat(7, f7);
        }
        c1756l.f7506j = f7;
        float f8 = c1756l.f7507k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f8 = typedArrayM3072f.getFloat(8, f8);
        }
        c1756l.f7507k = f8;
        if (c1756l.f7506j <= 0.0f) {
            throw new XmlPullParserException(typedArrayM3072f.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f8 > 0.0f) {
            c1756l.f7504h = typedArrayM3072f.getDimension(3, c1756l.f7504h);
            float dimension = typedArrayM3072f.getDimension(2, c1756l.f7505i);
            c1756l.f7505i = dimension;
            if (c1756l.f7504h <= 0.0f) {
                throw new XmlPullParserException(typedArrayM3072f.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c1756l.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayM3072f.getFloat(4, alpha);
                }
                c1756l.setAlpha(alpha);
                String string = typedArrayM3072f.getString(0);
                if (string != null) {
                    c1756l.f7509m = string;
                    c1756l.f7511o.put(string, c1756l);
                }
                typedArrayM3072f.recycle();
                c1757m.f7512a = getChangingConfigurations();
                c1757m.f7522k = true;
                C1757m c1757m3 = this.f7526d;
                C1756l c1756l2 = c1757m3.f7513b;
                ArrayDeque arrayDeque = new ArrayDeque();
                C1753i c1753i = c1756l2.f7503g;
                C1659f c1659f = c1756l2.f7511o;
                arrayDeque.push(c1753i);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z7 = true;
                while (eventType != i10 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        C1753i c1753i2 = (C1753i) arrayDeque.peek();
                        i7 = depth;
                        if ("path".equals(name)) {
                            C1752h c1752h = new C1752h();
                            c1752h.f7472e = 0.0f;
                            c1752h.f7474g = 1.0f;
                            c1752h.f7475h = 1.0f;
                            c1752h.f7476i = 0.0f;
                            c1752h.f7477j = 1.0f;
                            c1752h.f7478k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            c1752h.f7479l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            c1752h.f7480m = join2;
                            c1752h.f7481n = 4.0f;
                            TypedArray typedArrayM3072f2 = AbstractC1181b.m3072f(resources, theme, attributeSet, AbstractC1745a.f7455c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayM3072f2.getString(0);
                                if (string2 != null) {
                                    c1752h.f7494b = string2;
                                }
                                String string3 = typedArrayM3072f2.getString(2);
                                if (string3 != null) {
                                    c1752h.f7493a = AbstractC0836a.m2507y(string3);
                                }
                                c1752h.f7473f = AbstractC1181b.m3068b(typedArrayM3072f2, xmlPullParser, theme, "fillColor", 1);
                                float f9 = c1752h.f7475h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f9 = typedArrayM3072f2.getFloat(12, f9);
                                }
                                c1752h.f7475h = f9;
                                int i12 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM3072f2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = c1752h.f7479l;
                                if (i12 == 0) {
                                    cap = cap2;
                                } else if (i12 != 1) {
                                    cap = i12 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                c1752h.f7479l = cap;
                                int i13 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM3072f2.getInt(9, -1) : -1;
                                Paint.Join join3 = c1752h.f7480m;
                                if (i13 == 0) {
                                    join = join2;
                                } else if (i13 != 1) {
                                    join = i13 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                c1752h.f7480m = join;
                                float f10 = c1752h.f7481n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f10 = typedArrayM3072f2.getFloat(10, f10);
                                }
                                c1752h.f7481n = f10;
                                c1752h.f7471d = AbstractC1181b.m3068b(typedArrayM3072f2, xmlPullParser, theme, "strokeColor", 3);
                                float f11 = c1752h.f7474g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f11 = typedArrayM3072f2.getFloat(11, f11);
                                }
                                c1752h.f7474g = f11;
                                float f12 = c1752h.f7472e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f12 = typedArrayM3072f2.getFloat(4, f12);
                                }
                                c1752h.f7472e = f12;
                                float f13 = c1752h.f7477j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f13 = typedArrayM3072f2.getFloat(6, f13);
                                }
                                c1752h.f7477j = f13;
                                float f14 = c1752h.f7478k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f14 = typedArrayM3072f2.getFloat(7, f14);
                                }
                                c1752h.f7478k = f14;
                                float f15 = c1752h.f7476i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f15 = typedArrayM3072f2.getFloat(5, f15);
                                }
                                c1752h.f7476i = f15;
                                int i14 = c1752h.f7495c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i14 = typedArrayM3072f2.getInt(13, i14);
                                }
                                c1752h.f7495c = i14;
                            }
                            typedArrayM3072f2.recycle();
                            c1753i2.f7483b.add(c1752h);
                            if (c1752h.getPathName() != null) {
                                c1659f.put(c1752h.getPathName(), c1752h);
                            }
                            c1757m3.f7512a = c1757m3.f7512a;
                            z7 = false;
                            c7 = '\b';
                        } else {
                            c7 = '\b';
                            if ("clip-path".equals(name)) {
                                C1751g c1751g = new C1751g();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayM3072f3 = AbstractC1181b.m3072f(resources, theme, attributeSet, AbstractC1745a.f7456d);
                                    String string4 = typedArrayM3072f3.getString(0);
                                    if (string4 != null) {
                                        c1751g.f7494b = string4;
                                    }
                                    String string5 = typedArrayM3072f3.getString(1);
                                    if (string5 != null) {
                                        c1751g.f7493a = AbstractC0836a.m2507y(string5);
                                    }
                                    c1751g.f7495c = !AbstractC1181b.m3069c(xmlPullParser, "fillType") ? 0 : typedArrayM3072f3.getInt(2, 0);
                                    typedArrayM3072f3.recycle();
                                }
                                c1753i2.f7483b.add(c1751g);
                                if (c1751g.getPathName() != null) {
                                    c1659f.put(c1751g.getPathName(), c1751g);
                                }
                                c1757m3.f7512a = c1757m3.f7512a;
                            } else if ("group".equals(name)) {
                                C1753i c1753i3 = new C1753i();
                                TypedArray typedArrayM3072f4 = AbstractC1181b.m3072f(resources, theme, attributeSet, AbstractC1745a.f7454b);
                                float f16 = c1753i3.f7484c;
                                if (AbstractC1181b.m3069c(xmlPullParser, "rotation")) {
                                    f16 = typedArrayM3072f4.getFloat(5, f16);
                                }
                                c1753i3.f7484c = f16;
                                c1753i3.f7485d = typedArrayM3072f4.getFloat(1, c1753i3.f7485d);
                                c1753i3.f7486e = typedArrayM3072f4.getFloat(2, c1753i3.f7486e);
                                float f17 = c1753i3.f7487f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f17 = typedArrayM3072f4.getFloat(3, f17);
                                }
                                c1753i3.f7487f = f17;
                                float f18 = c1753i3.f7488g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f18 = typedArrayM3072f4.getFloat(4, f18);
                                }
                                c1753i3.f7488g = f18;
                                float f19 = c1753i3.f7489h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f19 = typedArrayM3072f4.getFloat(6, f19);
                                }
                                c1753i3.f7489h = f19;
                                float f20 = c1753i3.f7490i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f20 = typedArrayM3072f4.getFloat(7, f20);
                                }
                                c1753i3.f7490i = f20;
                                String string6 = typedArrayM3072f4.getString(0);
                                if (string6 != null) {
                                    c1753i3.f7492k = string6;
                                }
                                c1753i3.m4048c();
                                typedArrayM3072f4.recycle();
                                c1753i2.f7483b.add(c1753i3);
                                arrayDeque.push(c1753i3);
                                if (c1753i3.getGroupName() != null) {
                                    c1659f.put(c1753i3.getGroupName(), c1753i3);
                                }
                                c1757m3.f7512a = c1757m3.f7512a;
                            }
                        }
                        i8 = 1;
                    } else {
                        i7 = depth;
                        c7 = '\b';
                        i8 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i10 = i8;
                    depth = i7;
                }
                if (!z7) {
                    this.f7527e = m4050a(c1757m.f7514c, c1757m.f7515d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayM3072f.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayM3072f.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C1759o(C1757m c1757m) {
        this.f7530h = true;
        this.f7531i = new float[9];
        this.f7532j = new Matrix();
        this.f7533k = new Rect();
        this.f7526d = c1757m;
        this.f7527e = m4050a(c1757m.f7514c, c1757m.f7515d);
    }
}
