package p123p4;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p137r3.C1749e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.c */
/* loaded from: classes.dex */
public final class C1613c extends Drawable.ConstantState {

    /* renamed from: a */
    public final /* synthetic */ int f7031a = 1;

    /* renamed from: b */
    public final Object f7032b;

    public C1613c(C1614d c1614d) {
        this.f7032b = c1614d;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f7031a) {
            case 1:
                return ((Drawable.ConstantState) this.f7032b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f7031a) {
            case 0:
                return 0;
            default:
                return ((Drawable.ConstantState) this.f7032b).getChangingConfigurations();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f7031a) {
            case 0:
                return (C1614d) this.f7032b;
            default:
                C1749e c1749e = new C1749e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f7032b).newDrawable();
                c1749e.f7470c = drawableNewDrawable;
                drawableNewDrawable.setCallback(c1749e.f7469h);
                return c1749e;
        }
    }

    public C1613c(Drawable.ConstantState constantState) {
        this.f7032b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f7031a) {
            case 1:
                C1749e c1749e = new C1749e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f7032b).newDrawable(resources);
                c1749e.f7470c = drawableNewDrawable;
                drawableNewDrawable.setCallback(c1749e.f7469h);
                return c1749e;
            default:
                return super.newDrawable(resources);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f7031a) {
            case 1:
                C1749e c1749e = new C1749e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f7032b).newDrawable(resources, theme);
                c1749e.f7470c = drawableNewDrawable;
                drawableNewDrawable.setCallback(c1749e.f7469h);
                return c1749e;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
