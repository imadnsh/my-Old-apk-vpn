.class public final LuX0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LwX0;

.field public final synthetic h:Landroid/net/Uri;

.field public final synthetic i:Landroid/view/InputEvent;


# direct methods
.method public constructor <init>(LwX0;Landroid/net/Uri;Landroid/view/InputEvent;LyF;)V
    .locals 0

    iput-object p1, p0, LuX0;->g:LwX0;

    iput-object p2, p0, LuX0;->h:Landroid/net/Uri;

    iput-object p3, p0, LuX0;->i:Landroid/view/InputEvent;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LuX0;

    iget-object v0, p0, LuX0;->h:Landroid/net/Uri;

    iget-object v1, p0, LuX0;->i:Landroid/view/InputEvent;

    iget-object v2, p0, LuX0;->g:LwX0;

    invoke-direct {p1, v2, v0, v1, p2}, LuX0;-><init>(LwX0;Landroid/net/Uri;Landroid/view/InputEvent;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LuX0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LuX0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuX0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LuX0;->f:I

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

    iget-object p1, p0, LuX0;->g:LwX0;

    iget-object p1, p1, LwX0;->a:LAX0;

    iput v2, p0, LuX0;->f:I

    iget-object v1, p0, LuX0;->h:Landroid/net/Uri;

    iget-object v2, p0, LuX0;->i:Landroid/view/InputEvent;

    invoke-virtual {p1, v1, v2, p0}, LAX0;->f(Landroid/net/Uri;Landroid/view/InputEvent;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
