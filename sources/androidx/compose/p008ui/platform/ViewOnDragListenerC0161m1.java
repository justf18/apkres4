package androidx.compose.p008ui.platform;

import android.view.DragEvent;
import android.view.View;
import p001a0.C0001a;
import p011b1.AbstractC0430g0;
import p081k0.AbstractC1173c;
import p096m0.C1424d;
import p096m0.InterfaceC1421a;
import p126q.C1655b;
import p126q.C1660g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.m1 */
/* loaded from: classes.dex */
public final class ViewOnDragListenerC0161m1 implements View.OnDragListener, InterfaceC1421a {

    /* renamed from: a */
    public final C1424d f820a = new C1424d();

    /* renamed from: b */
    public final C1660g f821b = new C1660g(0);

    /* renamed from: c */
    public final DragAndDropModifierOnDragListener$modifier$1 f822c = new AbstractC0430g0() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // p011b1.AbstractC0430g0
        /* renamed from: d */
        public final AbstractC1173c mo274d() {
            return this.f683a.f820a;
        }

        @Override // p011b1.AbstractC0430g0
        /* renamed from: e */
        public final /* bridge */ /* synthetic */ void mo275e(AbstractC1173c abstractC1173c) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f683a.f820a.hashCode();
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C0001a c0001a = new C0001a(24, dragEvent);
        int action = dragEvent.getAction();
        C1424d c1424d = this.f820a;
        switch (action) {
            case 1:
                boolean zM3405k = c1424d.m3405k(c0001a);
                C1660g c1660g = this.f821b;
                c1660g.getClass();
                C1655b c1655b = new C1655b(c1660g);
                while (c1655b.hasNext()) {
                    ((C1424d) c1655b.next()).m3411q(c0001a);
                }
                break;
            case 2:
                c1424d.m3410p(c0001a);
                break;
            case 4:
                c1424d.m3407m(c0001a);
                break;
            case 5:
                c1424d.m3408n(c0001a);
                break;
            case 6:
                c1424d.m3409o(c0001a);
                break;
        }
        return false;
    }
}
