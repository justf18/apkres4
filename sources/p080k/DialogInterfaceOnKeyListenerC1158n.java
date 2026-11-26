package p080k;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import p040f.DialogC0773h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.n */
/* loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC1158n implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC1169y {

    /* renamed from: c */
    public SubMenuC1150f0 f6022c;

    /* renamed from: d */
    public DialogC0773h f6023d;

    /* renamed from: e */
    public C1153i f6024e;

    @Override // p080k.InterfaceC1169y
    /* renamed from: a */
    public final void mo75a(MenuC1157m menuC1157m, boolean z6) {
        DialogC0773h dialogC0773h;
        if ((z6 || menuC1157m == this.f6022c) && (dialogC0773h = this.f6023d) != null) {
            dialogC0773h.dismiss();
        }
    }

    @Override // p080k.InterfaceC1169y
    /* renamed from: j */
    public final boolean mo82j(MenuC1157m menuC1157m) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        SubMenuC1150f0 subMenuC1150f0 = this.f6022c;
        C1153i c1153i = this.f6024e;
        if (c1153i.f5990h == null) {
            c1153i.f5990h = new C1152h(c1153i);
        }
        subMenuC1150f0.m3034q(c1153i.f5990h.getItem(i7), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f6024e.mo2995a(this.f6022c, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i7, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC1150f0 subMenuC1150f0 = this.f6022c;
        if (i7 == 82 || i7 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f6023d.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f6023d.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC1150f0.m3028c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC1150f0.performShortcut(i7, keyEvent, 0);
    }
}
