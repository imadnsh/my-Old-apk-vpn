.class public final LRY0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LVY0;

.field public final c:Lsu1;

.field public final d:LjS;


# direct methods
.method public synthetic constructor <init>(LVY0;Lsu1;LjS;I)V
    .locals 0

    iput p4, p0, LRY0;->a:I

    iput-object p1, p0, LRY0;->b:LVY0;

    iput-object p2, p0, LRY0;->c:Lsu1;

    iput-object p3, p0, LRY0;->d:LjS;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LRY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRY0;->b:LVY0;

    iget-object v1, v0, LVY0;->a:LBL0;

    iget-object v2, v1, LBL0;->c:Ljava/lang/Object;

    check-cast v2, LlM;

    invoke-virtual {v0, v2}, LVY0;->a(LlM;)LG;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->e:Ljava/lang/Object;

    check-cast v1, LBd;

    iget-object v2, p0, LRY0;->d:LjS;

    invoke-virtual {v2}, LBt1;->getReturnType()LtI0;

    move-result-object v2

    const-string v3, "getReturnType(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LRY0;->c:Lsu1;

    invoke-interface {v1, v0, v3, v2}, LBd;->x(LG;Lsu1;LtI0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKD;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LRY0;->b:LVY0;

    iget-object v1, v0, LVY0;->a:LBL0;

    iget-object v2, v1, LBL0;->c:Ljava/lang/Object;

    check-cast v2, LlM;

    invoke-virtual {v0, v2}, LVY0;->a(LlM;)LG;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->e:Ljava/lang/Object;

    check-cast v1, LBd;

    iget-object v2, p0, LRY0;->d:LjS;

    invoke-virtual {v2}, LBt1;->getReturnType()LtI0;

    move-result-object v2

    const-string v3, "getReturnType(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LRY0;->c:Lsu1;

    invoke-interface {v1, v0, v3, v2}, LBd;->q(LG;Lsu1;LtI0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKD;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LRY0;->b:LVY0;

    iget-object v1, v0, LVY0;->a:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->a:Ljava/lang/Object;

    check-cast v1, LyR0;

    new-instance v2, LRY0;

    const/4 v3, 0x3

    iget-object v4, p0, LRY0;->c:Lsu1;

    iget-object v5, p0, LRY0;->d:LjS;

    invoke-direct {v2, v0, v4, v5, v3}, LRY0;-><init>(LVY0;Lsu1;LjS;I)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LuR0;

    invoke-direct {v0, v1, v2}, LuR0;-><init>(LyR0;Lte0;)V

    return-object v0

    :pswitch_2
    iget-object v0, p0, LRY0;->b:LVY0;

    iget-object v1, v0, LVY0;->a:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->a:Ljava/lang/Object;

    check-cast v1, LyR0;

    new-instance v2, LRY0;

    const/4 v3, 0x2

    iget-object v4, p0, LRY0;->c:Lsu1;

    iget-object v5, p0, LRY0;->d:LjS;

    invoke-direct {v2, v0, v4, v5, v3}, LRY0;-><init>(LVY0;Lsu1;LjS;I)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LuR0;

    invoke-direct {v0, v1, v2}, LuR0;-><init>(LyR0;Lte0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
