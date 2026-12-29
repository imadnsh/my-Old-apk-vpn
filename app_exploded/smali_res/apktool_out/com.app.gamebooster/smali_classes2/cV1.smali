.class public final LcV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVO1;


# virtual methods
.method public final d(J)LUO1;
    .locals 4

    new-instance v0, LUO1;

    new-instance v1, LXO1;

    const-wide/16 v2, 0x0

    invoke-direct {v1, p1, p2, v2, v3}, LXO1;-><init>(JJ)V

    invoke-direct {v0, v1, v1}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v0
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final k()J
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method
