.class public final LWk0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LRl1;


# instance fields
.field public a:LBn;


# virtual methods
.method public final j(LcR;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of p1, p2, LeK1;

    if-eqz p1, :cond_0

    check-cast p2, LeK1;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_1

    new-instance p2, LeK1;

    invoke-direct {p2}, LeK1;-><init>()V

    :cond_1
    iget-object p1, p0, LWk0;->a:LBn;

    new-instance v0, LwH;

    invoke-direct {v0, p1}, LwH;-><init>(LBn;)V

    iput-object v0, p2, LeK1;->c:LHP;

    return-object p2
.end method
