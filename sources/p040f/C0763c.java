package p040f;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.c */
/* loaded from: classes.dex */
public final class C0763c implements AdapterView.OnItemClickListener {

    /* renamed from: c */
    public final /* synthetic */ C0771g f4830c;

    /* renamed from: d */
    public final /* synthetic */ C0765d f4831d;

    public C0763c(C0765d c0765d, C0771g c0771g) {
        this.f4831d = c0765d;
        this.f4830c = c0771g;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        C0765d c0765d = this.f4831d;
        DialogInterface.OnClickListener onClickListener = c0765d.f4854o;
        C0771g c0771g = this.f4830c;
        onClickListener.onClick(c0771g.f4871b, i7);
        if (c0765d.f4856q) {
            return;
        }
        c0771g.f4871b.dismiss();
    }
}
