.class public final Lfd1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Ldd1;

.field public final synthetic j:Lhn0;


# direct methods
.method public constructor <init>(Ldd1;Lhn0;)V
    .locals 0

    iput-object p1, p0, Lfd1;->i:Ldd1;

    iput-object p2, p0, Lfd1;->j:Lhn0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lfd1;->i:Ldd1;

    iget-object v1, v0, Ldd1;->g:Lhn0;

    iget-object v2, p0, Lfd1;->j:Lhn0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-object v1, v0, Ldd1;->g:Lhn0;

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
