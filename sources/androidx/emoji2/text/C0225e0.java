package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p015b5.C0525f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.e0 */
/* loaded from: classes.dex */
public final class C0225e0 implements Spannable {

    /* renamed from: c */
    public boolean f1409c = false;

    /* renamed from: d */
    public Spannable f1410d;

    public C0225e0(Spannable spannable) {
        this.f1410d = spannable;
    }

    /* renamed from: a */
    public final void m809a() {
        Spannable spannable = this.f1410d;
        if (!this.f1409c) {
            if ((Build.VERSION.SDK_INT < 28 ? new C0525f(4) : new C0223d0(4)).mo808n(spannable)) {
                this.f1410d = new SpannableString(spannable);
            }
        }
        this.f1409c = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i7) {
        return this.f1410d.charAt(i7);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1410d.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1410d.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1410d.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1410d.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1410d.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i7, int i8, Class cls) {
        return this.f1410d.getSpans(i7, i8, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1410d.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i7, int i8, Class cls) {
        return this.f1410d.nextSpanTransition(i7, i8, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m809a();
        this.f1410d.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i7, int i8, int i9) {
        m809a();
        this.f1410d.setSpan(obj, i7, i8, i9);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i7, int i8) {
        return this.f1410d.subSequence(i7, i8);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1410d.toString();
    }
}
