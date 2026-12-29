.class public final Lck;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ldk;

.field public final synthetic g:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ldk;Lcom/facebook/react/bridge/ReactApplicationContext;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0

    iput-object p1, p0, Lck;->f:Ldk;

    iput-object p2, p0, Lck;->g:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p3, p0, Lck;->h:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lck;

    iget-object v0, p0, Lck;->g:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v1, p0, Lck;->h:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lck;->f:Ldk;

    invoke-direct {p1, v2, v0, v1, p2}, Lck;-><init>(Ldk;Lcom/facebook/react/bridge/ReactApplicationContext;Lkotlin/jvm/functions/Function1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lck;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lck;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lck;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lck;->f:Ldk;

    iget-object v0, p1, Ldk;->b:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lck;->g:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, LdT0;

    iget-object v0, p1, Ldk;->c:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p1, Ldk;->d:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p1, Ldk;->e:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    iget-object v0, p1, Ldk;->f:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    iget-object p1, p1, Ldk;->g:Lp8;

    invoke-virtual {p1}, Lp8;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-direct/range {v1 .. v7}, LdT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    new-instance p1, LhT0;

    iget-object v0, p0, Lck;->h:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-direct {p1, v0}, LhT0;-><init>(I)V

    return-object p1

    :cond_1
    :goto_0
    sget-object p1, LiT0;->a:LiT0;

    return-object p1
.end method
