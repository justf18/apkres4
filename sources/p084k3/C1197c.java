package p084k3;

import androidx.emoji2.text.C0241u;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.InterfaceC0332t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k3.c */
/* loaded from: classes.dex */
public final class C1197c extends AbstractC1195a {

    /* renamed from: a */
    public final InterfaceC0332t f6143a;

    public C1197c(InterfaceC0332t interfaceC0332t, C0329r0 c0329r0) {
        this.f6143a = interfaceC0332t;
        C0241u c0241u = new C0241u(c0329r0, C1196b.f6141e);
        String canonicalName = C1196b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }

    public final String toString() {
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        InterfaceC0332t interfaceC0332t = this.f6143a;
        if (interfaceC0332t == null) {
            sb.append("null");
        } else {
            String simpleName = interfaceC0332t.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = interfaceC0332t.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            sb.append(Integer.toHexString(System.identityHashCode(interfaceC0332t)));
        }
        sb.append("}}");
        return sb.toString();
    }
}
