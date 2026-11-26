package p137r3;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.c */
/* loaded from: classes.dex */
public final class C1747c implements Drawable.Callback {

    /* renamed from: c */
    public final /* synthetic */ C1749e f7460c;

    public C1747c(C1749e c1749e) {
        this.f7460c = c1749e;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f7460c.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j7) {
        this.f7460c.scheduleSelf(runnable, j7);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f7460c.unscheduleSelf(runnable);
    }
}
