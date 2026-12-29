.class public final Loh0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmD;


# static fields
.field public static final a:Loh0;

.field public static final b:Lj41;

.field public static final c:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Loh0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Loh0;->a:Loh0;

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    sput-object v0, Loh0;->b:Lj41;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Loh0;->c:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, Lkh0;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lkh0;

    iget v1, v0, Lkh0;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lkh0;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, Lkh0;

    invoke-direct {v0, p0, p4}, Lkh0;-><init>(Loh0;LAF;)V

    :goto_0
    iget-object p4, v0, Lkh0;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lkh0;->l:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lkh0;->i:Lj41;

    iget-object p3, v0, Lkh0;->h:Ljava/lang/String;

    iget-object p2, v0, Lkh0;->g:Lph0;

    iget-object v0, v0, Lkh0;->f:Landroid/content/Context;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    move-object p4, p1

    move-object p1, v0

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, Lkh0;->f:Landroid/content/Context;

    iput-object p2, v0, Lkh0;->g:Lph0;

    iput-object p3, v0, Lkh0;->h:Ljava/lang/String;

    sget-object p4, Loh0;->b:Lj41;

    iput-object p4, v0, Lkh0;->i:Lj41;

    iput v3, v0, Lkh0;->l:I

    invoke-virtual {p4, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Loh0;->c:Ljava/util/LinkedHashMap;

    invoke-interface {v1, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p2, p1, p3}, Lph0;->a(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p4, v0}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {p4, v0}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final b(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p4, Llh0;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Llh0;

    iget v1, v0, Llh0;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llh0;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, Llh0;

    invoke-direct {v0, p0, p4}, Llh0;-><init>(Loh0;LAF;)V

    :goto_0
    iget-object p4, v0, Llh0;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Llh0;->l:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llh0;->h:Ljava/io/Serializable;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Llh0;->g:Ljava/lang/Object;

    check-cast p2, Lkotlinx/coroutines/sync/Mutex;

    iget-object p3, v0, Llh0;->f:Ljava/lang/Object;

    check-cast p3, Ljava/lang/String;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Llh0;->i:Lj41;

    iget-object p2, v0, Llh0;->h:Ljava/io/Serializable;

    move-object p3, p2

    check-cast p3, Ljava/lang/String;

    iget-object p2, v0, Llh0;->g:Ljava/lang/Object;

    check-cast p2, Lph0;

    iget-object v2, v0, Llh0;->f:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    move-object p4, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, Llh0;->f:Ljava/lang/Object;

    iput-object p2, v0, Llh0;->g:Ljava/lang/Object;

    iput-object p3, v0, Llh0;->h:Ljava/io/Serializable;

    sget-object p4, Loh0;->b:Lj41;

    iput-object p4, v0, Llh0;->i:Lj41;

    iput v4, v0, Llh0;->l:I

    invoke-virtual {p4, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    :try_start_1
    sget-object v2, Loh0;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_6

    iput-object p3, v0, Llh0;->f:Ljava/lang/Object;

    iput-object p4, v0, Llh0;->g:Ljava/lang/Object;

    iput-object v2, v0, Llh0;->h:Ljava/io/Serializable;

    iput-object v5, v0, Llh0;->i:Lj41;

    iput v3, v0, Llh0;->l:I

    invoke-interface {p2, p1, p3}, Lph0;->b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object p2, p4

    move-object p4, p1

    move-object p1, v2

    :goto_3
    :try_start_2
    move-object v4, p4

    check-cast v4, LTJ;

    invoke-interface {p1, p3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :catchall_1
    move-exception p1

    move-object p2, p4

    goto :goto_5

    :cond_6
    move-object p2, p4

    :goto_4
    const-string p1, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore$lambda$2>"

    invoke-static {v4, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LTJ;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast p2, Lj41;

    invoke-virtual {p2, v5}, Lj41;->g(Ljava/lang/Object;)V

    return-object v4

    :goto_5
    check-cast p2, Lj41;

    invoke-virtual {p2, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final c(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p4, Lmh0;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lmh0;

    iget v1, v0, Lmh0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lmh0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lmh0;

    invoke-direct {v0, p0, p4}, Lmh0;-><init>(Loh0;LAF;)V

    :goto_0
    iget-object p4, v0, Lmh0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lmh0;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    return-object p4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput v4, v0, Lmh0;->h:I

    invoke-virtual {p0, p1, p2, p3, v0}, Loh0;->b(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    check-cast p4, LTJ;

    invoke-interface {p4}, LTJ;->getData()Ly90;

    move-result-object p1

    iput v3, v0, Lmh0;->h:I

    invoke-static {p1, v0}, LC90;->C(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object p1
.end method

.method public final d(Landroid/content/Context;LbK0;Ljava/lang/String;LWI0;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p5, Lnh0;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lnh0;

    iget v1, v0, Lnh0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lnh0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lnh0;

    invoke-direct {v0, p0, p5}, Lnh0;-><init>(Loh0;LAF;)V

    :goto_0
    iget-object p5, v0, Lnh0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lnh0;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    return-object p5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p4, v0, Lnh0;->f:LWI0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p4, v0, Lnh0;->f:LWI0;

    iput v4, v0, Lnh0;->i:I

    invoke-virtual {p0, p1, p2, p3, v0}, Loh0;->b(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    check-cast p5, LTJ;

    const/4 p1, 0x0

    iput-object p1, v0, Lnh0;->f:LWI0;

    iput v3, v0, Lnh0;->i:I

    invoke-interface {p5, p4, v0}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object p1
.end method
