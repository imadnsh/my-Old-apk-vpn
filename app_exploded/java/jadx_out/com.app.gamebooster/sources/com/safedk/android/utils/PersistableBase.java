package com.safedk.android.utils;

import android.provider.Settings;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.safedk.android.SafeDK;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class PersistableBase implements InterfaceC5664f, Externalizable {

    /* renamed from: a */
    private static final String f41120a = "PersistableBase";

    /* renamed from: b */
    private static final String f41121b;
    private static final long serialVersionUID = 0;

    static {
        String string = Settings.Secure.getString(SafeDK.getInstance().m25140m().getContentResolver(), "android_id");
        f41121b = string + string;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput out) throws IOException {
        try {
            byte[] bytes = m26797a(mo25502i().toString(), f41121b).getBytes(Charset.forName(Constants.ENCODING));
            out.writeInt(bytes.length);
            out.write(bytes);
        } catch (IOException e) {
            throw new IOException("object serialization failed", e);
        } catch (JSONException e2) {
            throw new IOException("JSON serialization failed", e2);
        } catch (Exception e3) {
            throw new IOException("encryption failed", e3);
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        byte[] bArr = new byte[in.readInt()];
        in.readFully(bArr);
        try {
            mo25494a(new JSONObject(m26798b(new String(bArr, Charset.forName(Constants.ENCODING)), f41121b)));
        } catch (JSONException e) {
            throw new IOException("JSON deserialization failed", e);
        } catch (Exception e2) {
            throw new IOException("decryption failed", e2);
        }
    }

    /* renamed from: a */
    private static String m26797a(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, secretKeySpec);
        return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
    }

    /* renamed from: b */
    private static String m26798b(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)));
    }
}
