package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6282f;
import java.lang.reflect.Field;
import kotlin.Metadata;
import p000.G60;
import p000.H60;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\b0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;", "LH60;", "Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;", "uiHelper", "<init>", "(Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;)V", "Ljava/lang/reflect/Field;", C6282f.f42590e, "", "translateNameInternal", "(Ljava/lang/reflect/Field;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "translateDefault", "translateName", "Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SerializationFieldNamingStrategy implements H60 {
    private final SerializationFieldNamingStrategyUiHelper uiHelper;

    public SerializationFieldNamingStrategy(SerializationFieldNamingStrategyUiHelper serializationFieldNamingStrategyUiHelper) {
        this.uiHelper = serializationFieldNamingStrategyUiHelper;
    }

    private final String translateDefault(Field f) {
        return G60.f4778b.translateName(f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01a7, code lost:
    
        if (r0.equals("webPurchaseUrl") == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r0.equals("snapshotAt") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        if (r0.equals("webPurchaseUrl") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0117, code lost:
    
        if (r0.equals("snapshotAt") == false) goto L93;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String translateNameInternal(java.lang.reflect.Field r10) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.SerializationFieldNamingStrategy.translateNameInternal(java.lang.reflect.Field):java.lang.String");
    }

    @Override // p000.H60
    public String translateName(Field f) {
        String translateNameOrSkip;
        SerializationFieldNamingStrategyUiHelper serializationFieldNamingStrategyUiHelper = this.uiHelper;
        return (serializationFieldNamingStrategyUiHelper == null || (translateNameOrSkip = serializationFieldNamingStrategyUiHelper.translateNameOrSkip(f)) == null) ? translateNameInternal(f) : translateNameOrSkip;
    }
}
