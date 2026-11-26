package p130q3;

import android.view.ViewGroup;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p126q.C1659f;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.n */
/* loaded from: classes.dex */
public abstract class AbstractC1718n {

    /* renamed from: a */
    public static final C1705a f7385a = new C1705a();

    /* renamed from: b */
    public static final ThreadLocal f7386b = new ThreadLocal();

    /* renamed from: c */
    public static final ArrayList f7387c = new ArrayList();

    /* renamed from: a */
    public static void m4015a(ViewGroup viewGroup, AbstractC1714j abstractC1714j) {
        ArrayList arrayList = f7387c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1900k0.m4316c(viewGroup)) {
            arrayList.add(viewGroup);
            if (abstractC1714j == null) {
                abstractC1714j = f7385a;
            }
            AbstractC1714j abstractC1714jClone = abstractC1714j.clone();
            ArrayList arrayList2 = (ArrayList) m4016b().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList2.get(i7);
                    i7++;
                    ((AbstractC1714j) obj).mo3984t(viewGroup);
                }
            }
            if (abstractC1714jClone != null) {
                abstractC1714jClone.m4008g(viewGroup, true);
            }
            if (viewGroup.getTag(R.id.transition_current_scene) != null) {
                throw new ClassCastException();
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (abstractC1714jClone != null) {
                ViewTreeObserverOnPreDrawListenerC1717m viewTreeObserverOnPreDrawListenerC1717m = new ViewTreeObserverOnPreDrawListenerC1717m();
                viewTreeObserverOnPreDrawListenerC1717m.f7383c = abstractC1714jClone;
                viewTreeObserverOnPreDrawListenerC1717m.f7384d = viewGroup;
                viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1717m);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1717m);
            }
        }
    }

    /* renamed from: b */
    public static C1659f m4016b() {
        C1659f c1659f;
        ThreadLocal threadLocal = f7386b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c1659f = (C1659f) weakReference.get()) != null) {
            return c1659f;
        }
        C1659f c1659f2 = new C1659f(0);
        threadLocal.set(new WeakReference(c1659f2));
        return c1659f2;
    }
}
