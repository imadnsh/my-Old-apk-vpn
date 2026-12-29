.class public final LQ7;
.super Laz0;
.source "SourceFile"


# instance fields
.field public final k:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LQ7;->k:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LQ7;

    if-eqz v0, :cond_0

    check-cast p1, LQ7;

    iget p1, p1, LQ7;->k:I

    iget v0, p0, LQ7;->k:I

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, LQ7;->k:I

    mul-int/lit8 v0, v0, 0x1f

    return v0
.end method
