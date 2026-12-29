.class public final Lwf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final e:Lwf1;

.field public static final f:Lwf1;

.field public static final g:Lwf1;

.field public static final h:Lwf1;


# instance fields
.field public final synthetic d:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, Lwf1;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, Lwf1;-><init>(III)V

    sput-object v0, Lwf1;->e:Lwf1;

    new-instance v0, Lwf1;

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v1, v2}, Lwf1;-><init>(III)V

    sput-object v0, Lwf1;->f:Lwf1;

    new-instance v0, Lwf1;

    const/4 v1, 0x2

    const/4 v2, 0x2

    invoke-direct {v0, v3, v1, v2}, Lwf1;-><init>(III)V

    sput-object v0, Lwf1;->g:Lwf1;

    new-instance v0, Lwf1;

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, Lwf1;-><init>(III)V

    sput-object v0, Lwf1;->h:Lwf1;

    return-void
.end method

.method public synthetic constructor <init>(III)V
    .locals 1

    iput p3, p0, Lwf1;->d:I

    const/4 p3, 0x1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, p3, v0}, LS80;-><init>(IIIB)V

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 2

    iget p5, p0, Lwf1;->d:I

    packed-switch p5, :pswitch_data_0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p5

    invoke-virtual {p1, p2}, LOw;->e(I)I

    move-result p1

    instance-of p2, p5, LwG1;

    if-eqz p2, :cond_0

    move-object p2, p5

    check-cast p2, LwG1;

    iget-object v0, p4, LuG1;->e:LX31;

    invoke-virtual {v0, p2}, LX31;->b(Ljava/lang/Object;)V

    iget-object v0, p4, LuG1;->d:LP31;

    invoke-virtual {v0, p2}, LP31;->a(Ljava/lang/Object;)Z

    :cond_0
    iget p2, p3, LjW1;->t:I

    invoke-virtual {p3, p2, p1, p5}, LjW1;->K(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, LwG1;

    if-eqz p2, :cond_1

    check-cast p1, LwG1;

    invoke-virtual {p4, p1}, LuG1;->e(LwG1;)V

    goto :goto_0

    :cond_1
    instance-of p2, p1, LND1;

    if-eqz p2, :cond_2

    check-cast p1, LND1;

    invoke-virtual {p1}, LND1;->d()V

    :cond_2
    :goto_0
    return-void

    :pswitch_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p5

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP7;

    invoke-virtual {p1, p2}, LOw;->e(I)I

    move-result p1

    instance-of p2, p5, LwG1;

    if-eqz p2, :cond_3

    move-object p2, p5

    check-cast p2, LwG1;

    iget-object v1, p4, LuG1;->e:LX31;

    invoke-virtual {v1, p2}, LX31;->b(Ljava/lang/Object;)V

    iget-object v1, p4, LuG1;->d:LP31;

    invoke-virtual {v1, p2}, LP31;->a(Ljava/lang/Object;)Z

    :cond_3
    invoke-virtual {p3, v0}, LjW1;->c(LP7;)I

    move-result p2

    invoke-virtual {p3, p2, p1, p5}, LjW1;->K(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, LwG1;

    if-eqz p2, :cond_4

    check-cast p1, LwG1;

    invoke-virtual {p4, p1}, LuG1;->e(LwG1;)V

    goto :goto_1

    :cond_4
    instance-of p2, p1, LND1;

    if-eqz p2, :cond_5

    check-cast p1, LND1;

    invoke-virtual {p1}, LND1;->d()V

    :cond_5
    :goto_1
    return-void

    :pswitch_1
    const/4 p4, 0x0

    invoke-virtual {p1, p4}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, LP7;

    invoke-virtual {p1, p4}, LOw;->e(I)I

    move-result p1

    invoke-interface {p2}, Lyh;->r()V

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, p5}, LjW1;->c(LP7;)I

    move-result p4

    invoke-virtual {p3, p4}, LjW1;->D(I)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lyh;->m(ILjava/lang/Object;)V

    return-void

    :pswitch_2
    const/4 p4, 0x0

    invoke-virtual {p1, p4}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lte0;

    invoke-interface {p5}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p5

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP7;

    invoke-virtual {p1, p4}, LOw;->e(I)I

    move-result p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, v0}, LjW1;->c(LP7;)I

    move-result p4

    invoke-virtual {p3, p4, p5}, LjW1;->U(ILjava/lang/Object;)V

    invoke-interface {p2, p1, p5}, Lyh;->f(ILjava/lang/Object;)V

    invoke-interface {p2, p5}, Lyh;->n(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e(LOw;)LP7;
    .locals 1

    iget v0, p0, Lwf1;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LS80;->e(LOw;)LP7;

    move-result-object p1

    return-object p1

    :pswitch_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LP7;

    return-object p1

    :pswitch_1
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LP7;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
