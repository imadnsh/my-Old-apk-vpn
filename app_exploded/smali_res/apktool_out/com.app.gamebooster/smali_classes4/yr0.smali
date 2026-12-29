.class public final Lyr0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LBV;

.field public c:LHd1;

.field public d:Ljava/util/HashSet;

.field public final e:Z

.field public final f:I

.field public final g:LiV1;

.field public final h:Z

.field public final i:LTA1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LBV;->b:LBV;

    iput-object v0, p0, Lyr0;->b:LBV;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lyr0;->e:Z

    const/4 v1, -0x1

    iput v1, p0, Lyr0;->f:I

    new-instance v1, LiV1;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, LiV1;-><init>(I)V

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v3, LiU;

    const/4 v4, 0x1

    invoke-direct {v3, v2, v4}, LiU;-><init>(Ljava/lang/Object;I)V

    iput-object v3, v1, LiV1;->c:Ljava/lang/Object;

    new-instance v2, Lf91;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LiV1;->d:Ljava/lang/Object;

    iput-object v1, p0, Lyr0;->g:LiV1;

    iput-boolean v0, p0, Lyr0;->h:Z

    new-instance v0, LTA1;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    iput-object v0, p0, Lyr0;->i:LTA1;

    iput-object p1, p0, Lyr0;->a:Landroid/content/Context;

    return-void
.end method
