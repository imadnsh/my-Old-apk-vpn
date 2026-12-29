.class public final LuJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAJ;
.implements LxJ;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:LvM;

.field public final c:LzJ;

.field public d:I

.field public e:LKF0;

.field public f:Ljava/util/List;

.field public g:I

.field public volatile h:LU01;

.field public i:Ljava/io/File;


# direct methods
.method public constructor <init>(Ljava/util/List;LvM;LzJ;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LuJ;->d:I

    iput-object p1, p0, LuJ;->a:Ljava/util/List;

    iput-object p2, p0, LuJ;->b:LvM;

    iput-object p3, p0, LuJ;->c:LzJ;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 7

    :cond_0
    :goto_0
    iget-object v0, p0, LuJ;->f:Ljava/util/List;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iget v3, p0, LuJ;->g:I

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v3, v0, :cond_3

    const/4 v0, 0x0

    iput-object v0, p0, LuJ;->h:LU01;

    :cond_1
    :goto_1
    if-nez v2, :cond_2

    iget v0, p0, LuJ;->g:I

    iget-object v3, p0, LuJ;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_2

    iget-object v0, p0, LuJ;->f:Ljava/util/List;

    iget v3, p0, LuJ;->g:I

    add-int/lit8 v4, v3, 0x1

    iput v4, p0, LuJ;->g:I

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV01;

    iget-object v3, p0, LuJ;->i:Ljava/io/File;

    iget-object v4, p0, LuJ;->b:LvM;

    iget v5, v4, LvM;->e:I

    iget v6, v4, LvM;->f:I

    iget-object v4, v4, LvM;->i:LBg1;

    invoke-interface {v0, v3, v5, v6, v4}, LV01;->b(Ljava/lang/Object;IILBg1;)LU01;

    move-result-object v0

    iput-object v0, p0, LuJ;->h:LU01;

    iget-object v0, p0, LuJ;->h:LU01;

    if-eqz v0, :cond_1

    iget-object v0, p0, LuJ;->b:LvM;

    iget-object v3, p0, LuJ;->h:LU01;

    iget-object v3, v3, LU01;->c:LyJ;

    invoke-interface {v3}, LyJ;->a()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v3}, LvM;->c(Ljava/lang/Class;)LZP0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LuJ;->h:LU01;

    iget-object v0, v0, LU01;->c:LyJ;

    iget-object v2, p0, LuJ;->b:LvM;

    iget-object v2, v2, LvM;->o:Lbs1;

    invoke-interface {v0, v2, p0}, LyJ;->d(Lbs1;LxJ;)V

    move v2, v1

    goto :goto_1

    :cond_2
    return v2

    :cond_3
    iget v0, p0, LuJ;->d:I

    add-int/2addr v0, v1

    iput v0, p0, LuJ;->d:I

    iget-object v1, p0, LuJ;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lt v0, v1, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, LuJ;->a:Ljava/util/List;

    iget v1, p0, LuJ;->d:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKF0;

    new-instance v1, LvJ;

    iget-object v3, p0, LuJ;->b:LvM;

    iget-object v4, v3, LvM;->n:LKF0;

    invoke-direct {v1, v0, v4}, LvJ;-><init>(LKF0;LKF0;)V

    iget-object v3, v3, LvM;->h:Lvy2;

    invoke-virtual {v3}, Lvy2;->f()LhU;

    move-result-object v3

    invoke-interface {v3, v1}, LhU;->d(LKF0;)Ljava/io/File;

    move-result-object v1

    iput-object v1, p0, LuJ;->i:Ljava/io/File;

    if-eqz v1, :cond_0

    iput-object v0, p0, LuJ;->e:LKF0;

    iget-object v0, p0, LuJ;->b:LvM;

    iget-object v0, v0, LvM;->c:Lvh0;

    invoke-virtual {v0}, Lvh0;->a()LfG1;

    move-result-object v0

    invoke-virtual {v0, v1}, LfG1;->f(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LuJ;->f:Ljava/util/List;

    iput v2, p0, LuJ;->g:I

    goto/16 :goto_0
.end method

.method public final c(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, LuJ;->c:LzJ;

    iget-object v1, p0, LuJ;->e:LKF0;

    iget-object v2, p0, LuJ;->h:LU01;

    iget-object v2, v2, LU01;->c:LyJ;

    const/4 v3, 0x3

    invoke-interface {v0, v1, p1, v2, v3}, LzJ;->c(LKF0;Ljava/lang/Exception;LyJ;I)V

    return-void
.end method

.method public final cancel()V
    .locals 1

    iget-object v0, p0, LuJ;->h:LU01;

    if-eqz v0, :cond_0

    iget-object v0, v0, LU01;->c:LyJ;

    invoke-interface {v0}, LyJ;->cancel()V

    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, LuJ;->c:LzJ;

    iget-object v1, p0, LuJ;->e:LKF0;

    iget-object v2, p0, LuJ;->h:LU01;

    iget-object v3, v2, LU01;->c:LyJ;

    const/4 v4, 0x3

    iget-object v5, p0, LuJ;->e:LKF0;

    move-object v2, p1

    invoke-interface/range {v0 .. v5}, LzJ;->a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V

    return-void
.end method
