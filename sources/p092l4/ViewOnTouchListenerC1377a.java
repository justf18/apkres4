package p092l4;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l4.a */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1377a implements View.OnTouchListener {

    /* renamed from: c */
    public final Dialog f6593c;

    /* renamed from: d */
    public final int f6594d;

    /* renamed from: e */
    public final int f6595e;

    /* renamed from: f */
    public final int f6596f;

    public ViewOnTouchListenerC1377a(Dialog dialog, Rect rect) {
        this.f6593c = dialog;
        this.f6594d = rect.left;
        this.f6595e = rect.top;
        this.f6596f = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f6594d;
        int width = viewFindViewById.getWidth() + left;
        if (new RectF(left, viewFindViewById.getTop() + this.f6595e, width, viewFindViewById.getHeight() + r4).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i7 = this.f6596f;
            motionEventObtain.setLocation((-i7) - 1, (-i7) - 1);
        }
        view.performClick();
        return this.f6593c.onTouchEvent(motionEventObtain);
    }
}
