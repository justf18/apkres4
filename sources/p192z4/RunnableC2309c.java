package p192z4;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import p075j2.AbstractC1120c;
import p151t2.AbstractC1945z0;
import p151t2.C1895i2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.c */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2309c implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f9431c;

    /* renamed from: d */
    public final /* synthetic */ SearchView f9432d;

    public /* synthetic */ RunnableC2309c(SearchView searchView, int i7) {
        this.f9431c = i7;
        this.f9432d = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1895i2 c1895i2M4466h;
        C1895i2 c1895i2M4466h2;
        switch (this.f9431c) {
            case 0:
                SearchView searchView = this.f9432d;
                EditText editText = searchView.f3720l;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.f3707B && (c1895i2M4466h = AbstractC1945z0.m4466h(editText)) != null) {
                    c1895i2M4466h.f7820a.mo3815o0();
                    break;
                } else {
                    ((InputMethodManager) AbstractC1120c.m2977b(editText.getContext(), InputMethodManager.class)).showSoftInput(editText, 1);
                    break;
                }
                break;
            case 1:
                SearchView searchView2 = this.f9432d;
                EditText editText2 = searchView2.f3720l;
                editText2.clearFocus();
                SearchBar searchBar = searchView2.f3730v;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                if (searchView2.f3707B && (c1895i2M4466h2 = AbstractC1945z0.m4466h(editText2)) != null) {
                    c1895i2M4466h2.f7820a.mo3804M(8);
                    break;
                } else {
                    InputMethodManager inputMethodManager = (InputMethodManager) AbstractC1120c.m2977b(editText2.getContext(), InputMethodManager.class);
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                        break;
                    }
                }
                break;
            case 2:
                this.f9432d.m2006l();
                break;
            default:
                this.f9432d.m2004j();
                break;
        }
    }
}
