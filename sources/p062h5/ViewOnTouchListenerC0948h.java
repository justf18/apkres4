package p062h5;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.h */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0948h implements View.OnTouchListener {

    /* renamed from: c */
    public final /* synthetic */ int f5411c;

    /* renamed from: d */
    public final /* synthetic */ Object f5412d;

    public /* synthetic */ ViewOnTouchListenerC0948h(int i7, Object obj) {
        this.f5411c = i7;
        this.f5412d = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i7 = this.f5411c;
        Object obj = this.f5412d;
        switch (i7) {
            case 0:
                C0950j c0950j = (C0950j) obj;
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - c0950j.f5424o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        c0950j.f5422m = false;
                    }
                    c0950j.m2659t();
                    c0950j.f5422m = true;
                    c0950j.f5424o = System.currentTimeMillis();
                    break;
                }
                break;
            default:
                SearchView searchView = (SearchView) obj;
                int i8 = SearchView.f3705F;
                if (searchView.m2002h()) {
                    searchView.m2000f();
                    break;
                }
                break;
        }
        return false;
    }
}
