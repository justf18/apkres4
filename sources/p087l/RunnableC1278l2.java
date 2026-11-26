package p087l;

import androidx.appcompat.widget.SearchView;
import p183y2.AbstractC2194a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.l2 */
/* loaded from: classes.dex */
public final class RunnableC1278l2 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6341c;

    /* renamed from: d */
    public final /* synthetic */ SearchView f6342d;

    public /* synthetic */ RunnableC1278l2(SearchView searchView, int i7) {
        this.f6341c = i7;
        this.f6342d = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6341c) {
            case 0:
                this.f6342d.m236s();
                break;
            default:
                AbstractC2194a abstractC2194a = this.f6342d.f421Q;
                if (abstractC2194a instanceof ViewOnClickListenerC1325v2) {
                    abstractC2194a.mo3257b(null);
                    break;
                }
                break;
        }
    }
}
