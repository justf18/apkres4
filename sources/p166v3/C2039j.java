package p166v3;

import android.view.View;
import androidx.emoji2.text.C0245y;
import androidx.viewpager2.widget.ViewPager2;
import p158u2.InterfaceC2005y;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.j */
/* loaded from: classes.dex */
public final class C2039j implements InterfaceC2005y {

    /* renamed from: c */
    public final /* synthetic */ int f8087c;

    /* renamed from: d */
    public final /* synthetic */ C0245y f8088d;

    public /* synthetic */ C2039j(C0245y c0245y, int i7) {
        this.f8087c = i7;
        this.f8088d = c0245y;
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public final boolean mo77d(View view) {
        switch (this.f8087c) {
            case 0:
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = (ViewPager2) this.f8088d.f1466f;
                if (viewPager2.f2309t) {
                    viewPager2.m1414c(currentItem, true);
                    break;
                }
                break;
            default:
                int currentItem2 = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager22 = (ViewPager2) this.f8088d.f1466f;
                if (viewPager22.f2309t) {
                    viewPager22.m1414c(currentItem2, true);
                    break;
                }
                break;
        }
        return true;
    }
}
