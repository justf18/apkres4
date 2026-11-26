package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.C0085g;
import androidx.activity.result.InterfaceC0081c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p016c.C0546a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.i */
/* loaded from: classes.dex */
public final class RunnableC0069i implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f139c;

    /* renamed from: d */
    public final /* synthetic */ int f140d;

    /* renamed from: e */
    public final /* synthetic */ Object f141e;

    /* renamed from: f */
    public final /* synthetic */ Object f142f;

    public /* synthetic */ RunnableC0069i(C0070j c0070j, int i7, Object obj, int i8) {
        this.f139c = i8;
        this.f141e = c0070j;
        this.f140d = i7;
        this.f142f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0081c interfaceC0081c;
        switch (this.f139c) {
            case 0:
                C0070j c0070j = (C0070j) this.f141e;
                Object obj = ((C0546a) this.f142f).f3012a;
                String str = (String) c0070j.f169a.get(Integer.valueOf(this.f140d));
                if (str != null) {
                    C0085g c0085g = (C0085g) c0070j.f173e.get(str);
                    if (c0085g != null && (interfaceC0081c = c0085g.f165a) != null) {
                        if (c0070j.f172d.remove(str)) {
                            interfaceC0081c.mo170a(obj);
                            break;
                        }
                    } else {
                        c0070j.f175g.remove(str);
                        c0070j.f174f.put(str, obj);
                        break;
                    }
                }
                break;
            case 1:
                ((C0070j) this.f141e).m172a(this.f140d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f142f));
                break;
            case 2:
                ((BottomSheetBehavior) this.f141e).m1864L((View) this.f142f, this.f140d, false);
                break;
            default:
                ((TextView) this.f142f).setTypeface((Typeface) this.f141e, this.f140d);
                break;
        }
    }

    public RunnableC0069i(TextView textView, Typeface typeface, int i7) {
        this.f139c = 3;
        this.f142f = textView;
        this.f141e = typeface;
        this.f140d = i7;
    }

    public RunnableC0069i(BottomSheetBehavior bottomSheetBehavior, View view, int i7) {
        this.f139c = 2;
        this.f141e = bottomSheetBehavior;
        this.f142f = view;
        this.f140d = i7;
    }
}
