package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.a0 */
/* loaded from: classes.dex */
public final class C0217a0 extends SpannableStringBuilder {

    /* renamed from: c */
    public final Class f1395c;

    /* renamed from: d */
    public final ArrayList f1396d;

    public C0217a0(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f1396d = new ArrayList();
        AbstractC1593j.m3777k("watcherClass cannot be null", cls);
        this.f1395c = cls;
    }

    /* renamed from: a */
    public final void m799a() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1396d;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((C0246z) arrayList.get(i7)).f1468d.incrementAndGet();
            i7++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m800b() {
        m803e();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1396d;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((C0246z) arrayList.get(i7)).onTextChanged(this, 0, length(), length());
            i7++;
        }
    }

    /* renamed from: c */
    public final C0246z m801c(Object obj) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1396d;
            if (i7 >= arrayList.size()) {
                return null;
            }
            C0246z c0246z = (C0246z) arrayList.get(i7);
            if (c0246z.f1467c == obj) {
                return c0246z;
            }
            i7++;
        }
    }

    /* renamed from: d */
    public final boolean m802d(Object obj) {
        if (obj != null) {
            return this.f1395c == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i7, int i8) {
        super.delete(i7, i8);
        return this;
    }

    /* renamed from: e */
    public final void m803e() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1396d;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((C0246z) arrayList.get(i7)).f1468d.decrementAndGet();
            i7++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C0246z c0246zM801c;
        if (m802d(obj) && (c0246zM801c = m801c(obj)) != null) {
            obj = c0246zM801c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C0246z c0246zM801c;
        if (m802d(obj) && (c0246zM801c = m801c(obj)) != null) {
            obj = c0246zM801c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C0246z c0246zM801c;
        if (m802d(obj) && (c0246zM801c = m801c(obj)) != null) {
            obj = c0246zM801c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i7, int i8, Class cls) {
        if (this.f1395c != cls) {
            return super.getSpans(i7, i8, cls);
        }
        C0246z[] c0246zArr = (C0246z[]) super.getSpans(i7, i8, C0246z.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, c0246zArr.length);
        for (int i9 = 0; i9 < c0246zArr.length; i9++) {
            objArr[i9] = c0246zArr[i9].f1467c;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i7, CharSequence charSequence) {
        super.insert(i7, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i7, int i8, Class cls) {
        if (cls == null || this.f1395c == cls) {
            cls = C0246z.class;
        }
        return super.nextSpanTransition(i7, i8, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        C0246z c0246zM801c;
        if (m802d(obj)) {
            c0246zM801c = m801c(obj);
            if (c0246zM801c != null) {
                obj = c0246zM801c;
            }
        } else {
            c0246zM801c = null;
        }
        super.removeSpan(obj);
        if (c0246zM801c != null) {
            this.f1396d.remove(c0246zM801c);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i7, int i8, CharSequence charSequence) {
        replace(i7, i8, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i7, int i8, int i9) {
        if (m802d(obj)) {
            C0246z c0246z = new C0246z(obj);
            this.f1396d.add(c0246z);
            obj = c0246z;
        }
        super.setSpan(obj, i7, i8, i9);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i7, int i8) {
        return new C0217a0(this.f1395c, this, i7, i8);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i7, int i8) {
        super.delete(i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i7, CharSequence charSequence) {
        super.insert(i7, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i7, int i8, CharSequence charSequence, int i9, int i10) {
        replace(i7, i8, charSequence, i9, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i7, CharSequence charSequence, int i8, int i9) {
        super.insert(i7, charSequence, i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i7, int i8, CharSequence charSequence) {
        m799a();
        super.replace(i7, i8, charSequence);
        m803e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c7) {
        super.append(c7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i7, CharSequence charSequence, int i8, int i9) {
        super.insert(i7, charSequence, i8, i9);
        return this;
    }

    public C0217a0(Class cls, C0217a0 c0217a0, int i7, int i8) {
        super(c0217a0, i7, i8);
        this.f1396d = new ArrayList();
        AbstractC1593j.m3777k("watcherClass cannot be null", cls);
        this.f1395c = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c7) {
        super.append(c7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c7) {
        super.append(c7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i7, int i8, CharSequence charSequence, int i9, int i10) {
        m799a();
        super.replace(i7, i8, charSequence, i9, i10);
        m803e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i7, int i8) {
        super.append(charSequence, i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i7, int i8) {
        super.append(charSequence, i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i7, int i8) {
        super.append(charSequence, i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i7) {
        super.append(charSequence, obj, i7);
        return this;
    }
}
