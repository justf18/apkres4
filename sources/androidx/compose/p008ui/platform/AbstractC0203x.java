package androidx.compose.p008ui.platform;

import android.R;
import p042f1.AbstractC0805e;
import p042f1.C0801a;
import p042f1.C0806f;
import p042f1.C0810j;
import p158u2.C1988h;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.x */
/* loaded from: classes.dex */
public abstract class AbstractC0203x {
    /* renamed from: a */
    public static final void m660a(C1994n c1994n, C0810j c0810j) {
        if (AbstractC0148j0.m452a(c0810j)) {
            C0806f c0806f = c0810j.f5088d;
            Object obj = c0806f.f5080c.get(AbstractC0805e.f5061e);
            if (obj == null) {
                obj = null;
            }
            C0801a c0801a = (C0801a) obj;
            if (c0801a != null) {
                c1994n.m4534b(new C1988h(R.id.accessibilityActionSetProgress, c0801a.f5053a));
            }
        }
    }
}
