.class public final Lg6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lus1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lg6;->a:I

    iput-object p1, p0, Lg6;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([LBa2;)V
    .locals 3

    const/4 v0, 0x3

    iput v0, p0, Lg6;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    check-cast p1, [LBa2;

    iput-object p1, p0, Lg6;->b:Ljava/lang/Object;

    .line 4
    array-length p1, p1

    if-gtz p1, :cond_1

    .line 5
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    if-ltz p1, :cond_0

    const/4 v1, 0x0

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v2, "index"

    filled-new-array {v2, v1, p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v1, "%s (%s) must be less than size (%s)"

    invoke-static {v1, p1}, LGa2;->D(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative size: "

    .line 9
    invoke-static {p1, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 10
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 3

    iget v0, p0, Lg6;->a:I

    packed-switch v0, :pswitch_data_0

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->a:LIr0;

    iget-object v0, v0, LIr0;->h:LFH1;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p1, v1, v2}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2}, Lg6;->c(ILjm;Lvs1;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {p1, v1, v2}, Ljm;->g(ILjava/lang/Object;)V

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    new-instance v0, Lf6;

    const/4 v1, 0x3

    invoke-direct {v0, p1, v1}, Lf6;-><init>(Ljm;I)V

    iget-object p1, p0, Lg6;->b:Ljava/lang/Object;

    check-cast p1, Lus1;

    invoke-interface {p1, v0, p2}, Lus1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_1
    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lg6;->b:Ljava/lang/Object;

    check-cast v0, Lus1;

    new-instance v1, Lf6;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v2}, Lf6;-><init>(Ljm;I)V

    invoke-interface {v0, v1, p2}, Lus1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lg6;->b:Ljava/lang/Object;

    check-cast v0, Lus1;

    new-instance v1, Lf6;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lf6;-><init>(Ljm;I)V

    invoke-interface {v0, v1, p2}, Lus1;->b(Ljm;Lvs1;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(ILjm;Lvs1;)Z
    .locals 4

    iget-object v0, p0, Lg6;->b:Ljava/lang/Object;

    check-cast v0, [LBa2;

    move-object v1, p3

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->a:LIr0;

    iget-object v1, v1, LIr0;->h:LFH1;

    :goto_0
    array-length v2, v0

    const/4 v3, -0x1

    if-ge p1, v2, :cond_1

    aget-object v2, v0, p1

    invoke-interface {v2, v1}, LBa2;->a(LFH1;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    move p1, v3

    :goto_1
    if-ne p1, v3, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    aget-object v0, v0, p1

    new-instance v1, LAa2;

    invoke-direct {v1, p0, p2, p3, p1}, LAa2;-><init>(Lg6;Ljm;Lvs1;I)V

    invoke-interface {v0, v1, p3}, Lus1;->b(Ljm;Lvs1;)V

    const/4 p1, 0x1

    return p1
.end method
