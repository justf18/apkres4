package p080k;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p072j.InterfaceC1086c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.q */
/* loaded from: classes.dex */
public final class C1161q extends FrameLayout implements InterfaceC1086c {

    /* renamed from: c */
    public final CollapsibleActionView f6056c;

    /* JADX WARN: Multi-variable type inference failed */
    public C1161q(View view) {
        super(view.getContext());
        this.f6056c = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // p072j.InterfaceC1086c
    public final void onActionViewCollapsed() {
        this.f6056c.onActionViewCollapsed();
    }

    @Override // p072j.InterfaceC1086c
    public final void onActionViewExpanded() {
        this.f6056c.onActionViewExpanded();
    }
}
