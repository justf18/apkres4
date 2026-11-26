package p087l;

import androidx.appcompat.widget.Toolbar;
import p080k.C1159o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.c3 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1234c3 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6232c;

    /* renamed from: d */
    public final /* synthetic */ Toolbar f6233d;

    public /* synthetic */ RunnableC1234c3(Toolbar toolbar, int i7) {
        this.f6232c = i7;
        this.f6233d = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6232c) {
            case 0:
                C1249f3 c1249f3 = this.f6233d.f508O;
                C1159o c1159o = c1249f3 == null ? null : c1249f3.f6246d;
                if (c1159o != null) {
                    c1159o.collapseActionView();
                    break;
                }
                break;
            default:
                this.f6233d.m259n();
                break;
        }
    }
}
