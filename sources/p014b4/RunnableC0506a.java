package p014b4;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;
import p075j2.AbstractC1120c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0506a implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f2861c;

    /* renamed from: d */
    public final /* synthetic */ View f2862d;

    public /* synthetic */ RunnableC0506a(int i7, View view) {
        this.f2861c = i7;
        this.f2862d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f2861c;
        View view = this.f2862d;
        switch (i7) {
            case 0:
                int i8 = BottomAppBar.f3152x0;
                view.requestLayout();
                break;
            case 1:
                ((InputMethodManager) AbstractC1120c.m2977b(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
        }
    }
}
