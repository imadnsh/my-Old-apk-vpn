.class public final La7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, La7;->i:I

    iput-object p1, p0, La7;->j:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, La7;->i:I

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v4, 0x0

    const/4 v5, 0x3

    sget-object v6, LTi2;->a:LTi2;

    iget-object v7, p0, La7;->j:Ljava/lang/String;

    packed-switch v0, :pswitch_data_0

    check-cast p1, LYP1;

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_0
    check-cast p1, LYP1;

    invoke-static {p1, v5}, LWP1;->d(LYP1;I)V

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_1
    check-cast p1, LYP1;

    invoke-static {p1}, LWP1;->g(LYP1;)V

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_2
    check-cast p1, LYP1;

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_3
    check-cast p1, LYP1;

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->L:LXP1;

    invoke-interface {p1, v0, v7}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v6

    :pswitch_4
    check-cast p1, LYP1;

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_5
    check-cast p1, LYP1;

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-static {p1, v0}, LWP1;->d(LYP1;I)V

    return-object v6

    :pswitch_6
    check-cast p1, LYP1;

    new-instance v0, Lwd;

    invoke-direct {v0, v3, v7, v4}, Lwd;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->B:LXP1;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v2}, LWP1;->d(LYP1;I)V

    return-object v6

    :pswitch_7
    check-cast p1, LYP1;

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->j:LXP1;

    sget-object v1, LWP1;->a:[LqF0;

    aget-object v1, v1, v5

    new-instance v1, LUP0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_8
    check-cast p1, LYP1;

    new-instance v0, Lwd;

    invoke-direct {v0, v3, v7, v4}, Lwd;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->B:LXP1;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v2}, LWP1;->d(LYP1;I)V

    return-object v6

    :pswitch_9
    check-cast p1, LYP1;

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->d:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    aget-object v1, v2, v1

    invoke-interface {p1, v0, v7}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v6

    :pswitch_a
    check-cast p1, LYP1;

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->j:LXP1;

    sget-object v1, LWP1;->a:[LqF0;

    aget-object v1, v1, v5

    new-instance v1, LUP0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v7}, LWP1;->b(LYP1;Ljava/lang/String;)V

    return-object v6

    :pswitch_b
    check-cast p1, LYP1;

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->d:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    aget-object v1, v2, v1

    invoke-interface {p1, v0, v7}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v6

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
