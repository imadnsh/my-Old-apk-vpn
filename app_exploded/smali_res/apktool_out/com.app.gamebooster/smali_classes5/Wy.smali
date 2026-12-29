.class public final LWy;
.super Lt0;
.source "SourceFile"


# instance fields
.field public final h:LoS1;

.field public final i:Luy0;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lus1;LoS1;Luy0;I)V
    .locals 0

    iput p4, p0, LWy;->j:I

    const-string p4, "producer"

    invoke-static {p1, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lt0;-><init>()V

    iput-object p2, p0, LWy;->h:LoS1;

    iput-object p3, p0, LWy;->i:Luy0;

    invoke-static {}, Lpe0;->F()V

    iget-object p4, p2, LDm;->f:Ljava/util/HashMap;

    iput-object p4, p0, Lt0;->a:Ljava/util/Map;

    invoke-static {}, Lpe0;->F()V

    invoke-virtual {p3, p2}, Luy0;->g(LoS1;)V

    invoke-static {}, Lpe0;->F()V

    new-instance p3, LM1;

    const/4 p4, 0x0

    invoke-direct {p3, p0, p4}, LM1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, p3, p2}, Lus1;->b(Ljm;Lvs1;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LWy;->j:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    check-cast p1, LAN;

    invoke-static {p1}, LAN;->h(LAN;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final close()Z
    .locals 2

    invoke-super {p0}, Lt0;->close()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {p0}, Lt0;->f()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LWy;->i:Luy0;

    iget-object v1, p0, LWy;->h:LoS1;

    invoke-virtual {v0, v1}, Luy0;->i(Lvs1;)V

    invoke-virtual {v1}, LDm;->e()V

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public getResult()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LWy;->j:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Lt0;->getResult()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-super {p0}, Lt0;->getResult()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final m(Ljava/lang/Object;ILvs1;)V
    .locals 1

    const-string v0, "producerContext"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ljm;->a(I)Z

    move-result p2

    check-cast p3, LDm;

    iget-object p3, p3, LDm;->f:Ljava/util/HashMap;

    invoke-virtual {p0, p1, p2, p3}, Lt0;->j(Ljava/lang/Object;ZLjava/util/Map;)Z

    move-result p1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object p1, p0, LWy;->i:Luy0;

    iget-object p2, p0, LWy;->h:LoS1;

    invoke-virtual {p1, p2}, Luy0;->e(Lvs1;)V

    :cond_0
    return-void
.end method
