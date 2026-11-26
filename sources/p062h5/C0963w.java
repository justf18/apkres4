package p062h5;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.w */
/* loaded from: classes.dex */
public final class C0963w implements TextWatcher {

    /* renamed from: c */
    public final /* synthetic */ int f5510c;

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f5511d;

    public /* synthetic */ C0963w(ViewGroup viewGroup, int i7) {
        this.f5510c = i7;
        this.f5511d = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f5510c) {
            case 0:
                TextInputLayout textInputLayout = (TextInputLayout) this.f5511d;
                textInputLayout.m2059u(!textInputLayout.f3863B0, false);
                if (textInputLayout.f3908m) {
                    textInputLayout.m2052n(editable);
                }
                if (textInputLayout.f3924u) {
                    textInputLayout.m2060v(editable);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        int i10 = this.f5510c;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        switch (this.f5510c) {
            case 0:
                break;
            case 1:
                SearchView searchView = (SearchView) this.f5511d;
                Editable text = searchView.f436r.getText();
                searchView.f428a0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.m239v(!zIsEmpty);
                int i10 = 8;
                if (searchView.f427W && !searchView.f420P && zIsEmpty) {
                    searchView.f441w.setVisibility(8);
                    i10 = 0;
                }
                searchView.f443y.setVisibility(i10);
                searchView.m235r();
                searchView.m238u();
                charSequence.toString();
                break;
            default:
                ((com.google.android.material.search.SearchView) this.f5511d).f3721m.setVisibility(charSequence.length() > 0 ? 0 : 8);
                break;
        }
    }

    /* renamed from: a */
    private final void m2695a(Editable editable) {
    }

    /* renamed from: b */
    private final void m2696b(Editable editable) {
    }

    /* renamed from: c */
    private final void m2697c(int i7, int i8, int i9, CharSequence charSequence) {
    }

    /* renamed from: d */
    private final void m2698d(int i7, int i8, int i9, CharSequence charSequence) {
    }

    /* renamed from: e */
    private final void m2699e(int i7, int i8, int i9, CharSequence charSequence) {
    }

    /* renamed from: f */
    private final void m2700f(int i7, int i8, int i9, CharSequence charSequence) {
    }
}
