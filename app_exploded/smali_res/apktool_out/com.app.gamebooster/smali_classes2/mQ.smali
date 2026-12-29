.class public abstract LmQ;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Landroidx/media3/common/TrackGroup;

.field public final c:I

.field public final d:Landroidx/media3/common/Format;


# direct methods
.method public constructor <init>(ILandroidx/media3/common/TrackGroup;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LmQ;->a:I

    iput-object p2, p0, LmQ;->b:Landroidx/media3/common/TrackGroup;

    iput p3, p0, LmQ;->c:I

    invoke-virtual {p2, p3}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object p1

    iput-object p1, p0, LmQ;->d:Landroidx/media3/common/Format;

    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b(LmQ;)Z
.end method
