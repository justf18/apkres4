package p011b1;

import androidx.compose.p008ui.platform.C0172p0;
import p081k0.AbstractC1173c;
import p081k0.InterfaceC1174d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC0430g0 implements InterfaceC1174d {
    @Override // p081k0.InterfaceC1174d
    /* renamed from: b */
    public boolean mo1488b(C0172p0 c0172p0) {
        c0172p0.invoke(this);
        return Boolean.TRUE.booleanValue();
    }

    @Override // p081k0.InterfaceC1174d
    /* renamed from: c */
    public Object mo1489c(Object obj) {
        String str = (String) obj;
        if (str.length() == 0) {
            return toString();
        }
        return str + ", " + this;
    }

    /* renamed from: d */
    public abstract AbstractC1173c mo274d();

    /* renamed from: e */
    public abstract void mo275e(AbstractC1173c abstractC1173c);
}
