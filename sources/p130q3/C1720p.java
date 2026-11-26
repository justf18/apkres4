package p130q3;

import android.view.View;
import androidx.activity.AbstractC0068h;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.p */
/* loaded from: classes.dex */
public final class C1720p {

    /* renamed from: b */
    public final View f7392b;

    /* renamed from: a */
    public final HashMap f7391a = new HashMap();

    /* renamed from: c */
    public final ArrayList f7393c = new ArrayList();

    public C1720p(View view) {
        this.f7392b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1720p)) {
            return false;
        }
        C1720p c1720p = (C1720p) obj;
        return this.f7392b == c1720p.f7392b && this.f7391a.equals(c1720p.f7391a);
    }

    public final int hashCode() {
        return this.f7391a.hashCode() + (this.f7392b.hashCode() * 31);
    }

    public final String toString() {
        String strM150j = AbstractC0068h.m150j(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f7392b + "\n", "    values:");
        HashMap map = this.f7391a;
        for (String str : map.keySet()) {
            strM150j = strM150j + "    " + str + ": " + map.get(str) + "\n";
        }
        return strM150j;
    }
}
