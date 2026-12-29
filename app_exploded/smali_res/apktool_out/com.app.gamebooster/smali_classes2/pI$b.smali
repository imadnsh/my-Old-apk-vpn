.class public final LpI$b;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LpI;-><init>(Ldm0;LWl0;Lnm0;LQD0;LQq0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LpI;


# direct methods
.method public constructor <init>(LpI;)V
    .locals 0

    iput-object p1, p0, LpI$b;->i:LpI;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    new-instance v0, LoI;

    iget-object v1, p0, LpI$b;->i:LpI;

    iget-object v2, v1, LpI;->c:Lnm0;

    check-cast v2, LgT;

    invoke-virtual {v2}, LgT;->a()Llm0;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Laf1;->a:Laf1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v3, v1

    move-object v1, v2

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v2

    sget-object v4, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v3, v3, LpI;->b:LWl0;

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v3, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    sget-object v5, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v6, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v4, "AndroidPush"

    invoke-direct/range {v0 .. v6}, LoI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method
