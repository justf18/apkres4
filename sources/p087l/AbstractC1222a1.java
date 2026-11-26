package p087l;

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.a1 */
/* loaded from: classes.dex */
public abstract class AbstractC1222a1 {
    /* renamed from: a */
    public abstract void mo3131a(StaticLayout.Builder builder, TextView textView);

    /* renamed from: b */
    public boolean mo3132b(TextView textView) {
        Object objInvoke = Boolean.FALSE;
        try {
            objInvoke = C1227b1.m3137d("getHorizontallyScrolling").invoke(textView, null);
        } catch (Exception unused) {
        }
        return ((Boolean) objInvoke).booleanValue();
    }
}
