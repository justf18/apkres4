package p087l;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.y1 */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1336y1 implements View.OnTouchListener {

    /* renamed from: c */
    public final /* synthetic */ C1340z1 f6479c;

    public ViewOnTouchListenerC1336y1(C1340z1 c1340z1) {
        this.f6479c = c1340z1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1340z1 c1340z1 = this.f6479c;
        RunnableC1324v1 runnableC1324v1 = c1340z1.f6512t;
        Handler handler = c1340z1.f6516x;
        C1334y c1334y = c1340z1.f6494B;
        int action = motionEvent.getAction();
        int x5 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (action == 0 && c1334y != null && c1334y.isShowing() && x5 >= 0 && x5 < c1334y.getWidth() && y6 >= 0 && y6 < c1334y.getHeight()) {
            handler.postDelayed(runnableC1324v1, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(runnableC1324v1);
        return false;
    }
}
