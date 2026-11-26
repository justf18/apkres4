package p087l;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.c */
/* loaded from: classes.dex */
public final class RunnableC1230c implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6228c;

    /* renamed from: d */
    public final /* synthetic */ ActionBarOverlayLayout f6229d;

    public /* synthetic */ RunnableC1230c(ActionBarOverlayLayout actionBarOverlayLayout, int i7) {
        this.f6228c = i7;
        this.f6229d = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6228c) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f6229d;
                actionBarOverlayLayout.m202d();
                actionBarOverlayLayout.f284y = actionBarOverlayLayout.f265f.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f285z);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f6229d;
                actionBarOverlayLayout2.m202d();
                actionBarOverlayLayout2.f284y = actionBarOverlayLayout2.f265f.animate().translationY(-actionBarOverlayLayout2.f265f.getHeight()).setListener(actionBarOverlayLayout2.f285z);
                break;
        }
    }
}
