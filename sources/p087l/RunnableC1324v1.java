package p087l;

import java.util.WeakHashMap;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.v1 */
/* loaded from: classes.dex */
public final class RunnableC1324v1 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6453c;

    /* renamed from: d */
    public final /* synthetic */ C1340z1 f6454d;

    public /* synthetic */ RunnableC1324v1(C1340z1 c1340z1, int i7) {
        this.f6453c = i7;
        this.f6454d = c1340z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f6453c;
        C1340z1 c1340z1 = this.f6454d;
        switch (i7) {
            case 0:
                C1287n1 c1287n1 = c1340z1.f6497e;
                if (c1287n1 != null) {
                    c1287n1.setListSelectionHidden(true);
                    c1287n1.requestLayout();
                    break;
                }
                break;
            default:
                C1287n1 c1287n12 = c1340z1.f6497e;
                if (c1287n12 != null) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1900k0.m4315b(c1287n12) && c1340z1.f6497e.getCount() > c1340z1.f6497e.getChildCount() && c1340z1.f6497e.getChildCount() <= c1340z1.f6507o) {
                        c1340z1.f6494B.setInputMethodMode(2);
                        c1340z1.mo2993e();
                        break;
                    }
                }
                break;
        }
    }
}
