package p040f;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.compose.p008ui.platform.C0170o2;
import java.lang.ref.WeakReference;
import p072j.AbstractC1085b;
import p072j.C1093j;
import p072j.InterfaceC1084a;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;
import p087l.C1270k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.m0 */
/* loaded from: classes.dex */
public final class C0784m0 extends AbstractC1085b implements InterfaceC1155k {

    /* renamed from: e */
    public final Context f4924e;

    /* renamed from: f */
    public final MenuC1157m f4925f;

    /* renamed from: g */
    public C0170o2 f4926g;

    /* renamed from: h */
    public WeakReference f4927h;

    /* renamed from: i */
    public final /* synthetic */ C0786n0 f4928i;

    public C0784m0(C0786n0 c0786n0, Context context, C0170o2 c0170o2) {
        this.f4928i = c0786n0;
        this.f4924e = context;
        this.f4926g = c0170o2;
        MenuC1157m menuC1157m = new MenuC1157m(context);
        menuC1157m.f6009l = 1;
        this.f4925f = menuC1157m;
        menuC1157m.f6002e = this;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: a */
    public final void mo2356a() {
        C0786n0 c0786n0 = this.f4928i;
        if (c0786n0.f4939i != this) {
            return;
        }
        if (c0786n0.f4946p) {
            c0786n0.f4940j = this;
            c0786n0.f4941k = this.f4926g;
        } else {
            this.f4926g.mo600k(this);
        }
        this.f4926g = null;
        c0786n0.m2372p(false);
        ActionBarContextView actionBarContextView = c0786n0.f4936f;
        if (actionBarContextView.f248m == null) {
            actionBarContextView.m196e();
        }
        c0786n0.f4933c.setHideOnContentScrollEnabled(c0786n0.f4951u);
        c0786n0.f4939i = null;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: b */
    public final View mo2357b() {
        WeakReference weakReference = this.f4927h;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: c */
    public final MenuC1157m mo2358c() {
        return this.f4925f;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: d */
    public final MenuInflater mo2359d() {
        return new C1093j(this.f4924e);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: e */
    public final CharSequence mo2360e() {
        return this.f4928i.f4936f.getSubtitle();
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: f */
    public final CharSequence mo2361f() {
        return this.f4928i.f4936f.getTitle();
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: g */
    public final void mo2362g() {
        if (this.f4928i.f4939i != this) {
            return;
        }
        MenuC1157m menuC1157m = this.f4925f;
        menuC1157m.m3042y();
        try {
            this.f4926g.mo602n(this, menuC1157m);
        } finally {
            menuC1157m.m3041x();
        }
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: h */
    public final boolean mo2363h() {
        return this.f4928i.f4936f.f256u;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: i */
    public final void mo2364i(View view) {
        this.f4928i.f4936f.setCustomView(view);
        this.f4927h = new WeakReference(view);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: j */
    public final void mo2365j(int i7) {
        mo2366l(this.f4928i.f4931a.getResources().getString(i7));
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public final boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        C0170o2 c0170o2 = this.f4926g;
        if (c0170o2 != null) {
            return ((InterfaceC1084a) c0170o2.f862d).mo595d(this, menuItem);
        }
        return false;
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: l */
    public final void mo2366l(CharSequence charSequence) {
        this.f4928i.f4936f.setSubtitle(charSequence);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: m */
    public final void mo2367m(int i7) {
        mo2368n(this.f4928i.f4931a.getResources().getString(i7));
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: n */
    public final void mo2368n(CharSequence charSequence) {
        this.f4928i.f4936f.setTitle(charSequence);
    }

    @Override // p072j.AbstractC1085b
    /* renamed from: o */
    public final void mo2369o(boolean z6) {
        this.f5782d = z6;
        this.f4928i.f4936f.setTitleOptional(z6);
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    public final void mo88p(MenuC1157m menuC1157m) {
        if (this.f4926g == null) {
            return;
        }
        mo2362g();
        C1270k c1270k = this.f4928i.f4936f.f241f;
        if (c1270k != null) {
            c1270k.m3190n();
        }
    }
}
