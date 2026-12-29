package p000;

import android.media.MediaDrm;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Zd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10010Zd0 implements S30 {

    /* renamed from: d */
    public static final C9848Wd0 f19447d = new C9848Wd0();

    /* renamed from: a */
    public final UUID f19448a;

    /* renamed from: b */
    public final MediaDrm f19449b;

    /* renamed from: c */
    public int f19450c;

    public C10010Zd0(UUID uuid) {
        Assertions.checkNotNull(uuid);
        UUID uuid2 = C1848C.COMMON_PSSH_UUID;
        Assertions.checkArgument(!uuid2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f19448a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Util.SDK_INT >= 27 || !C1848C.CLEARKEY_UUID.equals(uuid)) ? uuid : uuid2);
        this.f19449b = mediaDrm;
        this.f19450c = 1;
        if (C1848C.WIDEVINE_UUID.equals(uuid) && "ASUS_Z00AD".equals(Util.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // p000.S30
    /* renamed from: a */
    public final Map mo6617a(byte[] bArr) {
        return this.f19449b.queryKeyStatus(bArr);
    }

    @Override // p000.S30
    /* renamed from: b */
    public final R30 mo6618b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f19449b.getProvisionRequest();
        return new R30(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p000.S30
    /* renamed from: c */
    public final byte[] mo6619c() {
        return this.f19449b.openSession();
    }

    @Override // p000.S30
    /* renamed from: d */
    public final void mo6620d(byte[] bArr, byte[] bArr2) {
        this.f19449b.restoreKeys(bArr, bArr2);
    }

    @Override // p000.S30
    /* renamed from: e */
    public final void mo6621e(final T41 t41) {
        this.f19449b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: Xd0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                C10010Zd0 c10010Zd0 = C10010Zd0.this;
                T41 t412 = t41;
                c10010Zd0.getClass();
                ((HandlerC1549XN) Assertions.checkNotNull(((C1748aO) t412.f14375b).f20029x)).obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // p000.S30
    /* renamed from: f */
    public final void mo6622f(byte[] bArr) {
        this.f19449b.provideProvisionResponse(bArr);
    }

    @Override // p000.S30
    /* renamed from: g */
    public final int mo6623g() {
        return 2;
    }

    @Override // p000.S30
    /* renamed from: h */
    public final void mo6624h(byte[] bArr, C13451up1 c13451up1) {
        if (Util.SDK_INT >= 31) {
            try {
                AbstractC9956Yd0.m8646b(this.f19449b, bArr, c13451up1);
            } catch (UnsupportedOperationException unused) {
                Log.m10132w("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p000.S30
    /* renamed from: i */
    public final InterfaceC0410GH mo6625i(byte[] bArr) {
        m9018n();
        int i = Util.SDK_INT;
        UUID uuid = this.f19448a;
        if (i < 27 && C1848C.CLEARKEY_UUID.equals(uuid)) {
            uuid = C1848C.COMMON_PSSH_UUID;
        }
        return new C9794Vd0(uuid, bArr);
    }

    @Override // p000.S30
    /* renamed from: j */
    public final void mo6626j(byte[] bArr) {
        this.f19449b.closeSession(bArr);
    }

    @Override // p000.S30
    /* renamed from: k */
    public final byte[] mo6627k(byte[] bArr, byte[] bArr2) {
        if (C1848C.CLEARKEY_UUID.equals(this.f19448a) && Util.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(Util.fromUtf8Bytes(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', IOUtils.DIR_SEPARATOR_UNIX));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', IOUtils.DIR_SEPARATOR_UNIX));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = Util.getUtf8Bytes(sb.toString());
            } catch (JSONException e) {
                Log.m10129e("ClearKeyUtil", "Failed to adjust response data: " + Util.fromUtf8Bytes(bArr2), e);
            }
        }
        return this.f19449b.provideKeyResponse(bArr, bArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0233, code lost:
    
        if (java.util.Objects.equals(r2, "aidl-1") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019b, code lost:
    
        if ("AFTT".equals(r7) == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024c  */
    @Override // p000.S30
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.Q30 mo6628l(byte[] r17, java.util.List r18, int r19, java.util.HashMap r20) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10010Zd0.mo6628l(byte[], java.util.List, int, java.util.HashMap):Q30");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(3:3|(2:5|(1:24)(1:13))(1:25)|(2:15|(1:22)(2:19|20)))|26|27|28|29|30|31|(2:17|22)(1:23)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r0 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:
    
        r0.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0059, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005a, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005f, code lost:
    
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
    
        r0.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005e, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // p000.S30
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo6629m(java.lang.String r7, byte[] r8) {
        /*
            r6 = this;
            int r0 = androidx.media3.common.util.Util.SDK_INT
            r1 = 31
            r2 = 0
            java.util.UUID r3 = r6.f19448a
            r4 = 1
            if (r0 < r1) goto L4b
            java.util.UUID r0 = androidx.media3.common.C1848C.WIDEVINE_UUID
            boolean r0 = r3.equals(r0)
            android.media.MediaDrm r1 = r6.f19449b
            if (r0 == 0) goto L3e
            java.lang.String r0 = "version"
            java.lang.String r0 = r1.getPropertyString(r0)
            java.lang.String r5 = "v5."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "14."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "15."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "16.0"
            boolean r0 = r0.startsWith(r5)
            if (r0 != 0) goto L3c
            r0 = r4
            goto L44
        L3c:
            r0 = r2
            goto L44
        L3e:
            java.util.UUID r0 = androidx.media3.common.C1848C.CLEARKEY_UUID
            boolean r0 = r3.equals(r0)
        L44:
            if (r0 == 0) goto L4b
            boolean r7 = p000.AbstractC9956Yd0.m8645a(r1, r7)
            goto L6b
        L4b:
            r0 = 0
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch: java.lang.Throwable -> L5e android.media.MediaCryptoException -> L65
            r1.<init>(r3, r8)     // Catch: java.lang.Throwable -> L5e android.media.MediaCryptoException -> L65
            boolean r7 = r1.requiresSecureDecoderComponent(r7)     // Catch: java.lang.Throwable -> L59 android.media.MediaCryptoException -> L5c
            r1.release()
            goto L6b
        L59:
            r7 = move-exception
            r0 = r1
            goto L5f
        L5c:
            r0 = r1
            goto L65
        L5e:
            r7 = move-exception
        L5f:
            if (r0 == 0) goto L64
            r0.release()
        L64:
            throw r7
        L65:
            if (r0 == 0) goto L6a
            r0.release()
        L6a:
            r7 = r4
        L6b:
            if (r7 == 0) goto L74
            boolean r7 = r6.m9018n()
            if (r7 != 0) goto L74
            r2 = r4
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10010Zd0.mo6629m(java.lang.String, byte[]):boolean");
    }

    /* renamed from: n */
    public final boolean m9018n() {
        return Util.SDK_INT < 21 && C1848C.WIDEVINE_UUID.equals(this.f19448a) && "L3".equals(this.f19449b.getPropertyString("securityLevel"));
    }

    @Override // p000.S30
    public final synchronized void release() {
        int i = this.f19450c - 1;
        this.f19450c = i;
        if (i == 0) {
            this.f19449b.release();
        }
    }
}
