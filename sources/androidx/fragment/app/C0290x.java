package androidx.fragment.app;

import android.content.Intent;
import androidx.activity.result.C0080b;
import androidx.activity.result.InterfaceC0081c;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.x */
/* loaded from: classes.dex */
public final class C0290x implements InterfaceC0081c {

    /* renamed from: a */
    public final /* synthetic */ int f1714a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0258f0 f1715b;

    public /* synthetic */ C0290x(AbstractC0258f0 abstractC0258f0, int i7) {
        this.f1714a = i7;
        this.f1715b = abstractC0258f0;
    }

    @Override // androidx.activity.result.InterfaceC0081c
    /* renamed from: a */
    public final void mo170a(Object obj) {
        switch (this.f1714a) {
            case 0:
                C0080b c0080b = (C0080b) obj;
                AbstractC0258f0 abstractC0258f0 = this.f1715b;
                C0252c0 c0252c0 = (C0252c0) abstractC0258f0.f1558w.pollFirst();
                if (c0252c0 != null) {
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM882t = abstractC0258f0.f1538c.m882t(c0252c0.f1518c);
                    if (abstractComponentCallbacksC0279qM882t != null) {
                        int i7 = c0080b.f160c;
                        Intent intent = c0080b.f161d;
                        if (AbstractC0258f0.m910z(2)) {
                            abstractComponentCallbacksC0279qM882t.toString();
                            Objects.toString(intent);
                            break;
                        }
                    }
                }
                break;
            case 1:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    iArr[i8] = ((Boolean) arrayList.get(i8)).booleanValue() ? 0 : -1;
                }
                AbstractC0258f0 abstractC0258f02 = this.f1715b;
                C0252c0 c0252c02 = (C0252c0) abstractC0258f02.f1558w.pollFirst();
                if (c0252c02 != null) {
                    abstractC0258f02.f1538c.m882t(c0252c02.f1518c);
                    break;
                }
                break;
            default:
                C0080b c0080b2 = (C0080b) obj;
                AbstractC0258f0 abstractC0258f03 = this.f1715b;
                C0252c0 c0252c03 = (C0252c0) abstractC0258f03.f1558w.pollFirst();
                if (c0252c03 != null) {
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM882t2 = abstractC0258f03.f1538c.m882t(c0252c03.f1518c);
                    if (abstractComponentCallbacksC0279qM882t2 != null) {
                        int i9 = c0080b2.f160c;
                        Intent intent2 = c0080b2.f161d;
                        if (AbstractC0258f0.m910z(2)) {
                            abstractComponentCallbacksC0279qM882t2.toString();
                            Objects.toString(intent2);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
