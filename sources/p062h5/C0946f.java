package p062h5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p015b5.C0528i;
import p015b5.C0535p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.f */
/* loaded from: classes.dex */
public final class C0946f extends C0528i {

    /* renamed from: s */
    public final RectF f5408s;

    public C0946f(C0535p c0535p, RectF rectF) {
        super(c0535p);
        this.f5408s = rectF;
    }

    @Override // p015b5.C0528i, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C0947g c0947g = new C0947g(this);
        c0947g.f5410A = this;
        c0947g.invalidateSelf();
        return c0947g;
    }

    public C0946f(C0946f c0946f) {
        super(c0946f);
        this.f5408s = c0946f.f5408s;
    }
}
