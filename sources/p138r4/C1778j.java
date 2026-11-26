package p138r4;

import android.view.SubMenu;
import p080k.C1159o;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.j */
/* loaded from: classes.dex */
public final class C1778j extends MenuC1157m {
    @Override // p080k.MenuC1157m, android.view.Menu
    public final SubMenu addSubMenu(int i7, int i8, int i9, CharSequence charSequence) {
        C1159o c1159oMo3026a = mo3026a(i7, i8, i9, charSequence);
        C1790v c1790v = new C1790v(this.f5998a, this, c1159oMo3026a);
        c1159oMo3026a.f6042o = c1790v;
        c1790v.setHeaderTitle(c1159oMo3026a.f6032e);
        return c1790v;
    }
}
