package p003a2;

import android.view.View;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.l */
/* loaded from: classes.dex */
public final class C0039l extends AbstractC0043p {

    /* renamed from: g */
    public final /* synthetic */ int f75g;

    @Override // p003a2.AbstractC0043p
    /* renamed from: b */
    public final boolean mo123b(float f7, long j7, View view, C2069e c2069e) {
        switch (this.f75g) {
            case 0:
                view.setAlpha(m125a(f7, j7, view, c2069e));
                break;
            case 1:
                view.setElevation(m125a(f7, j7, view, c2069e));
                break;
            case 2:
                view.setRotation(m125a(f7, j7, view, c2069e));
                break;
            case 3:
                view.setRotationX(m125a(f7, j7, view, c2069e));
                break;
            case 4:
                view.setRotationY(m125a(f7, j7, view, c2069e));
                break;
            case 5:
                view.setScaleX(m125a(f7, j7, view, c2069e));
                break;
            case 6:
                view.setScaleY(m125a(f7, j7, view, c2069e));
                break;
            case 7:
                view.setTranslationX(m125a(f7, j7, view, c2069e));
                break;
            case 8:
                view.setTranslationY(m125a(f7, j7, view, c2069e));
                break;
            default:
                view.setTranslationZ(m125a(f7, j7, view, c2069e));
                break;
        }
        return this.f85d;
    }
}
