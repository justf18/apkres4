package p087l;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.w1 */
/* loaded from: classes.dex */
public final class C1328w1 extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ int f6473a;

    /* renamed from: b */
    public final /* synthetic */ Object f6474b;

    public /* synthetic */ C1328w1(int i7, Object obj) {
        this.f6473a = i7;
        this.f6474b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f6473a) {
            case 0:
                C1340z1 c1340z1 = (C1340z1) this.f6474b;
                if (c1340z1.f6494B.isShowing()) {
                    c1340z1.mo2993e();
                    break;
                }
                break;
            default:
                ViewOnClickListenerC1325v2 viewOnClickListenerC1325v2 = (ViewOnClickListenerC1325v2) this.f6474b;
                viewOnClickListenerC1325v2.f9040c = true;
                viewOnClickListenerC1325v2.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f6473a) {
            case 0:
                ((C1340z1) this.f6474b).dismiss();
                break;
            default:
                ViewOnClickListenerC1325v2 viewOnClickListenerC1325v2 = (ViewOnClickListenerC1325v2) this.f6474b;
                viewOnClickListenerC1325v2.f9040c = false;
                viewOnClickListenerC1325v2.notifyDataSetInvalidated();
                break;
        }
    }
}
