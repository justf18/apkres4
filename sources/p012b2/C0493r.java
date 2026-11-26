package p012b2;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.r */
/* loaded from: classes.dex */
public final class C0493r {

    /* renamed from: a */
    public float[] f2747a;

    /* renamed from: b */
    public final int[] f2748b;

    /* renamed from: c */
    public final float[] f2749c;

    /* renamed from: d */
    public Path f2750d;

    /* renamed from: e */
    public final Paint f2751e;

    /* renamed from: f */
    public final Paint f2752f;

    /* renamed from: g */
    public final Paint f2753g;

    /* renamed from: h */
    public final Paint f2754h;

    /* renamed from: i */
    public final Paint f2755i;

    /* renamed from: j */
    public final float[] f2756j;

    /* renamed from: k */
    public int f2757k;

    /* renamed from: l */
    public final Rect f2758l = new Rect();

    /* renamed from: m */
    public final int f2759m = 1;

    /* renamed from: n */
    public final /* synthetic */ MotionLayout f2760n;

    public C0493r(MotionLayout motionLayout) {
        this.f2760n = motionLayout;
        Paint paint = new Paint();
        this.f2751e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f2752f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f2753g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f2754h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f2756j = new float[8];
        Paint paint5 = new Paint();
        this.f2755i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f2749c = new float[100];
        this.f2748b = new int[50];
    }

    /* renamed from: a */
    public final void m1672a(Canvas canvas, int i7, int i8, C0489n c0489n) {
        Canvas canvas2;
        int width;
        int height;
        boolean z6;
        float f7;
        Paint paint = this.f2753g;
        int[] iArr = this.f2748b;
        boolean z7 = false;
        int i9 = 4;
        if (i7 == 4) {
            int i10 = 0;
            boolean z8 = false;
            boolean z9 = false;
            while (i10 < this.f2757k) {
                int i11 = iArr[i10];
                boolean z10 = z8;
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z9 = true;
                }
                i10++;
                z8 = z10;
                z9 = z9;
            }
            if (z8) {
                float[] fArr = this.f2747a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], paint);
            }
            if (z9) {
                m1673b(canvas);
            }
        }
        if (i7 == 2) {
            float[] fArr2 = this.f2747a;
            float f8 = fArr2[0];
            float f9 = fArr2[1];
            float f10 = fArr2[fArr2.length - 2];
            float f11 = fArr2[fArr2.length - 1];
            canvas2 = canvas;
            canvas2.drawLine(f8, f9, f10, f11, paint);
        } else {
            canvas2 = canvas;
        }
        if (i7 == 3) {
            m1673b(canvas);
        }
        canvas2.drawLines(this.f2747a, this.f2751e);
        View view = c0489n.f2716b;
        if (view != null) {
            width = view.getWidth();
            height = c0489n.f2716b.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i12 = 1;
        while (i12 < i8 - 1) {
            if (i7 == i9 && iArr[i12 - 1] == 0) {
                z6 = z7;
            } else {
                int i13 = i12 * 2;
                float[] fArr3 = this.f2749c;
                float f12 = fArr3[i13];
                float f13 = fArr3[i13 + 1];
                this.f2750d.reset();
                z6 = z7;
                this.f2750d.moveTo(f12, f13 + 10.0f);
                this.f2750d.lineTo(f12 + 10.0f, f13);
                this.f2750d.lineTo(f12, f13 - 10.0f);
                this.f2750d.lineTo(f12 - 10.0f, f13);
                this.f2750d.close();
                int i14 = i12 - 1;
                Paint paint2 = this.f2755i;
                if (i7 == i9) {
                    int i15 = iArr[i14];
                    if (i15 == 1) {
                        m1675d(canvas2, f12 - 0.0f, f13 - 0.0f);
                    } else if (i15 == 0) {
                        m1674c(canvas2, f12 - 0.0f, f13 - 0.0f);
                    } else {
                        if (i15 == 2) {
                            f7 = f13;
                            m1676e(canvas2, f12 - 0.0f, f7 - 0.0f, width, height);
                        }
                        canvas2.drawPath(this.f2750d, paint2);
                    }
                    f7 = f13;
                    canvas2.drawPath(this.f2750d, paint2);
                } else {
                    f7 = f13;
                }
                if (i7 == 2) {
                    m1675d(canvas2, f12 - 0.0f, f7 - 0.0f);
                }
                if (i7 == 3) {
                    m1674c(canvas2, f12 - 0.0f, f7 - 0.0f);
                }
                if (i7 == 6) {
                    m1676e(canvas2, f12 - 0.0f, f7 - 0.0f, width, height);
                }
                canvas2.drawPath(this.f2750d, paint2);
            }
            i12++;
            z7 = z6;
            i9 = 4;
        }
        boolean z11 = z7;
        float[] fArr4 = this.f2747a;
        if (fArr4.length > 1) {
            float f14 = fArr4[z11 ? 1 : 0];
            float f15 = fArr4[1];
            Paint paint3 = this.f2752f;
            canvas2.drawCircle(f14, f15, 8.0f, paint3);
            float[] fArr5 = this.f2747a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint3);
        }
    }

    /* renamed from: b */
    public final void m1673b(Canvas canvas) {
        float[] fArr = this.f2747a;
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[fArr.length - 2];
        float f10 = fArr[fArr.length - 1];
        float fMin = Math.min(f7, f9);
        float fMax = Math.max(f8, f10);
        float fMax2 = Math.max(f7, f9);
        float fMax3 = Math.max(f8, f10);
        Paint paint = this.f2753g;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f7, f9), Math.min(f8, f10), Math.min(f7, f9), Math.max(f8, f10), paint);
    }

    /* renamed from: c */
    public final void m1674c(Canvas canvas, float f7, float f8) {
        float[] fArr = this.f2747a;
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[fArr.length - 2];
        float f12 = fArr[fArr.length - 1];
        float fMin = Math.min(f9, f11);
        float fMax = Math.max(f10, f12);
        float fMin2 = f7 - Math.min(f9, f11);
        float fMax2 = Math.max(f10, f12) - f8;
        String str = HttpUrl.FRAGMENT_ENCODE_SET + (((int) (((fMin2 * 100.0f) / Math.abs(f11 - f9)) + 0.5d)) / 100.0f);
        int length = str.length();
        Paint paint = this.f2754h;
        Rect rect = this.f2758l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f8 - 20.0f, paint);
        float fMin3 = Math.min(f9, f11);
        Paint paint2 = this.f2753g;
        canvas.drawLine(f7, f8, fMin3, f8, paint2);
        String str2 = HttpUrl.FRAGMENT_ENCODE_SET + (((int) (((fMax2 * 100.0f) / Math.abs(f12 - f10)) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(str2, f7 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f7, f8, f7, Math.max(f10, f12), paint2);
    }

    /* renamed from: d */
    public final void m1675d(Canvas canvas, float f7, float f8) {
        float[] fArr = this.f2747a;
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[fArr.length - 2];
        float f12 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f9 - f11, f10 - f12);
        float f13 = f11 - f9;
        float f14 = f12 - f10;
        float f15 = (((f8 - f10) * f14) + ((f7 - f9) * f13)) / (fHypot * fHypot);
        float f16 = (f13 * f15) + f9;
        float f17 = (f15 * f14) + f10;
        Path path = new Path();
        path.moveTo(f7, f8);
        path.lineTo(f16, f17);
        float fHypot2 = (float) Math.hypot(f16 - f7, f17 - f8);
        String str = HttpUrl.FRAGMENT_ENCODE_SET + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        int length = str.length();
        Paint paint = this.f2754h;
        paint.getTextBounds(str, 0, length, this.f2758l);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (r6.width() / 2), -20.0f, paint);
        canvas.drawLine(f7, f8, f16, f17, this.f2753g);
    }

    /* renamed from: e */
    public final void m1676e(Canvas canvas, float f7, float f8, int i7, int i8) {
        StringBuilder sb = new StringBuilder(HttpUrl.FRAGMENT_ENCODE_SET);
        MotionLayout motionLayout = this.f2760n;
        sb.append(((int) ((((f7 - (i7 / 2)) * 100.0f) / (motionLayout.getWidth() - i7)) + 0.5d)) / 100.0f);
        String string = sb.toString();
        int length = string.length();
        Paint paint = this.f2754h;
        Rect rect = this.f2758l;
        paint.getTextBounds(string, 0, length, rect);
        canvas.drawText(string, ((f7 / 2.0f) - (rect.width() / 2)) + 0.0f, f8 - 20.0f, paint);
        float fMin = Math.min(0.0f, 1.0f);
        Paint paint2 = this.f2753g;
        canvas.drawLine(f7, f8, fMin, f8, paint2);
        String str = HttpUrl.FRAGMENT_ENCODE_SET + (((int) ((((f8 - (i8 / 2)) * 100.0f) / (motionLayout.getHeight() - i8)) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, f7 + 5.0f, 0.0f - ((f8 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f7, f8, f7, Math.max(0.0f, 1.0f), paint2);
    }
}
