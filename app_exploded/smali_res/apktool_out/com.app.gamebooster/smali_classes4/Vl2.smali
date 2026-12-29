.class public final LVl2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LWl2;


# direct methods
.method public synthetic constructor <init>(LWl2;I)V
    .locals 0

    iput p2, p0, LVl2;->i:I

    iput-object p1, p0, LVl2;->j:LWl2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LVl2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LIW;

    iget-object v0, p0, LVl2;->j:LWl2;

    iget-object v1, v0, LWl2;->b:LKi0;

    iget v2, v0, LWl2;->k:F

    iget v0, v0, LWl2;->l:F

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object v3

    invoke-virtual {v3}, LHS;->G()J

    move-result-wide v4

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v6

    invoke-interface {v6}, Ltu;->n()V

    :try_start_0
    iget-object v6, v3, LHS;->a:Ljava/lang/Object;

    check-cast v6, LQ71;

    const-wide/16 v7, 0x0

    invoke-virtual {v6, v2, v0, v7, v8}, LQ71;->y(FFJ)V

    invoke-virtual {v1, p1}, LKi0;->a(LIW;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v3, v4, v5}, LHS;->V(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v3, v4, v5}, LHS;->V(J)V

    throw p1

    :pswitch_0
    check-cast p1, Lsl2;

    const/4 p1, 0x1

    iget-object v0, p0, LVl2;->j:LWl2;

    iput-boolean p1, v0, LWl2;->d:Z

    iget-object p1, v0, LWl2;->f:LEI0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
