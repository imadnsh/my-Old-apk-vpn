.class public final LAl1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYE1;

.field public final synthetic j:LIl1;


# direct methods
.method public constructor <init>(LYE1;LIl1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            "LIl1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LAl1;->i:LYE1;

    iput-object p2, p0, LAl1;->j:LIl1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lorg/json/JSONObject;

    const-string v2, "it"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LAl1;->j:LIl1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LYE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    new-instance v6, LYE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, LYE1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v8, LYE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v4, LYE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v9, LYE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v3, LDl1;

    invoke-direct {v3, v2}, LDl1;-><init>(LYE1;)V

    const-string v10, "direct"

    invoke-static {v1, v10, v3}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v3, LGl1;

    invoke-direct/range {v3 .. v8}, LGl1;-><init>(LYE1;LYE1;LYE1;LYE1;LYE1;)V

    const-string v10, "indirect"

    invoke-static {v1, v10, v3}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v3, LHl1;

    invoke-direct {v3, v9}, LHl1;-><init>(LYE1;)V

    const-string v10, "unattributed"

    invoke-static {v1, v10, v3}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v11, Lov0;

    iget-object v1, v5, LYE1;->a:Ljava/lang/Object;

    move-object v12, v1

    check-cast v12, Ljava/lang/Integer;

    iget-object v1, v6, LYE1;->a:Ljava/lang/Object;

    move-object v13, v1

    check-cast v13, Ljava/lang/Integer;

    iget-object v1, v7, LYE1;->a:Ljava/lang/Object;

    move-object v14, v1

    check-cast v14, Ljava/lang/Integer;

    iget-object v1, v8, LYE1;->a:Ljava/lang/Object;

    move-object v15, v1

    check-cast v15, Ljava/lang/Integer;

    iget-object v1, v2, LYE1;->a:Ljava/lang/Object;

    move-object/from16 v16, v1

    check-cast v16, Ljava/lang/Boolean;

    iget-object v1, v4, LYE1;->a:Ljava/lang/Object;

    move-object/from16 v17, v1

    check-cast v17, Ljava/lang/Boolean;

    iget-object v1, v9, LYE1;->a:Ljava/lang/Object;

    move-object/from16 v18, v1

    check-cast v18, Ljava/lang/Boolean;

    invoke-direct/range {v11 .. v18}, Lov0;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    iget-object v1, v0, LAl1;->i:LYE1;

    iput-object v11, v1, LYE1;->a:Ljava/lang/Object;

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
