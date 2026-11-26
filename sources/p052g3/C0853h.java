package p052g3;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import androidx.emoji2.text.AbstractC0229i;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.h */
/* loaded from: classes.dex */
public final class C0853h extends AbstractC0229i {

    /* renamed from: a */
    public final /* synthetic */ int f5234a = 0;

    /* renamed from: b */
    public final WeakReference f5235b;

    public C0853h(EditText editText) {
        this.f5235b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.AbstractC0229i
    /* renamed from: a */
    public void mo825a() {
        switch (this.f5234a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f5235b.get();
                if (switchCompat != null) {
                    switchCompat.m244c();
                    break;
                }
                break;
        }
    }

    @Override // androidx.emoji2.text.AbstractC0229i
    /* renamed from: b */
    public final void mo826b() {
        switch (this.f5234a) {
            case 0:
                C0854i.m2532a((EditText) this.f5235b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f5235b.get();
                if (switchCompat != null) {
                    switchCompat.m244c();
                    break;
                }
                break;
        }
    }

    public C0853h(SwitchCompat switchCompat) {
        this.f5235b = new WeakReference(switchCompat);
    }
}
