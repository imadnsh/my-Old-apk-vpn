package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ῒ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4640 {

    /* renamed from: ﱡ */
    public static final byte[] f33632;

    /* renamed from: ﺙ */
    public static final byte[] f33633;

    /* renamed from: ﾒ */
    public final SecureRandom f33639 = new SecureRandom();

    /* renamed from: ﾇ */
    public static final String f33638 = StringFog.decrypt("CE0=\n", "TQ59+HWPCTE=\n");

    /* renamed from: ｋ */
    public static final String f33637 = StringFog.decrypt("PtiOdg==\n", "e5vKPoUCInk=\n");

    /* renamed from: ﻛ */
    public static final String f33636 = StringFog.decrypt("4knn7HhN8XufEg==\n", "qiSGjysFsEk=\n");

    /* renamed from: ﻐ */
    public static final String f33635 = StringFog.decrypt("/YfP4E5hj/7yrcyubUarv9s=\n", "vMKczwkiwtE=\n");

    /* renamed from: ﻏ */
    public static final String f33634 = StringFog.decrypt("MFlhB/KhCLdy\n", "QzwCd8CUPsU=\n");

    static {
        String decrypt = StringFog.decrypt("K5V5Ta1t4PE/kXxY\n", "ftQ9HIAb0dw=\n");
        Charset charset = StandardCharsets.US_ASCII;
        f33633 = decrypt.getBytes(charset);
        f33632 = StringFog.decrypt("ojumuyXeVWilP7G6\n", "93ri6gioZEU=\n").getBytes(charset);
    }

    /* renamed from: ﾇ */
    public final C3990 m20940(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException(StringFog.decrypt("xIv00VUAM9nou9SFHgcv2bb8h5NHES+Kqe7AnkpF\n", "hc6n8T5lSvk=\n") + bArr.length);
        }
        if (bArr2.length != 12) {
            throw new IllegalArgumentException(StringFog.decrypt("HdTbJJMk7IA/t/txjj+igT+3pzbdKfuXP+S6JJok9sM=\n", "WpeWBP1LguM=\n") + bArr2.length);
        }
        try {
            Cipher cipher = Cipher.getInstance(f33635);
            cipher.init(1, new SecretKeySpec(bArr, StringFog.decrypt("iVeD\n", "yBLQUB7weD8=\n")), new GCMParameterSpec(128, bArr2));
            cipher.updateAAD(bArr4);
            return new C3990(cipher.doFinal(bArr3));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(StringFog.decrypt("3MjbKOMNbFD44+t33T5VGfLjqGPFJ00V+Q==\n", "nY2IBaROIXA=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public final C3972 m20941() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f33638);
            keyPairGenerator.initialize(new ECGenParameterSpec(f33634), this.f33639);
            KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
            ECPrivateKey eCPrivateKey = (ECPrivateKey) generateKeyPair.getPrivate();
            ECPublicKey eCPublicKey = (ECPublicKey) generateKeyPair.getPublic();
            byte[] m20939 = m20939(eCPrivateKey.getS());
            ECPoint w = eCPublicKey.getW();
            byte[] m209392 = m20939(w.getAffineX());
            byte[] m209393 = m20939(w.getAffineY());
            byte[] bArr = new byte[65];
            bArr[0] = 4;
            System.arraycopy(m209392, 0, bArr, 1, 32);
            System.arraycopy(m209393, 0, bArr, 33, 32);
            return new C3972(m20939, bArr);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(StringFog.decrypt("0YdQxILis3L4xl7NiePhZ+ODGc2X7vZr8pRYxMft9n+3lljBlQ==\n", "l+Y5qOeGkwY=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public final byte[] m20942(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            if (bArr2.length == 65) {
                if (bArr2[0] == 4) {
                    try {
                        String str = f33638;
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str);
                        keyPairGenerator.initialize(new ECGenParameterSpec(f33634));
                        ECParameterSpec params = ((ECPublicKey) keyPairGenerator.generateKeyPair().getPublic()).getParams();
                        ECPrivateKey eCPrivateKey = (ECPrivateKey) KeyFactory.getInstance(str).generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArr), params));
                        ECPublicKey m20938 = m20938(bArr2, params);
                        KeyAgreement keyAgreement = KeyAgreement.getInstance(f33637);
                        keyAgreement.init(eCPrivateKey);
                        keyAgreement.doPhase(m20938, true);
                        byte[] generateSecret = keyAgreement.generateSecret();
                        if (generateSecret.length == 32) {
                            return generateSecret;
                        }
                        if (generateSecret.length < 32) {
                            byte[] bArr3 = new byte[32];
                            System.arraycopy(generateSecret, 0, bArr3, 32 - generateSecret.length, generateSecret.length);
                            return bArr3;
                        }
                        if (generateSecret.length == 65 && generateSecret[0] == 4) {
                            return Arrays.copyOfRange(generateSecret, 1, 33);
                        }
                        return Arrays.copyOfRange(generateSecret, generateSecret.length - 32, generateSecret.length);
                    } catch (GeneralSecurityException e) {
                        throw new RuntimeException(StringFog.decrypt("5keJsyasayWDZaqJY6JjOc1w7Z1nrmI5xw==\n", "owTN+wbHDlw=\n"), e);
                    }
                }
                throw new IllegalArgumentException(StringFog.decrypt("86kx83qAYSDGpXPyZpA1a9CoMu1nwzYi17Rzr2vTdQ==\n", "o9xTnxPjQUs=\n"));
            }
            throw new IllegalArgumentException(StringFog.decrypt("l7SDycKS5aiiuMHI3oKx46WkwZOe0ae6s6SShYOEq6CorJHXzoK2pqPozYXMnrHj\n", "x8HhpavxxcM=\n") + bArr2.length);
        }
        throw new IllegalArgumentException(StringFog.decrypt("9L37xTqCdEbPquuTNoNiEoSt95NoxDEE3bv3wHfWdgnQ7w==\n", "pM+Ss1v2EWY=\n") + bArr.length);
    }

    /* renamed from: ﾒ */
    public final byte[] m20944(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr.length == 32) {
            if (bArr2.length == 12) {
                if (bArr3.length >= 16) {
                    try {
                        Cipher cipher = Cipher.getInstance(f33635);
                        cipher.init(2, new SecretKeySpec(bArr, StringFog.decrypt("kl3n\n", "0xi0Ld8rfpY=\n")), new GCMParameterSpec(128, bArr2));
                        cipher.updateAAD(bArr4);
                        return cipher.doFinal(bArr3);
                    } catch (GeneralSecurityException e) {
                        throw new RuntimeException(StringFog.decrypt("NRVGjMC9micQNXbT/o6jbhs+Ncfml7tiEA==\n", "dFAVoYf+1wc=\n"), e);
                    }
                }
                throw new IllegalArgumentException(StringFog.decrypt("Q/+zZjOTbhl44uN5P5VyXHT3pC47lGkIIPSmLjeVOhBl97B6dtAsXGLvt2sl\n", "AJbDDlbhGnw=\n"));
            }
            throw new IllegalArgumentException(StringFog.decrypt("ZSCRIkNpeLZHQ7F3XnI2t0dD7TANZG+hRxDwIkppYvU=\n", "ImPcAi0GFtU=\n") + bArr2.length);
        }
        throw new IllegalArgumentException(StringFog.decrypt("Bn7xRAuXGqAqTtEQQJAGoHQJggYZhgbzaxvFCxTS\n", "RzuiZGDyY4A=\n") + bArr.length);
    }

    /* renamed from: ﾒ */
    public final byte[] m20943(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            String str = f33636;
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(bArr2, str));
            byte[] doFinal = mac.doFinal(bArr);
            byte[] bArr4 = new byte[bArr3.length + 1];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            bArr4[bArr3.length] = 1;
            Mac mac2 = Mac.getInstance(str);
            mac2.init(new SecretKeySpec(doFinal, str));
            return mac2.doFinal(bArr4);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(StringFog.decrypt("DwC+ObtsYWBnL58N8nFlbS4klF/9Zm11Ii8=\n", "R0v6f5sHBBk=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public static ECPublicKey m20938(byte[] bArr, ECParameterSpec eCParameterSpec) {
        if (bArr.length == 65 && bArr[0] == 4) {
            return (ECPublicKey) KeyFactory.getInstance(f33638).generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, 33)), new BigInteger(1, Arrays.copyOfRange(bArr, 33, 65))), eCParameterSpec));
        }
        throw new IllegalArgumentException(StringFog.decrypt("cq1NHaxzXAZOrVgTrWpKQ0iwXhjgX3sGS6xSErQ=\n", "O8M7fMAaOCY=\n"));
    }

    /* renamed from: ﾒ */
    public static byte[] m20939(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == 32) {
            return byteArray;
        }
        if (byteArray.length > 32) {
            return Arrays.copyOfRange(byteArray, byteArray.length - 32, byteArray.length);
        }
        byte[] bArr = new byte[32];
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        return bArr;
    }
}
