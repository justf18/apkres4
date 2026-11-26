package p087l;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;
import p025d0.C0683m;
import p040f.C0765d;
import p040f.DialogC0773h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.g0 */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC1251g0 implements InterfaceC1276l0, DialogInterface.OnClickListener {

    /* renamed from: c */
    public DialogC0773h f6249c;

    /* renamed from: d */
    public C1256h0 f6250d;

    /* renamed from: e */
    public CharSequence f6251e;

    /* renamed from: f */
    public final /* synthetic */ AppCompatSpinner f6252f;

    public DialogInterfaceOnClickListenerC1251g0(AppCompatSpinner appCompatSpinner) {
        this.f6252f = appCompatSpinner;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: a */
    public final int mo3161a() {
        return 0;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: b */
    public final boolean mo3162b() {
        DialogC0773h dialogC0773h = this.f6249c;
        if (dialogC0773h != null) {
            return dialogC0773h.isShowing();
        }
        return false;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: d */
    public final Drawable mo3163d() {
        return null;
    }

    @Override // p087l.InterfaceC1276l0
    public final void dismiss() {
        DialogC0773h dialogC0773h = this.f6249c;
        if (dialogC0773h != null) {
            dialogC0773h.dismiss();
            this.f6249c = null;
        }
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: g */
    public final void mo3164g(CharSequence charSequence) {
        this.f6251e = charSequence;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: m */
    public final void mo3169m(int i7, int i8) {
        if (this.f6250d == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.f6252f;
        C0683m c0683m = new C0683m(appCompatSpinner.getPopupContext());
        C0765d c0765d = (C0765d) c0683m.f4317d;
        CharSequence charSequence = this.f6251e;
        if (charSequence != null) {
            c0765d.f4844e = charSequence;
        }
        C1256h0 c1256h0 = this.f6250d;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        c0765d.f4853n = c1256h0;
        c0765d.f4854o = this;
        c0765d.f4857r = selectedItemPosition;
        c0765d.f4856q = true;
        DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        this.f6249c = dialogC0773hM2192b;
        AlertController$RecycleListView alertController$RecycleListView = dialogC0773hM2192b.f4901h.f4875f;
        AbstractC1241e0.m3154d(alertController$RecycleListView, i7);
        AbstractC1241e0.m3153c(alertController$RecycleListView, i8);
        this.f6249c.show();
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: n */
    public final int mo3170n() {
        return 0;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: o */
    public final CharSequence mo3171o() {
        return this.f6251e;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        AppCompatSpinner appCompatSpinner = this.f6252f;
        appCompatSpinner.setSelection(i7);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i7, this.f6250d.getItemId(i7));
        }
        dismiss();
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: p */
    public final void mo3172p(ListAdapter listAdapter) {
        this.f6250d = (C1256h0) listAdapter;
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: i */
    public final void mo3165i(Drawable drawable) {
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: j */
    public final void mo3166j(int i7) {
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: k */
    public final void mo3167k(int i7) {
    }

    @Override // p087l.InterfaceC1276l0
    /* renamed from: l */
    public final void mo3168l(int i7) {
    }
}
