package p053g4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.h */
/* loaded from: classes.dex */
public final class C0863h {

    /* renamed from: a */
    public final float f5273a;

    /* renamed from: b */
    public final List f5274b;

    /* renamed from: c */
    public final int f5275c;

    /* renamed from: d */
    public final int f5276d;

    public C0863h(float f7, ArrayList arrayList, int i7, int i8) {
        this.f5273a = f7;
        this.f5274b = Collections.unmodifiableList(arrayList);
        this.f5275c = i7;
        this.f5276d = i8;
    }

    /* renamed from: a */
    public final C0862g m2543a() {
        return (C0862g) this.f5274b.get(this.f5275c);
    }

    /* renamed from: b */
    public final C0862g m2544b() {
        return (C0862g) this.f5274b.get(0);
    }

    /* renamed from: c */
    public final C0862g m2545c() {
        return (C0862g) this.f5274b.get(this.f5276d);
    }

    /* renamed from: d */
    public final C0862g m2546d() {
        return (C0862g) this.f5274b.get(r0.size() - 1);
    }
}
