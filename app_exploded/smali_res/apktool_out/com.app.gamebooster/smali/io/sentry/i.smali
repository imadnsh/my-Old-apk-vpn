.class public final Lio/sentry/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public a:I

.field public b:I

.field public c:Z

.field public final synthetic d:Lio/sentry/j;


# direct methods
.method public constructor <init>(Lio/sentry/j;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/i;->d:Lio/sentry/j;

    iget v0, p1, Lio/sentry/j;->b:I

    iput v0, p0, Lio/sentry/i;->a:I

    const/4 v0, -0x1

    iput v0, p0, Lio/sentry/i;->b:I

    iget-boolean p1, p1, Lio/sentry/j;->d:Z

    iput-boolean p1, p0, Lio/sentry/i;->c:Z

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    iget-boolean v0, p0, Lio/sentry/i;->c:Z

    if-nez v0, :cond_1

    iget v0, p0, Lio/sentry/i;->a:I

    iget-object v1, p0, Lio/sentry/i;->d:Lio/sentry/j;

    iget v1, v1, Lio/sentry/j;->c:I

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0}, Lio/sentry/i;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/i;->c:Z

    iget v1, p0, Lio/sentry/i;->a:I

    iput v1, p0, Lio/sentry/i;->b:I

    add-int/lit8 v2, v1, 0x1

    iget-object v3, p0, Lio/sentry/i;->d:Lio/sentry/j;

    iget v4, v3, Lio/sentry/j;->e:I

    if-lt v2, v4, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iput v0, p0, Lio/sentry/i;->a:I

    iget-object v0, v3, Lio/sentry/j;->a:[Ljava/lang/Object;

    aget-object v0, v0, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 8

    iget-object v0, p0, Lio/sentry/i;->d:Lio/sentry/j;

    iget v1, v0, Lio/sentry/j;->e:I

    iget v2, p0, Lio/sentry/i;->b:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_7

    iget v4, v0, Lio/sentry/j;->b:I

    if-ne v2, v4, :cond_0

    invoke-virtual {v0}, Lio/sentry/j;->remove()Ljava/lang/Object;

    iput v3, p0, Lio/sentry/i;->b:I

    return-void

    :cond_0
    add-int/lit8 v5, v2, 0x1

    const/4 v6, 0x0

    if-ge v4, v2, :cond_1

    iget v4, v0, Lio/sentry/j;->c:I

    if-ge v5, v4, :cond_1

    iget-object v7, v0, Lio/sentry/j;->a:[Ljava/lang/Object;

    sub-int/2addr v4, v5

    invoke-static {v7, v5, v7, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_2

    :cond_1
    :goto_0
    iget v2, v0, Lio/sentry/j;->c:I

    if-eq v5, v2, :cond_4

    if-lt v5, v1, :cond_2

    iget-object v2, v0, Lio/sentry/j;->a:[Ljava/lang/Object;

    add-int/lit8 v5, v5, -0x1

    aget-object v4, v2, v6

    aput-object v4, v2, v5

    :goto_1
    move v5, v6

    goto :goto_0

    :cond_2
    iget-object v2, v0, Lio/sentry/j;->a:[Ljava/lang/Object;

    add-int/lit8 v4, v5, -0x1

    if-gez v4, :cond_3

    add-int/lit8 v4, v1, -0x1

    :cond_3
    aget-object v7, v2, v5

    aput-object v7, v2, v4

    add-int/lit8 v5, v5, 0x1

    if-lt v5, v1, :cond_1

    goto :goto_1

    :cond_4
    :goto_2
    iput v3, p0, Lio/sentry/i;->b:I

    iget v2, v0, Lio/sentry/j;->c:I

    add-int/2addr v2, v3

    if-gez v2, :cond_5

    add-int/lit8 v2, v1, -0x1

    :cond_5
    iput v2, v0, Lio/sentry/j;->c:I

    iget-object v4, v0, Lio/sentry/j;->a:[Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v5, v4, v2

    iput-boolean v6, v0, Lio/sentry/j;->d:Z

    iget v0, p0, Lio/sentry/i;->a:I

    add-int/2addr v0, v3

    if-gez v0, :cond_6

    add-int/lit8 v0, v1, -0x1

    :cond_6
    iput v0, p0, Lio/sentry/i;->a:I

    return-void

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method
