package p192z4;

import android.view.View;
import com.google.android.material.search.SearchView;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC2308b implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f9429c;

    /* renamed from: d */
    public final /* synthetic */ SearchView f9430d;

    public /* synthetic */ ViewOnClickListenerC2308b(SearchView searchView, int i7) {
        this.f9429c = i7;
        this.f9430d = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i7 = this.f9429c;
        SearchView searchView = this.f9430d;
        switch (i7) {
            case 0:
                searchView.f3720l.setText(HttpUrl.FRAGMENT_ENCODE_SET);
                searchView.m2004j();
                break;
            case 1:
                int i8 = SearchView.f3705F;
                searchView.m2006l();
                break;
            default:
                int i9 = SearchView.f3705F;
                searchView.m2001g();
                break;
        }
    }
}
