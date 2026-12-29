.class public final LEu;
.super LOg2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final c:LOg2;


# direct methods
.method public synthetic constructor <init>(LOg2;I)V
    .locals 0

    iput p2, p0, LEu;->b:I

    iput-object p1, p0, LEu;->c:LOg2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, LOg2;->a()Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0}, LOg2;->a()Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()Z
    .locals 1

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, LOg2;->b()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x1

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(LUd;)LUd;
    .locals 1

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "annotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->c(LUd;)LUd;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "annotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->c(LUd;)LUd;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(LtI0;)LIg2;
    .locals 3

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->d(LtI0;)LIg2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->d(LtI0;)LIg2;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    instance-of v2, p1, LEg2;

    if-eqz v2, :cond_0

    move-object v1, p1

    check-cast v1, LEg2;

    :cond_0
    invoke-static {v0, v1}, Lje0;->q(LIg2;LEg2;)LIg2;

    move-result-object v1

    :cond_1
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()Z
    .locals 1

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f(LtI0;LRl2;)LtI0;
    .locals 1

    iget v0, p0, LEu;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topLevelType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "position"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1, p2}, LOg2;->f(LtI0;LRl2;)LtI0;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "topLevelType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "position"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LEu;->c:LOg2;

    invoke-virtual {v0, p1, p2}, LOg2;->f(LtI0;LRl2;)LtI0;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
