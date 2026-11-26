package p071i6;

import p079j6.C1137c;
import p110n6.AbstractC1520n;
import p110n6.AbstractC1528v;
import p125p6.C1644d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.x */
/* loaded from: classes.dex */
public abstract class AbstractC1078x {

    /* renamed from: a */
    public static final InterfaceC1080y f5772a;

    static {
        String property;
        InterfaceC1080y interfaceC1080y;
        int i7 = AbstractC1528v.f6886a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C1644d c1644d = AbstractC1023b0.f5694a;
            C1137c c1137c = AbstractC1520n.f6880a;
            C1137c c1137c2 = c1137c.f5907h;
            interfaceC1080y = c1137c;
            if (c1137c == null) {
                interfaceC1080y = RunnableC1076w.f5766l;
            }
        } else {
            interfaceC1080y = RunnableC1076w.f5766l;
        }
        f5772a = interfaceC1080y;
    }
}
