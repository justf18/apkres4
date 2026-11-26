package p152t3;

import android.view.View;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t3.b */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1948b implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f7898c;

    /* renamed from: d */
    public final /* synthetic */ PagerTabStrip f7899d;

    public /* synthetic */ ViewOnClickListenerC1948b(PagerTabStrip pagerTabStrip, int i7) {
        this.f7898c = i7;
        this.f7899d = pagerTabStrip;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f7898c) {
            case 0:
                this.f7899d.f2240c.setCurrentItem(r2.getCurrentItem() - 1);
                break;
            default:
                ViewPager viewPager = this.f7899d.f2240c;
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
                break;
        }
    }
}
