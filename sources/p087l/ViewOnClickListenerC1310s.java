package p087l;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActivityChooserView;
import p080k.MenuC1157m;
import p151t2.AbstractC1872d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.s */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1310s implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* renamed from: c */
    public final /* synthetic */ ActivityChooserView f6409c;

    public ViewOnClickListenerC1310s(ActivityChooserView activityChooserView) {
        this.f6409c = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.f6409c;
        C1305r c1305r = activityChooserView.f298c;
        if (view == activityChooserView.f303h) {
            activityChooserView.m216a();
            c1305r.getClass();
            throw null;
        }
        if (view != activityChooserView.f301f) {
            throw new IllegalArgumentException();
        }
        c1305r.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1270k c1270k;
        MenuC1157m menuC1157m;
        ActivityChooserView activityChooserView = this.f6409c;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.f307l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        AbstractC1872d abstractC1872d = activityChooserView.f304i;
        if (abstractC1872d == null || (c1270k = abstractC1872d.f7801a) == null || (menuC1157m = c1270k.f6300e) == null) {
            return;
        }
        menuC1157m.m3028c(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        ((C1305r) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.f6409c;
        activityChooserView.m216a();
        activityChooserView.f298c.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.f6409c;
        if (view != activityChooserView.f303h) {
            throw new IllegalArgumentException();
        }
        activityChooserView.f298c.getClass();
        throw null;
    }
}
