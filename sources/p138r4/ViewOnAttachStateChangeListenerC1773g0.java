package p138r4;

import android.view.View;
import java.util.WeakHashMap;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.g0 */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1773g0 implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
