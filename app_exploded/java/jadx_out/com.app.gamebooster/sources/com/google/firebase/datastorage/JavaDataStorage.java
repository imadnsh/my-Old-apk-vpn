package com.google.firebase.datastorage;

import android.content.Context;
import android.os.Process;
import androidx.datastore.core.CorruptionException;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.datastorage.JavaDataStorage;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10356br1;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13881xT1;
import p000.C10037Zq1;
import p000.C12505p00;
import p000.C9017Gt1;
import p000.I31;
import p000.IF1;
import p000.InterfaceC11238hD1;
import p000.InterfaceC12711qF0;
import p000.InterfaceC1284TJ;
import p000.T41;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00122\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R%\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m32050d2 = {"Lcom/google/firebase/datastorage/JavaDataStorage;", "", "Landroid/content/Context;", "context", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LZq1;", "key", "defaultValue", "getSync", "(LZq1;Ljava/lang/Object;)Ljava/lang/Object;", "", "contains", "(LZq1;)Z", "value", "Lbr1;", "putSync", "(LZq1;Ljava/lang/Object;)Lbr1;", "", "getAllSync", "()Ljava/util/Map;", "Lkotlin/Function1;", "LI31;", "LTi2;", "transform", "editSync", "(Lkotlin/jvm/functions/Function1;)Lbr1;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "editLock", "Ljava/lang/ThreadLocal;", "LTJ;", "dataStore$delegate", "LhD1;", "getDataStore", "(Landroid/content/Context;)LTJ;", "dataStore", "LTJ;", "com.google.firebase-firebase-common"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JavaDataStorage {
    static final /* synthetic */ InterfaceC12711qF0[] $$delegatedProperties = {IF1.f6249a.mo3775i(new C9017Gt1("dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", JavaDataStorage.class))};
    private final Context context;
    private final InterfaceC1284TJ dataStore;

    /* renamed from: dataStore$delegate, reason: from kotlin metadata */
    private final InterfaceC11238hD1 dataStore;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    public JavaDataStorage(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "name");
        this.context = context;
        this.name = str;
        this.editLock = new ThreadLocal<>();
        final int i = 0;
        T41 t41 = new T41(new Function1(this) { // from class: gA0

            /* renamed from: b */
            public final /* synthetic */ JavaDataStorage f45411b;

            {
                this.f45411b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AbstractC10356br1 dataStore_delegate$lambda$0;
                List dataStore_delegate$lambda$1;
                switch (i) {
                    case 0:
                        dataStore_delegate$lambda$0 = JavaDataStorage.dataStore_delegate$lambda$0(this.f45411b, (CorruptionException) obj);
                        return dataStore_delegate$lambda$0;
                    default:
                        dataStore_delegate$lambda$1 = JavaDataStorage.dataStore_delegate$lambda$1(this.f45411b, (Context) obj);
                        return dataStore_delegate$lambda$1;
                }
            }
        }, 26);
        final int i2 = 1;
        this.dataStore = AbstractC10369bv2.m10769H(str, t41, new Function1(this) { // from class: gA0

            /* renamed from: b */
            public final /* synthetic */ JavaDataStorage f45411b;

            {
                this.f45411b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AbstractC10356br1 dataStore_delegate$lambda$0;
                List dataStore_delegate$lambda$1;
                switch (i2) {
                    case 0:
                        dataStore_delegate$lambda$0 = JavaDataStorage.dataStore_delegate$lambda$0(this.f45411b, (CorruptionException) obj);
                        return dataStore_delegate$lambda$0;
                    default:
                        dataStore_delegate$lambda$1 = JavaDataStorage.dataStore_delegate$lambda$1(this.f45411b, (Context) obj);
                        return dataStore_delegate$lambda$1;
                }
            }
        }, null, 8);
        this.dataStore = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10356br1 dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, CorruptionException corruptionException) {
        AbstractC10379bz0.m10865q(corruptionException, "ex");
        AbstractC6925S.m30742A(IF1.f6249a.mo3768b(JavaDataStorage.class).mo8168i(), "CorruptionException in " + javaDataStorage.name + " DataStore running in process " + Process.myPid(), corruptionException);
        return new I31(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context context) {
        AbstractC10379bz0.m10865q(context, "it");
        return Uv2.m7483R(AbstractC13881xT1.m35752a(context, javaDataStorage.name));
    }

    private final InterfaceC1284TJ getDataStore(Context context) {
        return (InterfaceC1284TJ) this.dataStore.getValue(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(C10037Zq1 key) {
        AbstractC10379bz0.m10865q(key, "key");
        return ((Boolean) AbstractC13263th0.m34699T(C12505p00.f54523a, new JavaDataStorage$contains$1(this, key, null))).booleanValue();
    }

    public final AbstractC10356br1 editSync(Function1 transform) {
        AbstractC10379bz0.m10865q(transform, "transform");
        return (AbstractC10356br1) AbstractC13263th0.m34699T(C12505p00.f54523a, new JavaDataStorage$editSync$1(this, transform, null));
    }

    public final Map<C10037Zq1, Object> getAllSync() {
        return (Map) AbstractC13263th0.m34699T(C12505p00.f54523a, new JavaDataStorage$getAllSync$1(this, null));
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(C10037Zq1 key, T defaultValue) {
        AbstractC10379bz0.m10865q(key, "key");
        return (T) AbstractC13263th0.m34699T(C12505p00.f54523a, new JavaDataStorage$getSync$1(this, key, defaultValue, null));
    }

    public final <T> AbstractC10356br1 putSync(C10037Zq1 key, T value) {
        AbstractC10379bz0.m10865q(key, "key");
        return (AbstractC10356br1) AbstractC13263th0.m34699T(C12505p00.f54523a, new JavaDataStorage$putSync$1(this, key, value, null));
    }
}
