package p087l;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p134r.C1732b;
import p151t2.AbstractC1945z0;
import p151t2.C1880f;
import p151t2.InterfaceC1876e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC1221a0 {
    /* renamed from: a */
    public static boolean m3129a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC1876e c1732b;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                c1732b = new C1732b(clipData, 3);
            } else {
                C1880f c1880f = new C1880f();
                c1880f.f7807d = clipData;
                c1880f.f7808e = 3;
                c1732b = c1880f;
            }
            AbstractC1945z0.m4469k(textView, c1732b.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m3130b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC1876e c1732b;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            c1732b = new C1732b(clipData, 3);
        } else {
            C1880f c1880f = new C1880f();
            c1880f.f7807d = clipData;
            c1880f.f7808e = 3;
            c1732b = c1880f;
        }
        AbstractC1945z0.m4469k(view, c1732b.build());
        return true;
    }
}
