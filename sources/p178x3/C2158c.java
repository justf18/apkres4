package p178x3;

import android.util.Property;
import android.view.ViewGroup;
import com.sekolah.cbt.R;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.c */
/* loaded from: classes.dex */
public final class C2158c extends Property {

    /* renamed from: a */
    public static final C2158c f8736a = new C2158c(Float.class, "childrenAlpha");

    @Override // android.util.Property
    public final Object get(Object obj) {
        Float f7 = (Float) ((ViewGroup) obj).getTag(R.id.mtrl_internal_children_alpha_tag);
        return f7 != null ? f7 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        Float f7 = (Float) obj2;
        float fFloatValue = f7.floatValue();
        viewGroup.setTag(R.id.mtrl_internal_children_alpha_tag, f7);
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            viewGroup.getChildAt(i7).setAlpha(fFloatValue);
        }
    }
}
