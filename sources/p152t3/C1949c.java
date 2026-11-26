package p152t3;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t3.c */
/* loaded from: classes.dex */
public final class C1949c extends DataSetObserver implements InterfaceC1955i, InterfaceC1954h {

    /* renamed from: a */
    public final /* synthetic */ PagerTitleStrip f7900a;

    public C1949c(PagerTitleStrip pagerTitleStrip) {
        this.f7900a = pagerTitleStrip;
    }

    @Override // p152t3.InterfaceC1955i
    /* renamed from: b */
    public final void mo2557b(int i7, float f7) {
        if (f7 > 0.5f) {
            i7++;
        }
        this.f7900a.mo1398c(i7, f7, false);
    }

    @Override // p152t3.InterfaceC1954h
    /* renamed from: c */
    public final void mo2551c(ViewPager viewPager) {
        this.f7900a.m1399a();
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.f7900a;
        int currentItem = pagerTitleStrip.f2240c.getCurrentItem();
        pagerTitleStrip.f2240c.getAdapter();
        pagerTitleStrip.m1400b(currentItem);
        float f7 = pagerTitleStrip.f2245h;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        pagerTitleStrip.mo1398c(pagerTitleStrip.f2240c.getCurrentItem(), f7, true);
    }

    @Override // p152t3.InterfaceC1955i
    /* renamed from: a */
    public final void mo2556a(int i7) {
    }
}
