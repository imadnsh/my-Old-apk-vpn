.class public final Lu51;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lu51;

    if-nez v1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lu51;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    const v2, 0x4c50868f    # 5.466374E7f

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    const v2, -0x5e039987

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    const/4 v2, 0x1

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    const-wide/16 v1, 0x2710

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Config(enableStatsDashboard=false, loggerPublicKey=-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1MT/+CM9msfGWve4+cee\nnhtvff9ZvW53y8UrmPbm1IuwMhkZ/Evp/rEVPOrvm3A53zS5PxI2GhEPTCkd9B9t\nomcTC5NZaSPwGj8PcNSjP/LgUsto/RnUjOJrWBW6nmDw6N/980robxwp4fLVXEh0\nMjUnrFIhrNdylOXYeFzKEXiataiEa7ktPeZDKIpPSgkYrTFs2UD1WQslJOIl5UBM\n8pLi5pEkzQQECBDo49XXfuYK1WZ5URdcZH4i1Nw3EbIwzW6D/NuMhHi1J9tvCckL\nGnZ7jFNNfGHXcynklCSy3k+xQ1vvTLX7MD80se2YsKdagHFqOh+iVldoprz3hnyH\nkwIDAQAB\n-----END PUBLIC KEY-----\n, rttStatEndpoint=https://report.mobile.app.com:9004/insert, rttStatIntervalSeconds=1, waitTimeoutMs=10000)"

    return-object v0
.end method
