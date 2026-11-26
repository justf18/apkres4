package p166v3;

import androidx.emoji2.text.C0245y;
import androidx.recyclerview.widget.AbstractC0362h0;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.e */
/* loaded from: classes.dex */
public final class C2034e extends AbstractC0362h0 {

    /* renamed from: a */
    public final /* synthetic */ int f8082a;

    /* renamed from: b */
    public final /* synthetic */ Object f8083b;

    public /* synthetic */ C2034e(int i7, Object obj) {
        this.f8082a = i7;
        this.f8083b = obj;
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: a */
    public final void mo1293a() {
        switch (this.f8082a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f8083b;
                viewPager2.f2296g = true;
                viewPager2.f2303n.f8081l = true;
                break;
            default:
                ((C0245y) this.f8083b).m894c();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: b */
    public final void mo1294b(int i7, int i8, Object obj) {
        mo1293a();
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: c */
    public final void mo1295c(int i7, int i8) {
        mo1293a();
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: d */
    public final void mo1296d(int i7, int i8) {
        mo1293a();
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: e */
    public final void mo1297e(int i7, int i8) {
        mo1293a();
    }
}
