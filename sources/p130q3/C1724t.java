package p130q3;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.sekolah.cbt.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.t */
/* loaded from: classes.dex */
public final class C1724t extends AbstractC1715k {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f7400a;

    /* renamed from: b */
    public final /* synthetic */ View f7401b;

    /* renamed from: c */
    public final /* synthetic */ View f7402c;

    /* renamed from: d */
    public final /* synthetic */ C1711g f7403d;

    public C1724t(C1711g c1711g, ViewGroup viewGroup, View view, View view2) {
        this.f7403d = c1711g;
        this.f7400a = viewGroup;
        this.f7401b = view;
        this.f7402c = view2;
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: b */
    public final void mo3990b() {
        this.f7400a.getOverlay().remove(this.f7401b);
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: c */
    public final void mo3991c() {
        View view = this.f7401b;
        if (view.getParent() == null) {
            this.f7400a.getOverlay().add(view);
            return;
        }
        C1711g c1711g = this.f7403d;
        ArrayList arrayList = c1711g.f7374o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = c1711g.f7378s;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) c1711g.f7378s.clone();
        int size2 = arrayList3.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((InterfaceC1713i) arrayList3.get(i7)).mo3993e();
        }
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: d */
    public final void mo3992d(AbstractC1714j abstractC1714j) {
        this.f7402c.setTag(R.id.save_overlay_view, null);
        this.f7400a.getOverlay().remove(this.f7401b);
        abstractC1714j.m4014u(this);
    }
}
