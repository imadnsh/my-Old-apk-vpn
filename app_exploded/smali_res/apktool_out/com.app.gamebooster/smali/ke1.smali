.class public final Lke1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LTI0;


# instance fields
.field public a:Lkotlin/jvm/functions/Function1;

.field public b:J


# virtual methods
.method public final f(J)V
    .locals 2

    iget-wide v0, p0, Lke1;->b:J

    invoke-static {v0, v1, p1, p2}, LGx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lke1;->a:Lkotlin/jvm/functions/Function1;

    new-instance v1, LGx0;

    invoke-direct {v1, p1, p2}, LGx0;-><init>(J)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-wide p1, p0, Lke1;->b:J

    :cond_0
    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
