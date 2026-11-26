package p087l;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.m2 */
/* loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC1283m2 implements View.OnFocusChangeListener {

    /* renamed from: c */
    public final /* synthetic */ SearchView f6350c;

    public ViewOnFocusChangeListenerC1283m2(SearchView searchView) {
        this.f6350c = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z6) {
        SearchView searchView = this.f6350c;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f417M;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z6);
        }
    }
}
