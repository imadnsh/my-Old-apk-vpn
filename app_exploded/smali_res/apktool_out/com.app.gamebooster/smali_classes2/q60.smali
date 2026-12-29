.class public final Lq60;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lu60;

.field public final synthetic j:LZ50;


# direct methods
.method public constructor <init>(Lu60;LZ50;)V
    .locals 0

    iput-object p1, p0, Lq60;->i:Lu60;

    iput-object p2, p0, Lq60;->j:LZ50;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lq60;->i:Lu60;

    iget-object v0, v0, Lu60;->b:Ljava/lang/Object;

    iget-object v1, p0, Lq60;->j:LZ50;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
