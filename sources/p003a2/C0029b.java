package p003a2;

import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.b */
/* loaded from: classes.dex */
public final class C0029b extends AbstractC0033f {

    /* renamed from: d */
    public final /* synthetic */ int f60d;

    @Override // p003a2.AbstractC0033f
    /* renamed from: d */
    public final void mo114d(View view, float f7) {
        switch (this.f60d) {
            case 0:
                view.setAlpha(m116a(f7));
                break;
            case 1:
                view.setElevation(m116a(f7));
                break;
            case 2:
                view.setRotation(m116a(f7));
                break;
            case 3:
                view.setRotationX(m116a(f7));
                break;
            case 4:
                view.setRotationY(m116a(f7));
                break;
            case 5:
                view.setScaleX(m116a(f7));
                break;
            case 6:
                view.setScaleY(m116a(f7));
                break;
            case 7:
                view.setTranslationX(m116a(f7));
                break;
            case 8:
                view.setTranslationY(m116a(f7));
                break;
            default:
                view.setTranslationZ(m116a(f7));
                break;
        }
    }
}
