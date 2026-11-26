package androidx.emoji2.text;

import android.text.TextUtils;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.s */
/* loaded from: classes.dex */
public final class C0239s implements InterfaceC0238r {

    /* renamed from: c */
    public final /* synthetic */ int f1438c;

    /* renamed from: d */
    public final String f1439d;

    public /* synthetic */ C0239s(String str, int i7) {
        this.f1438c = i7;
        this.f1439d = str;
    }

    @Override // androidx.emoji2.text.InterfaceC0238r
    /* renamed from: h */
    public boolean mo598h(CharSequence charSequence, int i7, int i8, C0219b0 c0219b0) {
        if (!TextUtils.equals(charSequence.subSequence(i7, i8), this.f1439d)) {
            return true;
        }
        c0219b0.f1400c = (c0219b0.f1400c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f1438c) {
            case 1:
                return "<" + this.f1439d + '>';
            default:
                return super.toString();
        }
    }

    @Override // androidx.emoji2.text.InterfaceC0238r
    /* renamed from: c */
    public Object mo594c() {
        return this;
    }
}
