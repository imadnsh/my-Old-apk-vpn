package com.adapty.internal.data.serialization;

import com.adapty.internal.data.models.BackendError;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C13972y00;
import p000.C14167zB0;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;", "LMB0;", "", "Lcom/adapty/internal/data/models/BackendError$InternalError;", "<init>", "()V", "LPB0;", "jsonElement", "Ljava/lang/reflect/Type;", "type", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/util/Set;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BackendInternalErrorDeserializer implements MB0 {

    @Deprecated
    public static final String CODE = "code";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String ERRORS = "errors";

    @Deprecated
    public static final String ERROR_CODE = "error_code";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;", "", "()V", "CODE", "", "ERRORS", "ERROR_CODE", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // p000.MB0
    public Set<BackendError.InternalError> deserialize(PB0 jsonElement, Type type, LB0 context) {
        Object m34972o;
        Object m34972o2;
        Object m34972o3;
        Object m34972o4;
        Object m34972o5;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        AbstractC10379bz0.m10865q(type, "type");
        AbstractC10379bz0.m10865q(context, "context");
        if (jsonElement instanceof C11071gC0) {
            try {
                m34972o = ((C11071gC0) jsonElement).m29754u("detail");
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            C14167zB0 c14167zB0 = (C14167zB0) m34972o;
            if (c14167zB0 != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c14167zB0.f61712a.iterator();
                while (it.hasNext()) {
                    try {
                        m34972o5 = ((PB0) it.next()).m5557j().m29756w("type").mo5561n();
                    } catch (Throwable th2) {
                        m34972o5 = AbstractC13426uh0.m34972o(th2);
                    }
                    if (m34972o5 instanceof C11411iI1) {
                        m34972o5 = null;
                    }
                    String str = (String) m34972o5;
                    BackendError.InternalError internalError = str != null ? new BackendError.InternalError(str) : null;
                    if (internalError != null) {
                        arrayList.add(internalError);
                    }
                }
                return AbstractC8207tz.m34829y1(arrayList);
            }
            try {
                m34972o2 = ((C11071gC0) jsonElement).m29756w("error_code").mo5561n();
            } catch (Throwable th3) {
                m34972o2 = AbstractC13426uh0.m34972o(th3);
            }
            if (m34972o2 instanceof C11411iI1) {
                m34972o2 = null;
            }
            String str2 = (String) m34972o2;
            if (str2 != null) {
                return AbstractC13019s81.m34095f0(new BackendError.InternalError(str2));
            }
            try {
                m34972o3 = ((C11071gC0) jsonElement).m29754u(ERRORS);
            } catch (Throwable th4) {
                m34972o3 = AbstractC13426uh0.m34972o(th4);
            }
            if (m34972o3 instanceof C11411iI1) {
                m34972o3 = null;
            }
            C14167zB0 c14167zB02 = (C14167zB0) m34972o3;
            if (c14167zB02 != null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = c14167zB02.f61712a.iterator();
                while (it2.hasNext()) {
                    try {
                        m34972o4 = ((PB0) it2.next()).m5557j().m29753t(CODE).mo5561n();
                    } catch (Throwable th5) {
                        m34972o4 = AbstractC13426uh0.m34972o(th5);
                    }
                    if (m34972o4 instanceof C11411iI1) {
                        m34972o4 = null;
                    }
                    String str3 = (String) m34972o4;
                    BackendError.InternalError internalError2 = str3 != null ? new BackendError.InternalError(str3) : null;
                    if (internalError2 != null) {
                        linkedHashSet.add(internalError2);
                    }
                }
                return linkedHashSet;
            }
        }
        return C13972y00.f60869a;
    }
}
