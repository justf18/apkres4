package p003a2;

import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.g */
/* loaded from: classes.dex */
public final class C0034g extends AbstractC0038k {

    /* renamed from: f */
    public final /* synthetic */ int f66f;

    @Override // p003a2.AbstractC0038k
    /* renamed from: c */
    public final void mo119c(View view, float f7) {
        switch (this.f66f) {
            case 0:
                view.setAlpha(m122a(f7));
                break;
            case 1:
                view.setElevation(m122a(f7));
                break;
            case 2:
                view.setPivotX(m122a(f7));
                break;
            case 3:
                view.setPivotY(m122a(f7));
                break;
            case 4:
                view.setRotation(m122a(f7));
                break;
            case 5:
                view.setRotationX(m122a(f7));
                break;
            case 6:
                view.setRotationY(m122a(f7));
                break;
            case 7:
                view.setScaleX(m122a(f7));
                break;
            case 8:
                view.setScaleY(m122a(f7));
                break;
            case 9:
                view.setTranslationX(m122a(f7));
                break;
            case 10:
                view.setTranslationY(m122a(f7));
                break;
            default:
                view.setTranslationZ(m122a(f7));
                break;
        }
    }
}
