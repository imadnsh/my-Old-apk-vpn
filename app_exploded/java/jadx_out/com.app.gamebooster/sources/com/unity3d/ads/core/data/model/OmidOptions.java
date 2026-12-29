package com.unity3d.ads.core.data.model;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EnumC8226uH;
import p000.EnumC8690As0;
import p000.EnumC9105Ij1;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013Jb\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b0\u0010\u0013¨\u00061"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/OmidOptions;", "", "", "isolateVerificationScripts", "LIj1;", "impressionOwner", "videoEventsOwner", "", "customReferenceData", "LAs0;", "impressionType", "LuH;", "creativeType", "mediaEventsOwner", "<init>", "(ZLIj1;LIj1;Ljava/lang/String;LAs0;LuH;LIj1;)V", "component1", "()Z", "component2", "()LIj1;", "component3", "component4", "()Ljava/lang/String;", "component5", "()LAs0;", "component6", "()LuH;", "component7", "copy", "(ZLIj1;LIj1;Ljava/lang/String;LAs0;LuH;LIj1;)Lcom/unity3d/ads/core/data/model/OmidOptions;", "toString", "", "hashCode", "()I", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "Z", "getIsolateVerificationScripts", "LIj1;", "getImpressionOwner", "getVideoEventsOwner", "Ljava/lang/String;", "getCustomReferenceData", "LAs0;", "getImpressionType", "LuH;", "getCreativeType", "getMediaEventsOwner", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class OmidOptions {
    private final EnumC8226uH creativeType;
    private final String customReferenceData;
    private final EnumC9105Ij1 impressionOwner;
    private final EnumC8690As0 impressionType;
    private final boolean isolateVerificationScripts;
    private final EnumC9105Ij1 mediaEventsOwner;
    private final EnumC9105Ij1 videoEventsOwner;

    public OmidOptions() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ OmidOptions copy$default(OmidOptions omidOptions, boolean z, EnumC9105Ij1 enumC9105Ij1, EnumC9105Ij1 enumC9105Ij12, String str, EnumC8690As0 enumC8690As0, EnumC8226uH enumC8226uH, EnumC9105Ij1 enumC9105Ij13, int i, Object obj) {
        if ((i & 1) != 0) {
            z = omidOptions.isolateVerificationScripts;
        }
        if ((i & 2) != 0) {
            enumC9105Ij1 = omidOptions.impressionOwner;
        }
        if ((i & 4) != 0) {
            enumC9105Ij12 = omidOptions.videoEventsOwner;
        }
        if ((i & 8) != 0) {
            str = omidOptions.customReferenceData;
        }
        if ((i & 16) != 0) {
            enumC8690As0 = omidOptions.impressionType;
        }
        if ((i & 32) != 0) {
            enumC8226uH = omidOptions.creativeType;
        }
        if ((i & 64) != 0) {
            enumC9105Ij13 = omidOptions.mediaEventsOwner;
        }
        EnumC8226uH enumC8226uH2 = enumC8226uH;
        EnumC9105Ij1 enumC9105Ij14 = enumC9105Ij13;
        EnumC8690As0 enumC8690As02 = enumC8690As0;
        EnumC9105Ij1 enumC9105Ij15 = enumC9105Ij12;
        return omidOptions.copy(z, enumC9105Ij1, enumC9105Ij15, str, enumC8690As02, enumC8226uH2, enumC9105Ij14);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    /* renamed from: component2, reason: from getter */
    public final EnumC9105Ij1 getImpressionOwner() {
        return this.impressionOwner;
    }

    /* renamed from: component3, reason: from getter */
    public final EnumC9105Ij1 getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    /* renamed from: component5, reason: from getter */
    public final EnumC8690As0 getImpressionType() {
        return this.impressionType;
    }

    /* renamed from: component6, reason: from getter */
    public final EnumC8226uH getCreativeType() {
        return this.creativeType;
    }

    /* renamed from: component7, reason: from getter */
    public final EnumC9105Ij1 getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final OmidOptions copy(boolean isolateVerificationScripts, EnumC9105Ij1 impressionOwner, EnumC9105Ij1 videoEventsOwner, String customReferenceData, EnumC8690As0 impressionType, EnumC8226uH creativeType, EnumC9105Ij1 mediaEventsOwner) {
        return new OmidOptions(isolateVerificationScripts, impressionOwner, videoEventsOwner, customReferenceData, impressionType, creativeType, mediaEventsOwner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmidOptions)) {
            return false;
        }
        OmidOptions omidOptions = (OmidOptions) other;
        return this.isolateVerificationScripts == omidOptions.isolateVerificationScripts && this.impressionOwner == omidOptions.impressionOwner && this.videoEventsOwner == omidOptions.videoEventsOwner && AbstractC10379bz0.m10859k(this.customReferenceData, omidOptions.customReferenceData) && this.impressionType == omidOptions.impressionType && this.creativeType == omidOptions.creativeType && this.mediaEventsOwner == omidOptions.mediaEventsOwner;
    }

    public final EnumC8226uH getCreativeType() {
        return this.creativeType;
    }

    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public final EnumC9105Ij1 getImpressionOwner() {
        return this.impressionOwner;
    }

    public final EnumC8690As0 getImpressionType() {
        return this.impressionType;
    }

    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    public final EnumC9105Ij1 getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final EnumC9105Ij1 getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isolateVerificationScripts) * 31;
        EnumC9105Ij1 enumC9105Ij1 = this.impressionOwner;
        int hashCode2 = (hashCode + (enumC9105Ij1 == null ? 0 : enumC9105Ij1.hashCode())) * 31;
        EnumC9105Ij1 enumC9105Ij12 = this.videoEventsOwner;
        int hashCode3 = (hashCode2 + (enumC9105Ij12 == null ? 0 : enumC9105Ij12.hashCode())) * 31;
        String str = this.customReferenceData;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        EnumC8690As0 enumC8690As0 = this.impressionType;
        int hashCode5 = (hashCode4 + (enumC8690As0 == null ? 0 : enumC8690As0.hashCode())) * 31;
        EnumC8226uH enumC8226uH = this.creativeType;
        int hashCode6 = (hashCode5 + (enumC8226uH == null ? 0 : enumC8226uH.hashCode())) * 31;
        EnumC9105Ij1 enumC9105Ij13 = this.mediaEventsOwner;
        return hashCode6 + (enumC9105Ij13 != null ? enumC9105Ij13.hashCode() : 0);
    }

    public String toString() {
        return "OmidOptions(isolateVerificationScripts=" + this.isolateVerificationScripts + ", impressionOwner=" + this.impressionOwner + ", videoEventsOwner=" + this.videoEventsOwner + ", customReferenceData=" + this.customReferenceData + ", impressionType=" + this.impressionType + ", creativeType=" + this.creativeType + ", mediaEventsOwner=" + this.mediaEventsOwner + ')';
    }

    public OmidOptions(boolean z, EnumC9105Ij1 enumC9105Ij1, EnumC9105Ij1 enumC9105Ij12, String str, EnumC8690As0 enumC8690As0, EnumC8226uH enumC8226uH, EnumC9105Ij1 enumC9105Ij13) {
        this.isolateVerificationScripts = z;
        this.impressionOwner = enumC9105Ij1;
        this.videoEventsOwner = enumC9105Ij12;
        this.customReferenceData = str;
        this.impressionType = enumC8690As0;
        this.creativeType = enumC8226uH;
        this.mediaEventsOwner = enumC9105Ij13;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ OmidOptions(boolean r2, p000.EnumC9105Ij1 r3, p000.EnumC9105Ij1 r4, java.lang.String r5, p000.EnumC8690As0 r6, p000.EnumC8226uH r7, p000.EnumC9105Ij1 r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L5
            r2 = 0
        L5:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            if (r10 == 0) goto L10
            r4 = r0
        L10:
            r10 = r9 & 8
            if (r10 == 0) goto L15
            r5 = r0
        L15:
            r10 = r9 & 16
            if (r10 == 0) goto L1a
            r6 = r0
        L1a:
            r10 = r9 & 32
            if (r10 == 0) goto L1f
            r7 = r0
        L1f:
            r9 = r9 & 64
            if (r9 == 0) goto L2c
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L34
        L2c:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L34:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.model.OmidOptions.<init>(boolean, Ij1, Ij1, java.lang.String, As0, uH, Ij1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
