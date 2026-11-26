package androidx.lifecycle;

import android.view.View;
import com.sekolah.cbt.R;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.t0 */
/* loaded from: classes.dex */
public final class C0333t0 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: d */
    public static final C0333t0 f1787d;

    /* renamed from: e */
    public static final C0333t0 f1788e;

    /* renamed from: c */
    public final /* synthetic */ int f1789c;

    static {
        int i7 = 1;
        f1787d = new C0333t0(i7, 0);
        f1788e = new C0333t0(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0333t0(int i7, int i8) {
        super(i7);
        this.f1789c = i8;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        switch (this.f1789c) {
            case 0:
                View view = (View) obj;
                AbstractC2326h.m5099e("currentView", view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC2326h.m5099e("viewParent", view2);
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC0332t) {
                    return (InterfaceC0332t) tag;
                }
                return null;
        }
    }
}
