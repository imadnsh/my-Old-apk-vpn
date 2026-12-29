package com.ironsource.adqualitysdk.sdk.p016i;

import android.graphics.Bitmap;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.H0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3790H0 extends WebChromeClient implements InterfaceC4189 {

    /* renamed from: ﾒ */
    public final WebChromeClient f30610;

    /* renamed from: ﾇ */
    public static final String f30609 = StringFog.decrypt("1TSniQM0BK7nEqmjDigfh+cyqrgKMgSx\n", "glHFymtGa8M=\n");

    /* renamed from: ｋ */
    public static final String f30608 = StringFog.decrypt("OJKVn98PlAI6k7atzy2MADCahIvBB4EcKw==\n", "X/fhyK1u5HI=\n");

    /* renamed from: ﻛ */
    public static final String f30607 = StringFog.decrypt("0NzZZGAnGLz00d9fbxU+st7cw0Q=\n", "t7mtMAJwfd4=\n");

    public C3790H0(WebChromeClient webChromeClient) {
        this.f30610 = webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        try {
            this.f30610.getDefaultVideoPoster();
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("3IK6OLZfK0+5nZw1iBYxVfyerSXkGCdV3ZWuNrETNnfwlK04lBAxVfyC\n", "mfDIV8R/QiE=\n"), th, false);
        }
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        try {
            this.f30610.getVideoLoadingProgressView();
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("dROGZw7RtYAQDKBqMJivmlUPkXpclrmaZgiQbRO9s49UCJpvLIOziUIEh3sqmLmZ\n", "MGH0CHzx3O4=\n"), th, false);
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback valueCallback) {
        try {
            this.f30610.getVisitedHistory(valueCallback);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("uXDWmKLNR8Xcb/CVnIRd35lswYXwikvfqmvXnqSISuOVcdCYopQ=\n", "/AKk99DtLqs=\n"), th, false);
        }
        super.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        try {
            this.f30610.onCloseWindow(webView);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("OktMmEHLT/FfVGqVf4JV6xpXW4UThEjcE1ZNkmSCSPsQTg==\n", "fzk+9zPrJp8=\n"), th, false);
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        try {
            this.f30610.onConsoleMessage(str, i, str2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("LNEu5Be54GhJzgjpKfD6cgzNOflF9udFBs0v5An8xGMa0D3sAA==\n", "aaNci2WZiQY=\n"), th, false);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/H0;->onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z");
        boolean safedk_H0_onCreateWindow_e9a0093fa969f02f55dd955c5ebc3a57 = safedk_H0_onCreateWindow_e9a0093fa969f02f55dd955c5ebc3a57(webView, z, z2, message);
        BrandSafetyUtils.onWebChromeClientCreateWindow(C5666h.f41167f, webView, message, safedk_H0_onCreateWindow_e9a0093fa969f02f55dd955c5ebc3a57);
        return safedk_H0_onCreateWindow_e9a0093fa969f02f55dd955c5ebc3a57;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        try {
            this.f30610.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("LdCrvKxVPRBIz42xkhwnCg3MvKH+Gjo7EMG8troQMDoJ1rixvwYxLx3NrbI=\n", "aKLZ0951VH4=\n"), th, false);
        }
        super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        try {
            this.f30610.onGeolocationPermissionsHidePrompt();
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("OMCJjifb1h9d36+DGZLMBRjcnpN1lNE2GN2XjjaayxgS3KuEJ5bWAg7blI8ms9YVGOKJjjiLyw==\n", "fbL74VX7v3E=\n"), th, false);
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        try {
            this.f30610.onGeolocationPermissionsShowPrompt(str, callback);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("QvEfJ8WEmcwn7jkq+82D1mLtCDqXy57lYuwBJ9TFhMto7T0txcmZ0XTqAibE95jNcNMfJ9rUhA==\n", "B4NtSLek8KI=\n"), th, false);
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        try {
            this.f30610.onHideCustomView();
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("RrTWupPGP7Ijq/C3rY8lqGaowafBiTiUaqLBlpSVIrNukM2wlg==\n", "A8ak1eHmVtw=\n"), th, false);
        }
        super.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f30610.onJsAlert(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("Wot+pLFQo8I/lFipjxm52HqXabnjH6TmbLhgrrEE\n", "H/kMy8Nwyqw=\n"), th, false);
        }
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f30610.onJsBeforeUnload(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("XiMRDeY72Uw7PDcA2HLDVn4/BhC0dN5oaBMGBPtp1Xd1PQwD8A==\n", "G1FjYpQbsCI=\n"), th, false);
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f30610.onJsConfirm(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("LYIqczUJZVpInQx+C0B/QA2ePW5nRmJ+G7M3ciFAflk=\n", "aPBYHEcpDDQ=\n"), th, false);
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            try {
                this.f30610.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                webView = webView;
                str = str;
                str2 = str2;
                str3 = str3;
                jsPromptResult = jsPromptResult;
            } catch (Throwable th) {
                th = th;
                webView = webView;
                str = str;
                str2 = str2;
                str3 = str3;
                jsPromptResult = jsPromptResult;
                AbstractC4831.m21035(f30609, StringFog.decrypt("8qXqs14slymXusy+YGWNM9K5/a4MY5ANxIfqs0F8ig==\n", "t9eY3CwM/kc=\n"), th, false);
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsTimeout() {
        try {
            this.f30610.onJsTimeout();
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("dLLp4SJo1MMRrc/sHCHO2VSu/vxwJ9PnQpTy4zUnyNk=\n", "McCbjlBIva0=\n"), th, false);
        }
        return super.onJsTimeout();
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        try {
            this.f30610.onPermissionRequest(permissionRequest);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("doLqzeX5h0kTnczA27CdU1ae/dC3toB3VoL1y+Sqh0hdov3T4rydUw==\n", "M/CYopfZ7ic=\n"), th, false);
        }
        try {
            super.onPermissionRequest(permissionRequest);
        } catch (Throwable th2) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("1pbiPy8qHPazh/E8MWMb/7OL4jk6Yxu4/IrANS9nHOvgjf8+D28E7faX5A==\n", "k+SQUF0KdZg=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        try {
            this.f30610.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("pZbKUrED8bDAiexfj0rrqoWK3U/jTPaOhZbVVLBQ8bGOtt1MtkbrqqOF1l6mT/26\n", "4OS4PcMjmN4=\n"), th, false);
        }
        try {
            super.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th2) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("h3NRf2jvcE3iYkJ8dqZ3ROJuUXl9pncDrW9zdWiicFCxaEx+SKpoVqdyV1N7oXpGrmRH\n", "wgEjEBrPGSM=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        try {
            this.f30610.onProgressChanged(webView, i);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("RFZLiZejdrIhSW2EqepsqGRKXJTF7HGMc0telIDwbJ9pRVeBgOc=\n", "ASQ55uWDH9w=\n"), th, false);
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        try {
            this.f30610.onReceivedIcon(webView, bitmap);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("4qzf0w23C1qHs/neM/4RQMKwyM5f+Axmwr3I1QnyBn3EscM=\n", "p96tvH+XYjQ=\n"), th, false);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        try {
            this.f30610.onReceivedTitle(webView, str);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("PCYCR+mhSaRZOSRK1+hTvhw6FVq77k6YHDcVQe3kRJ4QIBxN\n", "eVRwKJuBIMo=\n"), th, false);
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        try {
            this.f30610.onReceivedTouchIconUrl(webView, str, z);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("kYzA/r6+bJH0k+bzgPd2i7GQ1+Ps8WutsZ3X+Lr7Yau7i9H5hf1qkYGM3g==\n", "1P6ykcyeBf8=\n"), th, false);
        }
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(WebView webView) {
        try {
            this.f30610.onRequestFocus(webView);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("UOKPmjMvuvQ1/amXDWag7nD+mIdhYL3IcOGIkDJ7lfV25Y4=\n", "FZD99UEP05o=\n"), th, false);
        }
        super.onRequestFocus(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f30610.onShowCustomView(view, customViewCallback);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("9tq2KKsUWvOTxZAllV1A6dbGoTX5W13O28ezBKxHR/Le/q0irg==\n", "s6jER9k0M50=\n"), th, false);
        }
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            this.f30610.onShowFileChooser(webView, valueCallback, fileChooserParams);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("NOJF2EVlfD9R/WPVeyxmJRT+UsUXKnsCGf9A8V4pcBIZ/1jEUjc=\n", "cZA3tzdFFVE=\n"), th, false);
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    public boolean safedk_H0_onCreateWindow_e9a0093fa969f02f55dd955c5ebc3a57(WebView p0, boolean p1, boolean p2, Message p3) {
        try {
            this.f30610.onCreateWindow(p0, p1, p2, p3);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("1H/POPOzlJ2xYOk1zfqOh/Rj2CWh/JOw42jcI+TElJ31Yso=\n", "kQ29V4GT/fM=\n"), th, false);
        }
        return super.onCreateWindow(p0, p1, p2, p3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4189
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo20468(com.ironsource.adqualitysdk.sdk.p016i.C4740 r3, java.lang.String r4, java.util.ArrayList r5, com.ironsource.adqualitysdk.sdk.p016i.C4293 r6, com.ironsource.adqualitysdk.sdk.p016i.C4431 r7) {
        /*
            r2 = this;
            r5 = 0
            int r6 = r4.hashCode()     // Catch: java.lang.Exception -> L1b
            r0 = 1395849045(0x5332f755, float:7.6865372E11)
            r1 = 1
            if (r6 == r0) goto L1d
            r0 = 1442029578(0x55f3a00a, float:3.3483586E13)
            if (r6 == r0) goto L11
            goto L27
        L11:
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.p016i.C3790H0.f30608     // Catch: java.lang.Exception -> L1b
            boolean r6 = r4.equals(r6)     // Catch: java.lang.Exception -> L1b
            if (r6 == 0) goto L27
            r6 = 0
            goto L28
        L1b:
            r6 = move-exception
            goto L3f
        L1d:
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.p016i.C3790H0.f30607     // Catch: java.lang.Exception -> L1b
            boolean r6 = r4.equals(r6)     // Catch: java.lang.Exception -> L1b
            if (r6 == 0) goto L27
            r6 = r1
            goto L28
        L27:
            r6 = -1
        L28:
            if (r6 == 0) goto L3e
            if (r6 == r1) goto L3b
            com.ironsource.adqualitysdk.sdk.i.c0 r6 = new com.ironsource.adqualitysdk.sdk.i.c0     // Catch: java.lang.Exception -> L1b
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.p016i.C3790H0.f30609     // Catch: java.lang.Exception -> L1b
            r6.<init>(r3, r7, r0, r4)     // Catch: java.lang.Exception -> L1b
            java.lang.String r7 = r3.m21007()     // Catch: java.lang.Exception -> L1b
            r6.m20744(r7)     // Catch: java.lang.Exception -> L1b
            goto L5b
        L3b:
            android.webkit.WebChromeClient r3 = r2.f30610     // Catch: java.lang.Exception -> L1b
            return r3
        L3e:
            return r5
        L3f:
            java.lang.String r3 = r3.m21007()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "w2CD4XQpjP/vfpSuY3Ge9PNmmOBhKazy5FGZ/GlkntTqe5Tgck2e9OlgkPppe9v552aY+GMplvLy\nep7qJi4=\n"
            java.lang.String r1 = "hhLxjgYJ+5c=\n"
            java.lang.StringBuilder r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4229.m20707(r0, r1, r7, r4)
            java.lang.String r7 = "Mw==\n"
            java.lang.String r0 = "FJd+s6BqPHo=\n"
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4697.m20998(r7, r0, r4)
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4455.m20810(r3, r4, r6, r5)
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C3790H0.mo20468(com.ironsource.adqualitysdk.sdk.i.ﭔ, java.lang.String, java.util.ArrayList, com.ironsource.adqualitysdk.sdk.i.า, com.ironsource.adqualitysdk.sdk.i.ᔋ):java.lang.Object");
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            this.f30610.onConsoleMessage(consoleMessage);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("oMs9GZRymWTF1BsUqjuDfoDXKgTGPZ5Jitc8GYo3vW+Wyi4Rgw==\n", "5blPduZS8Ao=\n"), th, false);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f30610.onShowCustomView(view, i, customViewCallback);
        } catch (Throwable th) {
            AbstractC4831.m21035(f30609, StringFog.decrypt("XTNWXDV8jCY4LHBRCzWWPH0vQUFnM4sbcC5TcDIvkSd1F01WMA==\n", "GEEkM0dc5Ug=\n"), th, false);
        }
        super.onShowCustomView(view, i, customViewCallback);
    }
}
