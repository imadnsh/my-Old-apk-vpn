.class public final Lk1;
.super Ll1;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# instance fields
.field public final a:Ll1;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(Ll1;II)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1;->a:Ll1;

    iput p2, p0, Lk1;->b:I

    sget-object v0, Ll1;->Companion:Lh1;

    invoke-virtual {p1}, Ll0;->size()I

    move-result p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, p3, p1}, Lh1;->d(III)V

    sub-int/2addr p3, p2

    iput p3, p0, Lk1;->c:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ll1;->Companion:Lh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lk1;->c:I

    invoke-static {p1, v0}, Lh1;->b(II)V

    iget v0, p0, Lk1;->b:I

    add-int/2addr v0, p1

    iget-object p1, p0, Lk1;->a:Ll1;

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getSize()I
    .locals 1

    iget v0, p0, Lk1;->c:I

    return v0
.end method

.method public final subList(II)Ljava/util/List;
    .locals 2

    sget-object v0, Ll1;->Companion:Lh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lk1;->c:I

    invoke-static {p1, p2, v0}, Lh1;->d(III)V

    new-instance v0, Lk1;

    iget v1, p0, Lk1;->b:I

    add-int/2addr p1, v1

    add-int/2addr v1, p2

    iget-object p2, p0, Lk1;->a:Ll1;

    invoke-direct {v0, p2, p1, v1}, Lk1;-><init>(Ll1;II)V

    return-object v0
.end method
