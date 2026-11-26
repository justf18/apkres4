package p040f;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import p048g.AbstractC0836a;
import p072j.C1088e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.x */
/* loaded from: classes.dex */
public final class C0796x extends ContentFrameLayout {

    /* renamed from: k */
    public final /* synthetic */ LayoutInflaterFactory2C0798z f4980k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0796x(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, C1088e c1088e) {
        super(c1088e);
        this.f4980k = layoutInflaterFactory2C0798z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f4980k.m2415u(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if (x5 < -5 || y6 < -5 || x5 > getWidth() + 5 || y6 > getHeight() + 5) {
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4980k;
                layoutInflaterFactory2C0798z.m2414s(layoutInflaterFactory2C0798z.m2420z(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i7) {
        setBackgroundDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }
}
