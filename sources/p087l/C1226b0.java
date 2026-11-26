package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.emoji2.text.C0241u;
import p032e.AbstractC0735a;
import p098m2.AbstractC1428b;
import p098m2.AbstractC1429c;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.b0 */
/* loaded from: classes.dex */
public final class C1226b0 extends C1338z {

    /* renamed from: e */
    public final AppCompatSeekBar f6209e;

    /* renamed from: f */
    public Drawable f6210f;

    /* renamed from: g */
    public ColorStateList f6211g;

    /* renamed from: h */
    public PorterDuff.Mode f6212h;

    /* renamed from: i */
    public boolean f6213i;

    /* renamed from: j */
    public boolean f6214j;

    public C1226b0(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f6211g = null;
        this.f6212h = null;
        this.f6213i = false;
        this.f6214j = false;
        this.f6209e = appCompatSeekBar;
    }

    @Override // p087l.C1338z
    /* renamed from: b */
    public final void mo3133b(AttributeSet attributeSet, int i7) {
        super.mo3133b(attributeSet, i7);
        AppCompatSeekBar appCompatSeekBar = this.f6209e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = AbstractC0735a.f4718h;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        AbstractC1945z0.m4473o(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        Drawable drawableM848B = c0241uM845P.m848B(0);
        if (drawableM848B != null) {
            appCompatSeekBar.setThumb(drawableM848B);
        }
        Drawable drawableM847A = c0241uM845P.m847A(1);
        Drawable drawable = this.f6210f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f6210f = drawableM847A;
        if (drawableM847A != null) {
            drawableM847A.setCallback(appCompatSeekBar);
            AbstractC1429c.m3427b(drawableM847A, AbstractC1893i0.m4298d(appCompatSeekBar));
            if (drawableM847A.isStateful()) {
                drawableM847A.setState(appCompatSeekBar.getDrawableState());
            }
            m3134f();
        }
        appCompatSeekBar.invalidate();
        if (typedArray.hasValue(3)) {
            this.f6212h = AbstractC1257h1.m3183c(typedArray.getInt(3, -1), this.f6212h);
            this.f6214j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f6211g = c0241uM845P.m888z(2);
            this.f6213i = true;
        }
        c0241uM845P.m863S();
        m3134f();
    }

    /* renamed from: f */
    public final void m3134f() {
        Drawable drawable = this.f6210f;
        if (drawable != null) {
            if (this.f6213i || this.f6214j) {
                Drawable drawableMutate = drawable.mutate();
                this.f6210f = drawableMutate;
                if (this.f6213i) {
                    AbstractC1428b.m3424h(drawableMutate, this.f6211g);
                }
                if (this.f6214j) {
                    AbstractC1428b.m3425i(this.f6210f, this.f6212h);
                }
                if (this.f6210f.isStateful()) {
                    this.f6210f.setState(this.f6209e.getDrawableState());
                }
            }
        }
    }

    /* renamed from: g */
    public final void m3135g(Canvas canvas) {
        if (this.f6210f != null) {
            int max = this.f6209e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f6210f.getIntrinsicWidth();
                int intrinsicHeight = this.f6210f.getIntrinsicHeight();
                int i7 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i8 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f6210f.setBounds(-i7, -i8, i7, i8);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i9 = 0; i9 <= max; i9++) {
                    this.f6210f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
