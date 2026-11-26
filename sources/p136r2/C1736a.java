package p136r2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r2.a */
/* loaded from: classes.dex */
public final class C1736a {

    /* renamed from: e */
    public static final byte[] f7433e = new byte[1792];

    /* renamed from: a */
    public final CharSequence f7434a;

    /* renamed from: b */
    public final int f7435b;

    /* renamed from: c */
    public int f7436c;

    /* renamed from: d */
    public char f7437d;

    static {
        for (int i7 = 0; i7 < 1792; i7++) {
            f7433e[i7] = Character.getDirectionality(i7);
        }
    }

    public C1736a(CharSequence charSequence) {
        this.f7434a = charSequence;
        this.f7435b = charSequence.length();
    }

    /* renamed from: a */
    public final byte m4038a() {
        int i7 = this.f7436c - 1;
        CharSequence charSequence = this.f7434a;
        char cCharAt = charSequence.charAt(i7);
        this.f7437d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f7436c);
            this.f7436c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f7436c--;
        char c7 = this.f7437d;
        return c7 < 1792 ? f7433e[c7] : Character.getDirectionality(c7);
    }
}
