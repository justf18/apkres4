package androidx.compose.p008ui.platform;

import java.util.ArrayList;
import java.util.List;
import p011b1.InterfaceC0456t0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.a2 */
/* loaded from: classes.dex */
public final class C0107a2 implements InterfaceC0456t0 {

    /* renamed from: c */
    public final int f724c;

    /* renamed from: d */
    public final List f725d;

    public C0107a2(int i7, ArrayList arrayList) {
        this.f724c = i7;
        this.f725d = arrayList;
    }

    @Override // p011b1.InterfaceC0456t0
    /* renamed from: f */
    public final boolean mo362f() {
        return this.f725d.contains(this);
    }
}
