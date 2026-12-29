package p000;

/* renamed from: cQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C2014cQ implements InterfaceC9551Qq1 {

    /* renamed from: a */
    public final /* synthetic */ C7804oQ f22496a;

    public /* synthetic */ C2014cQ(C7804oQ c7804oQ) {
        this.f22496a = c7804oQ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r2.f49989b != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003a, code lost:
    
        if (r2.equals(androidx.media3.common.MimeTypes.AUDIO_AC4) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:10:0x0017, B:17:0x0056, B:19:0x005a, B:21:0x005e, B:34:0x0062, B:36:0x0066, B:38:0x006a, B:40:0x006e, B:42:0x0076, B:44:0x0080, B:48:0x008e), top: B:3:0x0007 }] */
    @Override // p000.InterfaceC9551Qq1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean apply(java.lang.Object r10) {
        /*
            r9 = this;
            oQ r0 = r9.f22496a
            androidx.media3.common.Format r10 = (androidx.media3.common.Format) r10
            java.lang.Object r1 = r0.f53975c
            monitor-enter(r1)
            hQ r2 = r0.f53979g     // Catch: java.lang.Throwable -> L8b
            boolean r2 = r2.f46288e     // Catch: java.lang.Throwable -> L8b
            r3 = 1
            if (r2 == 0) goto L8e
            boolean r2 = r0.f53978f     // Catch: java.lang.Throwable -> L8b
            if (r2 != 0) goto L8e
            int r2 = r10.channelCount     // Catch: java.lang.Throwable -> L8b
            r4 = 2
            if (r2 <= r4) goto L8e
            java.lang.String r2 = r10.sampleMimeType     // Catch: java.lang.Throwable -> L8b
            r5 = 32
            r6 = 0
            if (r2 != 0) goto L1f
            goto L62
        L1f:
            int r7 = r2.hashCode()
            r8 = -1
            switch(r7) {
                case -2123537834: goto L48;
                case 187078296: goto L3d;
                case 187078297: goto L34;
                case 1504578661: goto L29;
                default: goto L27;
            }
        L27:
            r4 = r8
            goto L52
        L29:
            java.lang.String r4 = "audio/eac3"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L32
            goto L27
        L32:
            r4 = 3
            goto L52
        L34:
            java.lang.String r7 = "audio/ac4"
            boolean r2 = r2.equals(r7)
            if (r2 != 0) goto L52
            goto L27
        L3d:
            java.lang.String r4 = "audio/ac3"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L46
            goto L27
        L46:
            r4 = r3
            goto L52
        L48:
            java.lang.String r4 = "audio/eac3-joc"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L51
            goto L27
        L51:
            r4 = r6
        L52:
            switch(r4) {
                case 0: goto L56;
                case 1: goto L56;
                case 2: goto L56;
                case 3: goto L56;
                default: goto L55;
            }
        L55:
            goto L62
        L56:
            int r2 = androidx.media3.common.util.Util.SDK_INT     // Catch: java.lang.Throwable -> L8b
            if (r2 < r5) goto L8e
            jQ r2 = r0.f53980h     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L8e
            boolean r2 = r2.f49989b     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L8e
        L62:
            int r2 = androidx.media3.common.util.Util.SDK_INT     // Catch: java.lang.Throwable -> L8b
            if (r2 < r5) goto L8d
            jQ r2 = r0.f53980h     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L8d
            boolean r4 = r2.f49989b     // Catch: java.lang.Throwable -> L8b
            if (r4 == 0) goto L8d
            android.media.Spatializer r2 = r2.f49988a     // Catch: java.lang.Throwable -> L8b
            boolean r2 = p000.AbstractC1071Q2.m5866k(r2)     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L8d
            jQ r2 = r0.f53980h     // Catch: java.lang.Throwable -> L8b
            android.media.Spatializer r2 = r2.f49988a     // Catch: java.lang.Throwable -> L8b
            boolean r2 = p000.AbstractC1071Q2.m5870o(r2)     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L8d
            jQ r2 = r0.f53980h     // Catch: java.lang.Throwable -> L8b
            androidx.media3.common.AudioAttributes r0 = r0.f53981i     // Catch: java.lang.Throwable -> L8b
            boolean r10 = r2.m31487a(r0, r10)     // Catch: java.lang.Throwable -> L8b
            if (r10 == 0) goto L8d
            goto L8e
        L8b:
            r10 = move-exception
            goto L90
        L8d:
            r3 = r6
        L8e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            return r3
        L90:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2014cQ.apply(java.lang.Object):boolean");
    }
}
