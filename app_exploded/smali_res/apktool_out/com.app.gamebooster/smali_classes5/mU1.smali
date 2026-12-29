.class public final synthetic LmU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/media3/common/SimpleBasePlayer$State;

.field public final synthetic c:I

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(ZLandroidx/media3/common/SimpleBasePlayer$State;IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LmU1;->a:Z

    iput-object p2, p0, LmU1;->b:Landroidx/media3/common/SimpleBasePlayer$State;

    iput p3, p0, LmU1;->c:I

    iput-wide p4, p0, LmU1;->d:J

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LmU1;->c:I

    iget-wide v1, p0, LmU1;->d:J

    iget-boolean v3, p0, LmU1;->a:Z

    iget-object v4, p0, LmU1;->b:Landroidx/media3/common/SimpleBasePlayer$State;

    invoke-static {v3, v4, v0, v1, v2}, Landroidx/media3/common/SimpleBasePlayer;->P(ZLandroidx/media3/common/SimpleBasePlayer$State;IJ)Landroidx/media3/common/SimpleBasePlayer$State;

    move-result-object v0

    return-object v0
.end method
