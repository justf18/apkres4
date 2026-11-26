package p018c2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c2.b */
/* loaded from: classes.dex */
public final class C0550b extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f3015a;

    /* renamed from: b */
    public final /* synthetic */ ImageFilterView f3016b;

    public /* synthetic */ C0550b(ImageFilterView imageFilterView, int i7) {
        this.f3015a = i7;
        this.f3016b = imageFilterView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f3015a) {
            case 0:
                ImageFilterView imageFilterView = this.f3016b;
                outline.setRoundRect(0, 0, imageFilterView.getWidth(), imageFilterView.getHeight(), (Math.min(r9, r10) * imageFilterView.f1151k) / 2.0f);
                break;
            default:
                ImageFilterView imageFilterView2 = this.f3016b;
                outline.setRoundRect(0, 0, imageFilterView2.getWidth(), imageFilterView2.getHeight(), imageFilterView2.f1152l);
                break;
        }
    }
}
