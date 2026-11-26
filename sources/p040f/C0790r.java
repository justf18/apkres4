package p040f;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.compose.p008ui.platform.C0170o2;
import java.util.WeakHashMap;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.r */
/* loaded from: classes.dex */
public final class C0790r extends AbstractC1593j {

    /* renamed from: k */
    public final /* synthetic */ int f4968k;

    /* renamed from: l */
    public final /* synthetic */ Object f4969l;

    public /* synthetic */ C0790r(int i7, Object obj) {
        this.f4968k = i7;
        this.f4969l = obj;
    }

    @Override // p151t2.InterfaceC1890h1
    /* renamed from: a */
    public final void mo2354a() {
        int i7 = this.f4968k;
        Object obj = this.f4969l;
        switch (i7) {
            case 0:
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = ((RunnableC0788p) obj).f4965d;
                layoutInflaterFactory2C0798z.f5048x.setAlpha(1.0f);
                layoutInflaterFactory2C0798z.f5001A.m4268d(null);
                layoutInflaterFactory2C0798z.f5001A = null;
                break;
            case 1:
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z2 = (LayoutInflaterFactory2C0798z) obj;
                layoutInflaterFactory2C0798z2.f5048x.setAlpha(1.0f);
                layoutInflaterFactory2C0798z2.f5001A.m4268d(null);
                layoutInflaterFactory2C0798z2.f5001A = null;
                break;
            default:
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z3 = (LayoutInflaterFactory2C0798z) ((C0170o2) obj).f863e;
                layoutInflaterFactory2C0798z3.f5048x.setVisibility(8);
                PopupWindow popupWindow = layoutInflaterFactory2C0798z3.f5049y;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C0798z3.f5048x.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0798z3.f5048x.getParent();
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1903l0.m4323c(view);
                }
                layoutInflaterFactory2C0798z3.f5048x.m196e();
                layoutInflaterFactory2C0798z3.f5001A.m4268d(null);
                layoutInflaterFactory2C0798z3.f5001A = null;
                ViewGroup viewGroup = layoutInflaterFactory2C0798z3.f5003C;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                AbstractC1903l0.m4323c(viewGroup);
                break;
        }
    }

    @Override // p121p1.AbstractC1593j, p151t2.InterfaceC1890h1
    /* renamed from: c */
    public void mo2387c() {
        int i7 = this.f4968k;
        Object obj = this.f4969l;
        switch (i7) {
            case 0:
                ((RunnableC0788p) obj).f4965d.f5048x.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) obj;
                layoutInflaterFactory2C0798z.f5048x.setVisibility(0);
                if (layoutInflaterFactory2C0798z.f5048x.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0798z.f5048x.getParent();
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1903l0.m4323c(view);
                    break;
                }
                break;
        }
    }
}
