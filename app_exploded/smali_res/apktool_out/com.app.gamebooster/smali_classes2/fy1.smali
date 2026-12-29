.class public final Lfy1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll91;


# virtual methods
.method public final getAsLong()J
    .locals 4

    const/16 v0, 0x8

    invoke-static {v0}, Lgy1;->a(I)[B

    move-result-object v0

    const/4 v1, 0x0

    array-length v2, v0

    invoke-static {v1, v0, v2}, LIK1;->y0(I[BI)J

    move-result-wide v0

    const-wide v2, 0xffffffffffffL

    and-long/2addr v0, v2

    const-wide v2, 0x10000000000L

    or-long/2addr v0, v2

    return-wide v0
.end method
