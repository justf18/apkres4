package p123p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p178x3.C2160e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.f */
/* loaded from: classes.dex */
public final class C1616f extends AbstractC1612b {

    /* renamed from: g */
    public final InterfaceC1619i f7051g;

    /* renamed from: h */
    public final boolean f7052h;

    /* renamed from: i */
    public final /* synthetic */ ExtendedFloatingActionButton f7053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1616f(ExtendedFloatingActionButton extendedFloatingActionButton, C0001a c0001a, InterfaceC1619i interfaceC1619i, boolean z6) {
        super(extendedFloatingActionButton, c0001a);
        this.f7053i = extendedFloatingActionButton;
        this.f7051g = interfaceC1619i;
        this.f7052h = z6;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: a */
    public final AnimatorSet mo3837a() {
        C2160e c2160e = this.f7030f;
        if (c2160e == null) {
            if (this.f7029e == null) {
                this.f7029e = C2160e.m4808b(this.f7025a, mo3839c());
            }
            c2160e = this.f7029e;
            c2160e.getClass();
        }
        boolean zM4813g = c2160e.m4813g("width");
        InterfaceC1619i interfaceC1619i = this.f7051g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7053i;
        if (zM4813g) {
            PropertyValuesHolder[] propertyValuesHolderArrM4811e = c2160e.m4811e("width");
            propertyValuesHolderArrM4811e[0].setFloatValues(extendedFloatingActionButton.getWidth(), interfaceC1619i.mo593b());
            c2160e.m4814h("width", propertyValuesHolderArrM4811e);
        }
        if (c2160e.m4813g("height")) {
            PropertyValuesHolder[] propertyValuesHolderArrM4811e2 = c2160e.m4811e("height");
            propertyValuesHolderArrM4811e2[0].setFloatValues(extendedFloatingActionButton.getHeight(), interfaceC1619i.mo592a());
            c2160e.m4814h("height", propertyValuesHolderArrM4811e2);
        }
        if (c2160e.m4813g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrM4811e3 = c2160e.m4811e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrM4811e3[0];
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            propertyValuesHolder.setFloatValues(AbstractC1893i0.m4300f(extendedFloatingActionButton), interfaceC1619i.mo599j());
            c2160e.m4814h("paddingStart", propertyValuesHolderArrM4811e3);
        }
        if (c2160e.m4813g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrM4811e4 = c2160e.m4811e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrM4811e4[0];
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            propertyValuesHolder2.setFloatValues(AbstractC1893i0.m4299e(extendedFloatingActionButton), interfaceC1619i.mo597f());
            c2160e.m4814h("paddingEnd", propertyValuesHolderArrM4811e4);
        }
        if (c2160e.m4813g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrM4811e5 = c2160e.m4811e("labelOpacity");
            boolean z6 = this.f7052h;
            propertyValuesHolderArrM4811e5[0].setFloatValues(z6 ? 0.0f : 1.0f, z6 ? 1.0f : 0.0f);
            c2160e.m4814h("labelOpacity", propertyValuesHolderArrM4811e5);
        }
        return m3838b(c2160e);
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: c */
    public final int mo3839c() {
        return this.f7052h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: e */
    public final void mo3841e() {
        this.f7028d.f9d = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7053i;
        extendedFloatingActionButton.f3477F = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        InterfaceC1619i interfaceC1619i = this.f7051g;
        layoutParams.width = interfaceC1619i.mo601m().width;
        layoutParams.height = interfaceC1619i.mo601m().height;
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
        boolean z6 = this.f7052h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7053i;
        extendedFloatingActionButton.f3476E = z6;
        extendedFloatingActionButton.f3477F = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: g */
    public final void mo3843g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7053i;
        boolean z6 = this.f7052h;
        extendedFloatingActionButton.f3476E = z6;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (!z6) {
            extendedFloatingActionButton.f3480I = layoutParams.width;
            extendedFloatingActionButton.f3481J = layoutParams.height;
        }
        InterfaceC1619i interfaceC1619i = this.f7051g;
        layoutParams.width = interfaceC1619i.mo601m().width;
        layoutParams.height = interfaceC1619i.mo601m().height;
        int iMo599j = interfaceC1619i.mo599j();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int iMo597f = interfaceC1619i.mo597f();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(extendedFloatingActionButton, iMo599j, paddingTop, iMo597f, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // p123p4.AbstractC1612b
    /* renamed from: h */
    public final boolean mo3844h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7053i;
        return this.f7052h == extendedFloatingActionButton.f3476E || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
