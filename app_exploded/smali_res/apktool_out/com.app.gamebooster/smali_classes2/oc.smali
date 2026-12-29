.class public final Loc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lpc;

.field public final synthetic k:J


# direct methods
.method public synthetic constructor <init>(Lpc;JI)V
    .locals 0

    iput p4, p0, Loc;->i:I

    iput-object p1, p0, Loc;->j:Lpc;

    iput-wide p2, p0, Loc;->k:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Loc;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Loc;->j:Lpc;

    iget-object v1, v0, Lpc;->d:Lqc;

    invoke-virtual {v1}, Lqc;->c()Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v1, v0, Lpc;->e:J

    sget-wide v3, Lfc;->a:J

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-wide v0, p0, Loc;->k:J

    goto :goto_0

    :cond_0
    iget-wide v0, v0, Lpc;->e:J

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lpc;->d:Lqc;

    iget-object v0, v0, Lqc;->c:LO31;

    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ld02;

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    goto :goto_0

    :cond_2
    const-wide/16 v0, 0x0

    :goto_0
    new-instance p1, LGx0;

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    return-object p1

    :pswitch_0
    check-cast p1, LXd2;

    invoke-interface {p1}, LXd2;->c()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Loc;->j:Lpc;

    iget-object v2, v1, Lpc;->d:Lqc;

    invoke-virtual {v2}, Lqc;->c()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-wide/16 v2, 0x0

    if-eqz v0, :cond_4

    iget-wide v4, v1, Lpc;->e:J

    sget-wide v6, Lfc;->a:J

    invoke-static {v4, v5, v6, v7}, LGx0;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-wide v4, p0, Loc;->k:J

    goto :goto_1

    :cond_3
    iget-wide v4, v1, Lpc;->e:J

    goto :goto_1

    :cond_4
    iget-object v0, v1, Lpc;->d:Lqc;

    iget-object v0, v0, Lqc;->c:LO31;

    invoke-interface {p1}, LXd2;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v0, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld02;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGx0;

    iget-wide v4, v0, LGx0;->a:J

    goto :goto_1

    :cond_5
    move-wide v4, v2

    :goto_1
    iget-object v0, v1, Lpc;->d:Lqc;

    iget-object v0, v0, Lqc;->c:LO31;

    invoke-interface {p1}, LXd2;->a()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ld02;

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGx0;

    iget-wide v2, p1, LGx0;->a:J

    :cond_6
    iget-object p1, v1, Lpc;->c:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LBV1;

    if-eqz p1, :cond_7

    iget-object p1, p1, LBV1;->a:Lkotlin/jvm/functions/Function2;

    new-instance v0, LGx0;

    invoke-direct {v0, v4, v5}, LGx0;-><init>(J)V

    new-instance v1, LGx0;

    invoke-direct {v1, v2, v3}, LGx0;-><init>(J)V

    invoke-interface {p1, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lf80;

    if-nez p1, :cond_8

    :cond_7
    const/high16 p1, 0x43c80000    # 400.0f

    const/4 v0, 0x5

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p1

    :cond_8
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
