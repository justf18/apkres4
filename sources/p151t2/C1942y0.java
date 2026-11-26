package p151t2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.y0 */
/* loaded from: classes.dex */
public final class C1942y0 {

    /* renamed from: d */
    public static final ArrayList f7882d = new ArrayList();

    /* renamed from: a */
    public WeakHashMap f7883a;

    /* renamed from: b */
    public SparseArray f7884b;

    /* renamed from: c */
    public WeakReference f7885c;

    /* renamed from: a */
    public final View m4457a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f7883a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewM4457a = m4457a(viewGroup.getChildAt(childCount));
                if (viewM4457a != null) {
                    return viewM4457a;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
