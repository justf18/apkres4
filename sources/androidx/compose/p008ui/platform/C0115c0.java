package androidx.compose.p008ui.platform;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p042f1.C0806f;
import p042f1.C0810j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.c0 */
/* loaded from: classes.dex */
public final class C0115c0 {

    /* renamed from: a */
    public final C0810j f743a;

    /* renamed from: b */
    public final C0806f f744b;

    /* renamed from: c */
    public final LinkedHashSet f745c = new LinkedHashSet();

    public C0115c0(C0810j c0810j, Map map) {
        this.f743a = c0810j;
        this.f744b = c0810j.f5088d;
        List listM2428g = c0810j.m2428g(false, true);
        int size = listM2428g.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0810j c0810j2 = (C0810j) listM2428g.get(i7);
            if (map.containsKey(Integer.valueOf(c0810j2.f5091g))) {
                this.f745c.add(Integer.valueOf(c0810j2.f5091g));
            }
        }
    }
}
