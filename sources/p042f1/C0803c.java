package p042f1;

import p039e6.C0755a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f1.c */
/* loaded from: classes.dex */
public final class C0803c {

    /* renamed from: b */
    public static final C0803c f5055b = new C0803c(new C0755a());

    /* renamed from: a */
    public final C0755a f5056a;

    public C0803c(C0755a c0755a) {
        this.f5056a = c0755a;
        if (Float.isNaN(0.0f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0803c) && this.f5056a.equals(((C0803c) obj).f5056a);
    }

    public final int hashCode() {
        return (this.f5056a.hashCode() + (Float.hashCode(0.0f) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.f5056a + ", steps=0)";
    }
}
