package p160u4;

import android.content.Context;
import android.view.SubMenu;
import androidx.activity.AbstractC0068h;
import p080k.C1159o;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u4.d */
/* loaded from: classes.dex */
public final class C2010d extends MenuC1157m {

    /* renamed from: A */
    public final int f8002A;

    /* renamed from: z */
    public final Class f8003z;

    public C2010d(Context context, Class cls, int i7) {
        super(context);
        this.f8003z = cls;
        this.f8002A = i7;
    }

    @Override // p080k.MenuC1157m
    /* renamed from: a */
    public final C1159o mo3026a(int i7, int i8, int i9, CharSequence charSequence) {
        int size = this.f6003f.size() + 1;
        int i10 = this.f8002A;
        if (size <= i10) {
            m3042y();
            C1159o c1159oMo3026a = super.mo3026a(i7, i8, i9, charSequence);
            c1159oMo3026a.m3046f(true);
            m3041x();
            return c1159oMo3026a;
        }
        String simpleName = this.f8003z.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i10);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(AbstractC0068h.m152l(sb, simpleName, "#getMaxItemCount()"));
    }

    @Override // p080k.MenuC1157m, android.view.Menu
    public final SubMenu addSubMenu(int i7, int i8, int i9, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f8003z.getSimpleName().concat(" does not support submenus"));
    }
}
