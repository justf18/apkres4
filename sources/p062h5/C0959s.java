package p062h5;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import p087l.C1266j0;
import p087l.C1340z1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.s */
/* loaded from: classes.dex */
public final class C0959s implements AdapterView.OnItemClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f5492c;

    /* renamed from: d */
    public final /* synthetic */ Object f5493d;

    public /* synthetic */ C0959s(int i7, Object obj) {
        this.f5492c = i7;
        this.f5493d = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        switch (this.f5492c) {
            case 0:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) this.f5493d;
                C1340z1 c1340z1 = materialAutoCompleteTextView.f3849g;
                MaterialAutoCompleteTextView.m2037a(materialAutoCompleteTextView, i7 < 0 ? !c1340z1.f6494B.isShowing() ? null : c1340z1.f6497e.getSelectedItem() : materialAutoCompleteTextView.getAdapter().getItem(i7));
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i7 < 0) {
                        view = !c1340z1.f6494B.isShowing() ? null : c1340z1.f6497e.getSelectedView();
                        i7 = !c1340z1.f6494B.isShowing() ? -1 : c1340z1.f6497e.getSelectedItemPosition();
                        j7 = !c1340z1.f6494B.isShowing() ? Long.MIN_VALUE : c1340z1.f6497e.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(c1340z1.f6497e, view, i7, j7);
                }
                c1340z1.dismiss();
                break;
            case 1:
                C1266j0 c1266j0 = (C1266j0) this.f5493d;
                AppCompatSpinner appCompatSpinner = c1266j0.f6289I;
                appCompatSpinner.setSelection(i7);
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i7, c1266j0.f6286F.getItemId(i7));
                }
                c1266j0.dismiss();
                break;
            default:
                ((SearchView) this.f5493d).m231n(i7);
                break;
        }
    }
}
