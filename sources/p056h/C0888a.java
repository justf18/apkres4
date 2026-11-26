package p056h;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.activity.AbstractC0068h;
import com.sekolah.cbt.R;
import p032e.AbstractC0735a;
import p098m2.AbstractC1429c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h.a */
/* loaded from: classes.dex */
public final class C0888a extends Drawable {

    /* renamed from: l */
    public static final float f5316l = (float) Math.toRadians(45.0d);

    /* renamed from: a */
    public final Paint f5317a;

    /* renamed from: b */
    public final float f5318b;

    /* renamed from: c */
    public final float f5319c;

    /* renamed from: d */
    public final float f5320d;

    /* renamed from: e */
    public final float f5321e;

    /* renamed from: f */
    public final boolean f5322f;

    /* renamed from: g */
    public final Path f5323g;

    /* renamed from: h */
    public final int f5324h;

    /* renamed from: i */
    public float f5325i;

    /* renamed from: j */
    public final float f5326j;

    /* renamed from: k */
    public final int f5327k;

    public C0888a(Context context) {
        Paint paint = new Paint();
        this.f5317a = paint;
        this.f5323g = new Path();
        this.f5327k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC0735a.f4725o, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f5326j = (float) (Math.cos(f5316l) * (dimension / 2.0f));
            invalidateSelf();
        }
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f5322f != z6) {
            this.f5322f = z6;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f5321e) {
            this.f5321e = fRound;
            invalidateSelf();
        }
        this.f5324h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f5319c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f5318b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f5320d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public static float m2565a(float f7, float f8, float f9) {
        return AbstractC0068h.m144d(f8, f7, f9, f7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        boolean z6 = false;
        int i7 = this.f5327k;
        if (i7 != 0 && (i7 == 1 || (i7 == 3 ? AbstractC1429c.m3426a(this) == 0 : AbstractC1429c.m3426a(this) == 1))) {
            z6 = true;
        }
        float f7 = this.f5318b;
        float fSqrt = (float) Math.sqrt(f7 * f7 * 2.0f);
        float f8 = this.f5325i;
        float f9 = this.f5319c;
        float fM2565a = m2565a(f9, fSqrt, f8);
        float fM2565a2 = m2565a(f9, this.f5320d, this.f5325i);
        float fRound = Math.round(m2565a(0.0f, this.f5326j, this.f5325i));
        float fM2565a3 = m2565a(0.0f, f5316l, this.f5325i);
        float fM2565a4 = m2565a(z6 ? 0.0f : -180.0f, z6 ? 180.0f : 0.0f, this.f5325i);
        double d7 = fM2565a;
        double d8 = fM2565a3;
        float fRound2 = Math.round(Math.cos(d8) * d7);
        float fRound3 = Math.round(Math.sin(d8) * d7);
        Path path = this.f5323g;
        path.rewind();
        float f10 = this.f5321e;
        Paint paint = this.f5317a;
        float fM2565a5 = m2565a(f10 + paint.getStrokeWidth(), -this.f5326j, this.f5325i);
        float f11 = (-fM2565a2) / 2.0f;
        path.moveTo(f11 + fRound, 0.0f);
        path.rLineTo(fM2565a2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f11, fM2565a5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f11, -fM2565a5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + this.f5321e + ((((int) (fHeight - (r7 * 2.0f))) / 4) * 2));
        if (this.f5322f) {
            canvas.rotate(fM2565a4 * (z6 ? -1 : 1));
        } else if (z6) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f5324h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f5324h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        Paint paint = this.f5317a;
        if (i7 != paint.getAlpha()) {
            paint.setAlpha(i7);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f5317a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
