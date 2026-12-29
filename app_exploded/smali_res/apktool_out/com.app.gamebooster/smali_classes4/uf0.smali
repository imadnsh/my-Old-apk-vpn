.class public final Luf0;
.super LLg0;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final e:LvV1;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, Luf0;->d:I

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, LLg0;-><init>()V

    sget-object p1, LvV1;->a:LvV1;

    iput-object p1, p0, Luf0;->e:LvV1;

    return-void

    :pswitch_0
    invoke-direct {p0}, LLg0;-><init>()V

    sget-object p1, LvV1;->a:LvV1;

    iput-object p1, p0, Luf0;->e:LvV1;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final b()LxV1;
    .locals 1

    iget v0, p0, Luf0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Luf0;->e:LvV1;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Luf0;->e:LvV1;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Landroid/content/Context;LAF;)V
    .locals 6

    iget v0, p0, Luf0;->d:I

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    const/4 v2, 0x1

    const/high16 v3, -0x80000000

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, Lvf0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lvf0;

    iget v4, v0, Lvf0;->h:I

    and-int v5, v4, v3

    if-eqz v5, :cond_0

    sub-int/2addr v4, v3

    iput v4, v0, Lvf0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lvf0;

    invoke-direct {v0, p0, p2}, Lvf0;-><init>(Luf0;LAF;)V

    :goto_0
    iget-object p2, v0, Lvf0;->f:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v3, v0, Lvf0;->h:I

    if-eqz v3, :cond_2

    if-eq v3, v2, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, LKs2;->a(Landroid/content/Context;)LJs2;

    move-result-object p2

    invoke-static {p1, p2}, LLD1;->h(Landroid/content/Context;LJs2;)Ljava/util/Map;

    move-result-object p1

    new-instance v1, Lsf0;

    const/4 v3, 0x3

    invoke-direct {v1, p2, p1, v3}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    new-instance p1, LwB;

    const p2, 0x75e87e27

    invoke-direct {p1, v1, v2, p2}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput v2, v0, Lvf0;->h:I

    invoke-static {p1, v0}, LK8;->e0(LwB;LAF;)V

    return-void

    :pswitch_0
    instance-of v0, p2, Ltf0;

    if-eqz v0, :cond_3

    move-object v0, p2

    check-cast v0, Ltf0;

    iget v4, v0, Ltf0;->h:I

    and-int v5, v4, v3

    if-eqz v5, :cond_3

    sub-int/2addr v4, v3

    iput v4, v0, Ltf0;->h:I

    goto :goto_1

    :cond_3
    new-instance v0, Ltf0;

    invoke-direct {v0, p0, p2}, Ltf0;-><init>(Luf0;LAF;)V

    :goto_1
    iget-object p2, v0, Ltf0;->f:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v3, v0, Ltf0;->h:I

    if-eqz v3, :cond_5

    if-eq v3, v2, :cond_4

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_5
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, LKs2;->a(Landroid/content/Context;)LJs2;

    move-result-object p2

    invoke-static {p1, p2}, LLD1;->h(Landroid/content/Context;LJs2;)Ljava/util/Map;

    move-result-object p1

    new-instance v1, Lsf0;

    const/4 v3, 0x0

    invoke-direct {v1, p2, p1, v3}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    new-instance p1, LwB;

    const p2, 0x59f37b19

    invoke-direct {p1, v1, v2, p2}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput v2, v0, Ltf0;->h:I

    invoke-static {p1, v0}, LK8;->e0(LwB;LAF;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
