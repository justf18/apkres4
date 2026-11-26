package p166v3;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.f */
/* loaded from: classes.dex */
public final class C2035f extends AbstractC2038i {

    /* renamed from: a */
    public final /* synthetic */ int f8084a;

    /* renamed from: b */
    public final Object f8085b;

    public /* synthetic */ C2035f(ViewPager2 viewPager2, int i7) {
        this.f8084a = i7;
        this.f8085b = viewPager2;
    }

    @Override // p166v3.AbstractC2038i
    /* renamed from: a */
    public void mo4600a(int i7) {
        switch (this.f8084a) {
            case 0:
                if (i7 == 0) {
                    ((ViewPager2) this.f8085b).m1415d();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) this.f8085b;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        ((AbstractC2038i) obj).mo4600a(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
        }
    }

    @Override // p166v3.AbstractC2038i
    /* renamed from: b */
    public void mo4601b(int i7, float f7, int i8) {
        switch (this.f8084a) {
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) this.f8085b;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        ((AbstractC2038i) obj).mo4601b(i7, f7, i8);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
            default:
                return;
        }
    }

    @Override // p166v3.AbstractC2038i
    /* renamed from: c */
    public final void mo4602c(int i7) {
        switch (this.f8084a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f8085b;
                if (viewPager2.f2295f != i7) {
                    viewPager2.f2295f = i7;
                    viewPager2.f2311v.m894c();
                    return;
                }
                return;
            case 1:
                ViewPager2 viewPager22 = (ViewPager2) this.f8085b;
                viewPager22.clearFocus();
                if (viewPager22.hasFocus()) {
                    viewPager22.f2301l.requestFocus(2);
                    return;
                }
                return;
            default:
                try {
                    ArrayList arrayList = (ArrayList) this.f8085b;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        ((AbstractC2038i) obj).mo4602c(i7);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
        }
    }

    public C2035f() {
        this.f8084a = 2;
        this.f8085b = new ArrayList(3);
    }
}
