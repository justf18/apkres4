package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.o */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC0075o implements InterfaceExecutorC0074n, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: d */
    public Runnable f149d;

    /* renamed from: f */
    public final /* synthetic */ ComponentActivity f151f;

    /* renamed from: c */
    public final long f148c = SystemClock.uptimeMillis() + 10000;

    /* renamed from: e */
    public boolean f150e = false;

    public ViewTreeObserverOnDrawListenerC0075o(ComponentActivity componentActivity) {
        this.f151f = componentActivity;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f149d = runnable;
        View decorView = this.f151f.getWindow().getDecorView();
        if (!this.f150e) {
            decorView.postOnAnimation(new RunnableC0064d(1, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // androidx.activity.InterfaceExecutorC0074n
    /* renamed from: m */
    public final void mo160m(View view) {
        if (this.f150e) {
            return;
        }
        this.f150e = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z6;
        Runnable runnable = this.f149d;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f148c) {
                this.f150e = false;
                this.f151f.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f149d = null;
        C0077q c0077q = this.f151f.mFullyDrawnReporter;
        synchronized (c0077q.f152a) {
            z6 = c0077q.f153b;
        }
        if (z6) {
            this.f150e = false;
            this.f151f.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f151f.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
