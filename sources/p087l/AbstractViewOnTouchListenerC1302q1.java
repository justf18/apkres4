package p087l;

import android.view.View;
import android.view.ViewConfiguration;
import p080k.InterfaceC1146d0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.q1 */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1302q1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: c */
    public final float f6394c;

    /* renamed from: d */
    public final int f6395d;

    /* renamed from: e */
    public final int f6396e;

    /* renamed from: f */
    public final View f6397f;

    /* renamed from: g */
    public RunnableC1297p1 f6398g;

    /* renamed from: h */
    public RunnableC1297p1 f6399h;

    /* renamed from: i */
    public boolean f6400i;

    /* renamed from: j */
    public int f6401j;

    /* renamed from: k */
    public final int[] f6402k = new int[2];

    public AbstractViewOnTouchListenerC1302q1(View view) {
        this.f6397f = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f6394c = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f6395d = tapTimeout;
        this.f6396e = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* renamed from: a */
    public final void m3216a() {
        RunnableC1297p1 runnableC1297p1 = this.f6399h;
        View view = this.f6397f;
        if (runnableC1297p1 != null) {
            view.removeCallbacks(runnableC1297p1);
        }
        RunnableC1297p1 runnableC1297p12 = this.f6398g;
        if (runnableC1297p12 != null) {
            view.removeCallbacks(runnableC1297p12);
        }
    }

    /* renamed from: b */
    public abstract InterfaceC1146d0 mo2989b();

    /* renamed from: c */
    public abstract boolean mo2990c();

    /* renamed from: d */
    public boolean mo2991d() {
        InterfaceC1146d0 interfaceC1146d0Mo2989b = mo2989b();
        if (interfaceC1146d0Mo2989b == null || !interfaceC1146d0Mo2989b.mo2992b()) {
            return true;
        }
        interfaceC1146d0Mo2989b.dismiss();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.AbstractViewOnTouchListenerC1302q1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f6400i = false;
        this.f6401j = -1;
        RunnableC1297p1 runnableC1297p1 = this.f6398g;
        if (runnableC1297p1 != null) {
            this.f6397f.removeCallbacks(runnableC1297p1);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
