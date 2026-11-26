package p151t2;

import android.content.ClipData;
import android.view.PointerIcon;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC1915p0 {
    /* renamed from: a */
    public static void m4374a(View view) {
        view.cancelDragAndDrop();
    }

    /* renamed from: b */
    public static void m4375b(View view) {
        view.dispatchFinishTemporaryDetach();
    }

    /* renamed from: c */
    public static void m4376c(View view) {
        view.dispatchStartTemporaryDetach();
    }

    /* renamed from: d */
    public static void m4377d(View view, PointerIcon pointerIcon) {
        view.setPointerIcon(pointerIcon);
    }

    /* renamed from: e */
    public static boolean m4378e(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i7) {
        return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i7);
    }

    /* renamed from: f */
    public static void m4379f(View view, View.DragShadowBuilder dragShadowBuilder) {
        view.updateDragShadow(dragShadowBuilder);
    }
}
