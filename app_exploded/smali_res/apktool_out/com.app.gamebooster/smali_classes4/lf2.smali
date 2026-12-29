.class public final Llf2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaY;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LNY;


# direct methods
.method public constructor <init>(IILNY;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Llf2;->a:I

    .line 5
    iput p2, p0, Llf2;->b:I

    .line 6
    iput-object p3, p0, Llf2;->c:LNY;

    return-void
.end method

.method public constructor <init>(ILNY;I)V
    .locals 0

    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_0

    .line 1
    sget-object p2, LPY;->a:LRH;

    :cond_0
    const/4 p3, 0x0

    .line 2
    invoke-direct {p0, p1, p3, p2}, Llf2;-><init>(IILNY;)V

    return-void
.end method


# virtual methods
.method public final a(Lmf2;)Lmm2;
    .locals 3

    .line 1
    new-instance p1, LAd1;

    iget v0, p0, Llf2;->b:I

    iget-object v1, p0, Llf2;->c:LNY;

    iget v2, p0, Llf2;->a:I

    invoke-direct {p1, v2, v0, v1}, LAd1;-><init>(IILNY;)V

    return-object p1
.end method

.method public final a(Lmf2;)Lom2;
    .locals 3

    .line 2
    new-instance p1, LAd1;

    iget v0, p0, Llf2;->b:I

    iget-object v1, p0, Llf2;->c:LNY;

    iget v2, p0, Llf2;->a:I

    invoke-direct {p1, v2, v0, v1}, LAd1;-><init>(IILNY;)V

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Llf2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Llf2;

    iget v0, p1, Llf2;->a:I

    iget v2, p0, Llf2;->a:I

    if-ne v0, v2, :cond_0

    iget v0, p1, Llf2;->b:I

    iget v2, p0, Llf2;->b:I

    if-ne v0, v2, :cond_0

    iget-object p1, p1, Llf2;->c:LNY;

    iget-object v0, p0, Llf2;->c:LNY;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Llf2;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llf2;->c:LNY;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Llf2;->b:I

    add-int/2addr v1, v0

    return v1
.end method
