package p151t2;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import androidx.compose.p008ui.platform.AbstractC0147j;
import java.util.Objects;
import p134r.C1732b;
import p177x2.C2154u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.w0 */
/* loaded from: classes.dex */
public final class OnReceiveContentListenerC1936w0 implements OnReceiveContentListener {

    /* renamed from: a */
    public final InterfaceC1938x f7870a;

    public OnReceiveContentListenerC1936w0(InterfaceC1938x interfaceC1938x) {
        this.f7870a = interfaceC1938x;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C1888h c1888h = new C1888h(new C1732b(contentInfo));
        C1888h c1888hM4802a = ((C2154u) this.f7870a).m4802a(view, c1888h);
        if (c1888hM4802a == null) {
            return null;
        }
        if (c1888hM4802a == c1888h) {
            return contentInfo;
        }
        ContentInfo contentInfoMo4028f = c1888hM4802a.f7816a.mo4028f();
        Objects.requireNonNull(contentInfoMo4028f);
        return AbstractC0147j.m432g(contentInfoMo4028f);
    }
}
