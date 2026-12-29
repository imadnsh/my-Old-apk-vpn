.class public final LMi0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public final a:LgW1;

.field public final b:I

.field public c:I

.field public final d:I


# direct methods
.method public constructor <init>(LgW1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMi0;->a:LgW1;

    iput p3, p0, LMi0;->b:I

    iput p2, p0, LMi0;->c:I

    iget p2, p1, LgW1;->h:I

    iput p2, p0, LMi0;->d:I

    iget-boolean p1, p1, LgW1;->g:Z

    if-eqz p1, :cond_0

    invoke-static {}, LiW1;->f()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    iget v0, p0, LMi0;->c:I

    iget v1, p0, LMi0;->b:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LMi0;->a:LgW1;

    iget v1, v0, LgW1;->h:I

    iget v2, p0, LMi0;->d:I

    if-eq v1, v2, :cond_0

    invoke-static {}, LiW1;->f()V

    :cond_0
    iget v1, p0, LMi0;->c:I

    iget-object v3, v0, LgW1;->a:[I

    invoke-static {v1, v3}, LiW1;->a(I[I)I

    move-result v3

    add-int/2addr v3, v1

    iput v3, p0, LMi0;->c:I

    new-instance v3, LhW1;

    invoke-direct {v3, v0, v1, v2}, LhW1;-><init>(LgW1;II)V

    return-object v3
.end method

.method public final remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
