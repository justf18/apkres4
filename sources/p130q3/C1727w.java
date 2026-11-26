package p130q3;

import android.view.ViewGroup;
import android.view.WindowId;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.w */
/* loaded from: classes.dex */
public final class C1727w {

    /* renamed from: a */
    public final WindowId f7416a;

    public C1727w(ViewGroup viewGroup) {
        this.f7416a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1727w) && ((C1727w) obj).f7416a.equals(this.f7416a);
    }

    public final int hashCode() {
        return this.f7416a.hashCode();
    }
}
