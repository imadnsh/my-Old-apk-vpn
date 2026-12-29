.class public final LeQ;
.super LmQ;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(ILandroidx/media3/common/TrackGroup;ILhQ;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, LmQ;-><init>(ILandroidx/media3/common/TrackGroup;I)V

    iget-boolean p1, p4, LhQ;->f:Z

    invoke-static {p5, p1}, LUG1;->a(IZ)Z

    move-result p1

    iput p1, p0, LeQ;->e:I

    iget-object p1, p0, LmQ;->d:Landroidx/media3/common/Format;

    invoke-virtual {p1}, Landroidx/media3/common/Format;->getPixelCount()I

    move-result p1

    iput p1, p0, LeQ;->f:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, LeQ;->e:I

    return v0
.end method

.method public final bridge synthetic b(LmQ;)Z
    .locals 0

    check-cast p1, LeQ;

    const/4 p1, 0x0

    return p1
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, LeQ;

    iget v0, p0, LeQ;->f:I

    iget p1, p1, LeQ;->f:I

    invoke-static {v0, p1}, Ljava/lang/Integer;->compare(II)I

    move-result p1

    return p1
.end method
