package p040f;

import android.view.LayoutInflater;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import p009b.InterfaceC0408b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.j */
/* loaded from: classes.dex */
public final class C0777j implements InterfaceC0408b {

    /* renamed from: a */
    public final /* synthetic */ AppCompatActivity f4913a;

    public C0777j(AppCompatActivity appCompatActivity) {
        this.f4913a = appCompatActivity;
    }

    @Override // p009b.InterfaceC0408b
    /* renamed from: a */
    public final void mo140a(ComponentActivity componentActivity) {
        AppCompatActivity appCompatActivity = this.f4913a;
        AbstractC0787o delegate = appCompatActivity.getDelegate();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) delegate;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(layoutInflaterFactory2C0798z.f5037m);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(layoutInflaterFactory2C0798z);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        appCompatActivity.getSavedStateRegistry().m3595a("androidx:appcompat");
        delegate.mo2379c();
    }
}
