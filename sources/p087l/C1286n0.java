package p087l;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import androidx.activity.RunnableC0069i;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p083k2.AbstractC1181b;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.n0 */
/* loaded from: classes.dex */
public final class C1286n0 extends AbstractC1181b {

    /* renamed from: h */
    public final /* synthetic */ int f6353h;

    /* renamed from: i */
    public final /* synthetic */ int f6354i;

    /* renamed from: j */
    public final /* synthetic */ WeakReference f6355j;

    /* renamed from: k */
    public final /* synthetic */ C1311s0 f6356k;

    public C1286n0(C1311s0 c1311s0, int i7, int i8, WeakReference weakReference) {
        this.f6356k = c1311s0;
        this.f6353h = i7;
        this.f6354i = i8;
        this.f6355j = weakReference;
    }

    @Override // p083k2.AbstractC1181b
    /* renamed from: h */
    public final void mo3079h(Typeface typeface) {
        int i7;
        if (Build.VERSION.SDK_INT >= 28 && (i7 = this.f6353h) != -1) {
            typeface = AbstractC1306r0.m3217a(typeface, i7, (this.f6354i & 2) != 0);
        }
        C1311s0 c1311s0 = this.f6356k;
        if (c1311s0.f6422m) {
            c1311s0.f6421l = typeface;
            TextView textView = (TextView) this.f6355j.get();
            if (textView != null) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1900k0.m4315b(textView)) {
                    textView.post(new RunnableC0069i(textView, typeface, c1311s0.f6419j));
                } else {
                    textView.setTypeface(typeface, c1311s0.f6419j);
                }
            }
        }
    }

    @Override // p083k2.AbstractC1181b
    /* renamed from: g */
    public final void mo3078g(int i7) {
    }
}
