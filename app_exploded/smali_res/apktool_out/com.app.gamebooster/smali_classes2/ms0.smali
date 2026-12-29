.class public final Lms0;
.super Ll1;
.source "SourceFile"


# instance fields
.field public final a:LK1;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(LK1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lms0;->a:LK1;

    iput p2, p0, Lms0;->b:I

    invoke-virtual {p1}, Ll0;->size()I

    move-result p1

    invoke-static {p2, p3, p1}, Lsh0;->v(III)V

    sub-int/2addr p3, p2

    iput p3, p0, Lms0;->c:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lms0;->c:I

    invoke-static {p1, v0}, Lsh0;->t(II)V

    iget v0, p0, Lms0;->b:I

    add-int/2addr v0, p1

    iget-object p1, p0, Lms0;->a:LK1;

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getSize()I
    .locals 1

    iget v0, p0, Lms0;->c:I

    return v0
.end method

.method public final subList(II)Ljava/util/List;
    .locals 2

    iget v0, p0, Lms0;->c:I

    invoke-static {p1, p2, v0}, Lsh0;->v(III)V

    new-instance v0, Lms0;

    iget v1, p0, Lms0;->b:I

    add-int/2addr p1, v1

    add-int/2addr v1, p2

    iget-object p2, p0, Lms0;->a:LK1;

    invoke-direct {v0, p2, p1, v1}, Lms0;-><init>(LK1;II)V

    return-object v0
.end method
