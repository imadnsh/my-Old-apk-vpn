.class public final LLX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHC;
.implements Ljava/lang/Iterable;
.implements LwE0;


# instance fields
.field public final a:LgW1;

.field public final b:I

.field public final c:LpG1;


# direct methods
.method public constructor <init>(LgW1;ILNi0;LpG1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLX1;->a:LgW1;

    iput p2, p0, LLX1;->b:I

    iput-object p4, p0, LLX1;->c:LpG1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LLX1;

    if-eqz v0, :cond_0

    check-cast p1, LLX1;

    iget v0, p1, LLX1;->b:I

    iget v1, p0, LLX1;->b:I

    if-ne v0, v1, :cond_0

    iget-object v0, p1, LLX1;->a:LgW1;

    iget-object v1, p0, LLX1;->a:LgW1;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, LLX1;->c:LpG1;

    iget-object v0, p0, LLX1;->c:LpG1;

    invoke-virtual {p1, v0}, LpG1;->equals(Ljava/lang/Object;)Z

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

    iget v0, p0, LLX1;->b:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LLX1;->a:LgW1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LLX1;->c:LpG1;

    invoke-virtual {v0}, LpG1;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 5

    new-instance v0, LKX1;

    const/4 v1, 0x0

    iget-object v2, p0, LLX1;->c:LpG1;

    iget-object v3, p0, LLX1;->a:LgW1;

    iget v4, p0, LLX1;->b:I

    invoke-direct {v0, v3, v4, v1, v2}, LKX1;-><init>(LgW1;ILNi0;Laz0;)V

    return-object v0
.end method
