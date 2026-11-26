package p087l;

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.z0 */
/* loaded from: classes.dex */
public final class C1339z0 extends C1335y0 {
    @Override // p087l.C1335y0, p087l.AbstractC1222a1
    /* renamed from: a */
    public void mo3131a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // p087l.AbstractC1222a1
    /* renamed from: b */
    public boolean mo3132b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
