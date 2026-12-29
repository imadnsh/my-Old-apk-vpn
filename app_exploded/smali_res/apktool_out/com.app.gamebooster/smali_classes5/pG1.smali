.class public final LpG1;
.super Laz0;
.source "SourceFile"


# instance fields
.field public final k:Laz0;

.field public final l:I


# direct methods
.method public constructor <init>(Laz0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpG1;->k:Laz0;

    iput p2, p0, LpG1;->l:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LpG1;

    if-eqz v0, :cond_0

    check-cast p1, LpG1;

    iget-object v0, p1, LpG1;->k:Laz0;

    iget-object v1, p0, LpG1;->k:Laz0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget p1, p1, LpG1;->l:I

    iget v0, p0, LpG1;->l:I

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LpG1;->l:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LpG1;->k:Laz0;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
