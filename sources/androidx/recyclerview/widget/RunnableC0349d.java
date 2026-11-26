package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
public final class RunnableC0349d implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f1968c;

    /* renamed from: d */
    public final /* synthetic */ ArrayList f1969d;

    /* renamed from: e */
    public final /* synthetic */ C0367j f1970e;

    public /* synthetic */ RunnableC0349d(C0367j c0367j, ArrayList arrayList, int i7) {
        this.f1968c = i7;
        this.f1970e = c0367j;
        this.f1969d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1968c) {
            case 0:
                ArrayList arrayList = this.f1969d;
                int size = arrayList.size();
                int i7 = 0;
                while (true) {
                    C0367j c0367j = this.f1970e;
                    if (i7 >= size) {
                        arrayList.clear();
                        c0367j.f2028m.remove(arrayList);
                        break;
                    } else {
                        Object obj = arrayList.get(i7);
                        i7++;
                        C0364i c0364i = (C0364i) obj;
                        AbstractC0354e1 abstractC0354e1 = c0364i.f2009a;
                        int i8 = c0364i.f2010b;
                        int i9 = c0364i.f2011c;
                        int i10 = c0364i.f2012d;
                        int i11 = c0364i.f2013e;
                        c0367j.getClass();
                        View view = abstractC0354e1.itemView;
                        int i12 = i10 - i8;
                        int i13 = i11 - i9;
                        if (i12 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i13 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        c0367j.f2031p.add(abstractC0354e1);
                        viewPropertyAnimatorAnimate.setDuration(c0367j.f2048e).setListener(new C0355f(c0367j, abstractC0354e1, i12, view, i13, viewPropertyAnimatorAnimate)).start();
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f1969d;
                int size2 = arrayList2.size();
                int i14 = 0;
                while (true) {
                    C0367j c0367j2 = this.f1970e;
                    if (i14 >= size2) {
                        arrayList2.clear();
                        c0367j2.f2029n.remove(arrayList2);
                        break;
                    } else {
                        Object obj2 = arrayList2.get(i14);
                        i14++;
                        C0361h c0361h = (C0361h) obj2;
                        ArrayList arrayList3 = c0367j2.f2033r;
                        long j7 = c0367j2.f2049f;
                        AbstractC0354e1 abstractC0354e12 = c0361h.f2001a;
                        View view2 = abstractC0354e12 == null ? null : abstractC0354e12.itemView;
                        AbstractC0354e1 abstractC0354e13 = c0361h.f2002b;
                        View view3 = abstractC0354e13 != null ? abstractC0354e13.itemView : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j7);
                            arrayList3.add(c0361h.f2001a);
                            duration.translationX(c0361h.f2005e - c0361h.f2003c);
                            duration.translationY(c0361h.f2006f - c0361h.f2004d);
                            duration.alpha(0.0f).setListener(new C0358g(c0367j2, c0361h, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(c0361h.f2002b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j7).alpha(1.0f).setListener(new C0358g(c0367j2, c0361h, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
            default:
                ArrayList arrayList4 = this.f1969d;
                int size3 = arrayList4.size();
                int i15 = 0;
                while (true) {
                    C0367j c0367j3 = this.f1970e;
                    if (i15 >= size3) {
                        arrayList4.clear();
                        c0367j3.f2027l.remove(arrayList4);
                        break;
                    } else {
                        Object obj3 = arrayList4.get(i15);
                        i15++;
                        AbstractC0354e1 abstractC0354e14 = (AbstractC0354e1) obj3;
                        c0367j3.getClass();
                        View view4 = abstractC0354e14.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        c0367j3.f2030o.add(abstractC0354e14);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(c0367j3.f2046c).setListener(new C0352e(c0367j3, abstractC0354e14, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                }
        }
    }
}
