package p123p4;

import android.animation.Animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.sekolah.cbt.R;
import p001a0.C0001a;
import p087l.C1329w2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.h */
/* loaded from: classes.dex */
public final class C1618h extends AbstractC1612b {

    /* renamed from: g */
    public final /* synthetic */ ExtendedFloatingActionButton f7056g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1618h(ExtendedFloatingActionButton extendedFloatingActionButton, C0001a c0001a) {
        super(extendedFloatingActionButton, c0001a);
        this.f7056g = extendedFloatingActionButton;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: c */
    public final int mo3839c() {
        return R.animator.mtrl_extended_fab_show_motion_spec;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: e */
    public final void mo3841e() {
        this.f7028d.f9d = null;
        this.f7056g.f3482v = 0;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: f */
    public final void mo3842f(Animator animator) {
        C0001a c0001a = this.f7028d;
        Animator animator2 = (Animator) c0001a.f9d;
        if (animator2 != null) {
            animator2.cancel();
        }
        c0001a.f9d = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7056g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f3482v = 2;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: g */
    public final void mo3843g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7056g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.setAlpha(1.0f);
        extendedFloatingActionButton.setScaleY(1.0f);
        extendedFloatingActionButton.setScaleX(1.0f);
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: h */
    public final boolean mo3844h() {
        C1329w2 c1329w2 = ExtendedFloatingActionButton.f3468K;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7056g;
        if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f3482v != 2) {
                return false;
            }
        } else if (extendedFloatingActionButton.f3482v == 1) {
            return false;
        }
        return true;
    }
}
