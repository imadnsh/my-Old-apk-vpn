.class public final LhW1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHC;
.implements Ljava/lang/Iterable;
.implements LwE0;


# instance fields
.field public final a:LgW1;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(LgW1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LhW1;->a:LgW1;

    iput p2, p0, LhW1;->b:I

    iput p3, p0, LhW1;->c:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LhW1;

    if-eqz v0, :cond_0

    check-cast p1, LhW1;

    iget v0, p1, LhW1;->b:I

    iget v1, p0, LhW1;->b:I

    if-ne v0, v1, :cond_0

    iget v0, p1, LhW1;->c:I

    iget v1, p0, LhW1;->c:I

    if-ne v0, v1, :cond_0

    iget-object p1, p1, LhW1;->a:LgW1;

    iget-object v0, p0, LhW1;->a:LgW1;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LhW1;->a:LgW1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, LhW1;->b:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 6

    iget-object v0, p0, LhW1;->a:LgW1;

    iget v1, v0, LgW1;->h:I

    iget v2, p0, LhW1;->c:I

    if-eq v1, v2, :cond_0

    invoke-static {}, LiW1;->f()V

    :cond_0
    iget v1, p0, LhW1;->b:I

    invoke-virtual {v0, v1}, LgW1;->l(I)LNi0;

    new-instance v2, LMi0;

    add-int/lit8 v3, v1, 0x1

    iget-object v4, v0, LgW1;->a:[I

    mul-int/lit8 v5, v1, 0x5

    add-int/lit8 v5, v5, 0x3

    aget v4, v4, v5

    add-int/2addr v4, v1

    invoke-direct {v2, v0, v3, v4}, LMi0;-><init>(LgW1;II)V

    return-object v2
.end method
