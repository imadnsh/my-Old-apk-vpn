.class public final Ll10;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ln10;

.field public final synthetic k:J


# direct methods
.method public synthetic constructor <init>(Ln10;JI)V
    .locals 0

    iput p4, p0, Ll10;->i:I

    iput-object p1, p0, Ll10;->j:Ln10;

    iput-wide p2, p0, Ll10;->k:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Ll10;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ld10;

    iget-object v0, p0, Ll10;->j:Ln10;

    iget-object v1, v0, Ln10;->f:Lo10;

    iget-object v1, v1, Lo10;->a:Lee2;

    iget-object v1, v1, Lee2;->b:LOV1;

    iget-wide v2, p0, Ll10;->k:J

    const-wide/16 v4, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v1, LOV1;->a:LEI0;

    new-instance v6, LGx0;

    invoke-direct {v6, v2, v3}, LGx0;-><init>(J)V

    invoke-interface {v1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lyx0;

    iget-wide v6, v1, Lyx0;->a:J

    goto :goto_0

    :cond_0
    move-wide v6, v4

    :goto_0
    iget-object v0, v0, Ln10;->g:LP30;

    iget-object v0, v0, LP30;->a:Lee2;

    iget-object v0, v0, Lee2;->b:LOV1;

    if-eqz v0, :cond_1

    iget-object v0, v0, LOV1;->a:LEI0;

    new-instance v1, LGx0;

    invoke-direct {v1, v2, v3}, LGx0;-><init>(J)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lyx0;

    iget-wide v0, v0, Lyx0;->a:J

    goto :goto_1

    :cond_1
    move-wide v0, v4

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_3

    const/4 v2, 0x1

    if-eq p1, v2, :cond_4

    const/4 v2, 0x2

    if-ne p1, v2, :cond_2

    move-wide v4, v0

    goto :goto_2

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    move-wide v4, v6

    :cond_4
    :goto_2
    new-instance p1, Lyx0;

    invoke-direct {p1, v4, v5}, Lyx0;-><init>(J)V

    return-object p1

    :pswitch_0
    check-cast p1, Ld10;

    iget-object v0, p0, Ll10;->j:Ln10;

    iget-object v1, v0, Ln10;->k:Lp7;

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, Ln10;->t0()Lp7;

    move-result-object v1

    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    iget-object v1, v0, Ln10;->k:Lp7;

    invoke-virtual {v0}, Ln10;->t0()Lp7;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_9

    const/4 v1, 0x1

    if-eq p1, v1, :cond_9

    const/4 v1, 0x2

    if-ne p1, v1, :cond_8

    iget-object p1, v0, Ln10;->g:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->c:Lrv;

    if-eqz p1, :cond_9

    iget-object p1, p1, Lrv;->b:Lkotlin/jvm/functions/Function1;

    new-instance v1, LGx0;

    iget-wide v3, p0, Ll10;->k:J

    invoke-direct {v1, v3, v4}, LGx0;-><init>(J)V

    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGx0;

    iget-wide v5, p1, LGx0;->a:J

    invoke-virtual {v0}, Ln10;->t0()Lp7;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v7, LbJ0;->a:LbJ0;

    invoke-interface/range {v2 .. v7}, Lp7;->a(JJLbJ0;)J

    move-result-wide v8

    iget-object v2, v0, Ln10;->k:Lp7;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface/range {v2 .. v7}, Lp7;->a(JJLbJ0;)J

    move-result-wide v0

    invoke-static {v8, v9, v0, v1}, Lyx0;->b(JJ)J

    move-result-wide v0

    goto :goto_4

    :cond_8
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_9
    :goto_3
    const-wide/16 v0, 0x0

    :goto_4
    new-instance p1, Lyx0;

    invoke-direct {p1, v0, v1}, Lyx0;-><init>(J)V

    return-object p1

    :pswitch_1
    check-cast p1, Ld10;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    iget-object v0, p0, Ll10;->j:Ln10;

    iget-wide v1, p0, Ll10;->k:J

    if-eqz p1, :cond_b

    const/4 v3, 0x1

    if-eq p1, v3, :cond_c

    const/4 v3, 0x2

    if-ne p1, v3, :cond_a

    iget-object p1, v0, Ln10;->g:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->c:Lrv;

    if-eqz p1, :cond_c

    iget-object p1, p1, Lrv;->b:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_c

    new-instance v0, LGx0;

    invoke-direct {v0, v1, v2}, LGx0;-><init>(J)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGx0;

    iget-wide v1, p1, LGx0;->a:J

    goto :goto_5

    :cond_a
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_b
    iget-object p1, v0, Ln10;->f:Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object p1, p1, Lee2;->c:Lrv;

    if-eqz p1, :cond_c

    iget-object p1, p1, Lrv;->b:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_c

    new-instance v0, LGx0;

    invoke-direct {v0, v1, v2}, LGx0;-><init>(J)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGx0;

    iget-wide v1, p1, LGx0;->a:J

    :cond_c
    :goto_5
    new-instance p1, LGx0;

    invoke-direct {p1, v1, v2}, LGx0;-><init>(J)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
