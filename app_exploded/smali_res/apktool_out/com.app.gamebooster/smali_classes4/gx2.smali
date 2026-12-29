.class public final Lgx2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcz2;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I


# virtual methods
.method public final a()Z
    .locals 2

    iget v0, p0, Lgx2;->a:I

    iget v1, p0, Lgx2;->b:I

    add-int/2addr v0, v1

    iget v1, p0, Lgx2;->c:I

    add-int/2addr v0, v1

    iget v1, p0, Lgx2;->d:I

    add-int/2addr v0, v1

    iget v1, p0, Lgx2;->e:I

    add-int/2addr v0, v1

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
