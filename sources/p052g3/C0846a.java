package p052g3;

import android.text.Editable;
import androidx.emoji2.text.C0217a0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g3.a */
/* loaded from: classes.dex */
public final class C0846a extends Editable.Factory {

    /* renamed from: a */
    public static final Object f5219a = new Object();

    /* renamed from: b */
    public static volatile C0846a f5220b;

    /* renamed from: c */
    public static Class f5221c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f5221c;
        return cls != null ? new C0217a0(cls, charSequence) : super.newEditable(charSequence);
    }
}
