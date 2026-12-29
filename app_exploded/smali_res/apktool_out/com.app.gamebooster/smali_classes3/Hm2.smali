.class public final LHm2;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LRl1;


# instance fields
.field public a:Ln7;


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
    iget-object p1, p0, LHm2;->a:Ln7;

    new-instance v0, LxH;

    invoke-direct {v0, p1}, LxH;-><init>(Ln7;)V

    iput-object v0, p2, LeK1;->c:LHP;

    return-object p2
.end method
