.class public final LJe1$k;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJe1;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LJe1;


# direct methods
.method public constructor <init>(LJe1;)V
    .locals 0

    iput-object p1, p0, LJe1$k;->i:LJe1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, LJe1$k;->i:LJe1;

    iget-object v2, v1, LJe1;->n:LeR1;

    const-class v3, LWl0;

    invoke-virtual {v2, v3}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v1, LJe1;->g:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, LLq0;

    iget-object v3, v1, LJe1;->h:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v10, v3

    check-cast v10, Lqt1;

    iget-object v3, v1, LJe1;->i:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v11, v3

    check-cast v11, Ly22;

    invoke-virtual {v1}, LJe1;->f()LoD;

    move-result-object v12

    sget-object v3, LhT;->a:LhT;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LhT;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v14

    sget-object v15, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    iget-object v3, v1, LJe1;->j:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LCo0;

    iget-object v3, v1, LJe1;->f:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, LYn0;

    iget-object v7, v1, LJe1;->n:LeR1;

    new-instance v4, LRk2;

    new-instance v1, LUe1;

    invoke-direct {v1, v2}, LUe1;-><init>(Landroid/content/Context;)V

    const/16 v18, 0x908

    const/16 v19, 0x0

    const/4 v8, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v1

    invoke-direct/range {v4 .. v19}, LRk2;-><init>(LCo0;LYn0;LeR1;Ljm0;LLq0;Lqt1;Ly22;LoD;Laf1;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/common/AndroidUtils;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v4
.end method
