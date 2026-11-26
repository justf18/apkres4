package p018c2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.MotionButton;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c2.d */
/* loaded from: classes.dex */
public final class C0552d extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f3024a;

    /* renamed from: b */
    public final /* synthetic */ MotionButton f3025b;

    public /* synthetic */ C0552d(MotionButton motionButton, int i7) {
        this.f3024a = i7;
        this.f3025b = motionButton;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f3024a) {
            case 0:
                MotionButton motionButton = this.f3025b;
                outline.setRoundRect(0, 0, motionButton.getWidth(), motionButton.getHeight(), (Math.min(r9, r10) * motionButton.f1173f) / 2.0f);
                break;
            default:
                MotionButton motionButton2 = this.f3025b;
                outline.setRoundRect(0, 0, motionButton2.getWidth(), motionButton2.getHeight(), motionButton2.f1174g);
                break;
        }
    }
}
