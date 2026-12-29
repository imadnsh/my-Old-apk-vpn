package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4846 {

    /* renamed from: ｋ */
    public final C4425 f34359;

    /* renamed from: ﾇ */
    public final C4589 f34360;

    /* renamed from: ﾒ */
    public final C4640 f34361;

    /* renamed from: ﻛ */
    public static final Charset f34358 = Charset.forName(StringFog.decrypt("YpuZ2Es=\n", "N8/f9XMVBAU=\n"));

    /* renamed from: ﻐ */
    public static final Charset f34357 = Charset.forName(StringFog.decrypt("mLHOR4QVKtI=\n", "zeLjBtdWY5s=\n"));

    public C4846(C4640 c4640, C4589 c4589, C4425 c4425) {
        this.f34361 = c4640;
        this.f34360 = c4589;
        this.f34359 = c4425;
    }

    /* renamed from: ﾒ */
    public final byte[] m21039(String str, String str2, long j, C4274 c4274) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put(StringFog.decrypt("n7Hcg1Kset+uvt8=\n", "+t+48z3FFKs=\n"), str);
            jsonObjectInit.put(StringFog.decrypt("5Fm62s1DHvv4Uw==\n", "lz3RjKgxbZI=\n"), this.f34359.f32822);
            jsonObjectInit.put(StringFog.decrypt("jK2T6WFmfuyF\n", "7d3joAUuH58=\n"), this.f34359.f32821);
            jsonObjectInit.put(StringFog.decrypt("aDlj8EaUnj5+\n", "GlwShSPn6nc=\n"), str2);
            jsonObjectInit.put(StringFog.decrypt("+aneOx5l7hv9\n", "jcCzXm0Rj3Y=\n"), j);
            jsonObjectInit.put(StringFog.decrypt("wxhXJbxtMNDTME8hvGw=\n", "qnYjQNsfWaQ=\n"), c4274.m20722());
            return jsonObjectInit.toString().getBytes(f34358);
        } catch (Exception e) {
            throw new RuntimeException(StringFog.decrypt("0EcPY7WH7yf5BgR6uY+rc9dnIi+asIAd\n", "liZmD9Djz1M=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public static byte[] m21038(long j, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 20 + bArr2.length + 2 + bArr3.length + 4 + bArr4.length);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.write(StringFog.decrypt("iSnqDA==\n", "3GiuXSiBzuY=\n").getBytes(f34357));
            dataOutputStream.writeByte(1);
            dataOutputStream.writeShort(1);
            dataOutputStream.writeLong(j);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(bArr.length);
            dataOutputStream.write(bArr);
            dataOutputStream.writeByte(bArr2.length);
            dataOutputStream.write(bArr2);
            dataOutputStream.writeShort(bArr3.length);
            dataOutputStream.write(bArr3);
            dataOutputStream.writeInt(bArr4.length);
            dataOutputStream.write(bArr4);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(StringFog.decrypt("20sMj7rIEw/yChaGrcVSF/RQAMO6wkUe8UUVhg==\n", "nSpl49+sM3s=\n"), e);
        }
    }
}
