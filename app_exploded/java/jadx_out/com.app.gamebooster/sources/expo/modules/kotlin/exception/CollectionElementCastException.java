package expo.modules.kotlin.exception;

import com.facebook.react.bridge.ReadableType;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC14176zF0;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lexpo/modules/kotlin/exception/CollectionElementCastException;", "Lexpo/modules/kotlin/exception/DecoratedException;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CollectionElementCastException extends DecoratedException {
    public CollectionElementCastException(InterfaceC14176zF0 interfaceC14176zF0, InterfaceC14176zF0 interfaceC14176zF02, String str, CodedException codedException) {
        super("Cannot cast '" + str + "' to '" + interfaceC14176zF02 + "' required by the collection of type: '" + interfaceC14176zF0 + "'.", codedException);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionElementCastException(InterfaceC14176zF0 interfaceC14176zF0, InterfaceC14176zF0 interfaceC14176zF02, ReadableType readableType, CodedException codedException) {
        this(interfaceC14176zF0, interfaceC14176zF02, readableType.name(), codedException);
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "collectionType");
        AbstractC10379bz0.m10865q(interfaceC14176zF02, "elementType");
        AbstractC10379bz0.m10865q(readableType, "providedType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionElementCastException(InterfaceC14176zF0 interfaceC14176zF0, InterfaceC14176zF0 interfaceC14176zF02, XD0 xd0, CodedException codedException) {
        this(interfaceC14176zF0, interfaceC14176zF02, xd0.toString(), codedException);
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "collectionType");
        AbstractC10379bz0.m10865q(interfaceC14176zF02, "elementType");
        AbstractC10379bz0.m10865q(xd0, "providedType");
    }
}
