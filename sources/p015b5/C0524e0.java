package p015b5;

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.e0 */
/* loaded from: classes.dex */
public final class C0524e0 extends AbstractC0518b0 {
    public C0524e0(FrameLayout frameLayout) {
        m1739d(frameLayout);
    }

    /* renamed from: d */
    private void m1739d(View view) {
        view.setOutlineProvider(new C0520c0(1, this));
    }

    @Override // p015b5.AbstractC0518b0
    /* renamed from: a */
    public final void mo1735a(FrameLayout frameLayout) {
        frameLayout.setClipToOutline(!this.f2888a);
        if (this.f2888a) {
            frameLayout.invalidate();
        } else {
            frameLayout.invalidateOutline();
        }
    }

    @Override // p015b5.AbstractC0518b0
    /* renamed from: b */
    public final boolean mo1736b() {
        return this.f2888a;
    }
}
