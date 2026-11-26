package p078j5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import p015b5.C0526g;
import p015b5.C0529j;
import p015b5.C0530k;
import p015b5.C0533n;
import p138r4.C1763b0;
import p138r4.InterfaceC1761a0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j5.b */
/* loaded from: classes.dex */
public final class C1134b extends C0529j implements InterfaceC1761a0 {

    /* renamed from: A */
    public CharSequence f5888A;

    /* renamed from: B */
    public final Context f5889B;

    /* renamed from: C */
    public final Paint.FontMetrics f5890C;

    /* renamed from: D */
    public final C1763b0 f5891D;

    /* renamed from: E */
    public final ViewOnLayoutChangeListenerC1133a f5892E;

    /* renamed from: F */
    public final Rect f5893F;

    /* renamed from: G */
    public int f5894G;

    /* renamed from: H */
    public int f5895H;

    /* renamed from: I */
    public int f5896I;

    /* renamed from: J */
    public int f5897J;

    /* renamed from: K */
    public int f5898K;

    /* renamed from: L */
    public int f5899L;

    /* renamed from: M */
    public float f5900M;

    /* renamed from: N */
    public float f5901N;

    /* renamed from: O */
    public float f5902O;

    /* renamed from: P */
    public float f5903P;

    public C1134b(Context context, int i7) {
        super(context, null, 0, i7);
        this.f5890C = new Paint.FontMetrics();
        C1763b0 c1763b0 = new C1763b0(this);
        this.f5891D = c1763b0;
        this.f5892E = new ViewOnLayoutChangeListenerC1133a(0, this);
        this.f5893F = new Rect();
        this.f5900M = 1.0f;
        this.f5901N = 1.0f;
        this.f5902O = 0.5f;
        this.f5903P = 1.0f;
        this.f5889B = context;
        float f7 = context.getResources().getDisplayMetrics().density;
        TextPaint textPaint = c1763b0.f7540a;
        textPaint.density = f7;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fM2982w = m2982w();
        float f7 = (float) (-((Math.sqrt(2.0d) * this.f5898K) - this.f5898K));
        canvas.scale(this.f5900M, this.f5901N, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.f5902O) + getBounds().top);
        canvas.translate(fM2982w, f7);
        super.draw(canvas);
        if (this.f5888A == null) {
            canvas2 = canvas;
        } else {
            float fCenterY = getBounds().centerY();
            C1763b0 c1763b0 = this.f5891D;
            TextPaint textPaint = c1763b0.f7540a;
            Paint.FontMetrics fontMetrics = this.f5890C;
            textPaint.getFontMetrics(fontMetrics);
            int i7 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (c1763b0.f7546g != null) {
                textPaint.drawableState = getState();
                c1763b0.f7546g.m4821e(this.f5889B, c1763b0.f7540a, c1763b0.f7541b);
                textPaint.setAlpha((int) (this.f5903P * 255.0f));
            }
            CharSequence charSequence = this.f5888A;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), r0.centerX(), i7, textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.f5891D.f7540a.getTextSize(), this.f5896I);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f7 = this.f5894G * 2;
        CharSequence charSequence = this.f5888A;
        return (int) Math.max(f7 + (charSequence == null ? 0.0f : this.f5891D.m4056a(charSequence.toString())), this.f5895H);
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        C0533n c0533nM1776g = this.f2921c.f2902a.m1776g();
        c0533nM1776g.f2957k = m2983x();
        setShapeAppearanceModel(c0533nM1776g.m1768a());
    }

    /* renamed from: w */
    public final float m2982w() {
        int i7;
        Rect rect = this.f5893F;
        if (((rect.right - getBounds().right) - this.f5899L) - this.f5897J < 0) {
            i7 = ((rect.right - getBounds().right) - this.f5899L) - this.f5897J;
        } else {
            if (((rect.left - getBounds().left) - this.f5899L) + this.f5897J <= 0) {
                return 0.0f;
            }
            i7 = ((rect.left - getBounds().left) - this.f5899L) + this.f5897J;
        }
        return i7;
    }

    /* renamed from: x */
    public final C0530k m2983x() {
        float f7 = -m2982w();
        float fWidth = ((float) (getBounds().width() - (Math.sqrt(2.0d) * this.f5898K))) / 2.0f;
        return new C0530k(new C0526g(this.f5898K), Math.min(Math.max(f7, -fWidth), fWidth));
    }
}
