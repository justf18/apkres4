package androidx.fragment.app;

import androidx.activity.AbstractC0068h;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.r0 */
/* loaded from: classes.dex */
public final class RunnableC0282r0 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f1690c;

    /* renamed from: d */
    public final /* synthetic */ C0284s0 f1691d;

    /* renamed from: e */
    public final /* synthetic */ C0263i f1692e;

    public /* synthetic */ RunnableC0282r0(C0263i c0263i, C0284s0 c0284s0, int i7) {
        this.f1690c = i7;
        this.f1692e = c0263i;
        this.f1691d = c0284s0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1690c) {
            case 0:
                ArrayList arrayList = this.f1692e.f1574b;
                C0284s0 c0284s0 = this.f1691d;
                if (arrayList.contains(c0284s0)) {
                    AbstractC0068h.m141a(c0284s0.f1694a, c0284s0.f1696c.f1652G);
                    break;
                }
                break;
            default:
                C0263i c0263i = this.f1692e;
                ArrayList arrayList2 = c0263i.f1574b;
                C0284s0 c0284s02 = this.f1691d;
                arrayList2.remove(c0284s02);
                c0263i.f1575c.remove(c0284s02);
                break;
        }
    }
}
