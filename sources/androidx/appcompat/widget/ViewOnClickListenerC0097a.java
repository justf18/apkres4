package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0097a implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ SearchView f544c;

    public ViewOnClickListenerC0097a(SearchView searchView) {
        this.f544c = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SearchView searchView = this.f544c;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f436r;
        if (view == searchView.f440v) {
            searchView.m240w(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.f418N;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.f442x) {
            searchView.m230m();
            return;
        }
        if (view == searchView.f441w) {
            searchView.m234q();
            return;
        }
        if (view != searchView.f443y) {
            if (view == searchAutoComplete) {
                searchView.m229l();
                return;
            }
            return;
        }
        SearchableInfo searchableInfo = searchView.f431d0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    searchView.getContext().startActivity(searchView.m228k(searchView.f415K, searchableInfo));
                }
            } else {
                Intent intent = new Intent(searchView.f414J);
                ComponentName searchActivity = searchableInfo.getSearchActivity();
                intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                searchView.getContext().startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
        }
    }
}
