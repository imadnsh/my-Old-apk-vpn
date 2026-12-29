.class public final LoS0$c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LoS0;-><init>(Lln0;Lgn0;LbS0;LZR0;LSG;LJ40;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LoS0;


# direct methods
.method public constructor <init>(LoS0;)V
    .locals 0

    iput-object p1, p0, LoS0$c;->i:LoS0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    sget-object v0, LTR0;->a:LTR0;

    iget-object v1, p0, LoS0$c;->i:LoS0;

    iget-object v1, v1, LoS0;->a:Lln0;

    check-cast v1, LKS0;

    iget-object v2, v1, LKS0;->y:Ljava/lang/String;

    iget-object v1, v1, LKS0;->r:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    const-string v1, ""

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "apiBaseUrl"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v0, v0, [C

    const/16 v3, 0x2f

    const/4 v4, 0x0

    aput-char v3, v0, v4

    invoke-static {v2, v0}, Lx12;->p1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v0

    const-string v2, "/sdk/log?app_id="

    invoke-static {v0, v2, v1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
