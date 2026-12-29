.class public final Lib1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lcb1;


# direct methods
.method public constructor <init>(Lcb1;)V
    .locals 0

    iput-object p1, p0, Lib1;->i:Lcb1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lib1;->i:Lcb1;

    iget-object v1, v0, Lcb1;->e:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getForegroundFetchNotificationPermissionInterval()J

    move-result-wide v1

    iput-wide v1, v0, Lcb1;->h:J

    iget-object v0, v0, Lcb1;->g:LSq2;

    invoke-virtual {v0}, LSq2;->a()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
