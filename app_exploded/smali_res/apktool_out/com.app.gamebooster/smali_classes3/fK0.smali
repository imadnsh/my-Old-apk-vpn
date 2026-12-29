.class public final LfK0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LRl1;


# instance fields
.field public a:F

.field public b:Z


# virtual methods
.method public final j(LcR;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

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
    iget p1, p0, LfK0;->a:F

    iput p1, p2, LeK1;->a:F

    iget-boolean p1, p0, LfK0;->b:Z

    iput-boolean p1, p2, LeK1;->b:Z

    return-object p2
.end method
