package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
public final class RunnableC0100d implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ SearchView.SearchAutoComplete f546c;

    public RunnableC0100d(SearchView.SearchAutoComplete searchAutoComplete) {
        this.f546c = searchAutoComplete;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchView.SearchAutoComplete searchAutoComplete = this.f546c;
        if (searchAutoComplete.f447i) {
            ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
            searchAutoComplete.f447i = false;
        }
    }
}
