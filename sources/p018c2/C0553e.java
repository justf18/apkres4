package p018c2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.MotionLabel;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c2.e */
/* loaded from: classes.dex */
public final class C0553e extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f3026a;

    /* renamed from: b */
    public final /* synthetic */ MotionLabel f3027b;

    public /* synthetic */ C0553e(MotionLabel motionLabel, int i7) {
        this.f3026a = i7;
        this.f3027b = motionLabel;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f3026a) {
            case 0:
                MotionLabel motionLabel = this.f3027b;
                outline.setRoundRect(0, 0, motionLabel.getWidth(), motionLabel.getHeight(), (Math.min(r9, r10) * motionLabel.f1205h) / 2.0f);
                break;
            default:
                MotionLabel motionLabel2 = this.f3027b;
                outline.setRoundRect(0, 0, motionLabel2.getWidth(), motionLabel2.getHeight(), motionLabel2.f1206i);
                break;
        }
    }
}
