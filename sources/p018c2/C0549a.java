package p018c2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterButton;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c2.a */
/* loaded from: classes.dex */
public final class C0549a extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f3013a;

    /* renamed from: b */
    public final /* synthetic */ ImageFilterButton f3014b;

    public /* synthetic */ C0549a(ImageFilterButton imageFilterButton, int i7) {
        this.f3013a = i7;
        this.f3014b = imageFilterButton;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f3013a) {
            case 0:
                ImageFilterButton imageFilterButton = this.f3014b;
                outline.setRoundRect(0, 0, imageFilterButton.getWidth(), imageFilterButton.getHeight(), (Math.min(r9, r10) * imageFilterButton.f1132h) / 2.0f);
                break;
            default:
                ImageFilterButton imageFilterButton2 = this.f3014b;
                outline.setRoundRect(0, 0, imageFilterButton2.getWidth(), imageFilterButton2.getHeight(), imageFilterButton2.f1133i);
                break;
        }
    }
}
