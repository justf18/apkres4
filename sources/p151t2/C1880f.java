package p151t2;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.activity.AbstractC0068h;
import java.util.Locale;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.f */
/* loaded from: classes.dex */
public final class C1880f implements InterfaceC1876e, InterfaceC1884g {

    /* renamed from: c */
    public final /* synthetic */ int f7806c = 0;

    /* renamed from: d */
    public ClipData f7807d;

    /* renamed from: e */
    public int f7808e;

    /* renamed from: f */
    public int f7809f;

    /* renamed from: g */
    public Uri f7810g;

    /* renamed from: h */
    public Bundle f7811h;

    public /* synthetic */ C1880f() {
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: a */
    public ClipData mo4026a() {
        return this.f7807d;
    }

    @Override // p151t2.InterfaceC1876e
    public C1888h build() {
        return new C1888h(new C1880f(this));
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: d */
    public int mo4027d() {
        return this.f7809f;
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: f */
    public ContentInfo mo4028f() {
        return null;
    }

    @Override // p151t2.InterfaceC1876e
    /* renamed from: g */
    public void mo4029g(Uri uri) {
        this.f7810g = uri;
    }

    @Override // p151t2.InterfaceC1884g
    /* renamed from: i */
    public int mo4030i() {
        return this.f7808e;
    }

    @Override // p151t2.InterfaceC1876e
    /* renamed from: j */
    public void mo4031j(int i7) {
        this.f7809f = i7;
    }

    @Override // p151t2.InterfaceC1876e
    public void setExtras(Bundle bundle) {
        this.f7811h = bundle;
    }

    public String toString() {
        String str;
        switch (this.f7806c) {
            case 1:
                Uri uri = this.f7810g;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f7807d.getDescription());
                sb.append(", source=");
                int i7 = this.f7808e;
                sb.append(i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? String.valueOf(i7) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i8 = this.f7809f;
                sb.append((i8 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i8));
                String str2 = HttpUrl.FRAGMENT_ENCODE_SET;
                if (uri == null) {
                    str = HttpUrl.FRAGMENT_ENCODE_SET;
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                if (this.f7811h != null) {
                    str2 = ", hasExtras";
                }
                return AbstractC0068h.m152l(sb, str2, "}");
            default:
                return super.toString();
        }
    }

    public C1880f(C1880f c1880f) {
        ClipData clipData = c1880f.f7807d;
        clipData.getClass();
        this.f7807d = clipData;
        int i7 = c1880f.f7808e;
        if (i7 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i7 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f7808e = i7;
        int i8 = c1880f.f7809f;
        if ((i8 & 1) == i8) {
            this.f7809f = i8;
            this.f7810g = c1880f.f7810g;
            this.f7811h = c1880f.f7811h;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i8) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
