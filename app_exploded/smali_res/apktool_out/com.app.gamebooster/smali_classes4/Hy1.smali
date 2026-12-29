.class public final LHy1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LPy1;


# direct methods
.method public constructor <init>(LPy1;LyF;)V
    .locals 0

    iput-object p1, p0, LHy1;->g:LPy1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LHy1;

    iget-object v0, p0, LHy1;->g:LPy1;

    invoke-direct {p1, v0, p2}, LHy1;-><init>(LPy1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHy1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHy1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHy1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LHy1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v7, p0, LHy1;->g:LPy1;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget p1, LPy1;->q:I

    invoke-virtual {v7}, LPy1;->b()V

    iput v4, p0, LHy1;->f:I

    if-ne v2, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    iget-object p1, v7, LPy1;->n:LQA;

    invoke-virtual {p1, v2}, LnB0;->T(Ljava/lang/Object;)Z

    invoke-virtual {v7}, LPy1;->isWideColorGamutEnabled()Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, v7, LPy1;->f:Lcom/app/gamebooster/MainActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/view/Window;->setColorMode(I)V

    :cond_4
    invoke-virtual {v7}, LPy1;->composeLaunchOptions()Landroid/os/Bundle;

    move-result-object v6

    sget-boolean p1, LHA1;->a:Z

    if-eqz p1, :cond_5

    new-instance p1, Lhz1;

    invoke-virtual {v7}, LPy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v7}, LPy1;->getReactHost()LGz1;

    move-result-object v5

    iget-object v8, v7, LPy1;->g:Lzy1;

    invoke-virtual {v8}, Lzy1;->getMainComponentName()Ljava/lang/String;

    invoke-direct {p1, v1, v5, v6}, Lhz1;-><init>(Landroid/app/Activity;LGz1;Landroid/os/Bundle;)V

    goto :goto_1

    :cond_5
    invoke-virtual {v7}, LPy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v8

    invoke-virtual {v7}, LPy1;->getReactNativeHost()LUA1;

    move-result-object v9

    iget-object p1, v7, LPy1;->g:Lzy1;

    invoke-virtual {p1}, Lzy1;->getMainComponentName()Ljava/lang/String;

    invoke-virtual {v7}, LPy1;->isFabricEnabled()Z

    move-result v10

    new-instance v5, Lyy1;

    invoke-direct/range {v5 .. v10}, Lyy1;-><init>(Landroid/os/Bundle;LPy1;Landroid/app/Activity;LUA1;Z)V

    move-object p1, v5

    :goto_1
    const-class v1, Lzy1;

    const-string v5, "e"

    invoke-virtual {v1, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    iget-object v4, v7, LPy1;->g:Lzy1;

    invoke-virtual {v1, v4, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, v7, LPy1;->g:Lzy1;

    invoke-virtual {p1}, Lzy1;->getMainComponentName()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_6

    iget-object p1, v7, LPy1;->g:Lzy1;

    invoke-virtual {p1}, Lzy1;->getMainComponentName()Ljava/lang/String;

    move-result-object p1

    iput v3, p0, LHy1;->f:I

    const/4 v1, 0x0

    invoke-static {v7, p1, v1, p0}, LPy1;->a(LPy1;Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    return-object v2
.end method
