package p087l;

import android.view.MenuItem;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.d3 */
/* loaded from: classes.dex */
public final class C1239d3 implements InterfaceC1285n, InterfaceC1155k {

    /* renamed from: c */
    public final /* synthetic */ Toolbar f6234c;

    public /* synthetic */ C1239d3(Toolbar toolbar) {
        this.f6234c = toolbar;
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        InterfaceC1155k interfaceC1155k = this.f6234c.f510Q;
        return interfaceC1155k != null && interfaceC1155k.mo83k(menuC1157m, menuItem);
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public void mo88p(MenuC1157m menuC1157m) {
        Toolbar toolbar = this.f6234c;
        C1270k c1270k = toolbar.f516c.f293v;
        if (c1270k == null || !c1270k.m3189h()) {
            Iterator it = toolbar.f502I.f7845b.iterator();
            if (it.hasNext()) {
                throw AbstractC0068h.m147g(it);
            }
        }
        InterfaceC1155k interfaceC1155k = toolbar.f510Q;
        if (interfaceC1155k != null) {
            interfaceC1155k.mo88p(menuC1157m);
        }
    }
}
