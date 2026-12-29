.class public final Llu2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ler;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Landroid/content/ContentResolver;

.field public final synthetic j:Landroid/net/Uri;

.field public final synthetic k:LWH;

.field public final synthetic l:Ljr;

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;Landroid/net/Uri;LWH;Ljr;Landroid/content/Context;LyF;)V
    .locals 0

    iput-object p1, p0, Llu2;->i:Landroid/content/ContentResolver;

    iput-object p2, p0, Llu2;->j:Landroid/net/Uri;

    iput-object p3, p0, Llu2;->k:LWH;

    iput-object p4, p0, Llu2;->l:Ljr;

    iput-object p5, p0, Llu2;->m:Landroid/content/Context;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, Llu2;

    iget-object v4, p0, Llu2;->l:Ljr;

    iget-object v5, p0, Llu2;->m:Landroid/content/Context;

    iget-object v1, p0, Llu2;->i:Landroid/content/ContentResolver;

    iget-object v2, p0, Llu2;->j:Landroid/net/Uri;

    iget-object v3, p0, Llu2;->k:LWH;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Llu2;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;LWH;Ljr;Landroid/content/Context;LyF;)V

    iput-object p1, v0, Llu2;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Llu2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Llu2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Llu2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Llu2;->g:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Llu2;->k:LWH;

    iget-object v5, p0, Llu2;->i:Landroid/content/ContentResolver;

    if-eqz v1, :cond_3

    if-eq v1, v3, :cond_2

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Llu2;->f:Ler;

    iget-object v6, p0, Llu2;->h:Ljava/lang/Object;

    check-cast v6, LA90;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    move-object p1, v6

    move-object v6, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v1, p0, Llu2;->f:Ler;

    iget-object v6, p0, Llu2;->h:Ljava/lang/Object;

    check-cast v6, LA90;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Llu2;->h:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Llu2;->j:Landroid/net/Uri;

    const/4 v6, 0x0

    invoke-virtual {v5, v1, v6, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    :try_start_2
    iget-object v1, p0, Llu2;->l:Ljr;

    new-instance v6, Ler;

    invoke-direct {v6, v1}, Ler;-><init>(Ljr;)V

    :goto_0
    iput-object p1, p0, Llu2;->h:Ljava/lang/Object;

    iput-object v6, p0, Llu2;->f:Ler;

    iput v3, p0, Llu2;->g:I

    invoke-virtual {v6, p0}, Ler;->a(LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v9, v6

    move-object v6, p1

    move-object p1, v1

    move-object v1, v9

    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v1}, Ler;->c()Ljava/lang/Object;

    iget-object p1, p0, Llu2;->m:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v7, "animator_duration_scale"

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {p1, v7, v8}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result p1

    new-instance v7, Ljava/lang/Float;

    invoke-direct {v7, p1}, Ljava/lang/Float;-><init>(F)V

    iput-object v6, p0, Llu2;->h:Ljava/lang/Object;

    iput-object v1, p0, Llu2;->f:Ler;

    iput v2, p0, Llu2;->g:I

    invoke-interface {v6, v7, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v0, :cond_0

    :goto_2
    return-object v0

    :cond_5
    invoke-virtual {v5, v4}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    invoke-virtual {v5, v4}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    throw p1
.end method
