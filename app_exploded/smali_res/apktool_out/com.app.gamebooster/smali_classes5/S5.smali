.class public final LS5;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:F

.field public final g:F

.field public final h:Landroidx/media3/common/util/Clock;


# direct methods
.method public constructor <init>()V
    .locals 2

    sget-object v0, Landroidx/media3/common/util/Clock;->DEFAULT:Landroidx/media3/common/util/Clock;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0x2710

    iput v1, p0, LS5;->a:I

    const/16 v1, 0x61a8

    iput v1, p0, LS5;->b:I

    iput v1, p0, LS5;->c:I

    const/16 v1, 0x4ff

    iput v1, p0, LS5;->d:I

    const/16 v1, 0x2cf

    iput v1, p0, LS5;->e:I

    const v1, 0x3f333333    # 0.7f

    iput v1, p0, LS5;->f:F

    const/high16 v1, 0x3f400000    # 0.75f

    iput v1, p0, LS5;->g:F

    iput-object v0, p0, LS5;->h:Landroidx/media3/common/util/Clock;

    return-void
.end method
