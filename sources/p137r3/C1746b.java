package p137r3;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import p174w4.C2088c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.b */
/* loaded from: classes.dex */
public final class C1746b extends Animatable2.AnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ C2088c f7459a;

    public C1746b(C2088c c2088c) {
        this.f7459a = c2088c;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        this.f7459a.m4638a(drawable);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        this.f7459a.m4639b(drawable);
    }
}
