.class public final Lzb2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxb2;


# instance fields
.field public final a:Z

.field public final b:LOl1;

.field public final c:LOl1;

.field public final d:LLl1;

.field public final e:LLl1;


# direct methods
.method public constructor <init>(IIZ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-ltz p1, :cond_2

    const/16 v0, 0x18

    if-ge p1, v0, :cond_2

    if-ltz p2, :cond_1

    const/16 v0, 0x3c

    if-ge p2, v0, :cond_1

    iput-boolean p3, p0, Lzb2;->a:Z

    new-instance p3, Lwb2;

    const/4 v0, 0x0

    invoke-direct {p3, v0}, Lwb2;-><init>(I)V

    invoke-static {p3}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p3

    iput-object p3, p0, Lzb2;->b:LOl1;

    const/16 p3, 0xc

    if-lt p1, p3, :cond_0

    const/4 v0, 0x1

    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Lzb2;->c:LOl1;

    rem-int/2addr p1, p3

    new-instance p3, LLl1;

    invoke-direct {p3, p1}, LLl1;-><init>(I)V

    iput-object p3, p0, Lzb2;->d:LLl1;

    new-instance p1, LLl1;

    invoke-direct {p1, p2}, LLl1;-><init>(I)V

    iput-object p1, p0, Lzb2;->e:LLl1;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "initialMinute should be in [0..59] range"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "initialHour should in [0..23] range"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    iget-object v0, p0, Lzb2;->c:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final b(I)V
    .locals 1

    new-instance v0, Lwb2;

    invoke-direct {v0, p1}, Lwb2;-><init>(I)V

    iget-object p1, p0, Lzb2;->b:LOl1;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final c()I
    .locals 1

    iget-object v0, p0, Lzb2;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lwb2;

    iget v0, v0, Lwb2;->a:I

    return v0
.end method

.method public final d(I)V
    .locals 2

    const/16 v0, 0xc

    if-lt p1, v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0, v1}, Lzb2;->a(Z)V

    iget-object v1, p0, Lzb2;->d:LLl1;

    rem-int/2addr p1, v0

    invoke-virtual {v1, p1}, LLl1;->i(I)V

    return-void
.end method

.method public final e(I)V
    .locals 1

    iget-object v0, p0, Lzb2;->e:LLl1;

    invoke-virtual {v0, p1}, LLl1;->i(I)V

    return-void
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, Lzb2;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    return v0
.end method

.method public final g()Z
    .locals 1

    iget-boolean v0, p0, Lzb2;->a:Z

    return v0
.end method

.method public final h()I
    .locals 2

    iget-object v0, p0, Lzb2;->d:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    invoke-virtual {p0}, Lzb2;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0xc

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, Lzb2;->c:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method
