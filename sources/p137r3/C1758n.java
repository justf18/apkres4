package p137r3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.n */
/* loaded from: classes.dex */
public final class C1758n extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f7524a;

    public C1758n(Drawable.ConstantState constantState) {
        this.f7524a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f7524a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f7524a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C1759o c1759o = new C1759o();
        c1759o.f7470c = (VectorDrawable) this.f7524a.newDrawable();
        return c1759o;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C1759o c1759o = new C1759o();
        c1759o.f7470c = (VectorDrawable) this.f7524a.newDrawable(resources);
        return c1759o;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C1759o c1759o = new C1759o();
        c1759o.f7470c = (VectorDrawable) this.f7524a.newDrawable(resources, theme);
        return c1759o;
    }
}
