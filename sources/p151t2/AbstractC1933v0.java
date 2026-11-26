package p151t2;

import android.view.ContentInfo;
import android.view.View;
import androidx.compose.p008ui.platform.AbstractC0147j;
import java.util.Objects;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.v0 */
/* loaded from: classes.dex */
public abstract class AbstractC1933v0 {
    /* renamed from: a */
    public static String[] m4447a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* renamed from: b */
    public static C1888h m4448b(View view, C1888h c1888h) {
        ContentInfo contentInfoMo4028f = c1888h.f7816a.mo4028f();
        Objects.requireNonNull(contentInfoMo4028f);
        ContentInfo contentInfoM432g = AbstractC0147j.m432g(contentInfoMo4028f);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM432g);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoM432g ? c1888h : new C1888h(new C1732b(contentInfoPerformReceiveContent));
    }

    /* renamed from: c */
    public static void m4449c(View view, String[] strArr, InterfaceC1938x interfaceC1938x) {
        if (interfaceC1938x == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new OnReceiveContentListenerC1936w0(interfaceC1938x));
        }
    }
}
