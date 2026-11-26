package p087l;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.t2 */
/* loaded from: classes.dex */
public final class C1317t2 extends TouchDelegate {

    /* renamed from: a */
    public final View f6432a;

    /* renamed from: b */
    public final Rect f6433b;

    /* renamed from: c */
    public final Rect f6434c;

    /* renamed from: d */
    public final Rect f6435d;

    /* renamed from: e */
    public final int f6436e;

    /* renamed from: f */
    public boolean f6437f;

    public C1317t2(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f6436e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f6433b = rect3;
        Rect rect4 = new Rect();
        this.f6435d = rect4;
        Rect rect5 = new Rect();
        this.f6434c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i7 = -scaledTouchSlop;
        rect4.inset(i7, i7);
        rect5.set(rect2);
        this.f6432a = view;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        boolean z7;
        int x5 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z8 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z7 = this.f6437f;
                if (z7 && !this.f6435d.contains(x5, y6)) {
                    z8 = z7;
                    z6 = false;
                }
            } else {
                if (action == 3) {
                    z7 = this.f6437f;
                    this.f6437f = false;
                }
                z6 = true;
                z8 = false;
            }
            z8 = z7;
            z6 = true;
        } else if (this.f6433b.contains(x5, y6)) {
            this.f6437f = true;
            z6 = true;
        } else {
            z6 = true;
            z8 = false;
        }
        if (!z8) {
            return false;
        }
        Rect rect = this.f6434c;
        View view = this.f6432a;
        if (!z6 || rect.contains(x5, y6)) {
            motionEvent.setLocation(x5 - rect.left, y6 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
