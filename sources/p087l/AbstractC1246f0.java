package p087l;

import android.content.res.Resources;
import android.widget.ThemedSpinnerAdapter;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC1246f0 {
    /* renamed from: a */
    public static void m3160a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
        if (AbstractC1841b.m4190a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
            return;
        }
        themedSpinnerAdapter.setDropDownViewTheme(theme);
    }
}
