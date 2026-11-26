package p087l;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.widget.ScrollingTabContainerView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.j2 */
/* loaded from: classes.dex */
public final class C1268j2 extends BaseAdapter {

    /* renamed from: c */
    public final /* synthetic */ ScrollingTabContainerView f6294c;

    public C1268j2(ScrollingTabContainerView scrollingTabContainerView) {
        this.f6294c = scrollingTabContainerView;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f6294c.f397d.getChildCount();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        ((C1273k2) this.f6294c.f397d.getChildAt(i7)).getClass();
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        if (view != null) {
            getItem(i7);
            throw null;
        }
        getItem(i7);
        ScrollingTabContainerView scrollingTabContainerView = this.f6294c;
        new C1273k2(scrollingTabContainerView, scrollingTabContainerView.getContext());
        throw null;
    }
}
