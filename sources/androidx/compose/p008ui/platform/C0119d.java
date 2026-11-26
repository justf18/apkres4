package androidx.compose.p008ui.platform;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.d */
/* loaded from: classes.dex */
public final class C0119d extends AbstractC0109b {

    /* renamed from: c */
    public static C0119d f748c;

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: f */
    public final int[] mo366f(int i7) {
        int length = m370j().length();
        if (length <= 0 || i7 >= length) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < length && m370j().charAt(i7) == '\n' && (m370j().charAt(i7) == '\n' || (i7 != 0 && m370j().charAt(i7 - 1) != '\n'))) {
            i7++;
        }
        if (i7 >= length) {
            return null;
        }
        int i8 = i7 + 1;
        while (i8 < length && !m382n(i8)) {
            i8++;
        }
        return m369i(i7, i8);
    }

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: l */
    public final int[] mo372l(int i7) {
        int length = m370j().length();
        if (length <= 0 || i7 <= 0) {
            return null;
        }
        if (i7 > length) {
            i7 = length;
        }
        while (i7 > 0 && m370j().charAt(i7 - 1) == '\n' && !m382n(i7)) {
            i7--;
        }
        if (i7 <= 0) {
            return null;
        }
        int i8 = i7 - 1;
        while (i8 > 0 && (m370j().charAt(i8) == '\n' || (i8 != 0 && m370j().charAt(i8 - 1) != '\n'))) {
            i8--;
        }
        return m369i(i8, i7);
    }

    /* renamed from: n */
    public final boolean m382n(int i7) {
        if (i7 <= 0 || m370j().charAt(i7 - 1) == '\n') {
            return false;
        }
        return i7 == m370j().length() || m370j().charAt(i7) == '\n';
    }
}
