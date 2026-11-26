package androidx.compose.p008ui.platform;

import java.text.BreakIterator;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.c */
/* loaded from: classes.dex */
public final class C0114c extends AbstractC0109b {

    /* renamed from: e */
    public static C0114c f739e;

    /* renamed from: f */
    public static C0114c f740f;

    /* renamed from: c */
    public final /* synthetic */ int f741c;

    /* renamed from: d */
    public BreakIterator f742d;

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: f */
    public final int[] mo366f(int i7) {
        switch (this.f741c) {
            case 0:
                int length = m370j().length();
                if (length <= 0 || i7 >= length) {
                    return null;
                }
                if (i7 < 0) {
                    i7 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f742d;
                    if (breakIterator == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i7)) {
                        BreakIterator breakIterator2 = this.f742d;
                        if (breakIterator2 == null) {
                            AbstractC2326h.m5102h("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i7);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return m369i(i7, iFollowing);
                    }
                    BreakIterator breakIterator3 = this.f742d;
                    if (breakIterator3 == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    i7 = breakIterator3.following(i7);
                } while (i7 != -1);
                return null;
            default:
                if (m370j().length() <= 0 || i7 >= m370j().length()) {
                    return null;
                }
                if (i7 < 0) {
                    i7 = 0;
                }
                while (!m378p(i7) && (!m378p(i7) || (i7 != 0 && m378p(i7 - 1)))) {
                    BreakIterator breakIterator4 = this.f742d;
                    if (breakIterator4 == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    i7 = breakIterator4.following(i7);
                    if (i7 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f742d;
                if (breakIterator5 == null) {
                    AbstractC2326h.m5102h("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i7);
                if (iFollowing2 == -1 || !m377o(iFollowing2)) {
                    return null;
                }
                return m369i(i7, iFollowing2);
        }
    }

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: l */
    public final int[] mo372l(int i7) {
        switch (this.f741c) {
            case 0:
                int length = m370j().length();
                if (length <= 0 || i7 <= 0) {
                    return null;
                }
                if (i7 > length) {
                    i7 = length;
                }
                do {
                    BreakIterator breakIterator = this.f742d;
                    if (breakIterator == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i7)) {
                        BreakIterator breakIterator2 = this.f742d;
                        if (breakIterator2 == null) {
                            AbstractC2326h.m5102h("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i7);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return m369i(iPreceding, i7);
                    }
                    BreakIterator breakIterator3 = this.f742d;
                    if (breakIterator3 == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    i7 = breakIterator3.preceding(i7);
                } while (i7 != -1);
                return null;
            default:
                int length2 = m370j().length();
                if (length2 <= 0 || i7 <= 0) {
                    return null;
                }
                if (i7 > length2) {
                    i7 = length2;
                }
                while (i7 > 0 && !m378p(i7 - 1) && !m377o(i7)) {
                    BreakIterator breakIterator4 = this.f742d;
                    if (breakIterator4 == null) {
                        AbstractC2326h.m5102h("impl");
                        throw null;
                    }
                    i7 = breakIterator4.preceding(i7);
                    if (i7 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f742d;
                if (breakIterator5 == null) {
                    AbstractC2326h.m5102h("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i7);
                if (iPreceding2 == -1 || !m378p(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !m378p(iPreceding2 - 1)) {
                    return m369i(iPreceding2, i7);
                }
                return null;
        }
    }

    /* renamed from: n */
    public final void m376n(String str) {
        switch (this.f741c) {
            case 0:
                this.f728a = str;
                BreakIterator breakIterator = this.f742d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    AbstractC2326h.m5102h("impl");
                    throw null;
                }
            default:
                this.f728a = str;
                BreakIterator breakIterator2 = this.f742d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    AbstractC2326h.m5102h("impl");
                    throw null;
                }
        }
    }

    /* renamed from: o */
    public boolean m377o(int i7) {
        if (i7 <= 0 || !m378p(i7 - 1)) {
            return false;
        }
        return i7 == m370j().length() || !m378p(i7);
    }

    /* renamed from: p */
    public boolean m378p(int i7) {
        if (i7 < 0 || i7 >= m370j().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m370j().codePointAt(i7));
    }
}
