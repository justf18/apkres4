package p087l;

import android.widget.AbsListView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.x1 */
/* loaded from: classes.dex */
public final class C1332x1 implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ C1340z1 f6478a;

    public C1332x1(C1340z1 c1340z1) {
        this.f6478a = c1340z1;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i7) {
        C1340z1 c1340z1 = this.f6478a;
        RunnableC1324v1 runnableC1324v1 = c1340z1.f6512t;
        C1334y c1334y = c1340z1.f6494B;
        if (i7 != 1 || c1334y.getInputMethodMode() == 2 || c1334y.getContentView() == null) {
            return;
        }
        c1340z1.f6516x.removeCallbacks(runnableC1324v1);
        runnableC1324v1.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i7, int i8, int i9) {
    }
}
