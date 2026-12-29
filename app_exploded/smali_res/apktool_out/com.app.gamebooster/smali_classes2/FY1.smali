.class public final LFY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public final c:Ljava/lang/CharSequence;

.field public final d:LYv;

.field public final e:Z

.field public f:I

.field public g:I

.field public final synthetic h:Lty2;


# direct methods
.method public constructor <init>(Lty2;LSp;Ljava/lang/CharSequence;)V
    .locals 0

    iput-object p1, p0, LFY1;->h:Lty2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x2

    iput p1, p0, LFY1;->a:I

    const/4 p1, 0x0

    iput p1, p0, LFY1;->f:I

    iget-object p1, p2, LSp;->d:Ljava/lang/Object;

    check-cast p1, LYv;

    iput-object p1, p0, LFY1;->d:LYv;

    iget-boolean p1, p2, LSp;->c:Z

    iput-boolean p1, p0, LFY1;->e:Z

    iget p1, p2, LSp;->b:I

    iput p1, p0, LFY1;->g:I

    iput-object p3, p0, LFY1;->c:Ljava/lang/CharSequence;

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 9

    iget v0, p0, LFY1;->a:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_d

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_c

    const/4 v3, 0x2

    if-eq v0, v3, :cond_b

    iput v1, p0, LFY1;->a:I

    iget v0, p0, LFY1;->f:I

    :cond_0
    :goto_0
    iget v1, p0, LFY1;->f:I

    const/4 v3, 0x3

    const/4 v4, -0x1

    if-eq v1, v4, :cond_a

    iget-object v5, p0, LFY1;->h:Lty2;

    iget-object v5, v5, Lty2;->a:Ljava/lang/Object;

    check-cast v5, LZv;

    iget-object v6, p0, LFY1;->c:Ljava/lang/CharSequence;

    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v7

    invoke-static {v1, v7}, LCg2;->B(II)V

    :goto_1
    if-ge v1, v7, :cond_2

    invoke-interface {v6, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v8

    invoke-virtual {v5, v8}, LZv;->a(C)Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, -0x1

    :goto_2
    iget-object v5, p0, LFY1;->c:Ljava/lang/CharSequence;

    if-ne v1, v4, :cond_3

    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v1

    iput v4, p0, LFY1;->f:I

    goto :goto_3

    :cond_3
    add-int/lit8 v6, v1, 0x1

    iput v6, p0, LFY1;->f:I

    :goto_3
    iget v6, p0, LFY1;->f:I

    if-ne v6, v0, :cond_4

    add-int/lit8 v6, v6, 0x1

    iput v6, p0, LFY1;->f:I

    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-le v6, v1, :cond_0

    iput v4, p0, LFY1;->f:I

    goto :goto_0

    :cond_4
    :goto_4
    iget-object v6, p0, LFY1;->d:LYv;

    if-ge v0, v1, :cond_5

    invoke-interface {v5, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v7

    invoke-virtual {v6, v7}, LYv;->a(C)Z

    move-result v7

    if-eqz v7, :cond_5

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_5
    :goto_5
    if-le v1, v0, :cond_6

    add-int/lit8 v7, v1, -0x1

    invoke-interface {v5, v7}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v7

    invoke-virtual {v6, v7}, LYv;->a(C)Z

    move-result v7

    if-eqz v7, :cond_6

    add-int/lit8 v1, v1, -0x1

    goto :goto_5

    :cond_6
    iget-boolean v7, p0, LFY1;->e:Z

    if-eqz v7, :cond_7

    if-ne v0, v1, :cond_7

    iget v0, p0, LFY1;->f:I

    goto :goto_0

    :cond_7
    iget v7, p0, LFY1;->g:I

    if-ne v7, v2, :cond_8

    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v1

    iput v4, p0, LFY1;->f:I

    :goto_6
    if-le v1, v0, :cond_9

    add-int/lit8 v4, v1, -0x1

    invoke-interface {v5, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    invoke-virtual {v6, v4}, LYv;->a(C)Z

    move-result v4

    if-eqz v4, :cond_9

    add-int/lit8 v1, v1, -0x1

    goto :goto_6

    :cond_8
    sub-int/2addr v7, v2

    iput v7, p0, LFY1;->g:I

    :cond_9
    invoke-interface {v5, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_a
    iput v3, p0, LFY1;->a:I

    const/4 v0, 0x0

    :goto_7
    iput-object v0, p0, LFY1;->b:Ljava/lang/String;

    iget v0, p0, LFY1;->a:I

    if-eq v0, v3, :cond_b

    iput v2, p0, LFY1;->a:I

    return v2

    :cond_b
    const/4 v0, 0x0

    return v0

    :cond_c
    return v2

    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, LFY1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    iput v0, p0, LFY1;->a:I

    iget-object v0, p0, LFY1;->b:Ljava/lang/String;

    const/4 v1, 0x0

    iput-object v1, p0, LFY1;->b:Ljava/lang/String;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method
