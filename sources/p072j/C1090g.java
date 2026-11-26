package p072j;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p080k.MenuC1144c0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j.g */
/* loaded from: classes.dex */
public final class C1090g extends ActionMode {

    /* renamed from: a */
    public final Context f5795a;

    /* renamed from: b */
    public final AbstractC1085b f5796b;

    public C1090g(Context context, AbstractC1085b abstractC1085b) {
        this.f5795a = context;
        this.f5796b = abstractC1085b;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f5796b.mo2356a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f5796b.mo2357b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC1144c0(this.f5795a, this.f5796b.mo2358c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f5796b.mo2359d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f5796b.mo2360e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f5796b.f5781c;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f5796b.mo2361f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f5796b.f5782d;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f5796b.mo2362g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f5796b.mo2363h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f5796b.mo2364i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f5796b.mo2366l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f5796b.f5781c = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f5796b.mo2368n(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z6) {
        this.f5796b.mo2369o(z6);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i7) {
        this.f5796b.mo2365j(i7);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i7) {
        this.f5796b.mo2367m(i7);
    }
}
