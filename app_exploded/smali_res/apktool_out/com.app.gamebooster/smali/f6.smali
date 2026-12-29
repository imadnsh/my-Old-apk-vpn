.class public final Lf6;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljm;I)V
    .locals 0

    iput p2, p0, Lf6;->c:I

    invoke-direct {p0, p1}, LKQ;-><init>(Ljm;)V

    return-void
.end method


# virtual methods
.method public final h(ILjava/lang/Object;)V
    .locals 2

    iget v0, p0, Lf6;->c:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Ljm;->a(I)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p0, LKQ;->b:Ljm;

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Ljm;->g(ILjava/lang/Object;)V

    :cond_0
    return-void

    :pswitch_0
    check-cast p2, LF00;

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p2}, LF00;->G(LF00;)Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz p2, :cond_1

    iget-object p2, p2, LF00;->a:LAN;

    invoke-static {p2}, LAN;->g(LAN;)LAN;

    move-result-object v0

    :cond_1
    iget-object p2, p0, LKQ;->b:Ljm;

    invoke-virtual {p2, p1, v0}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LAN;->h(LAN;)V

    return-void

    :catchall_0
    move-exception p1

    invoke-static {v0}, LAN;->h(LAN;)V

    throw p1

    :pswitch_1
    check-cast p2, LAN;

    invoke-static {p1}, Ljm;->b(I)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    :goto_0
    return-void

    :pswitch_2
    check-cast p2, LF00;

    iget-object v0, p0, LKQ;->b:Ljm;

    if-nez p2, :cond_3

    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, LF00;->C(LF00;)Z

    move-result v1

    if-nez v1, :cond_4

    invoke-virtual {p2}, LF00;->A()V

    :cond_4
    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
