package p072j;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.compose.p008ui.platform.C0170o2;
import java.lang.ref.WeakReference;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;
import p087l.C1270k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.f */
/* loaded from: classes.dex */
public final class C1089f extends AbstractC1085b implements InterfaceC1155k {

    /* renamed from: e */
    public Context f5789e;

    /* renamed from: f */
    public ActionBarContextView f5790f;

    /* renamed from: g */
    public C0170o2 f5791g;

    /* renamed from: h */
    public WeakReference f5792h;

    /* renamed from: i */
    public boolean f5793i;

    /* renamed from: j */
    public MenuC1157m f5794j;

    @Override // p072j.AbstractC1085b
    /* renamed from: a */
    public final void mo2356a() {
        if (this.f5793i) {
            return;
        }
        this.f5793i = true;
        this.f5791g.mo600k(this);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: b */
    public final View mo2357b() {
        WeakReference weakReference = this.f5792h;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: c */
    public final MenuC1157m mo2358c() {
        return this.f5794j;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: d */
    public final MenuInflater mo2359d() {
        return new C1093j(this.f5790f.getContext());
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: e */
    public final CharSequence mo2360e() {
        return this.f5790f.getSubtitle();
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: f */
    public final CharSequence mo2361f() {
        return this.f5790f.getTitle();
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: g */
    public final void mo2362g() {
        this.f5791g.mo602n(this, this.f5794j);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: h */
    public final boolean mo2363h() {
        return this.f5790f.f256u;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: i */
    public final void mo2364i(View view) {
        this.f5790f.setCustomView(view);
        this.f5792h = view != null ? new WeakReference(view) : null;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: j */
    public final void mo2365j(int i7) {
        mo2366l(this.f5789e.getString(i7));
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public final boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        return ((InterfaceC1084a) this.f5791g.f862d).mo595d(this, menuItem);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: l */
    public final void mo2366l(CharSequence charSequence) {
        this.f5790f.setSubtitle(charSequence);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: m */
    public final void mo2367m(int i7) {
        mo2368n(this.f5789e.getString(i7));
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: n */
    public final void mo2368n(CharSequence charSequence) {
        this.f5790f.setTitle(charSequence);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: o */
    public final void mo2369o(boolean z6) {
        this.f5782d = z6;
        this.f5790f.setTitleOptional(z6);
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public final void mo88p(MenuC1157m menuC1157m) {
        mo2362g();
        C1270k c1270k = this.f5790f.f241f;
        if (c1270k != null) {
            c1270k.m3190n();
        }
    }
}
