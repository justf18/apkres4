package p087l;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.s1 */
/* loaded from: classes.dex */
public final class C1312s1 implements AdapterView.OnItemSelectedListener {

    /* renamed from: c */
    public final /* synthetic */ int f6423c;

    /* renamed from: d */
    public final /* synthetic */ Object f6424d;

    public /* synthetic */ C1312s1(int i7, Object obj) {
        this.f6423c = i7;
        this.f6424d = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i7, long j7) {
        C1287n1 c1287n1;
        switch (this.f6423c) {
            case 0:
                if (i7 != -1 && (c1287n1 = ((C1340z1) this.f6424d).f6497e) != null) {
                    c1287n1.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f6424d).m232o(i7);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i7 = this.f6423c;
    }

    /* renamed from: a */
    private final void m3233a(AdapterView adapterView) {
    }

    /* renamed from: b */
    private final void m3234b(AdapterView adapterView) {
    }
}
