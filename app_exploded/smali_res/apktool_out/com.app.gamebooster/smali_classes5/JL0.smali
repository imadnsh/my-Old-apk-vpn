.class public final LJL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LOl1;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(III)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LJL0;->a:I

    iput p3, p0, LJL0;->b:I

    div-int v0, p1, p2

    mul-int/2addr v0, p2

    sub-int v1, v0, p3

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v0, p2

    add-int/2addr v0, p3

    invoke-static {v1, v0}, Lfk0;->w0(II)LBx0;

    move-result-object p2

    sget-object p3, LU81;->l:LU81;

    new-instance v0, LOl1;

    invoke-direct {v0, p2, p3}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v0, p0, LJL0;->c:LOl1;

    iput p1, p0, LJL0;->d:I

    return-void
.end method


# virtual methods
.method public final b(I)V
    .locals 4

    iget v0, p0, LJL0;->d:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LJL0;->d:I

    iget v0, p0, LJL0;->a:I

    div-int/2addr p1, v0

    mul-int/2addr p1, v0

    iget v1, p0, LJL0;->b:I

    sub-int v2, p1, v1

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr p1, v0

    add-int/2addr p1, v1

    invoke-static {v2, p1}, Lfk0;->w0(II)LBx0;

    move-result-object p1

    iget-object v0, p0, LJL0;->c:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LJL0;->c:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LBx0;

    return-object v0
.end method
