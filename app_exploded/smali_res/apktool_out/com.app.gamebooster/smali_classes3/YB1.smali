.class public final LYB1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/Point;

.field public b:I

.field public final c:Landroid/graphics/Point;

.field public d:Z

.field public e:Z

.field public f:F


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    iput-object v0, p0, LYB1;->a:Landroid/graphics/Point;

    new-instance v0, Landroid/graphics/Point;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/graphics/Point;-><init>(II)V

    iput-object v0, p0, LYB1;->c:Landroid/graphics/Point;

    const/4 v0, 0x1

    iput-boolean v0, p0, LYB1;->e:Z

    const v0, 0x3f7c28f6    # 0.985f

    iput v0, p0, LYB1;->f:F

    return-void
.end method
