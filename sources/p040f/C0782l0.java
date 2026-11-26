package p040f;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.compose.p008ui.platform.C0170o2;
import java.util.WeakHashMap;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.l0 */
/* loaded from: classes.dex */
public final class C0782l0 extends AbstractC1593j {

    /* renamed from: k */
    public final /* synthetic */ int f4922k;

    /* renamed from: l */
    public final /* synthetic */ C0786n0 f4923l;

    public /* synthetic */ C0782l0(C0786n0 c0786n0, int i7) {
        this.f4922k = i7;
        this.f4923l = c0786n0;
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: a */
    public final void mo2354a() {
        View view;
        int i7 = this.f4922k;
        C0786n0 c0786n0 = this.f4923l;
        switch (i7) {
            case 0:
                if (c0786n0.f4945o && (view = c0786n0.f4937g) != null) {
                    view.setTranslationY(0.0f);
                    c0786n0.f4934d.setTranslationY(0.0f);
                }
                c0786n0.f4934d.setVisibility(8);
                c0786n0.f4934d.setTransitioning(false);
                c0786n0.f4949s = null;
                C0170o2 c0170o2 = c0786n0.f4941k;
                if (c0170o2 != null) {
                    c0170o2.mo600k(c0786n0.f4940j);
                    c0786n0.f4940j = null;
                    c0786n0.f4941k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c0786n0.f4933c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1903l0.m4323c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                c0786n0.f4949s = null;
                c0786n0.f4934d.requestLayout();
                break;
        }
    }
}
