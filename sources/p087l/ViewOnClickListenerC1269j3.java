package p087l;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p080k.C1139a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.j3 */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1269j3 implements View.OnClickListener {

    /* renamed from: c */
    public final C1139a f6295c;

    /* renamed from: d */
    public final /* synthetic */ C1274k3 f6296d;

    public ViewOnClickListenerC1269j3(C1274k3 c1274k3) {
        this.f6296d = c1274k3;
        Context context = c1274k3.f6324a.getContext();
        CharSequence charSequence = c1274k3.f6331h;
        C1139a c1139a = new C1139a();
        c1139a.f5913e = 4096;
        c1139a.f5915g = 4096;
        c1139a.f5920l = null;
        c1139a.f5921m = null;
        c1139a.f5922n = false;
        c1139a.f5923o = false;
        c1139a.f5924p = 16;
        c1139a.f5917i = context;
        c1139a.f5909a = charSequence;
        this.f6295c = c1139a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C1274k3 c1274k3 = this.f6296d;
        Window.Callback callback = c1274k3.f6334k;
        if (callback == null || !c1274k3.f6335l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f6295c);
    }
}
