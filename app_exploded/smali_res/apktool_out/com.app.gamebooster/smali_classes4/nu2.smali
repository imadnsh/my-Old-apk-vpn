.class public final Lnu2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LOl1;

.field public final b:LOl1;

.field public final c:LKl1;

.field public final d:LMl1;

.field public final e:LKl1;

.field public final f:LDw0;

.field public final g:LDw0;

.field public h:J

.field public i:J

.field public j:J

.field public k:J


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Lnu2;->a:LOl1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Lnu2;->b:LOl1;

    new-instance v0, LKl1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LKl1;-><init>(F)V

    iput-object v0, p0, Lnu2;->c:LKl1;

    new-instance v0, LMl1;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LMl1;-><init>(J)V

    iput-object v0, p0, Lnu2;->d:LMl1;

    new-instance v0, LKl1;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1}, LKl1;-><init>(F)V

    iput-object v0, p0, Lnu2;->e:LKl1;

    const-string v0, " source"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LDw0;

    invoke-direct {v1, v0}, LDw0;-><init>(Ljava/lang/String;)V

    iput-object v1, p0, Lnu2;->f:LDw0;

    const-string v0, " target"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, LDw0;

    invoke-direct {v0, p1}, LDw0;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lnu2;->g:LDw0;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lnu2;->h:J

    iput-wide v0, p0, Lnu2;->i:J

    iput-wide v0, p0, Lnu2;->j:J

    iput-wide v0, p0, Lnu2;->k:J

    return-void
.end method
