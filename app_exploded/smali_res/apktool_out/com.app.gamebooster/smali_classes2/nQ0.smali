.class public LnQ0;
.super Lno2;
.source "SourceFile"


# static fields
.field public static final c:Lpd0;


# instance fields
.field public final a:LWX1;

.field public b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lpd0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lpd0;-><init>(I)V

    sput-object v0, LnQ0;->c:Lpd0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lno2;-><init>()V

    new-instance v0, LWX1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LWX1;-><init>(I)V

    iput-object v0, p0, LnQ0;->a:LWX1;

    iput-boolean v1, p0, LnQ0;->b:Z

    return-void
.end method


# virtual methods
.method public final onCleared()V
    .locals 9

    invoke-super {p0}, Lno2;->onCleared()V

    iget-object v0, p0, LnQ0;->a:LWX1;

    iget v1, v0, LWX1;->c:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    invoke-virtual {v0, v3}, LWX1;->e(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LlQ0;

    iget-object v5, v4, LlQ0;->l:LiQ0;

    invoke-virtual {v5}, LiQ0;->cancelLoad()Z

    invoke-virtual {v5}, LiQ0;->abandon()V

    iget-object v6, v4, LlQ0;->n:LmQ0;

    if-eqz v6, :cond_0

    invoke-virtual {v4, v6}, LlQ0;->h(Lld1;)V

    iget-boolean v7, v6, LmQ0;->c:Z

    if-eqz v7, :cond_0

    iget-object v7, v6, LmQ0;->b:LjQ0;

    iget-object v8, v6, LmQ0;->a:LiQ0;

    invoke-interface {v7, v8}, LjQ0;->onLoaderReset(LiQ0;)V

    :cond_0
    invoke-virtual {v5, v4}, LiQ0;->unregisterListener(LgQ0;)V

    if-eqz v6, :cond_1

    iget-boolean v4, v6, LmQ0;->c:Z

    :cond_1
    invoke-virtual {v5}, LiQ0;->reset()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iget v1, v0, LWX1;->c:I

    iget-object v3, v0, LWX1;->b:[Ljava/lang/Object;

    move v4, v2

    :goto_1
    if-ge v4, v1, :cond_3

    const/4 v5, 0x0

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    iput v2, v0, LWX1;->c:I

    return-void
.end method
