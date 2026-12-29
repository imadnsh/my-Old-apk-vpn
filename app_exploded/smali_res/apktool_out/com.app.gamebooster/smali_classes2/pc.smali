.class public final Lpc;
.super LWy0;
.source "SourceFile"


# instance fields
.field public b:LVd2;

.field public c:LV31;

.field public d:Lqc;

.field public e:J


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 7

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    invoke-interface {p1}, LTy0;->z()Z

    move-result p3

    const-wide v0, 0xffffffffL

    const/16 p4, 0x20

    if-eqz p3, :cond_0

    iget p3, p2, Leo1;->a:I

    iget v2, p2, Leo1;->b:I

    int-to-long v3, p3

    shl-long/2addr v3, p4

    int-to-long v5, v2

    and-long/2addr v5, v0

    or-long v2, v3, v5

    goto :goto_0

    :cond_0
    iget-object p3, p0, Lpc;->b:LVd2;

    if-nez p3, :cond_1

    iget p3, p2, Leo1;->a:I

    iget v2, p2, Leo1;->b:I

    int-to-long v3, p3

    shl-long/2addr v3, p4

    int-to-long v5, v2

    and-long/2addr v5, v0

    or-long v2, v3, v5

    iput-wide v2, p0, Lpc;->e:J

    goto :goto_0

    :cond_1
    iget v2, p2, Leo1;->a:I

    iget v3, p2, Leo1;->b:I

    int-to-long v4, v2

    shl-long/2addr v4, p4

    int-to-long v2, v3

    and-long/2addr v2, v0

    or-long/2addr v2, v4

    new-instance v4, Loc;

    const/4 v5, 0x0

    invoke-direct {v4, p0, v2, v3, v5}, Loc;-><init>(Lpc;JI)V

    new-instance v5, Loc;

    const/4 v6, 0x1

    invoke-direct {v5, p0, v2, v3, v6}, Loc;-><init>(Lpc;JI)V

    invoke-virtual {p3, v4, v5}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object p3

    iget-object v2, p0, Lpc;->d:Lqc;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3}, LUd2;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGx0;

    iget-wide v2, v2, LGx0;->a:J

    invoke-virtual {p3}, LUd2;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LGx0;

    iget-wide v4, p3, LGx0;->a:J

    iput-wide v4, p0, Lpc;->e:J

    :goto_0
    shr-long p3, v2, p4

    long-to-int p3, p3

    and-long/2addr v0, v2

    long-to-int p4, v0

    new-instance v0, Lnc;

    invoke-direct {v0, p0, p2, v2, v3}, Lnc;-><init>(Lpc;Leo1;J)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final onReset()V
    .locals 2

    invoke-super {p0}, Lg11;->onReset()V

    sget-wide v0, Lfc;->a:J

    iput-wide v0, p0, Lpc;->e:J

    return-void
.end method
