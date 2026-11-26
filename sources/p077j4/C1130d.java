package p077j4;

import android.util.Property;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j4.d */
/* loaded from: classes.dex */
public final class C1130d extends Property {

    /* renamed from: a */
    public static final C1130d f5882a = new C1130d(Integer.class, "circularRevealScrimColor");

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Integer.valueOf(((InterfaceC1132f) obj).getCircularRevealScrimColor());
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((InterfaceC1132f) obj).setCircularRevealScrimColor(((Integer) obj2).intValue());
    }
}
