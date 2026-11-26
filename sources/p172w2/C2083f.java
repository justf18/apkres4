package p172w2;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w2.f */
/* loaded from: classes.dex */
public final class C2083f implements InterfaceC2084g {

    /* renamed from: c */
    public final InputContentInfo f8230c;

    public C2083f(Object obj) {
        this.f8230c = (InputContentInfo) obj;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: c */
    public final ClipDescription mo869c() {
        return this.f8230c.getDescription();
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: d */
    public final Object mo870d() {
        return this.f8230c;
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: e */
    public final Uri mo871e() {
        return this.f8230c.getContentUri();
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: g */
    public final void mo872g() {
        this.f8230c.requestPermission();
    }

    @Override // p172w2.InterfaceC2084g
    /* renamed from: h */
    public final Uri mo873h() {
        return this.f8230c.getLinkUri();
    }

    public C2083f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f8230c = new InputContentInfo(uri, clipDescription, uri2);
    }
}
