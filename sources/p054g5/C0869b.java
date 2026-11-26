package p054g5;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import p152t3.InterfaceC1954h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g5.b */
/* loaded from: classes.dex */
public final class C0869b implements InterfaceC1954h {

    /* renamed from: a */
    public final /* synthetic */ TabLayout f5288a;

    public C0869b(TabLayout tabLayout) {
        this.f5288a = tabLayout;
    }

    @Override // p152t3.InterfaceC1954h
    /* renamed from: c */
    public final void mo2551c(ViewPager viewPager) {
        TabLayout tabLayout = this.f5288a;
        if (tabLayout.f3798Q == viewPager) {
            tabLayout.m2023g();
        }
    }
}
