.class public final LXg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lch0;

.field public g:Landroid/content/Context;

.field public h:I

.field public i:I

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lch0;

.field public final synthetic m:Landroid/content/Context;

.field public final synthetic n:[I


# direct methods
.method public constructor <init>(Lch0;Landroid/content/Context;[ILyF;)V
    .locals 0

    iput-object p1, p0, LXg0;->l:Lch0;

    iput-object p2, p0, LXg0;->m:Landroid/content/Context;

    iput-object p3, p0, LXg0;->n:[I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LXg0;

    iget-object v1, p0, LXg0;->m:Landroid/content/Context;

    iget-object v2, p0, LXg0;->n:[I

    iget-object v3, p0, LXg0;->l:Lch0;

    invoke-direct {v0, v3, v1, v2, p2}, LXg0;-><init>(Lch0;Landroid/content/Context;[ILyF;)V

    iput-object p1, v0, LXg0;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LXg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LXg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LXg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LXg0;->j:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget v1, p0, LXg0;->i:I

    iget v3, p0, LXg0;->h:I

    iget-object v4, p0, LXg0;->g:Landroid/content/Context;

    iget-object v5, p0, LXg0;->f:Lch0;

    iget-object v6, p0, LXg0;->k:Ljava/lang/Object;

    check-cast v6, [I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LXg0;->k:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, LXg0;->l:Lch0;

    iget-object v3, p0, LXg0;->m:Landroid/content/Context;

    invoke-static {v1, p1, v3}, Lch0;->a(Lch0;LSG;Landroid/content/Context;)V

    iget-object p1, p0, LXg0;->n:[I

    array-length v4, p1

    const/4 v5, 0x0

    move v6, v5

    move-object v5, v1

    move v1, v4

    move-object v4, v3

    move v3, v6

    move-object v6, p1

    :goto_0
    if-ge v3, v1, :cond_3

    aget p1, v6, v3

    invoke-virtual {v5}, Lch0;->b()LLg0;

    move-result-object v7

    iput-object v6, p0, LXg0;->k:Ljava/lang/Object;

    iput-object v5, p0, LXg0;->f:Lch0;

    iput-object v4, p0, LXg0;->g:Landroid/content/Context;

    iput v3, p0, LXg0;->h:I

    iput v1, p0, LXg0;->i:I

    iput v2, p0, LXg0;->j:I

    invoke-virtual {v7, v4, p1, p0}, LLg0;->a(Landroid/content/Context;ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_1
    add-int/2addr v3, v2

    goto :goto_0

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
