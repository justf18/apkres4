package p001a0;

import androidx.emoji2.text.C0241u;
import okhttp3.HttpUrl;
import p012b2.C0482g0;
import p187z.C2267r1;
import p193z5.AbstractC2332n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.v */
/* loaded from: classes.dex */
public abstract class AbstractC0022v {

    /* renamed from: a */
    public final int f42a;

    /* renamed from: b */
    public final int f43b;

    public AbstractC0022v(int i7, int i8) {
        this.f42a = i7;
        this.f43b = i8;
    }

    /* renamed from: a */
    public abstract void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0);

    /* renamed from: b */
    public String mo97b(int i7) {
        return "IntParameter(" + i7 + ')';
    }

    /* renamed from: c */
    public String mo98c(int i7) {
        return "ObjectParameter(" + i7 + ')';
    }

    public final String toString() {
        String strM5094b = AbstractC2332n.m5105a(getClass()).m5094b();
        return strM5094b == null ? HttpUrl.FRAGMENT_ENCODE_SET : strM5094b;
    }

    public /* synthetic */ AbstractC0022v(int i7, int i8, int i9) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? 0 : i8);
    }
}
