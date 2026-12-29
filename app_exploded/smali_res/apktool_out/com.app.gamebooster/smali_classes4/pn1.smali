.class public final Lpn1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:[Ljava/lang/String;

.field public final synthetic h:[I

.field public final synthetic i:Lnn1;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>([Ljava/lang/String;[ILnn1;ZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[I",
            "Lnn1;",
            "Z",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lpn1;->g:[Ljava/lang/String;

    iput-object p2, p0, Lpn1;->h:[I

    iput-object p3, p0, Lpn1;->i:Lnn1;

    iput-boolean p4, p0, Lpn1;->j:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lpn1;

    iget-object v3, p0, Lpn1;->i:Lnn1;

    iget-boolean v4, p0, Lpn1;->j:Z

    iget-object v1, p0, Lpn1;->g:[Ljava/lang/String;

    iget-object v2, p0, Lpn1;->h:[I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lpn1;-><init>([Ljava/lang/String;[ILnn1;ZLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lpn1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lpn1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lpn1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lpn1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, p0, Lpn1;->f:I

    const-wide/16 v3, 0x1f4

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, p0, Lpn1;->g:[Ljava/lang/String;

    array-length v0, p1

    iget-object v1, p0, Lpn1;->i:Lnn1;

    const/4 v3, 0x0

    if-nez v0, :cond_3

    move p1, v3

    goto/16 :goto_7

    :cond_3
    aget-object p1, p1, v3

    iget-object v0, p0, Lpn1;->h:[I

    array-length v4, v0

    if-nez v4, :cond_4

    goto :goto_1

    :cond_4
    aget v0, v0, v3

    if-nez v0, :cond_5

    move v0, v2

    goto :goto_2

    :cond_5
    :goto_1
    move v0, v3

    :goto_2
    const-string v4, "key"

    const-string v5, "PROMPTED_PERMISSION_"

    const-string v6, "USER_RESOLVED_PERMISSION_"

    const-string v7, "OneSignal"

    if-eqz v0, :cond_6

    sget v2, Lnn1;->g:I

    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v2

    invoke-static {v6, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v2, Llr1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v8, v7, v6}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_6

    :cond_6
    sget v8, Lnn1;->g:I

    iget-object v8, v1, Lnn1;->a:Lv42;

    invoke-virtual {v8}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LzH1;

    iget-boolean v8, v8, LzH1;->b:Z

    if-nez v8, :cond_7

    goto :goto_3

    :cond_7
    invoke-static {v6, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v8, v1, Lnn1;->a:Lv42;

    invoke-virtual {v8}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LzH1;

    iget-boolean v8, v8, LzH1;->c:Z

    iget-boolean v9, p0, Lpn1;->j:Z

    if-eqz v8, :cond_9

    if-nez v9, :cond_9

    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v2

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v2, Llr1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v8, v7, v6}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    :cond_8
    :goto_3
    move v2, v3

    goto :goto_5

    :cond_9
    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v10

    invoke-static {v5, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v10, Llr1;

    invoke-virtual {v10, v7, v11, v12}, Llr1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v10

    if-eqz v10, :cond_a

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto :goto_4

    :cond_a
    move v10, v3

    :goto_4
    if-eqz v10, :cond_b

    if-nez v8, :cond_b

    if-nez v9, :cond_b

    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v3

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v3, Llr1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v8, v7, v6}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_b
    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v2

    check-cast v2, Llr1;

    invoke-virtual {v2, v7, v6, v12}, Llr1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_5
    move v3, v2

    :goto_6
    invoke-virtual {v1}, Lnn1;->a()LCo0;

    move-result-object v2

    invoke-static {v5, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v2, Llr1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v5, v7, p1}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move p1, v3

    move v3, v0

    :goto_7
    iget-object v0, v1, Lnn1;->f:Ljava/lang/String;

    iget-object v2, v1, Lnn1;->c:Lg02;

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x0

    if-eqz v0, :cond_e

    iget-object v1, v1, Lnn1;->a:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LzH1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LzH1;->d:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTo0;

    if-eqz v1, :cond_d

    if-eqz v3, :cond_c

    invoke-interface {v1}, LTo0;->a()V

    goto :goto_8

    :cond_c
    invoke-interface {v1, p1}, LTo0;->b(Z)V

    :goto_8
    move-object p1, v4

    goto :goto_9

    :cond_d
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v1, "Missing handler for permissionRequestType: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    move-object p1, v5

    :goto_9
    if-nez p1, :cond_f

    const-string p1, "PermissionsViewModel: Cannot resolve callback because permissionRequestType is null. Ending permission flow."

    invoke-static {p1, v5}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v5, p1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_f
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v5, p1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-object v4
.end method
