package p029d4;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.search.SearchBar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import p062h5.C0950j;
import p065i0.AbstractC0992m;
import p101m5.AbstractC1448n;
import p134r.C1732b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p151t2.C1880f;
import p151t2.InterfaceC1876e;
import p158u2.InterfaceC1984d;
import p158u2.InterfaceC2005y;
import p172w2.InterfaceC2084g;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d4.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C0727d implements InterfaceC2005y, InterfaceC1984d, EventListener.Factory {

    /* renamed from: c */
    public final /* synthetic */ int f4638c;

    /* renamed from: d */
    public final /* synthetic */ Object f4639d;

    public /* synthetic */ C0727d(int i7, Object obj) {
        this.f4638c = i7;
        this.f4639d = obj;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object] */
    /* renamed from: a */
    public void m2287a() {
        InterfaceC2212e interfaceC2212e = (InterfaceC2212e) this.f4639d;
        synchronized (AbstractC0992m.f5565b) {
            ?? r22 = AbstractC0992m.f5570g;
            AbstractC2326h.m5099e("<this>", r22);
            ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(r22));
            boolean z6 = false;
            for (Object obj : r22) {
                boolean z7 = true;
                if (!z6 && AbstractC2326h.m5095a(obj, interfaceC2212e)) {
                    z6 = true;
                    z7 = false;
                }
                if (z7) {
                    arrayList.add(obj);
                }
            }
            AbstractC0992m.f5570g = arrayList;
        }
    }

    /* renamed from: b */
    public boolean m2288b(C1732b c1732b, int i7, Bundle bundle) {
        InterfaceC1876e c1732b2;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.f4639d;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 25 && (i7 & 1) != 0) {
            try {
                ((InterfaceC2084g) c1732b.f7427d).mo872g();
                Parcelable parcelable = (Parcelable) ((InterfaceC2084g) c1732b.f7427d).mo870d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        InterfaceC2084g interfaceC2084g = (InterfaceC2084g) c1732b.f7427d;
        ClipData clipData = new ClipData(interfaceC2084g.mo869c(), new ClipData.Item(interfaceC2084g.mo871e()));
        if (i8 >= 31) {
            c1732b2 = new C1732b(clipData, 2);
        } else {
            C1880f c1880f = new C1880f();
            c1880f.f7807d = clipData;
            c1880f.f7808e = 2;
            c1732b2 = c1880f;
        }
        c1732b2.mo4029g(interfaceC2084g.mo873h());
        c1732b2.setExtras(bundle);
        return AbstractC1945z0.m4469k(appCompatEditText, c1732b2.build()) == null;
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return Util.asFactory$lambda$8((EventListener) this.f4639d, call);
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public boolean mo77d(View view) {
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.f4639d;
        int i7 = BottomSheetDragHandleView.f3246o;
        return bottomSheetDragHandleView.m1881b();
    }

    @Override // p158u2.InterfaceC1984d
    public void onTouchExplorationStateChanged(boolean z6) {
        int i7 = this.f4638c;
        Object obj = this.f4639d;
        switch (i7) {
            case 1:
                C0950j c0950j = (C0950j) obj;
                AutoCompleteTextView autoCompleteTextView = c0950j.f5417h;
                if (autoCompleteTextView != null && autoCompleteTextView.getInputType() == 0) {
                    CheckableImageButton checkableImageButton = c0950j.f5457d;
                    int i8 = z6 ? 2 : 1;
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1889h0.m4288s(checkableImageButton, i8);
                    break;
                }
                break;
            default:
                int i9 = SearchBar.f3688o0;
                ((SearchBar) obj).setFocusableInTouchMode(z6);
                break;
        }
    }
}
