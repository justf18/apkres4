package androidx.compose.p008ui.platform;

import android.R;
import java.util.LinkedHashMap;
import p042f1.AbstractC0805e;
import p042f1.C0801a;
import p042f1.C0810j;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.y */
/* loaded from: classes.dex */
public abstract class AbstractC0207y {
    /* renamed from: a */
    public static final void m663a(C1994n c1994n, C0810j c0810j) {
        boolean zM452a = AbstractC0148j0.m452a(c0810j);
        LinkedHashMap linkedHashMap = c0810j.f5088d.f5080c;
        if (zM452a) {
            Object obj = linkedHashMap.get(AbstractC0805e.f5076t);
            if (obj == null) {
                obj = null;
            }
            C0801a c0801a = (C0801a) obj;
            if (c0801a != null) {
                c1994n.m4534b(new C1988h(R.id.accessibilityActionPageUp, c0801a.f5053a));
            }
            Object obj2 = linkedHashMap.get(AbstractC0805e.f5078v);
            if (obj2 == null) {
                obj2 = null;
            }
            C0801a c0801a2 = (C0801a) obj2;
            if (c0801a2 != null) {
                c1994n.m4534b(new C1988h(R.id.accessibilityActionPageDown, c0801a2.f5053a));
            }
            Object obj3 = linkedHashMap.get(AbstractC0805e.f5077u);
            if (obj3 == null) {
                obj3 = null;
            }
            C0801a c0801a3 = (C0801a) obj3;
            if (c0801a3 != null) {
                c1994n.m4534b(new C1988h(R.id.accessibilityActionPageLeft, c0801a3.f5053a));
            }
            Object obj4 = linkedHashMap.get(AbstractC0805e.f5079w);
            C0801a c0801a4 = (C0801a) (obj4 != null ? obj4 : null);
            if (c0801a4 != null) {
                c1994n.m4534b(new C1988h(R.id.accessibilityActionPageRight, c0801a4.f5053a));
            }
        }
    }
}
