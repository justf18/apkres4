package p123p4;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.m */
/* loaded from: classes.dex */
public final class C1623m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ float f7067a;

    /* renamed from: b */
    public final /* synthetic */ float f7068b;

    /* renamed from: c */
    public final /* synthetic */ float f7069c;

    /* renamed from: d */
    public final /* synthetic */ float f7070d;

    /* renamed from: e */
    public final /* synthetic */ float f7071e;

    /* renamed from: f */
    public final /* synthetic */ float f7072f;

    /* renamed from: g */
    public final /* synthetic */ float f7073g;

    /* renamed from: h */
    public final /* synthetic */ Matrix f7074h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1628r f7075i;

    public C1623m(AbstractC1628r abstractC1628r, float f7, float f8, float f9, float f10, float f11, float f12, float f13, Matrix matrix) {
        this.f7075i = abstractC1628r;
        this.f7067a = f7;
        this.f7068b = f8;
        this.f7069c = f9;
        this.f7070d = f10;
        this.f7071e = f11;
        this.f7072f = f12;
        this.f7073g = f13;
        this.f7074h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AbstractC1628r abstractC1628r = this.f7075i;
        abstractC1628r.f7118v.setAlpha(AbstractC2156a.m4804b(this.f7067a, this.f7068b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = abstractC1628r.f7118v;
        float f7 = this.f7069c;
        float f8 = this.f7070d;
        floatingActionButton.setScaleX(AbstractC2156a.m4803a(f7, f8, fFloatValue));
        abstractC1628r.f7118v.setScaleY(AbstractC2156a.m4803a(this.f7071e, f8, fFloatValue));
        float f9 = this.f7072f;
        float f10 = this.f7073g;
        abstractC1628r.f7112p = AbstractC2156a.m4803a(f9, f10, fFloatValue);
        float fM4803a = AbstractC2156a.m4803a(f9, f10, fFloatValue);
        Matrix matrix = this.f7074h;
        abstractC1628r.m3847a(fM4803a, matrix);
        abstractC1628r.f7118v.setImageMatrix(matrix);
    }
}
