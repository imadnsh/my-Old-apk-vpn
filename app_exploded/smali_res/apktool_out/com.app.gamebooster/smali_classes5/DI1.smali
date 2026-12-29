.class public final LDI1;
.super Lkw;
.source "SourceFile"


# instance fields
.field public final b:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Lkw;-><init>()V

    iput p1, p0, LDI1;->b:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)V
    .locals 2

    const-string v0, "drawingOperations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lkw;->a:Z

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p1}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    iget v1, p0, LDI1;->b:I

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-static {p1, v1, v0}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    add-int/lit8 v1, v1, 0x1

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method
