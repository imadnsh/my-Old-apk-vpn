.class public final Le1;
.super LIK1;
.source "SourceFile"


# instance fields
.field public final synthetic f:I

.field public final synthetic g:LnC0;

.field public final synthetic h:Ljava/lang/String;

.field public final i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LnC0;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Le1;->f:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Le1;->g:LnC0;

    iput-object p2, p0, Le1;->h:Ljava/lang/String;

    .line 3
    iget-object p1, p1, LnC0;->b:LtB0;

    .line 4
    iget-object p1, p1, LtB0;->b:Lyj1;

    .line 5
    iput-object p1, p0, Le1;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LnC0;Ljava/lang/String;LAQ1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Le1;->f:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Le1;->g:LnC0;

    iput-object p2, p0, Le1;->h:Ljava/lang/String;

    iput-object p3, p0, Le1;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A0(Ljava/lang/String;)V
    .locals 3

    const-string v0, "s"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LYB0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    iget-object p1, p0, Le1;->g:LnC0;

    iget-object v1, p0, Le1;->h:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void
.end method

.method public D(I)V
    .locals 1

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LIK1;->D(I)V

    return-void

    :pswitch_0
    invoke-static {p1}, Ljava/lang/Integer;->toUnsignedString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Le1;->A0(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public E(Ljava/lang/String;)V
    .locals 3

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LIK1;->E(Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LYB0;

    iget-object v1, p0, Le1;->i:Ljava/lang/Object;

    check-cast v1, LAQ1;

    const/4 v2, 0x0

    invoke-direct {v0, p1, v2, v1}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    iget-object p1, p0, Le1;->g:LnC0;

    iget-object v1, p0, Le1;->h:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LnC0;->N(LOB0;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final a()Lyj1;
    .locals 1

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Le1;->i:Ljava/lang/Object;

    check-cast v0, Lyj1;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Le1;->g:LnC0;

    iget-object v0, v0, LnC0;->b:LtB0;

    iget-object v0, v0, LtB0;->b:Lyj1;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public h(B)V
    .locals 1

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LIK1;->h(B)V

    return-void

    :pswitch_0
    invoke-static {p1}, Lvh2;->a(B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Le1;->A0(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public r(J)V
    .locals 1

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, LIK1;->r(J)V

    return-void

    :pswitch_0
    invoke-static {p1, p2}, Ljava/lang/Long;->toUnsignedString(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Le1;->A0(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public w(S)V
    .locals 1

    iget v0, p0, Le1;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LIK1;->w(S)V

    return-void

    :pswitch_0
    invoke-static {p1}, Lqi2;->a(S)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Le1;->A0(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
