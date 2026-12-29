package p000;

import com.app.gamebooster.turbomodule.speedtest.NativeSpeedTestModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5126m4;
import com.ironsource.C5216o9;
import com.speedchecker.android.sdk.Public.Model.SCellInfo;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F61 {
    /* renamed from: a */
    public static void m2087a(SpeedTestResult speedTestResult) {
        AbstractC10379bz0.m10865q(speedTestResult, "result");
        NativeSpeedTestModule nativeSpeedTestModule = NativeSpeedTestModule.instance;
        if (nativeSpeedTestModule == null || ((BaseJavaModule) nativeSpeedTestModule).mEventEmitterCallback == null) {
            return;
        }
        Server server = speedTestResult.getServer();
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("downloadSpeed", speedTestResult.getDownloadSpeed().floatValue());
        createMap.putDouble("uploadSpeed", speedTestResult.getUploadSpeed().floatValue());
        Integer ping = speedTestResult.getPing();
        AbstractC10379bz0.m10864p(ping, "getPing(...)");
        createMap.putInt("ping", ping.intValue());
        String str = server.Domain;
        if (str == null) {
            str = "";
        }
        createMap.putString(C5126m4.j.f36009D, str);
        String str2 = server.Location.CountryCode;
        if (str2 == null) {
            str2 = "";
        }
        createMap.putString(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, str2);
        String cityName = speedTestResult.getCityName();
        if (cityName == null) {
            cityName = "";
        }
        createMap.putString("cityName", cityName);
        String str3 = server.Location.Country;
        if (str3 == null) {
            str3 = "";
        }
        createMap.putString(C5216o9.f36910i, str3);
        String str4 = server.Location.City;
        createMap.putString("city", str4 != null ? str4 : "");
        List<SCellInfo> list = speedTestResult.getsCellInfoList();
        AbstractC10379bz0.m10864p(list, "getsCellInfoList(...)");
        List<SCellInfo> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((SCellInfo) it.next()).getType());
        }
        createMap.putArray("connectionsType", Arguments.fromList(arrayList));
        createMap.putNull("networkType");
        nativeSpeedTestModule.emitOnSpeedTestFinished(createMap);
    }
}
