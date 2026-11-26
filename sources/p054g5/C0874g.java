package p054g5;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import p152t3.InterfaceC1955i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g5.g */
/* loaded from: classes.dex */
public final class C0874g implements InterfaceC1955i {

    /* renamed from: a */
    public final WeakReference f5296a;

    /* renamed from: b */
    public int f5297b;

    /* renamed from: c */
    public int f5298c;

    public C0874g(TabLayout tabLayout) {
        this.f5296a = new WeakReference(tabLayout);
    }

    @Override // p152t3.InterfaceC1955i
    /* renamed from: a */
    public final void mo2556a(int i7) {
        this.f5297b = this.f5298c;
        this.f5298c = i7;
        TabLayout tabLayout = (TabLayout) this.f5296a.get();
        if (tabLayout != null) {
            tabLayout.f3802U = this.f5298c;
        }
    }

    @Override // p152t3.InterfaceC1955i
    /* renamed from: b */
    public final void mo2557b(int i7, float f7) {
        boolean z6;
        TabLayout tabLayout = (TabLayout) this.f5296a.get();
        if (tabLayout != null) {
            int i8 = this.f5298c;
            boolean z7 = true;
            if (i8 != 2 || this.f5297b == 1) {
                z6 = true;
            } else {
                z6 = true;
                z7 = false;
            }
            if (i8 == 2 && this.f5297b == 0) {
                z6 = false;
            }
            tabLayout.m2025i(i7, f7, z7, z6, false);
        }
    }
}
