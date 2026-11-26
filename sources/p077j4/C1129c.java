package p077j4;

import android.util.Property;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j4.c */
/* loaded from: classes.dex */
public final class C1129c extends Property {

    /* renamed from: a */
    public static final C1129c f5881a = new C1129c(C1131e.class, "circularReveal");

    @Override // android.util.Property
    public final Object get(Object obj) {
        return ((InterfaceC1132f) obj).getRevealInfo();
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((InterfaceC1132f) obj).setRevealInfo((C1131e) obj2);
    }
}
