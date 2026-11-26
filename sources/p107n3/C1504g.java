package p107n3;

import android.view.View;
import com.sekolah.cbt.R;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n3.g */
/* loaded from: classes.dex */
public final class C1504g extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: d */
    public static final C1504g f6828d;

    /* renamed from: e */
    public static final C1504g f6829e;

    /* renamed from: c */
    public final /* synthetic */ int f6830c;

    static {
        int i7 = 1;
        f6828d = new C1504g(i7, 0);
        f6829e = new C1504g(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1504g(int i7, int i8) {
        super(i7);
        this.f6830c = i8;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        switch (this.f6830c) {
            case 0:
                View view = (View) obj;
                AbstractC2326h.m5099e("view", view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC2326h.m5099e("view", view2);
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof InterfaceC1503f) {
                    return (InterfaceC1503f) tag;
                }
                return null;
        }
    }
}
