.class public abstract Lg12;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LBd1;

.field public b:LYc2;

.field public c:Lr50;

.field public d:LDd1;

.field public e:J

.field public f:J

.field public g:J

.field public h:I

.field public i:I

.field public j:LHU1;

.field public k:J

.field public l:Z

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LBd1;

    invoke-direct {v0}, LBd1;-><init>()V

    iput-object v0, p0, Lg12;->a:LBd1;

    new-instance v0, LHU1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lg12;->j:LHU1;

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    iput-wide p1, p0, Lg12;->g:J

    return-void
.end method

.method public abstract b(Landroidx/media3/common/util/ParsableByteArray;)J
.end method

.method public abstract c(Landroidx/media3/common/util/ParsableByteArray;JLHU1;)Z
.end method

.method public d(Z)V
    .locals 4

    const-wide/16 v0, 0x0

    if-eqz p1, :cond_0

    new-instance p1, LHU1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg12;->j:LHU1;

    iput-wide v0, p0, Lg12;->f:J

    const/4 p1, 0x0

    iput p1, p0, Lg12;->h:I

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    iput p1, p0, Lg12;->h:I

    :goto_0
    const-wide/16 v2, -0x1

    iput-wide v2, p0, Lg12;->e:J

    iput-wide v0, p0, Lg12;->g:J

    return-void
.end method
