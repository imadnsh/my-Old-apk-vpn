.class public final Lio/sentry/android/core/internal/threaddump/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IILandroid/graphics/Bitmap;)V
    .locals 1

    const-string v0, "bitmap"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    iput p1, p0, Lio/sentry/android/core/internal/threaddump/b;->a:I

    iput p2, p0, Lio/sentry/android/core/internal/threaddump/b;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    iput p1, p0, Lio/sentry/android/core/internal/threaddump/b;->a:I

    return-void
.end method


# virtual methods
.method public a()Lio/sentry/android/core/internal/threaddump/a;
    .locals 3

    iget v0, p0, Lio/sentry/android/core/internal/threaddump/b;->b:I

    if-ltz v0, :cond_0

    iget v1, p0, Lio/sentry/android/core/internal/threaddump/b;->a:I

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lio/sentry/android/core/internal/threaddump/b;->b:I

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/internal/threaddump/a;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
