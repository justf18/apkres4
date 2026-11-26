package p053g4;

import com.google.android.material.carousel.CarouselLayoutManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.e */
/* loaded from: classes.dex */
public final class C0860e {

    /* renamed from: a */
    public final int f5255a;

    /* renamed from: b */
    public final /* synthetic */ int f5256b;

    /* renamed from: c */
    public final /* synthetic */ CarouselLayoutManager f5257c;

    public C0860e(int i7) {
        this.f5255a = i7;
    }

    /* renamed from: a */
    public final int m2534a() {
        switch (this.f5256b) {
            case 0:
                return this.f5257c.f2131o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f5257c;
                return carouselLayoutManager.f2131o - carouselLayoutManager.m1344B();
        }
    }

    /* renamed from: b */
    public final int m2535b() {
        switch (this.f5256b) {
            case 0:
                return this.f5257c.m1345C();
            default:
                return 0;
        }
    }

    /* renamed from: c */
    public final int m2536c() {
        switch (this.f5256b) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f5257c;
                return carouselLayoutManager.f2130n - carouselLayoutManager.m1346D();
            default:
                return this.f5257c.f2130n;
        }
    }

    /* renamed from: d */
    public final int m2537d() {
        switch (this.f5256b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f5257c;
                if (carouselLayoutManager.m1909O0()) {
                    return carouselLayoutManager.f2130n;
                }
                return 0;
        }
    }

    /* renamed from: e */
    public final int m2538e() {
        switch (this.f5256b) {
            case 0:
                return 0;
            default:
                return this.f5257c.m1347E();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0860e(CarouselLayoutManager carouselLayoutManager, int i7) {
        this(1);
        this.f5256b = i7;
        switch (i7) {
            case 1:
                this.f5257c = carouselLayoutManager;
                this(0);
                break;
            default:
                this.f5257c = carouselLayoutManager;
                break;
        }
    }
}
