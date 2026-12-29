.class public final Lah0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lch0;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:[I


# direct methods
.method public constructor <init>(Lch0;Landroid/content/Context;[ILyF;)V
    .locals 0

    iput-object p1, p0, Lah0;->h:Lch0;

    iput-object p2, p0, Lah0;->i:Landroid/content/Context;

    iput-object p3, p0, Lah0;->j:[I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, Lah0;

    iget-object v1, p0, Lah0;->i:Landroid/content/Context;

    iget-object v2, p0, Lah0;->j:[I

    iget-object v3, p0, Lah0;->h:Lch0;

    invoke-direct {v0, v3, v1, v2, p2}, Lah0;-><init>(Lch0;Landroid/content/Context;[ILyF;)V

    iput-object p1, v0, Lah0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lah0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lah0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lah0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lah0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lah0;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, Lah0;->h:Lch0;

    iget-object v3, p0, Lah0;->i:Landroid/content/Context;

    invoke-static {v1, p1, v3}, Lch0;->a(Lch0;LSG;Landroid/content/Context;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v5, p0, Lah0;->j:[I

    array-length v6, v5

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    array-length v6, v5

    const/4 v7, 0x0

    move v8, v7

    :goto_0
    if-ge v8, v6, :cond_2

    aget v9, v5, v8

    new-instance v10, LZg0;

    const/4 v11, 0x0

    invoke-direct {v10, v1, v3, v9, v11}, LZg0;-><init>(Lch0;Landroid/content/Context;ILyF;)V

    invoke-static {p1, v10}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_2
    iput v2, p0, Lah0;->f:I

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, Ls00;->a:Ls00;

    goto :goto_1

    :cond_3
    new-instance p1, Lnl;

    new-array v1, v7, [LuQ;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LuQ;

    invoke-direct {p1, v1}, Lnl;-><init>([LuQ;)V

    invoke-virtual {p1, p0}, Lnl;->a(LP32;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
