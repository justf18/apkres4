package com.sekolah.cbt;

import p193z5.C2329k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.h0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0646h0 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4217c = 1;

    /* renamed from: d */
    public final /* synthetic */ long f4218d;

    /* renamed from: e */
    public final /* synthetic */ SubjectSelectionActivity f4219e;

    /* renamed from: f */
    public final /* synthetic */ String f4220f;

    /* renamed from: g */
    public final /* synthetic */ String f4221g;

    /* renamed from: h */
    public final /* synthetic */ String f4222h;

    /* renamed from: i */
    public final /* synthetic */ Object f4223i;

    public /* synthetic */ RunnableC0646h0(long j7, ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, SubjectSelectionActivity subjectSelectionActivity, String str, String str2, String str3) {
        this.f4218d = j7;
        this.f4223i = serverConfig$SupabaseEndpoint;
        this.f4219e = subjectSelectionActivity;
        this.f4220f = str;
        this.f4221g = str2;
        this.f4222h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        switch (this.f4217c) {
            case 0:
                SubjectSelectionActivity.checkSubmissionAndOpen$lambda$9$lambda$7((C2329k) this.f4223i, this.f4219e, this.f4218d, this.f4220f, this.f4221g, this.f4222h);
                break;
            default:
                SubjectSelectionActivity.checkSubmissionAndOpen$lambda$9(this.f4218d, (ServerConfig$SupabaseEndpoint) this.f4223i, this.f4219e, this.f4220f, this.f4221g, this.f4222h);
                break;
        }
    }

    public /* synthetic */ RunnableC0646h0(C2329k c2329k, SubjectSelectionActivity subjectSelectionActivity, long j7, String str, String str2, String str3) {
        this.f4223i = c2329k;
        this.f4219e = subjectSelectionActivity;
        this.f4218d = j7;
        this.f4220f = str;
        this.f4221g = str2;
        this.f4222h = str3;
    }
}
